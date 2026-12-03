package app.daemon.deck;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import org.json.JSONArray;
import org.json.JSONObject;

/** Optional, signature-protected, read-only IPC for the local Gadgetbridge fork. */
public class WatchProvider extends ContentProvider {
    public static final String AUTHORITY="app.daemon.deck.watch";
    private static final int MAX_SNAPSHOT=2*1024*1024;
    @Override public boolean onCreate(){return true;}
    static boolean enabled(Context ctx){return ctx.getSharedPreferences("watch",0).getBoolean("enabled",false);}
    static void setEnabled(Context ctx,boolean value){
        android.content.SharedPreferences.Editor e=ctx.getSharedPreferences("watch",0).edit().putBoolean("enabled",value);
        if(!value)e.remove("snapshot");
        e.commit();
    }
    static boolean save(Context ctx,String json){
        if(!enabled(ctx)||json==null||json.length()>MAX_SNAPSHOT)return false;
        try {
            JSONObject input=new JSONObject(json),out=new JSONObject();
            if(input.getInt("version")!=1)return false;
            JSONArray rows=input.getJSONArray("rows"),safe=new JSONArray();
            if(rows.length()>10000)return false;
            for(int i=0;i<rows.length();i++){
                JSONObject r=rows.getJSONObject(i);
                String id=r.getString("id"),title=r.getString("title"),due=r.getString("due");
                if(id.length()>200||title.length()>2000||due.length()>60)return false;
                safe.put(new JSONObject().put("id",id).put("title",title).put("due",due)
                    .put("kind","side".equals(r.optString("kind"))?"side":"main")
                    .put("repeatable",r.optBoolean("repeatable")));
            }
            out.put("version",1).put("updatedAt",System.currentTimeMillis()).put("rows",safe);
            return ctx.getSharedPreferences("watch",0).edit().putString("snapshot",out.toString()).commit();
        }catch(Exception e){return false;}
    }
    @Override public Cursor query(Uri uri,String[] projection,String selection,String[] args,String sort){
        if(!"/snapshot".equals(uri.getPath())||selection!=null||args!=null||sort!=null)throw new IllegalArgumentException("Read snapshot only");
        MatrixCursor c=new MatrixCursor(new String[]{"json"});
        if(enabled(getContext()))c.addRow(new Object[]{getContext().getSharedPreferences("watch",0).getString("snapshot","")});
        return c;
    }
    @Override public String getType(Uri uri){return "application/vnd.daemon.watch+json";}
    @Override public Uri insert(Uri uri,ContentValues values){throw new UnsupportedOperationException("Read only");}
    @Override public int update(Uri uri,ContentValues values,String selection,String[] args){throw new UnsupportedOperationException("Read only");}
    @Override public int delete(Uri uri,String selection,String[] args){throw new UnsupportedOperationException("Read only");}
}
