package defpackage;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.lifecycle.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes3.dex */
public class s18 {

    @dza
    public static final a q = new a(null);

    @dza
    public static final String[] r = {"UPDATE", ckb.d.b, "INSERT"};

    @dza
    public static final String s = "room_table_modification_log";

    @dza
    public static final String t = "table_id";

    @dza
    public static final String u = "invalidated";

    @dza
    public static final String v = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";

    @dza
    public static final String w = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";

    @dza
    public static final String x = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";

    @dza
    public final lsd a;

    @dza
    public final Map<String, String> b;

    @dza
    public final Map<String, Set<String>> c;

    @dza
    public final Map<String, Integer> d;

    @dza
    public final String[] e;

    @k1b
    public ch0 f;

    @dza
    @fpd({fpd.a.LIBRARY})
    public final AtomicBoolean g;
    public volatile boolean h;

    @k1b
    public volatile grf i;

    @dza
    public final b j;

    @dza
    public final p18 k;

    @k07("observerMap")
    @dza
    public final g2e<c, d> l;

    @k1b
    public yla m;

    @dza
    public final Object n;

    @dza
    public final Object o;

    @dza
    @fpd({fpd.a.LIBRARY})
    @cb8
    public final Runnable p;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @mkh
        public static /* synthetic */ void getRESET_UPDATED_TABLES_SQL$room_runtime_release$annotations() {
        }

        @mkh
        public static /* synthetic */ void getSELECT_UPDATED_TABLES_SQL$room_runtime_release$annotations() {
        }

        public final void beginTransactionInternal$room_runtime_release(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "database");
            if (brfVar.isWriteAheadLoggingEnabled()) {
                brfVar.beginTransactionNonExclusive();
            } else {
                brfVar.beginTransaction();
            }
        }

        @dza
        public final String getTriggerName$room_runtime_release(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "tableName");
            t08.checkNotNullParameter(str2, "triggerType");
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }

        private a() {
        }
    }

    public static final class b {

        @dza
        public static final a e = new a(null);
        public static final int f = 0;
        public static final int g = 1;
        public static final int h = 2;

        @dza
        public final long[] a;

        @dza
        public final boolean[] b;

        @dza
        public final int[] c;
        public boolean d;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            private a() {
            }
        }

        public b(int i) {
            this.a = new long[i];
            this.b = new boolean[i];
            this.c = new int[i];
        }

        public final boolean getNeedsSync() {
            return this.d;
        }

        @dza
        public final long[] getTableObservers() {
            return this.a;
        }

        @fb8(name = "getTablesToSync")
        @k1b
        @mkh
        public final int[] getTablesToSync() {
            synchronized (this) {
                try {
                    if (!this.d) {
                        return null;
                    }
                    long[] jArr = this.a;
                    int length = jArr.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        int i3 = i2 + 1;
                        int i4 = 1;
                        boolean z = jArr[i] > 0;
                        boolean[] zArr = this.b;
                        if (z != zArr[i2]) {
                            int[] iArr = this.c;
                            if (!z) {
                                i4 = 2;
                            }
                            iArr[i2] = i4;
                        } else {
                            this.c[i2] = 0;
                        }
                        zArr[i2] = z;
                        i++;
                        i2 = i3;
                    }
                    this.d = false;
                    return (int[]) this.c.clone();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean onAdded(@dza int... iArr) {
            boolean z;
            t08.checkNotNullParameter(iArr, "tableIds");
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = 1 + j;
                        if (j == 0) {
                            z = true;
                            this.d = true;
                        }
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public final boolean onRemoved(@dza int... iArr) {
            boolean z;
            t08.checkNotNullParameter(iArr, "tableIds");
            synchronized (this) {
                try {
                    z = false;
                    for (int i : iArr) {
                        long[] jArr = this.a;
                        long j = jArr[i];
                        jArr[i] = j - 1;
                        if (j == 1) {
                            z = true;
                            this.d = true;
                        }
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z;
        }

        public final void resetTriggerState() {
            synchronized (this) {
                Arrays.fill(this.b, false);
                this.d = true;
                u1h u1hVar = u1h.a;
            }
        }

        public final void setNeedsSync(boolean z) {
            this.d = z;
        }
    }

    public static abstract class c {

        @dza
        public final String[] a;

        public c(@dza String[] strArr) {
            t08.checkNotNullParameter(strArr, "tables");
            this.a = strArr;
        }

        @dza
        public final String[] getTables$room_runtime_release() {
            return this.a;
        }

        public boolean isRemote$room_runtime_release() {
            return false;
        }

        public abstract void onInvalidated(@dza Set<String> set);

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@dza String str, @dza String... strArr) {
            t08.checkNotNullParameter(str, "firstTable");
            t08.checkNotNullParameter(strArr, "rest");
            List listCreateListBuilder = s82.createListBuilder();
            y82.addAll(listCreateListBuilder, strArr);
            listCreateListBuilder.add(str);
            Object[] array = s82.build(listCreateListBuilder).toArray(new String[0]);
            t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            this((String[]) array);
        }
    }

    public static final class d {

        @dza
        public final c a;

        @dza
        public final int[] b;

        @dza
        public final String[] c;

        @dza
        public final Set<String> d;

        public d(@dza c cVar, @dza int[] iArr, @dza String[] strArr) {
            t08.checkNotNullParameter(cVar, "observer");
            t08.checkNotNullParameter(iArr, "tableIds");
            t08.checkNotNullParameter(strArr, "tableNames");
            this.a = cVar;
            this.b = iArr;
            this.c = strArr;
            this.d = !(strArr.length == 0) ? une.setOf(strArr[0]) : vne.emptySet();
            if (iArr.length != strArr.length) {
                throw new IllegalStateException("Check failed.");
            }
        }

        @dza
        public final c getObserver$room_runtime_release() {
            return this.a;
        }

        @dza
        public final int[] getTableIds$room_runtime_release() {
            return this.b;
        }

        public final void notifyByTableInvalidStatus$room_runtime_release(@dza Set<Integer> set) {
            Set<String> setEmptySet;
            t08.checkNotNullParameter(set, "invalidatedTablesIds");
            int[] iArr = this.b;
            int length = iArr.length;
            if (length != 0) {
                int i = 0;
                if (length != 1) {
                    Set setCreateSetBuilder = une.createSetBuilder();
                    int[] iArr2 = this.b;
                    int length2 = iArr2.length;
                    int i2 = 0;
                    while (i < length2) {
                        int i3 = i2 + 1;
                        if (set.contains(Integer.valueOf(iArr2[i]))) {
                            setCreateSetBuilder.add(this.c[i2]);
                        }
                        i++;
                        i2 = i3;
                    }
                    setEmptySet = une.build(setCreateSetBuilder);
                } else {
                    setEmptySet = set.contains(Integer.valueOf(iArr[0])) ? this.d : vne.emptySet();
                }
            } else {
                setEmptySet = vne.emptySet();
            }
            if (setEmptySet.isEmpty()) {
                return;
            }
            this.a.onInvalidated(setEmptySet);
        }

        public final void notifyByTableNames$room_runtime_release(@dza String[] strArr) {
            Set<String> setEmptySet;
            t08.checkNotNullParameter(strArr, "tables");
            int length = this.c.length;
            if (length == 0) {
                setEmptySet = vne.emptySet();
            } else if (length == 1) {
                int length2 = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length2) {
                        setEmptySet = vne.emptySet();
                        break;
                    } else {
                        if (ulf.equals(strArr[i], this.c[0], true)) {
                            setEmptySet = this.d;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                Set setCreateSetBuilder = une.createSetBuilder();
                for (String str : strArr) {
                    for (String str2 : this.c) {
                        if (ulf.equals(str2, str, true)) {
                            setCreateSetBuilder.add(str2);
                        }
                    }
                }
                setEmptySet = une.build(setCreateSetBuilder);
            }
            if (setEmptySet.isEmpty()) {
                return;
            }
            this.a.onInvalidated(setEmptySet);
        }
    }

    public static final class e extends c {

        @dza
        public final s18 b;

        @dza
        public final WeakReference<c> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@dza s18 s18Var, @dza c cVar) {
            super(cVar.getTables$room_runtime_release());
            t08.checkNotNullParameter(s18Var, "tracker");
            t08.checkNotNullParameter(cVar, "delegate");
            this.b = s18Var;
            this.c = new WeakReference<>(cVar);
        }

        @dza
        public final WeakReference<c> getDelegateRef() {
            return this.c;
        }

        @dza
        public final s18 getTracker() {
            return this.b;
        }

        @Override // s18.c
        public void onInvalidated(@dza Set<String> set) {
            t08.checkNotNullParameter(set, "tables");
            c cVar = this.c.get();
            if (cVar == null) {
                this.b.removeObserver(this);
            } else {
                cVar.onInvalidated(set);
            }
        }
    }

    public static final class f implements Runnable {
        public f() {
        }

        private final Set<Integer> checkUpdatedTable() {
            s18 s18Var = s18.this;
            Set setCreateSetBuilder = une.createSetBuilder();
            Cursor cursorQuery$default = lsd.query$default(s18Var.getDatabase$room_runtime_release(), new hxe(s18.x), null, 2, null);
            while (cursorQuery$default.moveToNext()) {
                try {
                    setCreateSetBuilder.add(Integer.valueOf(cursorQuery$default.getInt(0)));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        g32.closeFinally(cursorQuery$default, th);
                        throw th2;
                    }
                }
            }
            u1h u1hVar = u1h.a;
            g32.closeFinally(cursorQuery$default, null);
            Set<Integer> setBuild = une.build(setCreateSetBuilder);
            if (!setBuild.isEmpty()) {
                if (s18.this.getCleanupStatement$room_runtime_release() == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                grf cleanupStatement$room_runtime_release = s18.this.getCleanupStatement$room_runtime_release();
                if (cleanupStatement$room_runtime_release == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cleanupStatement$room_runtime_release.executeUpdateDelete();
            }
            return setBuild;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set<Integer> setEmptySet;
            ch0 ch0Var;
            Lock closeLock$room_runtime_release = s18.this.getDatabase$room_runtime_release().getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                try {
                    if (!s18.this.ensureInitialization$room_runtime_release()) {
                        closeLock$room_runtime_release.unlock();
                        ch0 ch0Var2 = s18.this.f;
                        if (ch0Var2 != null) {
                            ch0Var2.decrementCountAndScheduleClose();
                            return;
                        }
                        return;
                    }
                    if (!s18.this.getPendingRefresh().compareAndSet(true, false)) {
                        closeLock$room_runtime_release.unlock();
                        ch0 ch0Var3 = s18.this.f;
                        if (ch0Var3 != null) {
                            ch0Var3.decrementCountAndScheduleClose();
                            return;
                        }
                        return;
                    }
                    if (s18.this.getDatabase$room_runtime_release().inTransaction()) {
                        closeLock$room_runtime_release.unlock();
                        ch0 ch0Var4 = s18.this.f;
                        if (ch0Var4 != null) {
                            ch0Var4.decrementCountAndScheduleClose();
                            return;
                        }
                        return;
                    }
                    brf writableDatabase = s18.this.getDatabase$room_runtime_release().getOpenHelper().getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        setEmptySet = checkUpdatedTable();
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        closeLock$room_runtime_release.unlock();
                        ch0Var = s18.this.f;
                        if (ch0Var != null) {
                            ch0Var.decrementCountAndScheduleClose();
                        }
                        if (setEmptySet.isEmpty()) {
                            return;
                        }
                        g2e<c, d> observerMap$room_runtime_release = s18.this.getObserverMap$room_runtime_release();
                        s18 s18Var = s18.this;
                        synchronized (observerMap$room_runtime_release) {
                            try {
                                Iterator<Map.Entry<K, V>> it = s18Var.getObserverMap$room_runtime_release().iterator();
                                while (it.hasNext()) {
                                    ((d) ((Map.Entry) it.next()).getValue()).notifyByTableInvalidStatus$room_runtime_release(setEmptySet);
                                }
                                u1h u1hVar = u1h.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    closeLock$room_runtime_release.unlock();
                    ch0 ch0Var5 = s18.this.f;
                    if (ch0Var5 != null) {
                        ch0Var5.decrementCountAndScheduleClose();
                    }
                    throw th3;
                }
            } catch (SQLiteException e) {
                Log.e(ksd.b, "Cannot run invalidation tracker. Is the db closed?", e);
                setEmptySet = vne.emptySet();
                closeLock$room_runtime_release.unlock();
                ch0Var = s18.this.f;
                if (ch0Var != null) {
                }
            } catch (IllegalStateException e2) {
                Log.e(ksd.b, "Cannot run invalidation tracker. Is the db closed?", e2);
                setEmptySet = vne.emptySet();
                closeLock$room_runtime_release.unlock();
                ch0Var = s18.this.f;
                if (ch0Var != null) {
                }
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public s18(@dza lsd lsdVar, @dza Map<String, String> map, @dza Map<String, Set<String>> map2, @dza String... strArr) {
        String lowerCase;
        t08.checkNotNullParameter(lsdVar, "database");
        t08.checkNotNullParameter(map, "shadowTablesMap");
        t08.checkNotNullParameter(map2, "viewTables");
        t08.checkNotNullParameter(strArr, "tableNames");
        this.a = lsdVar;
        this.b = map;
        this.c = map2;
        this.g = new AtomicBoolean(false);
        this.j = new b(strArr.length);
        this.k = new p18(lsdVar);
        this.l = new g2e<>();
        this.n = new Object();
        this.o = new Object();
        this.d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase2 = str.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            this.d.put(lowerCase2, Integer.valueOf(i));
            String str2 = this.b.get(strArr[i]);
            if (str2 != null) {
                t08.checkNotNullExpressionValue(locale, "US");
                lowerCase = str2.toLowerCase(locale);
                t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                lowerCase2 = lowerCase;
            }
            strArr2[i] = lowerCase2;
        }
        this.e = strArr2;
        for (Map.Entry<String, String> entry : this.b.entrySet()) {
            String value = entry.getValue();
            Locale locale2 = Locale.US;
            t08.checkNotNullExpressionValue(locale2, "US");
            String lowerCase3 = value.toLowerCase(locale2);
            t08.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
            if (this.d.containsKey(lowerCase3)) {
                String key = entry.getKey();
                t08.checkNotNullExpressionValue(locale2, "US");
                String lowerCase4 = key.toLowerCase(locale2);
                t08.checkNotNullExpressionValue(lowerCase4, "this as java.lang.String).toLowerCase(locale)");
                Map<String, Integer> map3 = this.d;
                map3.put(lowerCase4, (Integer) pg9.getValue(map3, lowerCase3));
            }
        }
        this.p = new f();
    }

    @mkh
    public static /* synthetic */ void getRefreshRunnable$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAutoCloseCallback() {
        synchronized (this.o) {
            this.h = false;
            this.j.resetTriggerState();
            grf grfVar = this.i;
            if (grfVar != null) {
                grfVar.close();
                u1h u1hVar = u1h.a;
            }
        }
    }

    private final String[] resolveViews(String[] strArr) {
        Set setCreateSetBuilder = une.createSetBuilder();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.c;
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map<String, Set<String>> map2 = this.c;
                t08.checkNotNullExpressionValue(locale, "US");
                String lowerCase2 = str.toLowerCase(locale);
                t08.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map2.get(lowerCase2);
                t08.checkNotNull(set);
                setCreateSetBuilder.addAll(set);
            } else {
                setCreateSetBuilder.add(str);
            }
        }
        Object[] array = une.build(setCreateSetBuilder).toArray(new String[0]);
        t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    private final void startTrackingTable(brf brfVar, int i) {
        brfVar.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.e[i];
        for (String str2 : r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + q.getTriggerName$room_runtime_release(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE " + s + " SET " + u + " = 1 WHERE " + t + " = " + i + " AND " + u + " = 0; END";
            t08.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            brfVar.execSQL(str3);
        }
    }

    private final void stopTrackingTable(brf brfVar, int i) {
        String str = this.e[i];
        for (String str2 : r) {
            String str3 = "DROP TRIGGER IF EXISTS " + q.getTriggerName$room_runtime_release(str, str2);
            t08.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            brfVar.execSQL(str3);
        }
    }

    private final String[] validateAndResolveTableNames(String[] strArr) {
        String[] strArrResolveViews = resolveViews(strArr);
        for (String str : strArrResolveViews) {
            Map<String, Integer> map = this.d;
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!map.containsKey(lowerCase)) {
                throw new IllegalArgumentException(("There is no table with name " + str).toString());
            }
        }
        return strArrResolveViews;
    }

    @ayh
    @nrf({"RestrictedApi"})
    public void addObserver(@dza c cVar) {
        d dVarPutIfAbsent;
        t08.checkNotNullParameter(cVar, "observer");
        String[] strArrResolveViews = resolveViews(cVar.getTables$room_runtime_release());
        ArrayList arrayList = new ArrayList(strArrResolveViews.length);
        for (String str : strArrResolveViews) {
            Map<String, Integer> map = this.d;
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = map.get(lowerCase);
            if (num == null) {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] intArray = d92.toIntArray(arrayList);
        d dVar = new d(cVar, intArray, strArrResolveViews);
        synchronized (this.l) {
            dVarPutIfAbsent = this.l.putIfAbsent(cVar, dVar);
        }
        if (dVarPutIfAbsent == null && this.j.onAdded(Arrays.copyOf(intArray, intArray.length))) {
            syncTriggers$room_runtime_release();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void addWeakObserver(@dza c cVar) {
        t08.checkNotNullParameter(cVar, "observer");
        addObserver(new e(this, cVar));
    }

    @qz3(message = "Use [createLiveData(String[], boolean, Callable)]")
    @dza
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public <T> q<T> createLiveData(@dza String[] strArr, @dza Callable<T> callable) {
        t08.checkNotNullParameter(strArr, "tableNames");
        t08.checkNotNullParameter(callable, "computeFunction");
        return createLiveData(strArr, false, callable);
    }

    public final boolean ensureInitialization$room_runtime_release() {
        if (!this.a.isOpenInternal()) {
            return false;
        }
        if (!this.h) {
            this.a.getOpenHelper().getWritableDatabase();
        }
        if (this.h) {
            return true;
        }
        Log.e(ksd.b, "database is not initialized even though it is open");
        return false;
    }

    @k1b
    public final grf getCleanupStatement$room_runtime_release() {
        return this.i;
    }

    @dza
    public final lsd getDatabase$room_runtime_release() {
        return this.a;
    }

    @dza
    public final g2e<c, d> getObserverMap$room_runtime_release() {
        return this.l;
    }

    @dza
    @fpd({fpd.a.LIBRARY})
    public final AtomicBoolean getPendingRefresh() {
        return this.g;
    }

    @dza
    public final Map<String, Integer> getTableIdLookup$room_runtime_release() {
        return this.d;
    }

    @dza
    public final String[] getTablesNames$room_runtime_release() {
        return this.e;
    }

    public final void internalInit$room_runtime_release(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "database");
        synchronized (this.o) {
            if (this.h) {
                Log.e(ksd.b, "Invalidation tracker is initialized twice :/.");
                return;
            }
            brfVar.execSQL("PRAGMA temp_store = MEMORY;");
            brfVar.execSQL("PRAGMA recursive_triggers='ON';");
            brfVar.execSQL(v);
            syncTriggers$room_runtime_release(brfVar);
            this.i = brfVar.compileStatement(w);
            this.h = true;
            u1h u1hVar = u1h.a;
        }
    }

    @fpd({fpd.a.LIBRARY})
    @mkh(otherwise = 3)
    public final void notifyObserversByTableNames(@dza String... strArr) {
        t08.checkNotNullParameter(strArr, "tables");
        synchronized (this.l) {
            try {
                Iterator<Map.Entry<K, V>> it = this.l.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    t08.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                    c cVar = (c) entry.getKey();
                    d dVar = (d) entry.getValue();
                    if (!cVar.isRemote$room_runtime_release()) {
                        dVar.notifyByTableNames$room_runtime_release(strArr);
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void refreshVersionsAsync() {
        if (this.g.compareAndSet(false, true)) {
            ch0 ch0Var = this.f;
            if (ch0Var != null) {
                ch0Var.incrementCountAndEnsureDbIsOpen();
            }
            this.a.getQueryExecutor().execute(this.p);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @ayh
    public void refreshVersionsSync() {
        ch0 ch0Var = this.f;
        if (ch0Var != null) {
            ch0Var.incrementCountAndEnsureDbIsOpen();
        }
        syncTriggers$room_runtime_release();
        this.p.run();
    }

    @ayh
    @nrf({"RestrictedApi"})
    public void removeObserver(@dza c cVar) {
        d dVarRemove;
        t08.checkNotNullParameter(cVar, "observer");
        synchronized (this.l) {
            dVarRemove = this.l.remove(cVar);
        }
        if (dVarRemove != null) {
            b bVar = this.j;
            int[] tableIds$room_runtime_release = dVarRemove.getTableIds$room_runtime_release();
            if (bVar.onRemoved(Arrays.copyOf(tableIds$room_runtime_release, tableIds$room_runtime_release.length))) {
                syncTriggers$room_runtime_release();
            }
        }
    }

    public final void setAutoCloser$room_runtime_release(@dza ch0 ch0Var) {
        t08.checkNotNullParameter(ch0Var, "autoCloser");
        this.f = ch0Var;
        ch0Var.setAutoCloseCallback(new Runnable() { // from class: r18
            @Override // java.lang.Runnable
            public final void run() {
                this.a.onAutoCloseCallback();
            }
        });
    }

    public final void setCleanupStatement$room_runtime_release(@k1b grf grfVar) {
        this.i = grfVar;
    }

    public final void startMultiInstanceInvalidation$room_runtime_release(@dza Context context, @dza String str, @dza Intent intent) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(intent, "serviceIntent");
        this.m = new yla(context, str, intent, this, this.a.getQueryExecutor());
    }

    public final void stopMultiInstanceInvalidation$room_runtime_release() {
        yla ylaVar = this.m;
        if (ylaVar != null) {
            ylaVar.stop();
        }
        this.m = null;
    }

    public final void syncTriggers$room_runtime_release(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "database");
        if (brfVar.inTransaction()) {
            return;
        }
        try {
            Lock closeLock$room_runtime_release = this.a.getCloseLock$room_runtime_release();
            closeLock$room_runtime_release.lock();
            try {
                synchronized (this.n) {
                    int[] tablesToSync = this.j.getTablesToSync();
                    if (tablesToSync == null) {
                        closeLock$room_runtime_release.unlock();
                        return;
                    }
                    q.beginTransactionInternal$room_runtime_release(brfVar);
                    try {
                        int length = tablesToSync.length;
                        int i = 0;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = tablesToSync[i];
                            int i4 = i2 + 1;
                            if (i3 == 1) {
                                startTrackingTable(brfVar, i2);
                            } else if (i3 == 2) {
                                stopTrackingTable(brfVar, i2);
                            }
                            i++;
                            i2 = i4;
                        }
                        brfVar.setTransactionSuccessful();
                        brfVar.endTransaction();
                        u1h u1hVar = u1h.a;
                        closeLock$room_runtime_release.unlock();
                    } catch (Throwable th) {
                        brfVar.endTransaction();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                closeLock$room_runtime_release.unlock();
                throw th2;
            }
        } catch (SQLiteException e2) {
            Log.e(ksd.b, "Cannot run invalidation tracker. Is the db closed?", e2);
        } catch (IllegalStateException e3) {
            Log.e(ksd.b, "Cannot run invalidation tracker. Is the db closed?", e3);
        }
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public <T> q<T> createLiveData(@dza String[] strArr, boolean z, @dza Callable<T> callable) {
        t08.checkNotNullParameter(strArr, "tableNames");
        t08.checkNotNullParameter(callable, "computeFunction");
        return this.k.create(validateAndResolveTableNames(strArr), z, callable);
    }

    public final void syncTriggers$room_runtime_release() {
        if (this.a.isOpenInternal()) {
            syncTriggers$room_runtime_release(this.a.getOpenHelper().getWritableDatabase());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public s18(@dza lsd lsdVar, @dza String... strArr) {
        this(lsdVar, pg9.emptyMap(), pg9.emptyMap(), (String[]) Arrays.copyOf(strArr, strArr.length));
        t08.checkNotNullParameter(lsdVar, "database");
        t08.checkNotNullParameter(strArr, "tableNames");
    }
}
