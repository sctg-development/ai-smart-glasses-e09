package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class sk6 implements rk6 {
    public final lsd a;
    public final gv4<tk6> b;
    public final fre c;
    public final fre d;
    public final fre e;
    public final fre f;

    public class a extends gv4<tk6> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `freedomTalkAi` (`id`,`result`,`transResult`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`,`voiceName`,`isGptOrXF`,`isLangCode`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, tk6 tk6Var) {
            grfVar.bindLong(1, tk6Var.getId());
            if (tk6Var.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, tk6Var.getResult());
            }
            if (tk6Var.getTransResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, tk6Var.getTransResult());
            }
            grfVar.bindLong(4, tk6Var.getType());
            grfVar.bindLong(5, tk6Var.getMultipleOptions());
            if (tk6Var.getVoicePath() == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindString(6, tk6Var.getVoicePath());
            }
            grfVar.bindLong(7, tk6Var.getVoiceTime());
            grfVar.bindLong(8, tk6Var.getMessageTime());
            grfVar.bindLong(9, tk6Var.isPause() ? 1L : 0L);
            if (tk6Var.getVoiceName() == null) {
                grfVar.bindNull(10);
            } else {
                grfVar.bindString(10, tk6Var.getVoiceName());
            }
            grfVar.bindLong(11, tk6Var.getIsGptOrXF());
            if (tk6Var.getIsLangCode() == null) {
                grfVar.bindNull(12);
            } else {
                grfVar.bindString(12, tk6Var.getIsLangCode());
            }
        }
    }

    public class b extends fre {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE freedomTalkAi SET transResult = ? , voiceName = ? WHERE id = ?";
        }
    }

    public class c extends fre {
        public c(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE freedomTalkAi SET voicePath = ?  WHERE id = ?";
        }
    }

    public class d extends fre {
        public d(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM freedomTalkAi WHERE messageTime = ?";
        }
    }

    public class e extends fre {
        public e(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM freedomTalkAi";
        }
    }

    public sk6(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
        this.c = new b(__db);
        this.d = new c(__db);
        this.e = new d(__db);
        this.f = new e(__db);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.rk6
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.f.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.release(grfVarAcquire);
        }
    }

    @Override // defpackage.rk6
    public void deleteSelectData(final long messageTime) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.e.acquire();
        grfVarAcquire.bindLong(1, messageTime);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.release(grfVarAcquire);
        }
    }

    @Override // defpackage.rk6
    public tk6 findByResult(final String result, final long messageTime) {
        tk6 tk6Var;
        osd osdVarAcquire = osd.acquire("SELECT * FROM freedomTalkAi WHERE result = ? AND messageTime = ?", 2);
        if (result == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, result);
        }
        osdVarAcquire.bindLong(2, messageTime);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            if (cursorQuery.moveToFirst()) {
                tk6Var = new tk6();
                tk6Var.setId(cursorQuery.getInt(columnIndexOrThrow));
                tk6Var.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                tk6Var.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                tk6Var.setType(cursorQuery.getInt(columnIndexOrThrow4));
                tk6Var.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                tk6Var.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                tk6Var.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                tk6Var.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                tk6Var.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                tk6Var.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                tk6Var.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                tk6Var.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                tk6Var = null;
            }
            return tk6Var;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.rk6
    public List<tk6> getAll() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM freedomTalkAi", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                tk6 tk6Var = new tk6();
                osdVar = osdVarAcquire;
                try {
                    tk6Var.setId(cursorQuery.getInt(columnIndexOrThrow));
                    tk6Var.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    tk6Var.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    tk6Var.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    tk6Var.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    tk6Var.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i = columnIndexOrThrow2;
                    int i2 = columnIndexOrThrow3;
                    tk6Var.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    tk6Var.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    tk6Var.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    tk6Var.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    tk6Var.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    tk6Var.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    arrayList.add(tk6Var);
                    columnIndexOrThrow2 = i;
                    osdVarAcquire = osdVar;
                    columnIndexOrThrow3 = i2;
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

    @Override // defpackage.rk6
    public List<tk6> getLatestTen() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM freedomTalkAi ORDER BY messageTime DESC LIMIT 50", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "result");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "transResult");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, "type");
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "multipleOptions");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "voicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceTime");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageTime");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "isPause");
            int columnIndexOrThrow10 = ma3.getColumnIndexOrThrow(cursorQuery, "voiceName");
            int columnIndexOrThrow11 = ma3.getColumnIndexOrThrow(cursorQuery, "isGptOrXF");
            int columnIndexOrThrow12 = ma3.getColumnIndexOrThrow(cursorQuery, "isLangCode");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                tk6 tk6Var = new tk6();
                osdVar = osdVarAcquire;
                try {
                    tk6Var.setId(cursorQuery.getInt(columnIndexOrThrow));
                    tk6Var.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    tk6Var.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    tk6Var.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    tk6Var.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    tk6Var.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i = columnIndexOrThrow2;
                    int i2 = columnIndexOrThrow3;
                    tk6Var.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    tk6Var.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    tk6Var.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    tk6Var.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    tk6Var.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    tk6Var.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    arrayList.add(tk6Var);
                    columnIndexOrThrow2 = i;
                    osdVarAcquire = osdVar;
                    columnIndexOrThrow3 = i2;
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

    @Override // defpackage.rk6
    public void insert(final tk6 message) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(message);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.rk6
    public void updateTransResultByResult(final Integer id, final String newTransResult, final String newVoiceName) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.c.acquire();
        if (newTransResult == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, newTransResult);
        }
        if (newVoiceName == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, newVoiceName);
        }
        if (id == null) {
            grfVarAcquire.bindNull(3);
        } else {
            grfVarAcquire.bindLong(3, id.intValue());
        }
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.release(grfVarAcquire);
        }
    }

    @Override // defpackage.rk6
    public void updateVoicePathById(final long id, final String voicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
        if (voicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, voicePath);
        }
        grfVarAcquire.bindLong(2, id);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(grfVarAcquire);
        }
    }
}
