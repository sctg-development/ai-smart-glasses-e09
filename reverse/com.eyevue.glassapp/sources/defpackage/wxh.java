package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class wxh implements vxh {
    public final lsd a;
    public final gv4<uxh> b;

    public class a extends gv4<uxh> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, uxh value) {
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

    public wxh(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
    }

    @Override // defpackage.vxh
    public List<String> getTagsForWorkSpecId(final String id) {
        osd osdVarAcquire = osd.acquire("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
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

    @Override // defpackage.vxh
    public List<String> getWorkSpecIdsWithTag(final String tag) {
        osd osdVarAcquire = osd.acquire("SELECT work_spec_id FROM worktag WHERE tag=?", 1);
        if (tag == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, tag);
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

    @Override // defpackage.vxh
    public void insert(final uxh workTag) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(workTag);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
