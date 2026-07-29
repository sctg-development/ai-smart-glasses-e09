package defpackage;

import android.database.Cursor;
import androidx.paging.PositionalDataSource;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class ys8<T> extends PositionalDataSource<T> {
    public final osd a;
    public final String b;
    public final String c;
    public final lsd d;
    public final s18.c e;
    public final boolean f;
    public final AtomicBoolean g;

    public class a extends s18.c {
        public a(String[] strArr) {
            super(strArr);
        }

        @Override // s18.c
        public void onInvalidated(@kya Set<String> set) {
            ys8.this.invalidate();
        }
    }

    public ys8(@kya lsd lsdVar, @kya erf erfVar, boolean z, @kya String... strArr) {
        this(lsdVar, osd.copyFrom(erfVar), z, strArr);
    }

    private osd getSQLiteQuery(int i, int i2) {
        osd osdVarAcquire = osd.acquire(this.c, this.a.getArgCount() + 2);
        osdVarAcquire.copyArgumentsFrom(this.a);
        osdVarAcquire.bindLong(osdVarAcquire.getArgCount() - 1, i2);
        osdVarAcquire.bindLong(osdVarAcquire.getArgCount(), i);
        return osdVarAcquire;
    }

    private void registerObserverIfNecessary() {
        if (this.g.compareAndSet(false, true)) {
            this.d.getInvalidationTracker().addWeakObserver(this.e);
        }
    }

    @kya
    public abstract List<T> a(@kya Cursor cursor);

    public int countItems() {
        registerObserverIfNecessary();
        osd osdVarAcquire = osd.acquire(this.b, this.a.getArgCount());
        osdVarAcquire.copyArgumentsFrom(this.a);
        Cursor cursorQuery = this.d.query(osdVarAcquire);
        try {
            if (cursorQuery.moveToFirst()) {
                return cursorQuery.getInt(0);
            }
            return 0;
        } finally {
            cursorQuery.close();
            osdVarAcquire.release();
        }
    }

    public boolean isInvalid() {
        registerObserverIfNecessary();
        this.d.getInvalidationTracker().refreshVersionsSync();
        return super.isInvalid();
    }

    public void loadInitial(@kya PositionalDataSource.LoadInitialParams loadInitialParams, @kya PositionalDataSource.LoadInitialCallback<T> loadInitialCallback) throws Throwable {
        osd sQLiteQuery;
        int i;
        osd osdVar;
        registerObserverIfNecessary();
        List<T> listEmptyList = Collections.emptyList();
        this.d.beginTransaction();
        Cursor cursorQuery = null;
        try {
            int iCountItems = countItems();
            if (iCountItems != 0) {
                int iComputeInitialLoadPosition = computeInitialLoadPosition(loadInitialParams, iCountItems);
                sQLiteQuery = getSQLiteQuery(iComputeInitialLoadPosition, computeInitialLoadSize(loadInitialParams, iComputeInitialLoadPosition, iCountItems));
                try {
                    cursorQuery = this.d.query(sQLiteQuery);
                    List<T> listA = a(cursorQuery);
                    this.d.setTransactionSuccessful();
                    osdVar = sQLiteQuery;
                    i = iComputeInitialLoadPosition;
                    listEmptyList = listA;
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    this.d.endTransaction();
                    if (sQLiteQuery != null) {
                        sQLiteQuery.release();
                    }
                    throw th;
                }
            } else {
                i = 0;
                osdVar = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            this.d.endTransaction();
            if (osdVar != null) {
                osdVar.release();
            }
            loadInitialCallback.onResult(listEmptyList, i, iCountItems);
        } catch (Throwable th2) {
            th = th2;
            sQLiteQuery = null;
        }
    }

    public void loadRange(@kya PositionalDataSource.LoadRangeParams loadRangeParams, @kya PositionalDataSource.LoadRangeCallback<T> loadRangeCallback) {
        loadRangeCallback.onResult(loadRange(loadRangeParams.startPosition, loadRangeParams.loadSize));
    }

    public ys8(@kya lsd lsdVar, @kya erf erfVar, boolean z, boolean z2, @kya String... strArr) {
        this(lsdVar, osd.copyFrom(erfVar), z, z2, strArr);
    }

    @kya
    public List<T> loadRange(int i, int i2) {
        osd sQLiteQuery = getSQLiteQuery(i, i2);
        if (!this.f) {
            Cursor cursorQuery = this.d.query(sQLiteQuery);
            try {
                return a(cursorQuery);
            } finally {
                cursorQuery.close();
                sQLiteQuery.release();
            }
        }
        this.d.beginTransaction();
        Cursor cursorQuery2 = null;
        try {
            cursorQuery2 = this.d.query(sQLiteQuery);
            List<T> listA = a(cursorQuery2);
            this.d.setTransactionSuccessful();
            return listA;
        } finally {
            if (cursorQuery2 != null) {
                cursorQuery2.close();
            }
            this.d.endTransaction();
            sQLiteQuery.release();
        }
    }

    public ys8(@kya lsd lsdVar, @kya osd osdVar, boolean z, @kya String... strArr) {
        this(lsdVar, osdVar, z, true, strArr);
    }

    public ys8(@kya lsd lsdVar, @kya osd osdVar, boolean z, boolean z2, @kya String... strArr) {
        this.g = new AtomicBoolean(false);
        this.d = lsdVar;
        this.a = osdVar;
        this.f = z;
        this.b = "SELECT COUNT(*) FROM ( " + osdVar.getSql() + " )";
        this.c = "SELECT * FROM ( " + osdVar.getSql() + " ) LIMIT ? OFFSET ?";
        this.e = new a(strArr);
        if (z2) {
            registerObserverIfNecessary();
        }
    }
}
