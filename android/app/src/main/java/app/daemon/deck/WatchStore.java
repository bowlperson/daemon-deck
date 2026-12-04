package app.daemon.deck;
import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import org.json.JSONObject;
/** Atomic, revisioned canonical state and receipts. Large JSON is stored in bounded chunks. */
public final class WatchStore {
 private static SQLiteOpenHelper helper;
 private static synchronized SQLiteDatabase db(Context context){
  if(helper==null)helper=new SQLiteOpenHelper(context.getApplicationContext(),"daemon-watch.db",null,1){
   @Override public void onConfigure(SQLiteDatabase db){db.execSQL("PRAGMA synchronous=FULL");}
   @Override public void onCreate(SQLiteDatabase db){db.execSQL("CREATE TABLE version (id INTEGER PRIMARY KEY, revision INTEGER NOT NULL)");db.execSQL("INSERT INTO version VALUES (1,0)");db.execSQL("CREATE TABLE chunks (id INTEGER PRIMARY KEY, data TEXT NOT NULL)");db.execSQL("CREATE TABLE receipts (id TEXT PRIMARY KEY, result TEXT NOT NULL)");}
   @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){throw new IllegalStateException("Unsupported watch database upgrade");}
  };
  return helper.getWritableDatabase();
 }
 static synchronized long revision(Context c){try(Cursor cursor=db(c).rawQuery("SELECT revision FROM version WHERE id=1",null)){return cursor.moveToFirst()?cursor.getLong(0):0;}}
 static synchronized String load(Context c){
  try{
   StringBuilder state=new StringBuilder();try(Cursor rows=db(c).rawQuery("SELECT data FROM chunks ORDER BY id",null)){while(rows.moveToNext())state.append(rows.getString(0));}
   return new JSONObject().put("revision",revision(c)).put("state",state.toString()).toString();
  }catch(Exception e){throw new IllegalStateException("Cannot read stored progress",e);}
 }
 static synchronized long save(Context c,long expected,String state,String requestId,String result){
  if(state==null||state.length()>32*1024*1024)return -1;
  SQLiteDatabase database=null;
  try{
   if(requestId!=null&&!WatchProvider.enabled(c))return -1;
   new JSONObject(state);database=db(c);database.beginTransaction();
   long version=revision(c);if(version!=expected)return -1;
   database.delete("chunks",null,null);
   int index=0;
   for(int start=0;start<state.length();){int end=Math.min(start+60000,state.length());if(end<state.length()&&Character.isHighSurrogate(state.charAt(end-1)))end--;ContentValues block=new ContentValues();block.put("id",index++);block.put("data",state.substring(start,end));database.insertOrThrow("chunks",null,block);start=end;}
   ContentValues update=new ContentValues();update.put("revision",version+1);database.update("version",update,"id=1",null);
   if(requestId!=null){ContentValues receipt=new ContentValues();receipt.put("id",requestId);receipt.put("result",result);database.insertOrThrow("receipts",null,receipt);}
   database.setTransactionSuccessful();
   // endTransaction must finish before returning success to the watch.
   database.endTransaction();database=null;return version+1;
  }catch(Exception e){return -1;}
  finally{if(database!=null&&database.inTransaction())try{database.endTransaction();}catch(Exception ignored){}}
 }
 static synchronized String receipt(Context c,String id){try(Cursor row=db(c).rawQuery("SELECT result FROM receipts WHERE id=?",new String[]{id})){return row.moveToFirst()?row.getString(0):"";}}
}
