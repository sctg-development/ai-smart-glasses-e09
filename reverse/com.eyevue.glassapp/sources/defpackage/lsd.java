package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import com.google.android.gms.actions.SearchIntents;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class lsd {

    @dza
    public static final c Companion = new c(null);

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;

    @k1b
    private ch0 autoCloser;

    @dza
    private final Map<String, Object> backingFieldMap;
    private crf internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @cb8
    @k1b
    protected List<? extends b> mCallbacks;

    @cb8
    @k1b
    protected volatile brf mDatabase;

    @dza
    private final Map<Class<?>, Object> typeConverters;
    private boolean writeAheadLoggingEnabled;

    @dza
    private final s18 invalidationTracker = createInvalidationTracker();

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    private Map<Class<? extends jh0>, jh0> autoMigrationSpecs = new LinkedHashMap();

    @dza
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    @dza
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    public static class a<T extends lsd> {

        @dza
        public final Context a;

        @dza
        public final Class<T> b;

        @k1b
        public final String c;

        @dza
        public final List<b> d;

        @k1b
        public f e;

        @k1b
        public g f;

        @k1b
        public Executor g;

        @dza
        public final List<Object> h;

        @dza
        public List<jh0> i;

        @k1b
        public Executor j;

        @k1b
        public Executor k;

        @k1b
        public crf.c l;
        public boolean m;

        @dza
        public d n;

        @k1b
        public Intent o;
        public boolean p;
        public boolean q;
        public long r;

        @k1b
        public TimeUnit s;

        @dza
        public final e t;

        @dza
        public Set<Integer> u;

        @k1b
        public Set<Integer> v;

        @k1b
        public String w;

        @k1b
        public File x;

        @k1b
        public Callable<InputStream> y;

        public a(@dza Context context, @dza Class<T> cls, @k1b String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(cls, "klass");
            this.a = context;
            this.b = cls;
            this.c = str;
            this.d = new ArrayList();
            this.h = new ArrayList();
            this.i = new ArrayList();
            this.n = d.AUTOMATIC;
            this.p = true;
            this.r = -1L;
            this.t = new e();
            this.u = new LinkedHashSet();
        }

        @dza
        public a<T> addAutoMigrationSpec(@dza jh0 jh0Var) {
            t08.checkNotNullParameter(jh0Var, "autoMigrationSpec");
            this.i.add(jh0Var);
            return this;
        }

        @dza
        public a<T> addCallback(@dza b bVar) {
            t08.checkNotNullParameter(bVar, "callback");
            this.d.add(bVar);
            return this;
        }

        @dza
        public a<T> addMigrations(@dza efa... efaVarArr) {
            t08.checkNotNullParameter(efaVarArr, "migrations");
            if (this.v == null) {
                this.v = new HashSet();
            }
            for (efa efaVar : efaVarArr) {
                Set<Integer> set = this.v;
                t08.checkNotNull(set);
                set.add(Integer.valueOf(efaVar.startVersion));
                Set<Integer> set2 = this.v;
                t08.checkNotNull(set2);
                set2.add(Integer.valueOf(efaVar.endVersion));
            }
            this.t.addMigrations((efa[]) Arrays.copyOf(efaVarArr, efaVarArr.length));
            return this;
        }

        @dza
        public a<T> addTypeConverter(@dza Object obj) {
            t08.checkNotNullParameter(obj, "typeConverter");
            this.h.add(obj);
            return this;
        }

        @dza
        public a<T> allowMainThreadQueries() {
            this.m = true;
            return this;
        }

        @dza
        public T build() {
            crf.c v3dVar;
            Executor executor = this.j;
            if (executor == null && this.k == null) {
                Executor iOThreadExecutor = w40.getIOThreadExecutor();
                this.k = iOThreadExecutor;
                this.j = iOThreadExecutor;
            } else if (executor != null && this.k == null) {
                this.k = executor;
            } else if (executor == null) {
                this.j = this.k;
            }
            Set<Integer> set = this.v;
            if (set != null) {
                t08.checkNotNull(set);
                Iterator<Integer> it = set.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    if (this.u.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + iIntValue).toString());
                    }
                }
            }
            crf.c rxdVar = this.l;
            if (rxdVar == null) {
                rxdVar = new kk6();
            }
            if (rxdVar != null) {
                if (this.r > 0) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j = this.r;
                    TimeUnit timeUnit = this.s;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    Executor executor2 = this.j;
                    if (executor2 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    rxdVar = new eh0(rxdVar, new ch0(j, timeUnit, executor2));
                }
                String str = this.w;
                if (str != null || this.x != null || this.y != null) {
                    if (this.c == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i = str == null ? 0 : 1;
                    File file = this.x;
                    int i2 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.y;
                    if (i + i2 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    rxdVar = new rxd(str, file, callable, rxdVar);
                }
            } else {
                rxdVar = null;
            }
            if (rxdVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            g gVar = this.f;
            if (gVar != null) {
                Executor executor3 = this.g;
                if (executor3 == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                if (gVar == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                v3dVar = new v3d(rxdVar, executor3, gVar);
            } else {
                v3dVar = rxdVar;
            }
            Context context = this.a;
            String str2 = this.c;
            e eVar = this.t;
            List<b> list = this.d;
            boolean z = this.m;
            d dVarResolve$room_runtime_release = this.n.resolve$room_runtime_release(context);
            Executor executor4 = this.j;
            if (executor4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor5 = this.k;
            if (executor5 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            fh3 fh3Var = new fh3(context, str2, v3dVar, eVar, list, z, dVarResolve$room_runtime_release, executor4, executor5, this.o, this.p, this.q, this.u, this.w, this.x, this.y, this.e, (List<? extends Object>) this.h, this.i);
            T t = (T) ksd.getGeneratedImplementation(this.b, "_Impl");
            t.init(fh3Var);
            return t;
        }

        @dza
        public a<T> createFromAsset(@dza String str) {
            t08.checkNotNullParameter(str, "databaseFilePath");
            this.w = str;
            return this;
        }

        @dza
        public a<T> createFromFile(@dza File file) {
            t08.checkNotNullParameter(file, "databaseFile");
            this.x = file;
            return this;
        }

        @dza
        @nrf({"BuilderSetStyle"})
        public a<T> createFromInputStream(@dza Callable<InputStream> callable) {
            t08.checkNotNullParameter(callable, "inputStreamCallable");
            this.y = callable;
            return this;
        }

        @dza
        public a<T> enableMultiInstanceInvalidation() {
            this.o = this.c != null ? new Intent(this.a, (Class<?>) MultiInstanceInvalidationService.class) : null;
            return this;
        }

        @dza
        public a<T> fallbackToDestructiveMigration() {
            this.p = false;
            this.q = true;
            return this;
        }

        @dza
        public a<T> fallbackToDestructiveMigrationFrom(@dza int... iArr) {
            t08.checkNotNullParameter(iArr, "startVersions");
            for (int i : iArr) {
                this.u.add(Integer.valueOf(i));
            }
            return this;
        }

        @dza
        public a<T> fallbackToDestructiveMigrationOnDowngrade() {
            this.p = true;
            this.q = true;
            return this;
        }

        @dza
        public a<T> openHelperFactory(@k1b crf.c cVar) {
            this.l = cVar;
            return this;
        }

        @i65
        @dza
        public a<T> setAutoCloseTimeout(@nu7(from = 0) long j, @dza TimeUnit timeUnit) {
            t08.checkNotNullParameter(timeUnit, "autoCloseTimeUnit");
            if (j < 0) {
                throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
            }
            this.r = j;
            this.s = timeUnit;
            return this;
        }

        @dza
        public a<T> setJournalMode(@dza d dVar) {
            t08.checkNotNullParameter(dVar, "journalMode");
            this.n = dVar;
            return this;
        }

        @i65
        @dza
        public a<T> setMultiInstanceInvalidationServiceIntent(@dza Intent intent) {
            t08.checkNotNullParameter(intent, "invalidationServiceIntent");
            if (this.c == null) {
                intent = null;
            }
            this.o = intent;
            return this;
        }

        @dza
        public a<T> setQueryCallback(@dza g gVar, @dza Executor executor) {
            t08.checkNotNullParameter(gVar, "queryCallback");
            t08.checkNotNullParameter(executor, "executor");
            this.f = gVar;
            this.g = executor;
            return this;
        }

        @dza
        public a<T> setQueryExecutor(@dza Executor executor) {
            t08.checkNotNullParameter(executor, "executor");
            this.j = executor;
            return this;
        }

        @dza
        public a<T> setTransactionExecutor(@dza Executor executor) {
            t08.checkNotNullParameter(executor, "executor");
            this.k = executor;
            return this;
        }

        @dza
        @nrf({"BuilderSetStyle"})
        public a<T> createFromAsset(@dza String str, @dza f fVar) {
            t08.checkNotNullParameter(str, "databaseFilePath");
            t08.checkNotNullParameter(fVar, "callback");
            this.e = fVar;
            this.w = str;
            return this;
        }

        @dza
        @nrf({"BuilderSetStyle", "StreamFiles"})
        public a<T> createFromFile(@dza File file, @dza f fVar) {
            t08.checkNotNullParameter(file, "databaseFile");
            t08.checkNotNullParameter(fVar, "callback");
            this.e = fVar;
            this.x = file;
            return this;
        }

        @dza
        @nrf({"BuilderSetStyle", "LambdaLast"})
        public a<T> createFromInputStream(@dza Callable<InputStream> callable, @dza f fVar) {
            t08.checkNotNullParameter(callable, "inputStreamCallable");
            t08.checkNotNullParameter(fVar, "callback");
            this.e = fVar;
            this.y = callable;
            return this;
        }
    }

    public static abstract class b {
        public void onCreate(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }

        public void onDestructiveMigration(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }

        public void onOpen(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        private c() {
        }
    }

    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            return arf.b.isLowRamDevice(activityManager);
        }

        @dza
        public final d resolve$room_runtime_release(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || isLowRamDevice(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static abstract class f {
        public void onOpenPrepackagedDatabase(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }
    }

    public interface g {
        void onQuery(@dza String str, @dza List<? extends Object> list);
    }

    public static final class h extends ah8 implements gm6<brf, Object> {
        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "it");
            lsd.this.internalBeginTransaction();
            return null;
        }
    }

    public static final class i extends ah8 implements gm6<brf, Object> {
        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "it");
            lsd.this.internalEndTransaction();
            return null;
        }
    }

    public lsd() {
        Map<String, Object> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        t08.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.backingFieldMap = mapSynchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    @qz3(message = "Will be hidden in a future release.")
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @qz3(message = "Will be hidden in the next release.")
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalBeginTransaction() {
        assertNotMainThread();
        brf writableDatabase = getOpenHelper().getWritableDatabase();
        getInvalidationTracker().syncTriggers$room_runtime_release(writableDatabase);
        if (writableDatabase.isWriteAheadLoggingEnabled()) {
            writableDatabase.beginTransactionNonExclusive();
        } else {
            writableDatabase.beginTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void internalEndTransaction() {
        getOpenHelper().getWritableDatabase().endTransaction();
        if (inTransaction()) {
            return;
        }
        getInvalidationTracker().refreshVersionsAsync();
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ void isOpenInternal$annotations() {
    }

    public static /* synthetic */ Cursor query$default(lsd lsdVar, erf erfVar, CancellationSignal cancellationSignal, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i2 & 2) != 0) {
            cancellationSignal = null;
        }
        return lsdVar.query(erfVar, cancellationSignal);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T unwrapOpenHelper(Class<T> cls, crf crfVar) {
        if (cls.isInstance(crfVar)) {
            return crfVar;
        }
        if (crfVar instanceof fx3) {
            return (T) unwrapOpenHelper(cls, ((fx3) crfVar).getDelegate());
        }
        return null;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @qz3(message = "beginTransaction() is deprecated", replaceWith = @bkd(expression = "runInTransaction(Runnable)", imports = {}))
    public void beginTransaction() {
        assertNotMainThread();
        ch0 ch0Var = this.autoCloser;
        if (ch0Var == null) {
            internalBeginTransaction();
        } else {
            ch0Var.executeRefCountingFunction(new h());
        }
    }

    @ayh
    public abstract void clearAllTables();

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            t08.checkNotNullExpressionValue(writeLock, "readWriteLock.writeLock()");
            writeLock.lock();
            try {
                getInvalidationTracker().stopMultiInstanceInvalidation$room_runtime_release();
                getOpenHelper().close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    @dza
    public grf compileStatement(@dza String str) {
        t08.checkNotNullParameter(str, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().compileStatement(str);
    }

    @dza
    public abstract s18 createInvalidationTracker();

    @dza
    public abstract crf createOpenHelper(@dza fh3 fh3Var);

    @qz3(message = "endTransaction() is deprecated", replaceWith = @bkd(expression = "runInTransaction(Runnable)", imports = {}))
    public void endTransaction() {
        ch0 ch0Var = this.autoCloser;
        if (ch0Var == null) {
            internalEndTransaction();
        } else {
            ch0Var.executeRefCountingFunction(new i());
        }
    }

    @dza
    public final Map<Class<? extends jh0>, jh0> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    @nb8
    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public List<efa> getAutoMigrations(@dza Map<Class<? extends jh0>, jh0> map) {
        t08.checkNotNullParameter(map, "autoMigrationSpecs");
        return t82.emptyList();
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    @dza
    public final Lock getCloseLock$room_runtime_release() {
        ReentrantReadWriteLock.ReadLock lock = this.readWriteLock.readLock();
        t08.checkNotNullExpressionValue(lock, "readWriteLock.readLock()");
        return lock;
    }

    @dza
    public s18 getInvalidationTracker() {
        return this.invalidationTracker;
    }

    @dza
    public crf getOpenHelper() {
        crf crfVar = this.internalOpenHelper;
        if (crfVar != null) {
            return crfVar;
        }
        t08.throwUninitializedPropertyAccessException("internalOpenHelper");
        return null;
    }

    @dza
    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        t08.throwUninitializedPropertyAccessException("internalQueryExecutor");
        return null;
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public Set<Class<? extends jh0>> getRequiredAutoMigrationSpecs() {
        return vne.emptySet();
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return pg9.emptyMap();
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    @dza
    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        t08.throwUninitializedPropertyAccessException("internalTransactionExecutor");
        return null;
    }

    @k1b
    public <T> T getTypeConverter(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "klass");
        return (T) this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return getOpenHelper().getWritableDatabase().inTransaction();
    }

    @em1
    public void init(@dza fh3 fh3Var) {
        t08.checkNotNullParameter(fh3Var, "configuration");
        this.internalOpenHelper = createOpenHelper(fh3Var);
        Set<Class<? extends jh0>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator<Class<? extends jh0>> it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            int i2 = -1;
            if (it.hasNext()) {
                Class<? extends jh0> next = it.next();
                int size = fh3Var.s.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i3 = size - 1;
                        if (next.isAssignableFrom(fh3Var.s.get(size).getClass())) {
                            bitSet.set(size);
                            i2 = size;
                            break;
                        } else if (i3 < 0) {
                            break;
                        } else {
                            size = i3;
                        }
                    }
                }
                if (i2 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.autoMigrationSpecs.put(next, fh3Var.s.get(i2));
            } else {
                int size2 = fh3Var.s.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i4 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i4 < 0) {
                            break;
                        } else {
                            size2 = i4;
                        }
                    }
                }
                for (efa efaVar : getAutoMigrations(this.autoMigrationSpecs)) {
                    if (!fh3Var.d.contains(efaVar.startVersion, efaVar.endVersion)) {
                        fh3Var.d.addMigrations(efaVar);
                    }
                }
                qxd qxdVar = (qxd) unwrapOpenHelper(qxd.class, getOpenHelper());
                if (qxdVar != null) {
                    qxdVar.setDatabaseConfiguration(fh3Var);
                }
                dh0 dh0Var = (dh0) unwrapOpenHelper(dh0.class, getOpenHelper());
                if (dh0Var != null) {
                    this.autoCloser = dh0Var.b;
                    getInvalidationTracker().setAutoCloser$room_runtime_release(dh0Var.b);
                }
                boolean z = fh3Var.g == d.WRITE_AHEAD_LOGGING;
                getOpenHelper().setWriteAheadLoggingEnabled(z);
                this.mCallbacks = fh3Var.e;
                this.internalQueryExecutor = fh3Var.h;
                this.internalTransactionExecutor = new pmg(fh3Var.i);
                this.allowMainThreadQueries = fh3Var.f;
                this.writeAheadLoggingEnabled = z;
                if (fh3Var.j != null) {
                    if (fh3Var.b == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    getInvalidationTracker().startMultiInstanceInvalidation$room_runtime_release(fh3Var.a, fh3Var.b, fh3Var.j);
                }
                Map<Class<?>, List<Class<?>>> requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry<Class<?>, List<Class<?>>> entry : requiredTypeConverters.entrySet()) {
                    Class<?> key = entry.getKey();
                    for (Class<?> cls : entry.getValue()) {
                        int size3 = fh3Var.r.size() - 1;
                        if (size3 < 0) {
                            size3 = -1;
                            break;
                        }
                        while (true) {
                            int i5 = size3 - 1;
                            if (cls.isAssignableFrom(fh3Var.r.get(size3).getClass())) {
                                bitSet2.set(size3);
                                break;
                            } else {
                                if (i5 < 0) {
                                    size3 = -1;
                                    break;
                                }
                                size3 = i5;
                            }
                        }
                        if (size3 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + cls + ") for " + key.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.typeConverters.put(cls, fh3Var.r.get(size3));
                    }
                }
                int size4 = fh3Var.r.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i6 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException("Unexpected type converter " + fh3Var.r.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                    }
                    if (i6 < 0) {
                        return;
                    } else {
                        size4 = i6;
                    }
                }
            }
        }
    }

    public void internalInitInvalidationTracker(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "db");
        getInvalidationTracker().internalInit$room_runtime_release(brfVar);
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        Boolean boolValueOf;
        boolean zIsOpen;
        ch0 ch0Var = this.autoCloser;
        if (ch0Var == null) {
            brf brfVar = this.mDatabase;
            if (brfVar != null) {
                zIsOpen = brfVar.isOpen();
            } else {
                boolValueOf = null;
            }
            return t08.areEqual(boolValueOf, Boolean.TRUE);
        }
        zIsOpen = ch0Var.isActive();
        boolValueOf = Boolean.valueOf(zIsOpen);
        return t08.areEqual(boolValueOf, Boolean.TRUE);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final boolean isOpenInternal() {
        brf brfVar = this.mDatabase;
        return brfVar != null && brfVar.isOpen();
    }

    @gb8
    @dza
    public final Cursor query(@dza erf erfVar) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        return query$default(this, erfVar, null, 2, null);
    }

    public void runInTransaction(@dza Runnable runnable) {
        t08.checkNotNullParameter(runnable, "body");
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public final void setAutoMigrationSpecs(@dza Map<Class<? extends jh0>, jh0> map) {
        t08.checkNotNullParameter(map, "<set-?>");
        this.autoMigrationSpecs = map;
    }

    @qz3(message = "setTransactionSuccessful() is deprecated", replaceWith = @bkd(expression = "runInTransaction(Runnable)", imports = {}))
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().setTransactionSuccessful();
    }

    @dza
    public Cursor query(@dza String str, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        return getOpenHelper().getWritableDatabase().query(new hxe(str, objArr));
    }

    public static class e {

        @dza
        public final Map<Integer, TreeMap<Integer, efa>> a = new LinkedHashMap();

        private final void addMigration(efa efaVar) {
            int i = efaVar.startVersion;
            int i2 = efaVar.endVersion;
            Map<Integer, TreeMap<Integer, efa>> map = this.a;
            Integer numValueOf = Integer.valueOf(i);
            TreeMap<Integer, efa> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, efa> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Log.w(ksd.b, "Overriding migration " + treeMap2.get(Integer.valueOf(i2)) + " with " + efaVar);
            }
            treeMap2.put(Integer.valueOf(i2), efaVar);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0019  */
        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:15:0x002c  */
        /* JADX WARN: Code duplicated, block: B:31:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0044 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x005f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x0036 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:9:0x0017 A[DONT_INVERT] */
        private final List<efa> findUpMigrationPath(List<efa> list, boolean z, int i, int i2) {
            TreeMap<Integer, efa> treeMap;
            Set<Integer> setKeySet;
            Iterator<Integer> it;
            boolean z2;
            Integer next;
            int i3;
            int iIntValue;
            int iIntValue2;
            do {
                if (!z) {
                    if (i <= i2) {
                        return list;
                    }
                    treeMap = this.a.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        if (z) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                                break;
                            }
                            next = it.next();
                            if (!z) {
                                i3 = i + 1;
                                t08.checkNotNullExpressionValue(next, "targetVersion");
                                iIntValue = next.intValue();
                                if (i3 <= iIntValue) {
                                    continue;
                                }
                            } else {
                                t08.checkNotNullExpressionValue(next, "targetVersion");
                                iIntValue2 = next.intValue();
                                if (i2 <= iIntValue2) {
                                    continue;
                                }
                            }
                        }
                    } else {
                        return null;
                    }
                } else {
                    if (i >= i2) {
                        return list;
                    }
                    treeMap = this.a.get(Integer.valueOf(i));
                    if (treeMap == null) {
                        if (z) {
                            setKeySet = treeMap.descendingKeySet();
                        } else {
                            setKeySet = treeMap.keySet();
                        }
                        it = setKeySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z2 = false;
                                break;
                            }
                            next = it.next();
                            if (!z) {
                                t08.checkNotNullExpressionValue(next, "targetVersion");
                                iIntValue2 = next.intValue();
                                if (i2 <= iIntValue2 && iIntValue2 < i) {
                                    efa efaVar = treeMap.get(next);
                                    t08.checkNotNull(efaVar);
                                    list.add(efaVar);
                                    i = next.intValue();
                                    z2 = true;
                                    break;
                                    break;
                                }
                            } else {
                                i3 = i + 1;
                                t08.checkNotNullExpressionValue(next, "targetVersion");
                                iIntValue = next.intValue();
                                if (i3 <= iIntValue && iIntValue <= i2) {
                                    efa efaVar2 = treeMap.get(next);
                                    t08.checkNotNull(efaVar2);
                                    list.add(efaVar2);
                                    i = next.intValue();
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                    } else {
                        return null;
                    }
                }
            } while (z2);
            return null;
        }

        public void addMigrations(@dza List<? extends efa> list) {
            t08.checkNotNullParameter(list, "migrations");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                addMigration((efa) it.next());
            }
        }

        public final boolean contains(int i, int i2) {
            Map<Integer, Map<Integer, efa>> migrations = getMigrations();
            if (!migrations.containsKey(Integer.valueOf(i))) {
                return false;
            }
            Map<Integer, efa> mapEmptyMap = migrations.get(Integer.valueOf(i));
            if (mapEmptyMap == null) {
                mapEmptyMap = pg9.emptyMap();
            }
            return mapEmptyMap.containsKey(Integer.valueOf(i2));
        }

        @k1b
        public List<efa> findMigrationPath(int i, int i2) {
            if (i == i2) {
                return t82.emptyList();
            }
            return findUpMigrationPath(new ArrayList(), i2 > i, i, i2);
        }

        @dza
        public Map<Integer, Map<Integer, efa>> getMigrations() {
            return this.a;
        }

        public void addMigrations(@dza efa... efaVarArr) {
            t08.checkNotNullParameter(efaVarArr, "migrations");
            for (efa efaVar : efaVarArr) {
                addMigration(efaVar);
            }
        }
    }

    @gb8
    @dza
    public Cursor query(@dza erf erfVar, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().getWritableDatabase().query(erfVar, cancellationSignal);
        }
        return getOpenHelper().getWritableDatabase().query(erfVar);
    }

    public <V> V runInTransaction(@dza Callable<V> callable) {
        t08.checkNotNullParameter(callable, "body");
        beginTransaction();
        try {
            V vCall = callable.call();
            setTransactionSuccessful();
            return vCall;
        } finally {
            endTransaction();
        }
    }
}
