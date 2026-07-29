package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class njg implements mjg {
    public final lsd a;
    public final gv4<ljg> b;
    public final fre c;
    public final fre d;
    public final fre e;
    public final fre f;
    public final fre g;

    public class a extends gv4<ljg> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `transHeadSetAi` (`id`,`result`,`transResult`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`,`voiceName`,`isGptOrXF`,`isLangCode`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, ljg ljgVar) {
            grfVar.bindLong(1, ljgVar.getId());
            if (ljgVar.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, ljgVar.getResult());
            }
            if (ljgVar.getTransResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, ljgVar.getTransResult());
            }
            grfVar.bindLong(4, ljgVar.getType());
            grfVar.bindLong(5, ljgVar.getMultipleOptions());
            if (ljgVar.getVoicePath() == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindString(6, ljgVar.getVoicePath());
            }
            grfVar.bindLong(7, ljgVar.getVoiceTime());
            grfVar.bindLong(8, ljgVar.getMessageTime());
            grfVar.bindLong(9, ljgVar.isPause() ? 1L : 0L);
            if (ljgVar.getVoiceName() == null) {
                grfVar.bindNull(10);
            } else {
                grfVar.bindString(10, ljgVar.getVoiceName());
            }
            grfVar.bindLong(11, ljgVar.getIsGptOrXF());
            if (ljgVar.getIsLangCode() == null) {
                grfVar.bindNull(12);
            } else {
                grfVar.bindString(12, ljgVar.getIsLangCode());
            }
        }
    }

    public class b extends fre {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transHeadSetAi SET transResult = ?,voiceName = ? WHERE id = ?";
        }
    }

    public class c extends fre {
        public c(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transHeadSetAi SET transResult = ? , result = ? WHERE messageTime = ?";
        }
    }

    public class d extends fre {
        public d(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transHeadSetAi SET voicePath = ?  WHERE id = ?";
        }
    }

    public class e extends fre {
        public e(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transHeadSetAi WHERE messageTime = ?";
        }
    }

    public class f extends fre {
        public f(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transHeadSetAi";
        }
    }

    public njg(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
        this.c = new b(__db);
        this.d = new c(__db);
        this.e = new d(__db);
        this.f = new e(__db);
        this.g = new f(__db);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.mjg
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.g.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.g.release(grfVarAcquire);
        }
    }

    @Override // defpackage.mjg
    public void deleteSelectData(final long messageTime) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.f.acquire();
        grfVarAcquire.bindLong(1, messageTime);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.f.release(grfVarAcquire);
        }
    }

    @Override // defpackage.mjg
    public ljg findByResult(final String result, final long messageTime) {
        ljg ljgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transHeadSetAi WHERE result = ? AND messageTime = ?", 2);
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
                ljgVar = new ljg();
                ljgVar.setId(cursorQuery.getInt(columnIndexOrThrow));
                ljgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                ljgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                ljgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                ljgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                ljgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                ljgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                ljgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                ljgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                ljgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                ljgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                ljgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                ljgVar = null;
            }
            return ljgVar;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.mjg
    public List<ljg> getAll() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transHeadSetAi", 0);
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
                ljg ljgVar = new ljg();
                osdVar = osdVarAcquire;
                try {
                    ljgVar.setId(cursorQuery.getInt(columnIndexOrThrow));
                    ljgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    ljgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    ljgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    ljgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    ljgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i = columnIndexOrThrow2;
                    int i2 = columnIndexOrThrow3;
                    ljgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    ljgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    ljgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    ljgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    ljgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    ljgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    arrayList.add(ljgVar);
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

    @Override // defpackage.mjg
    public List<ljg> getLatestTen() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transHeadSetAi ORDER BY messageTime DESC LIMIT 50", 0);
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
                ljg ljgVar = new ljg();
                osdVar = osdVarAcquire;
                try {
                    ljgVar.setId(cursorQuery.getInt(columnIndexOrThrow));
                    ljgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    ljgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    ljgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    ljgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    ljgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i = columnIndexOrThrow2;
                    int i2 = columnIndexOrThrow3;
                    ljgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    ljgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    ljgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    ljgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    ljgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    ljgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    arrayList.add(ljgVar);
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

    @Override // defpackage.mjg
    public void insert(final ljg message) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(message);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.mjg
    public void updateTransResultByMessageTime(final long messageTime, final String text, final String newTransResult) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
        if (newTransResult == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, newTransResult);
        }
        if (text == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, text);
        }
        grfVarAcquire.bindLong(3, messageTime);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(grfVarAcquire);
        }
    }

    @Override // defpackage.mjg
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

    @Override // defpackage.mjg
    public void updateVoicePathById(final long id, final String voicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.e.acquire();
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
            this.e.release(grfVarAcquire);
        }
    }
}
