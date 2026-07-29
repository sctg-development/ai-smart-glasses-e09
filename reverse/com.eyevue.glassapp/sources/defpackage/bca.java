package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class bca implements aca {
    public final lsd a;
    public final gv4<tk> b;

    public class a extends gv4<tk> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `chatAiNew` (`id`,`result`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, tk tkVar) {
            grfVar.bindLong(1, tkVar.getId());
            if (tkVar.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, tkVar.getResult());
            }
            grfVar.bindLong(3, tkVar.getType());
            grfVar.bindLong(4, tkVar.getMultipleOptions());
            if (tkVar.getVoicePath() == null) {
                grfVar.bindNull(5);
            } else {
                grfVar.bindString(5, tkVar.getVoicePath());
            }
            grfVar.bindLong(6, tkVar.getVoiceTime());
            grfVar.bindLong(7, tkVar.getMessageTime());
            grfVar.bindLong(8, tkVar.isPause() ? 1L : 0L);
        }
    }

    public bca(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.aca
    public List<tk> getAll() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM chatAiNew", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                tk tkVar = new tk();
                tkVar.setId(cursorQuery.getInt(columnIndexOrThrow));
                tkVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                tkVar.setType(cursorQuery.getInt(columnIndexOrThrow3));
                tkVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow4));
                tkVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                osdVar = osdVarAcquire;
                try {
                    tkVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow6));
                    tkVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow7));
                    tkVar.setPause(cursorQuery.getInt(columnIndexOrThrow8) != 0);
                    arrayList.add(tkVar);
                    osdVarAcquire = osdVar;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    osdVar.release();
                    throw th;
                }
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.aca
    public List<tk> getLatestTen() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM chatAiNew ORDER BY messageTime DESC LIMIT 50", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                tk tkVar = new tk();
                tkVar.setId(cursorQuery.getInt(columnIndexOrThrow));
                tkVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                tkVar.setType(cursorQuery.getInt(columnIndexOrThrow3));
                tkVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow4));
                tkVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                osdVar = osdVarAcquire;
                try {
                    tkVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow6));
                    tkVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow7));
                    tkVar.setPause(cursorQuery.getInt(columnIndexOrThrow8) != 0);
                    arrayList.add(tkVar);
                    osdVarAcquire = osdVar;
                } catch (Throwable th) {
                    th = th;
                    cursorQuery.close();
                    osdVar.release();
                    throw th;
                }
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.aca
    public void insert(final tk message) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(message);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
