package app.daemon.deck;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.*;
import android.net.Uri;
import org.json.JSONObject;
import java.util.concurrent.*;
/** Runs the existing JS reward engine locally while the provider IPC keeps the process alive. */
public final class WatchWorker {
    private static final ExecutorService jobs=new ThreadPoolExecutor(1,1,0,TimeUnit.SECONDS,new ArrayBlockingQueue<Runnable>(16));
    static String run(Context context,String json){
        try{return jobs.submit(()->execute(context.getApplicationContext(),json)).get(18,TimeUnit.SECONDS);}
        catch(Exception e){return "{\"status\":\"retry\",\"message\":\"Phone processing is busy; retry upload.\"}";}
    }
    private static String execute(Context c,String json) throws Exception {
        JSONObject request=new JSONObject(json);String id=request.getString("requestId");
        if(!id.matches("[a-zA-Z0-9_-]{1,100}"))return "{\"status\":\"invalid\"}";
        String previous=WatchStore.receipt(c,id);if(!previous.isEmpty())return previous;
        CountDownLatch done=new CountDownLatch(1);Handler main=new Handler(Looper.getMainLooper());
        String[] result={"{\"status\":\"retry\",\"message\":\"Phone did not finish; completion remains saved.\"}"};WebView[] view={null};
        class Bridge {
            @JavascriptInterface public String load(){return WatchStore.load(c);}
            @JavascriptInterface public String request(){return json;}
            @JavascriptInterface public String icon(String image){return WatchProvider.prepareIcon(c,image);}
            @JavascriptInterface public boolean enabled(){return WatchProvider.enabled(c);}
            @JavascriptInterface public long commit(long revision,String state,String response,String snapshot,String alarms){
                if(!WatchProvider.enabled(c))return -1;
                boolean projection="snapshot".equals(request.optString("op"));
                long next=WatchStore.save(c,revision,state,projection?null:id,projection?null:response);
                if(next>=0)projection(next,snapshot,alarms);
                return next;
            }
            @JavascriptInterface public boolean projection(long revision,String snapshot,String alarms){synchronized(WatchStore.class){if(!WatchProvider.enabled(c)||WatchStore.revision(c)!=revision)return false;if(!WatchProvider.save(c,snapshot,revision))return false;try{Alarms.set(c,alarms);}catch(Exception ignored){}return true;}}
            @JavascriptInterface public void finish(String value){result[0]=value;done.countDown();}
        }
        main.post(()->{
            try{
                WebView w=new WebView(c);view[0]=w;w.getSettings().setJavaScriptEnabled(true);w.getSettings().setAllowFileAccess(false);w.getSettings().setAllowContentAccess(false);
                w.addJavascriptInterface(new Bridge(),"WatchWorker");
                w.setWebViewClient(new WebViewClient(){
                    @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){
                        Uri u=r.getUrl();String path=u.getPath();
                        if(!"https".equals(u.getScheme())||!"appassets.androidplatform.net".equals(u.getHost())||path==null||!path.startsWith("/assets/")||path.contains(".."))return new WebResourceResponse("text/plain","UTF-8",new java.io.ByteArrayInputStream(new byte[0]));
                        try{return new WebResourceResponse(path.endsWith(".js")?"application/javascript":"text/html","UTF-8",c.getAssets().open(path.substring(8)));}catch(Exception e){return new WebResourceResponse("text/plain","UTF-8",new java.io.ByteArrayInputStream(new byte[0]));}
                    }
                    @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return true;}
                });
                w.loadUrl("https://appassets.androidplatform.net/assets/watch-worker.html");
            }catch(Exception e){done.countDown();}
        });
        done.await(14,TimeUnit.SECONDS);
        main.post(()->{if(view[0]!=null){view[0].removeJavascriptInterface("WatchWorker");view[0].stopLoading();view[0].destroy();}});
        return result[0];
    }
}
