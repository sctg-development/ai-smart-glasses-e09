package defpackage;

import android.database.Cursor;
import androidx.lifecycle.q;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class crc implements brc {
    public final lsd a;
    public final gv4<arc> b;

    public class a extends gv4<arc> {
        public a(lsd database) {
            super(database);
        }

        @Override // defpackage.fre
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // defpackage.gv4
        public void bind(grf stmt, arc value) {
            String str = value.a;
            if (str == null) {
                stmt.bindNull(1);
            } else {
                stmt.bindString(1, str);
            }
            Long l = value.b;
            if (l == null) {
                stmt.bindNull(2);
            } else {
                stmt.bindLong(2, l.longValue());
            }
        }
    }

    public class b implements Callable<Long> {
        public final /* synthetic */ osd a;

        public b(final osd val$_statement) {
            this.a = val$_statement;
        }

        public void finalize() {
            this.a.release();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Long call() throws Exception {
            Long lValueOf = null;
            Cursor cursorQuery = zd3.query(crc.this.a, this.a, false, null);
            try {
                if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                    lValueOf = Long.valueOf(cursorQuery.getLong(0));
                }
                return lValueOf;
            } finally {
                cursorQuery.close();
            }
        }
    }

    public crc(lsd __db) {
        this.a = __db;
        this.b = new a(__db);
    }

    @Override // defpackage.brc
    public Long getLongValue(final String key) {
        osd osdVarAcquire = osd.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if (key == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, key);
        }
        this.a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorQuery = zd3.query(this.a, osdVarAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                lValueOf = Long.valueOf(cursorQuery.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    @Override // defpackage.brc
    public q<Long> getObservableLongValue(final String key) {
        osd osdVarAcquire = osd.acquire("SELECT long_value FROM Preference where `key`=?", 1);
        if (key == null) {
            osdVarAcquire.bindNull(1);
        } else {
            osdVarAcquire.bindString(1, key);
        }
        return this.a.getInvalidationTracker().createLiveData(new String[]{"Preference"}, false, new b(osdVarAcquire));
    }

    @Override // defpackage.brc
    public void insertPreference(final arc preference) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.insert(preference);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
