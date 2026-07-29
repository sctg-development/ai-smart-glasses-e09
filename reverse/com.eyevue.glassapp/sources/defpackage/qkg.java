package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class qkg implements pkg {
    public final lsd a;
    public final gv4<rkg> b;
    public final fv4<rkg> c;
    public final fre d;
    public final fre e;
    public final fre f;
    public final fre g;
    public final fre h;
    public final fre i;

    public class a extends gv4<rkg> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `transMachineAiPublic` (`id`,`result`,`transResult`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`,`voiceName`,`isGptOrXF`,`isLangCode`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, rkg rkgVar) {
            if (rkgVar.getId() == null) {
                grfVar.bindNull(1);
            } else {
                grfVar.bindLong(1, rkgVar.getId().intValue());
            }
            if (rkgVar.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, rkgVar.getResult());
            }
            if (rkgVar.getTransResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, rkgVar.getTransResult());
            }
            grfVar.bindLong(4, rkgVar.getType());
            grfVar.bindLong(5, rkgVar.getMultipleOptions());
            if (rkgVar.getVoicePath() == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindString(6, rkgVar.getVoicePath());
            }
            grfVar.bindLong(7, rkgVar.getVoiceTime());
            grfVar.bindLong(8, rkgVar.getMessageTime());
            grfVar.bindLong(9, rkgVar.isPause() ? 1L : 0L);
            if (rkgVar.getVoiceName() == null) {
                grfVar.bindNull(10);
            } else {
                grfVar.bindString(10, rkgVar.getVoiceName());
            }
            grfVar.bindLong(11, rkgVar.getIsGptOrXF());
            if (rkgVar.getIsLangCode() == null) {
                grfVar.bindNull(12);
            } else {
                grfVar.bindString(12, rkgVar.getIsLangCode());
            }
        }
    }

    public class b extends fv4<rkg> {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fv4, defpackage.fre
        public String createQuery() {
            return "UPDATE OR ABORT `transMachineAiPublic` SET `id` = ?,`result` = ?,`transResult` = ?,`type` = ?,`multipleOptions` = ?,`voicePath` = ?,`voiceTime` = ?,`messageTime` = ?,`isPause` = ?,`voiceName` = ?,`isGptOrXF` = ?,`isLangCode` = ? WHERE `id` = ?";
        }

        @Override // defpackage.fv4
        public void bind(grf grfVar, rkg rkgVar) {
            if (rkgVar.getId() == null) {
                grfVar.bindNull(1);
            } else {
                grfVar.bindLong(1, rkgVar.getId().intValue());
            }
            if (rkgVar.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, rkgVar.getResult());
            }
            if (rkgVar.getTransResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, rkgVar.getTransResult());
            }
            grfVar.bindLong(4, rkgVar.getType());
            grfVar.bindLong(5, rkgVar.getMultipleOptions());
            if (rkgVar.getVoicePath() == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindString(6, rkgVar.getVoicePath());
            }
            grfVar.bindLong(7, rkgVar.getVoiceTime());
            grfVar.bindLong(8, rkgVar.getMessageTime());
            grfVar.bindLong(9, rkgVar.isPause() ? 1L : 0L);
            if (rkgVar.getVoiceName() == null) {
                grfVar.bindNull(10);
            } else {
                grfVar.bindString(10, rkgVar.getVoiceName());
            }
            grfVar.bindLong(11, rkgVar.getIsGptOrXF());
            if (rkgVar.getIsLangCode() == null) {
                grfVar.bindNull(12);
            } else {
                grfVar.bindString(12, rkgVar.getIsLangCode());
            }
            if (rkgVar.getId() == null) {
                grfVar.bindNull(13);
            } else {
                grfVar.bindLong(13, rkgVar.getId().intValue());
            }
        }
    }

    public class c extends fre {
        public c(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineAiPublic SET transResult = ? , voiceName = ? WHERE id = ?";
        }
    }

    public class d extends fre {
        public d(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineAiPublic SET transResult = ? , result = ? WHERE messageTime = ?";
        }
    }

    public class e extends fre {
        public e(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineAiPublic SET voicePath = ?  WHERE id = ?";
        }
    }

    public class f extends fre {
        public f(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineAiPublic SET voicePath = ?  WHERE messageTime = ?";
        }
    }

    public class g extends fre {
        public g(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineAiPublic WHERE messageTime = ?";
        }
    }

    public class h extends fre {
        public h(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineAiPublic";
        }
    }

    public qkg(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
        this.c = new b(__db);
        this.d = new c(__db);
        this.e = new d(__db);
        this.f = new e(__db);
        this.g = new f(__db);
        this.h = new g(__db);
        this.i = new h(__db);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.pkg
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.i.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.i.release(grfVarAcquire);
        }
    }

    @Override // defpackage.pkg
    public void deleteSelectData(final long messageTime) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.h.acquire();
        grfVarAcquire.bindLong(1, messageTime);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.h.release(grfVarAcquire);
        }
    }

    @Override // defpackage.pkg
    public rkg findByResult(final String result, final long messageTime) {
        rkg rkgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic WHERE result = ? AND messageTime = ?", 2);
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
                rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                rkgVar = null;
            }
            return rkgVar;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public List<rkg> getAll() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic", 0);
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
                rkg rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(rkgVar);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public List<rkg> getLatestData() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic ORDER BY id DESC LIMIT 50", 0);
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
                rkg rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(rkgVar);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public List<rkg> getLatestOne() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic ORDER BY messageTime DESC LIMIT 1", 0);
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
                rkg rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                arrayList.add(rkgVar);
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow = columnIndexOrThrow;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public long insert(final rkg message) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            long jInsertAndReturnId = this.b.insertAndReturnId(message);
            this.a.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.pkg
    public rkg queryByTime(final long messageTime) {
        rkg rkgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic WHERE messageTime = ?", 1);
        osdVarAcquire.bindLong(1, messageTime);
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
                rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                rkgVar = null;
            }
            return rkgVar;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public rkg queryByVoicePath(final String voicePath) {
        rkg rkgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineAiPublic WHERE voicePath = ?", 1);
        if (voicePath == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, voicePath);
        }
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
                rkgVar = new rkg();
                rkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                rkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                rkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                rkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                rkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                rkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                rkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                rkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                rkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                rkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                rkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                rkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
            } else {
                rkgVar = null;
            }
            return rkgVar;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.pkg
    public int update(final rkg transMachineMessage) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            int iHandle = this.c.handle(transMachineMessage);
            this.a.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.pkg
    public void updateTransResultByMessageTime(final long messageTime, final String text, final String newTransResult) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.e.acquire();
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
            this.e.release(grfVarAcquire);
        }
    }

    @Override // defpackage.pkg
    public void updateTransResultByResult(final Integer id, final String newTransResult, final String newVoiceName) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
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
            this.d.release(grfVarAcquire);
        }
    }

    @Override // defpackage.pkg
    public void updateVoicePathById(final long id, final String voicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.f.acquire();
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
            this.f.release(grfVarAcquire);
        }
    }

    @Override // defpackage.pkg
    public void updateVoicePathByMessageTime(final long messageTime, final String voicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.g.acquire();
        if (voicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, voicePath);
        }
        grfVarAcquire.bindLong(2, messageTime);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.g.release(grfVarAcquire);
        }
    }
}
