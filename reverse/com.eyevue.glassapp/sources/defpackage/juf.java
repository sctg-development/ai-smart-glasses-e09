package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class juf implements iuf {
    public final lsd a;
    public final gv4<huf> b;
    public final fre c;

    public class a extends gv4<huf> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, huf value) {
            String str = value.a;
            if (str == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, str);
            }
            stmt.bindLong(2, value.b);
        }
    }

    public class b extends fre {
        public b(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public juf(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
        this.c = new b(__db);
    }

    @Override // defpackage.iuf
    public huf getSystemIdInfo(final String workSpecId) {
        osd osdVarAcquire = osd.acquire("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (workSpecId == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, workSpecId);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? new huf(cursorQuery.getString(ma3.getColumnIndexOrThrow(cursorQuery, "work_spec_id")), cursorQuery.getInt(ma3.getColumnIndexOrThrow(cursorQuery, "system_id"))) : null;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.iuf
    public List<String> getWorkSpecIds() {
        osd osdVarAcquire = osd.acquire("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // defpackage.iuf
    public void insertSystemIdInfo(final huf systemIdInfo) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(systemIdInfo);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.iuf
    public void removeSystemIdInfo(final String workSpecId) {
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
}
