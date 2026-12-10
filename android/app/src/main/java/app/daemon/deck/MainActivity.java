package app.daemon.deck;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.*;
import android.graphics.Color;
import android.widget.Toast;
import android.app.AlertDialog;
import java.io.*;

/** Bundles the web application; no hosted website or account is required. */
public class MainActivity extends Activity {
    private static final String ORIGIN = "https://appassets.androidplatform.net";
    private WebView web;
    private android.widget.FrameLayout editorRoot;
    private volatile String pendingNotificationRoute="";
    private ValueCallback<Uri[]> fileCallback;
    private String pendingBackup;
    private void hideSystemBars(){if(android.os.Build.VERSION.SDK_INT>=30){android.view.WindowInsetsController controller=getWindow().getInsetsController();if(controller!=null){controller.hide(android.view.WindowInsets.Type.systemBars());controller.setSystemBarsBehavior(android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);}}else getWindow().getDecorView().setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_FULLSCREEN|android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE|android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN|android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION|android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);}
    @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)hideSystemBars();if(web!=null)web.evaluateJavascript(focus?"window.daemonDungeonResume && window.daemonDungeonResume()":"window.daemonDungeonPause && window.daemonDungeonPause()",null);}
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pendingNotificationRoute=getIntent().getStringExtra("route")==null?"":getIntent().getStringExtra("route");
        setAppSurfaceColor(0xff080e17);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);
        if(android.os.Build.VERSION.SDK_INT>=29){getWindow().setNavigationBarContrastEnforced(false);getWindow().setStatusBarContrastEnforced(false);}
        if(android.os.Build.VERSION.SDK_INT>=28){android.view.WindowManager.LayoutParams attrs=getWindow().getAttributes();attrs.layoutInDisplayCutoutMode=android.view.WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;getWindow().setAttributes(attrs);}
        if(android.os.Build.VERSION.SDK_INT>=30)getWindow().setDecorFitsSystemWindows(false);
        web = new WebView(this);
        // Resize one native container for IME insets. The WebView's bottom is then
        // the actual keyboard edge; JavaScript never converts screen pixels to CSS pixels.
        editorRoot=new android.widget.FrameLayout(this);
        editorRoot.setBackgroundColor(0xff080e17);
        editorRoot.addView(web,new android.widget.FrameLayout.LayoutParams(-1,-1));
        if(android.os.Build.VERSION.SDK_INT>=30){
            getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING);
            editorRoot.setOnApplyWindowInsetsListener((view,insets)->{applyEditorInsets(view,insets);return android.view.WindowInsets.CONSUMED;});
            editorRoot.setWindowInsetsAnimationCallback(new android.view.WindowInsetsAnimation.Callback(android.view.WindowInsetsAnimation.Callback.DISPATCH_MODE_STOP){
                @Override public android.view.WindowInsets onProgress(android.view.WindowInsets insets,java.util.List<android.view.WindowInsetsAnimation> animations){applyEditorInsets(editorRoot,insets);return android.view.WindowInsets.CONSUMED;}
            });
        }else{
            // Older systems retain normal adjustResize and browser viewport detection.
            editorRoot.setOnApplyWindowInsetsListener((view,insets)->{int top=0,left=0,right=0;if(android.os.Build.VERSION.SDK_INT>=28&&insets.getDisplayCutout()!=null){android.view.DisplayCutout cutout=insets.getDisplayCutout();left=cutout.getSafeInsetLeft();right=cutout.getSafeInsetRight();}view.setPadding(left,top,right,0);return insets;});
        }
        web.setBackgroundColor(0xff080e17);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.getSettings().setAllowFileAccess(false);
        web.getSettings().setAllowContentAccess(true);
        web.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.addJavascriptInterface(new BackupBridge(), "DaemonNative");
        web.setWebViewClient(new WebViewClient() {
            @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest req) {
                Uri uri=req.getUrl();
                if (!ORIGIN.equals(uri.getScheme()+"://"+uri.getHost())) return denied();
                String path=uri.getPath();
                if (path==null || !path.startsWith("/assets/") || path.contains("..") || path.startsWith("/assets/downloads/")) return denied();
                String name=path.substring(8);
                String mime=name.endsWith(".js")?"application/javascript":name.endsWith(".css")?"text/css":name.endsWith(".svg")?"image/svg+xml":name.endsWith(".woff2")?"font/woff2":name.endsWith(".ttf")?"font/ttf":name.endsWith(".webmanifest")?"application/manifest+json":"text/html";
                try { return new WebResourceResponse(mime,"UTF-8",getAssets().open(name)); }
                catch(IOException e) { return denied(); }
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view,WebResourceRequest request) {
                return !request.getUrl().toString().startsWith(ORIGIN+"/assets/");
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override public boolean onShowFileChooser(WebView view,ValueCallback<Uri[]> callback,FileChooserParams params) {
                if(fileCallback!=null)fileCallback.onReceiveValue(null);
                fileCallback=callback;
                try { startActivityForResult(params.createIntent(),10); }
                catch(Exception e) { fileCallback.onReceiveValue(null);fileCallback=null;return false; }
                return true;
            }
            @Override public boolean onJsConfirm(WebView view,String url,String message,JsResult result) {
                new AlertDialog.Builder(MainActivity.this).setMessage(message).setPositiveButton("Continue",(d,w)->result.confirm()).setNegativeButton("Cancel",(d,w)->result.cancel()).setOnCancelListener(d->result.cancel()).show();return true;
            }
        });
        setContentView(editorRoot);editorRoot.requestApplyInsets();hideSystemBars();
        web.loadUrl(ORIGIN+"/assets/index.html");
    }
    private void setAppSurfaceColor(int color){
        getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(color));
        getWindow().getDecorView().setBackgroundColor(color);
        getWindow().setStatusBarColor(color);
        if(editorRoot!=null)editorRoot.setBackgroundColor(color);
        if(web!=null)web.setBackgroundColor(color);
    }
    private Boolean lastImeVisible=null;
    private void applyEditorInsets(android.view.View root,android.view.WindowInsets insets){
        if(android.os.Build.VERSION.SDK_INT<30)return;
        android.graphics.Insets bars=insets.getInsets(android.view.WindowInsets.Type.systemBars());
        // The app hides status bars and its header leaves a center camera gap.
        // Do not reserve the full cutout/status-bar row above the web content.
        int top=0,left=bars.left,right=bars.right;
        android.view.DisplayCutout cutout=insets.getDisplayCutout();if(cutout!=null){left=Math.max(left,cutout.getSafeInsetLeft());right=Math.max(right,cutout.getSafeInsetRight());}
        boolean visible=insets.isVisible(android.view.WindowInsets.Type.ime());
        int bottom=Math.max(bars.bottom,insets.getInsets(android.view.WindowInsets.Type.ime()).bottom);
        if(root.getPaddingLeft()!=left||root.getPaddingTop()!=top||root.getPaddingRight()!=right||root.getPaddingBottom()!=bottom)root.setPadding(left,top,right,bottom);
        if(lastImeVisible==null||lastImeVisible!=visible){lastImeVisible=visible;final String event="window.dispatchEvent(new CustomEvent('daemon-keyboard',{detail:{visible:"+visible+",resized:true}}));";web.post(()->web.evaluateJavascript(event,null));}
    }
    @Override protected void onNewIntent(Intent intent){super.onNewIntent(intent);setIntent(intent);pendingNotificationRoute=intent.getStringExtra("route")==null?"":intent.getStringExtra("route");if(web!=null)web.evaluateJavascript("window.daemonHandleNotification && window.daemonHandleNotification()",null);}
    private WebResourceResponse denied() { return new WebResourceResponse("text/plain","UTF-8",404,"Not Found",null,new ByteArrayInputStream(new byte[0])); }
    @Override protected void onPause(){getSharedPreferences("presence",0).edit().putLong("lastBackgroundAt",System.currentTimeMillis()).commit();if(web!=null){web.evaluateJavascript("window.daemonEngagementPause && window.daemonEngagementPause(); window.daemonDungeonPause && window.daemonDungeonPause()",null);web.onPause();}super.onPause();}
    @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();hideSystemBars();if(web!=null)web.evaluateJavascript("window.daemonRefreshPermissions && window.daemonRefreshPermissions(); window.daemonDungeonResume && window.daemonDungeonResume(); window.daemonResumeQol && window.daemonResumeQol(); window.daemonEngagementResume && window.daemonEngagementResume()",null);}
    @Override public void onRequestPermissionsResult(int r,String[] p,int[] g){super.onRequestPermissionsResult(r,p,g);if(web!=null)web.evaluateJavascript("window.daemonRefreshPermissions && window.daemonRefreshPermissions()",null);}
    public class BackupBridge {
        @JavascriptInterface public void setAppBackgroundColor(String value){
            if(value==null||!value.matches("#[0-9a-fA-F]{6}"))return;
            final int color=Color.parseColor(value);runOnUiThread(()->setAppSurfaceColor(color));
        }

        @JavascriptInterface public long getWatchRevision(){return WatchStore.revision(MainActivity.this);}
        @JavascriptInterface public String loadWatchState(){return WatchStore.load(MainActivity.this);}
        @JavascriptInterface public long commitWatchState(long revision,String state){return WatchStore.save(MainActivity.this,revision,state,null,null);}

        @JavascriptInterface public void pickAlertSound(String type,boolean upload){runOnUiThread(()->{try{Intent i;if(upload)i=new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("audio/*").addCategory(Intent.CATEGORY_OPENABLE).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);else i=new Intent(android.media.RingtoneManager.ACTION_RINGTONE_PICKER).putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_TYPE,type.equals("alarm")?android.media.RingtoneManager.TYPE_ALARM:android.media.RingtoneManager.TYPE_NOTIFICATION).putExtra(android.media.RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT,false);startActivityForResult(i,upload?32:31);}catch(Exception e){Toast.makeText(MainActivity.this,"No audio picker available",Toast.LENGTH_SHORT).show();}});}
        @JavascriptInterface public void alarmScreenAccess(){runOnUiThread(()->{if(android.os.Build.VERSION.SDK_INT>=34)startActivity(new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT",Uri.parse("package:"+getPackageName())));});}

        @JavascriptInterface public String getBatteryState(){
            Intent status=registerReceiver(null,new android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            if(status==null)return "{}";
            int level=status.getIntExtra(android.os.BatteryManager.EXTRA_LEVEL,-1),scale=status.getIntExtra(android.os.BatteryManager.EXTRA_SCALE,-1),state=status.getIntExtra(android.os.BatteryManager.EXTRA_STATUS,-1);
            if(level<0||scale<=0)return "{}";
            boolean charging=state==android.os.BatteryManager.BATTERY_STATUS_CHARGING||state==android.os.BatteryManager.BATTERY_STATUS_FULL;
            return "{\"percent\":"+Math.round(level*100.0/scale)+",\"charging\":"+charging+"}";
        }

        @JavascriptInterface public String getPermissionState(){
            android.app.NotificationManager nm=(android.app.NotificationManager)getSystemService(NOTIFICATION_SERVICE);
            android.app.AlarmManager am=(android.app.AlarmManager)getSystemService(ALARM_SERVICE);
            android.os.PowerManager pm=(android.os.PowerManager)getSystemService(POWER_SERVICE);
            Alarms.channel(MainActivity.this);
            boolean notifications=nm.areNotificationsEnabled() && nm.getNotificationChannel(Alarms.CHANNEL).getImportance()!=0;
            return "{\"notifications\":"+notifications+",\"exact\":"+(android.os.Build.VERSION.SDK_INT<31||am.canScheduleExactAlarms())+",\"battery\":"+pm.isIgnoringBatteryOptimizations(getPackageName())+"}";
        }
        @JavascriptInterface public void requestPermission(String kind){runOnUiThread(()->{try{
            if(kind.equals("notifications")){if(android.os.Build.VERSION.SDK_INT>=33&&checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=android.content.pm.PackageManager.PERMISSION_GRANTED){requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},20);return;}startActivity(new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE",getPackageName()));}
            if(kind.equals("exact")&&android.os.Build.VERSION.SDK_INT>=31)startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM",Uri.parse("package:"+getPackageName())));
            if(kind.equals("battery"))startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS",Uri.parse("package:"+getPackageName())));
        }catch(Exception e){Toast.makeText(MainActivity.this,"Open Android app settings to enable access",Toast.LENGTH_LONG).show();}});}
        @JavascriptInterface public String prepareWatchIcon(String image){return WatchProvider.prepareIcon(MainActivity.this,image);}
        @JavascriptInterface public boolean isWatchEnabled(){return WatchProvider.enabled(MainActivity.this);}
        @JavascriptInterface public void setWatchEnabled(boolean enabled){WatchProvider.setEnabled(MainActivity.this,enabled);}
        @JavascriptInterface public boolean saveWatchSnapshotRevision(String json,long revision){return WatchProvider.save(MainActivity.this,json,revision);}
        @JavascriptInterface public boolean saveWatchSnapshot(String json){return WatchProvider.save(MainActivity.this,json);}
        @JavascriptInterface public boolean isAlarmRinging(){return AlarmService.ringing;}
        @JavascriptInterface public void dismissAlarm(){runOnUiThread(()->stopService(new Intent(MainActivity.this,AlarmService.class)));}
        @JavascriptInterface public long getLastBackgroundAt(){return getSharedPreferences("presence",0).getLong("lastBackgroundAt",0);}
        @JavascriptInterface public String getBillboardEvents(){return BillboardStore.peek(MainActivity.this);}
        @JavascriptInterface public void ackBillboardEvents(String ids){BillboardStore.ack(MainActivity.this,ids);}
        @JavascriptInterface public String getNotificationRoute(){return pendingNotificationRoute;}
        @JavascriptInterface public void ackNotificationRoute(String route){if(pendingNotificationRoute.equals(route))pendingNotificationRoute="";}
        @JavascriptInterface public String setAlarmsRevision(String json,long revision){synchronized(WatchStore.class){return WatchStore.revision(MainActivity.this)==revision?setAlarms(json):"{\"error\":\"\"}";}}
        @JavascriptInterface public String setAlarms(String json){try{String error=Alarms.set(MainActivity.this,json);return new org.json.JSONObject().put("error",error).toString();}catch(Exception e){return "{\"error\":\"Scheduling failed\"}";}}
        @JavascriptInterface public void testAlarm(){try{org.json.JSONArray plan=new org.json.JSONArray(getSharedPreferences("alarms",0).getString("plan","[]"));plan.put(new org.json.JSONObject().put("id","test").put("at",System.currentTimeMillis()+5000).put("title","Daemon Deck / test").put("body","Alarm channel operational."));Alarms.set(MainActivity.this,plan.toString());}catch(Exception ignored){}}

        @JavascriptInterface public void exportBackup(String content,String name) {
            if(content.length()>30*1024*1024)return;
            runOnUiThread(()->{
                pendingBackup=content;
                Intent intent=new Intent(Intent.ACTION_CREATE_DOCUMENT).setType(name.endsWith(".ics")?"text/calendar":"application/json").addCategory(Intent.CATEGORY_OPENABLE).putExtra(Intent.EXTRA_TITLE,name.replaceAll("[^a-zA-Z0-9._-]","_"));
                startActivityForResult(intent,11);
            });
        }
    }
    @Override protected void onActivityResult(int request,int result,Intent data) {
        super.onActivityResult(request,result,data);
        if((request==31||request==32)&&result==RESULT_OK&&data!=null){Uri uri=request==31?data.getParcelableExtra(android.media.RingtoneManager.EXTRA_RINGTONE_PICKED_URI):data.getData();if(uri!=null){try{if(request==32)getContentResolver().takePersistableUriPermission(uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);String name=request==31?android.media.RingtoneManager.getRingtone(this,uri).getTitle(this):"Uploaded audio";if(request==32){try(android.database.Cursor cursor=getContentResolver().query(uri,new String[]{android.provider.OpenableColumns.DISPLAY_NAME},null,null,null)){if(cursor!=null&&cursor.moveToFirst())name=cursor.getString(0);}catch(Exception ignored){}try{grantUriPermission("com.android.systemui",uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);grantUriPermission("android",uri,Intent.FLAG_GRANT_READ_URI_PERMISSION);}catch(Exception ignored){}}if(name==null)name="Selected audio";if(name.length()>500)name=name.substring(0,500);org.json.JSONObject picked=new org.json.JSONObject().put("uri",uri.toString()).put("name",name);web.evaluateJavascript("window.daemonAlertSoundPicked && window.daemonAlertSoundPicked("+picked.toString()+")",null);}catch(Exception e){Toast.makeText(this,"Could not retain audio access",Toast.LENGTH_SHORT).show();}}}
        if(request==10 && fileCallback!=null) { fileCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(result,data));fileCallback=null; }
        if(request==11) {
            if(result==RESULT_OK && data!=null && data.getData()!=null && pendingBackup!=null) {
                try(OutputStream out=getContentResolver().openOutputStream(data.getData())) { out.write(pendingBackup.getBytes(java.nio.charset.StandardCharsets.UTF_8));Toast.makeText(this,"Backup saved",Toast.LENGTH_SHORT).show(); }
                catch(IOException e) { Toast.makeText(this,"Could not save backup",Toast.LENGTH_LONG).show(); }
            }
            pendingBackup=null;
        }
    }
    @Override public void onBackPressed() { web.evaluateJavascript("document.querySelector('dialog[open]')!==null",value->{if("true".equals(value))web.evaluateJavascript("document.querySelector('dialog[open]').close()",null);else new AlertDialog.Builder(this).setMessage("Leave Daemon Deck?").setPositiveButton("Leave",(d,w)->finish()).setNegativeButton("Stay",null).show();}); }
}
