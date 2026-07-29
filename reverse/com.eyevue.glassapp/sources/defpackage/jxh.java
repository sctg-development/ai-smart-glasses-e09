package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jxh implements ixh {
    public final lsd a;
    public final gv4<hxh> b;
    public final fre c;
    public final fre d;

    public class a extends gv4<hxh> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, hxh value) throws Throwable {
            String str = value.a;
            if (str == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, str);
            }
            byte[] byteArrayInternal = androidx.work.b.toByteArrayInternal(value.b);
            if (byteArrayInternal == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindBlob(2, byteArrayInternal);
            }
        }
    }

    public class b extends fre {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    public class c extends fre {
        public c(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public jxh(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
        this.c = new b(__db);
        this.d = new c(__db);
    }

    @Override // defpackage.ixh
    public void delete(final String workSpecId) {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.c.acquire();
        if (workSpecId == null) {
            grfVarAcquire.bindNull(1);
        } else {
            grfVarAcquire.bindString(1, workSpecId);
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

    @Override // defpackage.ixh
    public void deleteAll() {
        this.a.assertNotSuspendingTransaction();
        grf grfVarAcquire = this.d.acquire();
        this.a.beginTransaction();
        try {
            grfVarAcquire.executeUpdateDelete();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.release(grfVarAcquire);
        }
    }

    @Override // defpackage.ixh
    public androidx.work.b getProgressForWorkSpecId(final String workSpecId) {
        osd osdVarAcquire = osd.acquire("SELECT progress FROM WorkProgress WHERE work_spec_id=?", 1);
        if (workSpecId == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, workSpecId);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? androidx.work.b.fromByteArray(cursorQuery.getBlob(0)) : null;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.ixh
    public List<androidx.work.b> getProgressForWorkSpecIds(final List<String> workSpecIds) {
        StringBuilder sbNewStringBuilder = xkf.newStringBuilder();
        sbNewStringBuilder.append("SELECT progress FROM WorkProgress WHERE work_spec_id IN (");
        int size = workSpecIds.size();
        xkf.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(wja.d);
        osd osdVarAcquire = osd.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (String str : workSpecIds) {
            if (str == null) {
                osdVarAcquire.bindNull(i);
            } else {
                osdVarAcquire.bindString(i, str);
            }
            i++;
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(androidx.work.b.fromByteArray(cursorQuery.getBlob(0)));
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

    @Override // defpackage.ixh
    public void insert(final hxh progress) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(progress);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
