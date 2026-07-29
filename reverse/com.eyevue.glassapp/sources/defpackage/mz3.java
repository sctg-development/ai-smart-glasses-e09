package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class mz3 implements lz3 {
    public final lsd a;
    public final gv4<hz3> b;

    public class a extends gv4<hz3> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, hz3 value) {
            String str = value.a;
            if (str == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, str);
            }
            String str2 = value.b;
            if (str2 == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindString(2, str2);
            }
        }
    }

    public mz3(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
    }

    @Override // defpackage.lz3
    public List<String> getDependentWorkIds(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.lz3
    public List<String> getPrerequisites(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT prerequisite_id FROM dependency WHERE work_spec_id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            osdVarAcquire.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            osdVarAcquire.release();
            throw th;
        }
    }

    @Override // defpackage.lz3
    public boolean hasCompletedAllPrerequisites(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                z = cursorQuery.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.lz3
    public boolean hasDependents(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (id == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, id);
        }
        this.a.assertNotSuspendingTransaction();
        boolean z = false;
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                z = cursorQuery.getInt(0) != 0;
            }
            return z;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.lz3
    public void insertDependency(final hz3 dependency) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(dependency);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
