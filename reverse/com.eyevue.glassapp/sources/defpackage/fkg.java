package defpackage;

import android.database.Cursor;
import androidx.lifecycle.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class fkg implements ekg {
    public final lsd a;
    public final gv4<nkg> b;
    public final gv4<tkg> c;
    public final fre d;
    public final fre e;
    public final fre f;
    public final fre g;
    public final fre h;
    public final fre i;
    public final fre j;
    public final fre k;
    public final fre l;
    public final fre m;
    public final fre n;
    public final fre o;

    public class a extends fre {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineRecord WHERE time = ?";
        }
    }

    public class b extends fre {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineRecord SET name = ? ,sourceVoicePath =? WHERE id = ?";
        }
    }

    public class c extends fre {
        public c(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineRecord WHERE id = ?";
        }
    }

    public class d extends fre {
        public d(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineRecord SET sourceVoicePath = ?  WHERE id = ?";
        }
    }

    public class e extends fre {
        public e(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineRecord SET sourceVoicePath = ?  WHERE time = ?";
        }
    }

    public class f implements Callable<List<tkg>> {
        public final /* synthetic */ osd a;

        public f(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        @Override // java.util.concurrent.Callable
        public List<tkg> call() throws Exception {
            Cursor cursorQuery = zd3.query(fkg.this.a, this.a, false, null);
            try {
                int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
                int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "name");
                int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "date");
                int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.appcompat.widget.a.s);
                int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "sourcePcmPath");
                int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceVoicePath");
                int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "transVoicePath");
                int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageListJson");
                int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "duration");
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    tkg tkgVar = new tkg();
                    tkgVar.setId(cursorQuery.getLong(columnIndexOrThrow));
                    tkgVar.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    tkgVar.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    tkgVar.setTime(cursorQuery.getLong(columnIndexOrThrow4));
                    tkgVar.setSourcePcmPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    tkgVar.setSourceVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    tkgVar.setTransVoicePath(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    tkgVar.setMessageListJson(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    tkgVar.setDuration(cursorQuery.getLong(columnIndexOrThrow9));
                    arrayList.add(tkgVar);
                }
                return arrayList;
            } finally {
                cursorQuery.close();
            }
        }
    }

    public class g extends gv4<nkg> {
        public g(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `transMachineMsg` (`id`,`result`,`transResult`,`type`,`multipleOptions`,`voicePath`,`voiceTime`,`messageTime`,`isPause`,`voiceName`,`isGptOrXF`,`isLangCode`,`sourceLanguage`,`transLanguage`,`isLanguageChange`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf grfVar, nkg nkgVar) {
            if (nkgVar.getId() == null) {
                grfVar.bindNull(1);
            } else {
                grfVar.bindLong(1, nkgVar.getId().intValue());
            }
            if (nkgVar.getResult() == null) {
                grfVar.bindNull(2);
            } else {
                grfVar.bindString(2, nkgVar.getResult());
            }
            if (nkgVar.getTransResult() == null) {
                grfVar.bindNull(3);
            } else {
                grfVar.bindString(3, nkgVar.getTransResult());
            }
            grfVar.bindLong(4, nkgVar.getType());
            grfVar.bindLong(5, nkgVar.getMultipleOptions());
            if (nkgVar.getVoicePath() == null) {
                grfVar.bindNull(6);
            } else {
                grfVar.bindString(6, nkgVar.getVoicePath());
            }
            grfVar.bindLong(7, nkgVar.getVoiceTime());
            grfVar.bindLong(8, nkgVar.getMessageTime());
            grfVar.bindLong(9, nkgVar.isPause() ? 1L : 0L);
            if (nkgVar.getVoiceName() == null) {
                grfVar.bindNull(10);
            } else {
                grfVar.bindString(10, nkgVar.getVoiceName());
            }
            grfVar.bindLong(11, nkgVar.getIsGptOrXF());
            if (nkgVar.getIsLangCode() == null) {
                grfVar.bindNull(12);
            } else {
                grfVar.bindString(12, nkgVar.getIsLangCode());
            }
            if (nkgVar.getSourceLanguage() == null) {
                grfVar.bindNull(13);
            } else {
                grfVar.bindString(13, nkgVar.getSourceLanguage());
            }
            if (nkgVar.getTransLanguage() == null) {
                grfVar.bindNull(14);
            } else {
                grfVar.bindString(14, nkgVar.getTransLanguage());
            }
            grfVar.bindLong(15, nkgVar.isLanguageChange() ? 1L : 0L);
        }
    }

    public class h extends gv4<tkg> {
        public h(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR ABORT INTO `transMachineRecord` (`id`,`name`,`date`,`time`,`sourcePcmPath`,`sourceVoicePath`,`transVoicePath`,`messageListJson`,`duration`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, tkg value) {
            stmt.bindLong(1, value.getId());
            if (value.getName() == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, value.getName());
            }
            if (value.getDate() == null) {
                stmt.bindNull(3);
            } else {
                stmt.bindString(3, value.getDate());
            }
            stmt.bindLong(4, value.getTime());
            if (value.getSourcePcmPath() == null) {
                stmt.bindNull(5);
            } else {
                stmt.bindString(5, value.getSourcePcmPath());
            }
            if (value.getSourceVoicePath() == null) {
                stmt.bindNull(6);
            } else {
                stmt.bindString(6, value.getSourceVoicePath());
            }
            if (value.getTransVoicePath() == null) {
                stmt.bindNull(7);
            } else {
                stmt.bindString(7, value.getTransVoicePath());
            }
            if (value.getMessageListJson() == null) {
                stmt.bindNull(8);
            } else {
                stmt.bindString(8, value.getMessageListJson());
            }
            stmt.bindLong(9, value.getDuration());
        }
    }

    public class i extends fre {
        public i(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineMsg SET transResult = ? , voiceName = ? WHERE id = ?";
        }
    }

    public class j extends fre {
        public j(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineMsg SET transResult = ? , result = ? WHERE messageTime = ?";
        }
    }

    public class k extends fre {
        public k(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineMsg SET voicePath = ?  WHERE id = ?";
        }
    }

    public class l extends fre {
        public l(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "UPDATE transMachineMsg SET voicePath = ?  WHERE messageTime = ?";
        }
    }

    public class m extends fre {
        public m(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineMsg WHERE messageTime = ?";
        }
    }

    public class n extends fre {
        public n(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineMsg";
        }
    }

    public class o extends fre {
        public o(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM transMachineRecord";
        }
    }

    public fkg(lsd __db) {
        this.a = __db;
        this.b = new g(__db);
        this.c = new h(__db);
        this.d = new i(__db);
        this.e = new j(__db);
        this.f = new k(__db);
        this.g = new l(__db);
        this.h = new m(__db);
        this.i = new n(__db);
        this.j = new o(__db);
        this.k = new a(__db);
        this.l = new b(__db);
        this.m = new c(__db);
        this.n = new d(__db);
        this.o = new e(__db);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
    public void deleteAllRecord() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.j.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.j.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
    public void deleteRecordById(final long id) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.m.acquire();
        grfVarAcquire.bindLong(1, id);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.m.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
    public void deleteSelectRecordData(final long time) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.k.acquire();
        grfVarAcquire.bindLong(1, time);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.k.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
    public nkg findByResult(final String result, final long messageTime) throws Throwable {
        osd osdVar;
        nkg nkgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg WHERE result = ? AND messageTime = ?", 2);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                if (cursorQuery.moveToFirst()) {
                    nkg nkgVar2 = new nkg();
                    nkgVar2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar2.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar2.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar2.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar2.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar2.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    nkgVar2.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar2.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar2.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar2.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar2.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar2.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar2.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    nkgVar2.setTransLanguage(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14));
                    nkgVar2.setLanguageChange(cursorQuery.getInt(columnIndexOrThrow15) != 0);
                    nkgVar = nkgVar2;
                } else {
                    nkgVar = null;
                }
                cursorQuery.close();
                osdVar.release();
                return nkgVar;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public List<nkg> getAll() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg", 0);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    nkg nkgVar = new nkg();
                    nkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i3 = columnIndexOrThrow2;
                    int i4 = columnIndexOrThrow3;
                    nkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i5 = i2;
                    nkgVar.setTransLanguage(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    int i6 = columnIndexOrThrow15;
                    nkgVar.setLanguageChange(cursorQuery.getInt(i6) != 0);
                    arrayList.add(nkgVar);
                    i2 = i5;
                    columnIndexOrThrow2 = i3;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow15 = i6;
                    columnIndexOrThrow3 = i4;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public List<tkg> getAllRecord() {
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineRecord ORDER BY time DESC", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "date");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.appcompat.widget.a.s);
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "sourcePcmPath");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceVoicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "transVoicePath");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageListJson");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "duration");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                tkg tkgVar = new tkg();
                int i2 = columnIndexOrThrow2;
                tkgVar.setId(cursorQuery.getLong(columnIndexOrThrow));
                tkgVar.setName(cursorQuery.isNull(i2) ? null : cursorQuery.getString(i2));
                tkgVar.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                int i3 = columnIndexOrThrow;
                tkgVar.setTime(cursorQuery.getLong(columnIndexOrThrow4));
                tkgVar.setSourcePcmPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                tkgVar.setSourceVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                tkgVar.setTransVoicePath(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                tkgVar.setMessageListJson(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                tkgVar.setDuration(cursorQuery.getLong(columnIndexOrThrow9));
                arrayList.add(tkgVar);
                columnIndexOrThrow = i3;
                columnIndexOrThrow2 = i2;
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.ekg
    public q<List<tkg>> getAllRecordLiveData() {
        return this.a.getInvalidationTracker().createLiveData(new String[]{"transMachineRecord"}, false, new f(osd.acquire("SELECT * FROM transMachineRecord ORDER BY time DESC", 0)));
    }

    @Override // defpackage.ekg
    public List<nkg> getLatestData() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg ORDER BY id DESC LIMIT 50", 0);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    nkg nkgVar = new nkg();
                    nkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i3 = columnIndexOrThrow2;
                    int i4 = columnIndexOrThrow3;
                    nkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i5 = i2;
                    nkgVar.setTransLanguage(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    int i6 = columnIndexOrThrow15;
                    nkgVar.setLanguageChange(cursorQuery.getInt(i6) != 0);
                    arrayList.add(nkgVar);
                    i2 = i5;
                    columnIndexOrThrow2 = i3;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow15 = i6;
                    columnIndexOrThrow3 = i4;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public List<nkg> getLatestOne() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg ORDER BY messageTime DESC LIMIT 1", 0);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    nkg nkgVar = new nkg();
                    nkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i3 = columnIndexOrThrow2;
                    int i4 = columnIndexOrThrow3;
                    nkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i5 = i2;
                    nkgVar.setTransLanguage(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    int i6 = columnIndexOrThrow15;
                    nkgVar.setLanguageChange(cursorQuery.getInt(i6) != 0);
                    arrayList.add(nkgVar);
                    i2 = i5;
                    columnIndexOrThrow2 = i3;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow15 = i6;
                    columnIndexOrThrow3 = i4;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public List<nkg> getLatestTen() throws Throwable {
        osd osdVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg ORDER BY messageTime DESC LIMIT 50", 0);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    nkg nkgVar = new nkg();
                    nkgVar.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    int i3 = columnIndexOrThrow2;
                    int i4 = columnIndexOrThrow3;
                    nkgVar.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i5 = i2;
                    nkgVar.setTransLanguage(cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5));
                    int i6 = columnIndexOrThrow15;
                    nkgVar.setLanguageChange(cursorQuery.getInt(i6) != 0);
                    arrayList.add(nkgVar);
                    i2 = i5;
                    columnIndexOrThrow2 = i3;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow15 = i6;
                    columnIndexOrThrow3 = i4;
                }
                cursorQuery.close();
                osdVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public tkg getRecordById(long j2) {
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineRecord WHERE id =?", 1);
        osdVarAcquire.bindLong(1, j2);
        this.a.assertNotSuspendingTransaction();
        tkg tkgVar = null;
        String string = null;
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            int columnIndexOrThrow = ma3.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = ma3.getColumnIndexOrThrow(cursorQuery, "name");
            int columnIndexOrThrow3 = ma3.getColumnIndexOrThrow(cursorQuery, "date");
            int columnIndexOrThrow4 = ma3.getColumnIndexOrThrow(cursorQuery, androidx.appcompat.widget.a.s);
            int columnIndexOrThrow5 = ma3.getColumnIndexOrThrow(cursorQuery, "sourcePcmPath");
            int columnIndexOrThrow6 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceVoicePath");
            int columnIndexOrThrow7 = ma3.getColumnIndexOrThrow(cursorQuery, "transVoicePath");
            int columnIndexOrThrow8 = ma3.getColumnIndexOrThrow(cursorQuery, "messageListJson");
            int columnIndexOrThrow9 = ma3.getColumnIndexOrThrow(cursorQuery, "duration");
            if (cursorQuery.moveToFirst()) {
                tkg tkgVar2 = new tkg();
                tkgVar2.setId(cursorQuery.getLong(columnIndexOrThrow));
                tkgVar2.setName(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                tkgVar2.setDate(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                tkgVar2.setTime(cursorQuery.getLong(columnIndexOrThrow4));
                tkgVar2.setSourcePcmPath(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                tkgVar2.setSourceVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                tkgVar2.setTransVoicePath(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                if (!cursorQuery.isNull(columnIndexOrThrow8)) {
                    string = cursorQuery.getString(columnIndexOrThrow8);
                }
                tkgVar2.setMessageListJson(string);
                tkgVar2.setDuration(cursorQuery.getLong(columnIndexOrThrow9));
                tkgVar = tkgVar2;
            }
            return tkgVar;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.ekg
    public int getTodayRecordCount() {
        osd osdVarAcquire = osd.acquire("SELECT COUNT(*) FROM transMachineRecord WHERE date(time/1000, 'unixepoch') = date('now')", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.ekg
    public long insert(final nkg message) {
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

    @Override // defpackage.ekg
    public nkg queryByVoicePath(final String voicePath) throws Throwable {
        osd osdVar;
        nkg nkgVar;
        osd osdVarAcquire = osd.acquire("SELECT * FROM transMachineMsg WHERE voicePath = ?", 1);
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
            int columnIndexOrThrow13 = ma3.getColumnIndexOrThrow(cursorQuery, "sourceLanguage");
            int columnIndexOrThrow14 = ma3.getColumnIndexOrThrow(cursorQuery, "transLanguage");
            osdVar = osdVarAcquire;
            try {
                int columnIndexOrThrow15 = ma3.getColumnIndexOrThrow(cursorQuery, "isLanguageChange");
                if (cursorQuery.moveToFirst()) {
                    nkg nkgVar2 = new nkg();
                    nkgVar2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow)));
                    nkgVar2.setResult(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    nkgVar2.setTransResult(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    nkgVar2.setType(cursorQuery.getInt(columnIndexOrThrow4));
                    nkgVar2.setMultipleOptions(cursorQuery.getInt(columnIndexOrThrow5));
                    nkgVar2.setVoicePath(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    nkgVar2.setVoiceTime(cursorQuery.getLong(columnIndexOrThrow7));
                    nkgVar2.setMessageTime(cursorQuery.getLong(columnIndexOrThrow8));
                    nkgVar2.setPause(cursorQuery.getInt(columnIndexOrThrow9) != 0);
                    nkgVar2.setVoiceName(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    nkgVar2.setIsGptOrXF(cursorQuery.getInt(columnIndexOrThrow11));
                    nkgVar2.setIsLangCode(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    nkgVar2.setSourceLanguage(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    nkgVar2.setTransLanguage(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14));
                    nkgVar2.setLanguageChange(cursorQuery.getInt(columnIndexOrThrow15) != 0);
                    nkgVar = nkgVar2;
                } else {
                    nkgVar = null;
                }
                cursorQuery.close();
                osdVar.release();
                return nkgVar;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                osdVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            osdVar = osdVarAcquire;
        }
    }

    @Override // defpackage.ekg
    public void reRecordNameById(final long id, final String name, final String mp3Path) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.l.acquire();
        if (name == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, name);
        }
        if (mp3Path == null) {
            grfVarAcquire.bindNull(2);
        } else {
            grfVarAcquire.bindString(2, mp3Path);
        }
        grfVarAcquire.bindLong(3, id);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.l.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
    public void updateSourceVoicePathById(final long id, final String sourceVoicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.n.acquire();
        if (sourceVoicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, sourceVoicePath);
        }
        grfVarAcquire.bindLong(2, id);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.n.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
    public void updateSourceVoicePathByTime(final long time, final String sourceVoicePath) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.o.acquire();
        if (sourceVoicePath == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, sourceVoicePath);
        }
        grfVarAcquire.bindLong(2, time);
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.o.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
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

    @Override // defpackage.ekg
    public void insert(final tkg record) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.c.insert(record);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
