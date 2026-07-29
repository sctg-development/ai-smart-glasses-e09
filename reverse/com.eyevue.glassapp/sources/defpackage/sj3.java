package defpackage;

import android.util.Log;
import com.bumptech.glide.Priority;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class sj3<R> implements mf3.a, Runnable, Comparable<sj3<?>>, md5.f {
    public static final String v1 = "DecodeJob";
    public com.bumptech.glide.c C;
    public md8 F;
    public Priority H;
    public cu4 L;
    public int M;
    public int N;
    public q74 Q;
    public oqb X;
    public b<R> Y;
    public int Z;
    public final e d;
    public final wmc.a<sj3<?>> e;
    public h g1;
    public g h1;
    public long i1;
    public boolean j1;
    public Object k1;
    public Thread l1;
    public md8 m1;
    public md8 n1;
    public Object o1;
    public ig3 p1;
    public lf3<?> q1;
    public volatile mf3 r1;
    public volatile boolean s1;
    public volatile boolean t1;
    public boolean u1;
    public final pj3<R> a = new pj3<>();
    public final List<Throwable> b = new ArrayList();
    public final uff c = uff.newInstance();
    public final d<?> f = new d<>();
    public final f m = new f();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[ys4.values().length];
            c = iArr;
            try {
                iArr[ys4.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[ys4.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.values().length];
            b = iArr2;
            try {
                iArr2[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface b<R> {
        void onLoadFailed(ou6 ou6Var);

        void onResourceReady(jnd<R> jndVar, ig3 ig3Var, boolean z);

        void reschedule(sj3<?> sj3Var);
    }

    public final class c<Z> implements tj3.a<Z> {
        public final ig3 a;

        public c(ig3 ig3Var) {
            this.a = ig3Var;
        }

        @Override // tj3.a
        @kya
        public jnd<Z> onResourceDecoded(@kya jnd<Z> jndVar) {
            return sj3.this.b(this.a, jndVar);
        }
    }

    public static class d<Z> {
        public md8 a;
        public wnd<Z> b;
        public m49<Z> c;

        public void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public void b(e eVar, oqb oqbVar) {
            wu6.beginSection("DecodeJob.encode");
            try {
                eVar.getDiskCache().put(this.a, new ye3(this.b, this.c, oqbVar));
            } finally {
                this.c.b();
                wu6.endSection();
            }
        }

        public boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <X> void d(md8 md8Var, wnd<X> wndVar, m49<X> m49Var) {
            this.a = md8Var;
            this.b = wndVar;
            this.c = m49Var;
        }
    }

    public interface e {
        o74 getDiskCache();
    }

    public static class f {
        public boolean a;
        public boolean b;
        public boolean c;

        private boolean isComplete(boolean z) {
            return (this.c || z || this.b) && this.a;
        }

        public synchronized boolean a() {
            this.b = true;
            return isComplete(false);
        }

        public synchronized boolean b() {
            this.c = true;
            return isComplete(false);
        }

        public synchronized boolean c(boolean z) {
            this.a = true;
            return isComplete(z);
        }

        public synchronized void d() {
            this.b = false;
            this.a = false;
            this.c = false;
        }
    }

    public enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public sj3(e eVar, wmc.a<sj3<?>> aVar) {
        this.d = eVar;
        this.e = aVar;
    }

    private <Data> jnd<R> decodeFromData(lf3<?> lf3Var, Data data, ig3 ig3Var) throws ou6 {
        if (data == null) {
            lf3Var.cleanup();
            return null;
        }
        try {
            long logTime = k59.getLogTime();
            jnd<R> jndVarDecodeFromFetcher = decodeFromFetcher(data, ig3Var);
            if (Log.isLoggable(v1, 2)) {
                logWithTimeAndKey("Decoded result " + jndVarDecodeFromFetcher, logTime);
            }
            return jndVarDecodeFromFetcher;
        } finally {
            lf3Var.cleanup();
        }
    }

    private <Data> jnd<R> decodeFromFetcher(Data data, ig3 ig3Var) throws ou6 {
        return runLoadPath(data, ig3Var, this.a.h(data.getClass()));
    }

    private void decodeFromRetrievedData() {
        jnd<R> jndVarDecodeFromData;
        if (Log.isLoggable(v1, 2)) {
            logWithTimeAndKey("Retrieved data", this.i1, "data: " + this.o1 + ", cache key: " + this.m1 + ", fetcher: " + this.q1);
        }
        try {
            jndVarDecodeFromData = decodeFromData(this.q1, this.o1, this.p1);
        } catch (ou6 e2) {
            e2.a(this.n1, this.p1);
            this.b.add(e2);
            jndVarDecodeFromData = null;
        }
        if (jndVarDecodeFromData != null) {
            notifyEncodeAndRelease(jndVarDecodeFromData, this.p1, this.u1);
        } else {
            runGenerators();
        }
    }

    private mf3 getNextGenerator() {
        int i = a.b[this.g1.ordinal()];
        if (i == 1) {
            return new lnd(this.a, this);
        }
        if (i == 2) {
            return new we3(this.a, this);
        }
        if (i == 3) {
            return new q9f(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.g1);
    }

    private h getNextStage(h hVar) {
        int i = a.b[hVar.ordinal()];
        if (i == 1) {
            return this.Q.decodeCachedData() ? h.DATA_CACHE : getNextStage(h.DATA_CACHE);
        }
        if (i == 2) {
            return this.j1 ? h.FINISHED : h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return h.FINISHED;
        }
        if (i == 5) {
            return this.Q.decodeCachedResource() ? h.RESOURCE_CACHE : getNextStage(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    @kya
    private oqb getOptionsWithHardwareConfig(ig3 ig3Var) {
        oqb oqbVar = this.X;
        boolean z = ig3Var == ig3.RESOURCE_DISK_CACHE || this.a.x();
        ypb<Boolean> ypbVar = wf4.k;
        Boolean bool = (Boolean) oqbVar.get(ypbVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return oqbVar;
        }
        oqb oqbVar2 = new oqb();
        oqbVar2.putAll(this.X);
        oqbVar2.set(ypbVar, Boolean.valueOf(z));
        return oqbVar2;
    }

    private int getPriority() {
        return this.H.ordinal();
    }

    private void logWithTimeAndKey(String str, long j) {
        logWithTimeAndKey(str, j, null);
    }

    private void notifyComplete(jnd<R> jndVar, ig3 ig3Var, boolean z) {
        setNotifiedOrThrow();
        this.Y.onResourceReady(jndVar, ig3Var, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void notifyEncodeAndRelease(jnd<R> jndVar, ig3 ig3Var, boolean z) {
        m49 m49Var;
        wu6.beginSection("DecodeJob.notifyEncodeAndRelease");
        try {
            if (jndVar instanceof uo7) {
                ((uo7) jndVar).initialize();
            }
            if (this.f.c()) {
                jndVar = m49.a(jndVar);
                m49Var = jndVar;
            } else {
                m49Var = 0;
            }
            notifyComplete(jndVar, ig3Var, z);
            this.g1 = h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.X);
                }
                if (m49Var != 0) {
                    m49Var.b();
                }
                onEncodeComplete();
                wu6.endSection();
            } catch (Throwable th) {
                if (m49Var != 0) {
                    m49Var.b();
                }
                throw th;
            }
        } catch (Throwable th2) {
            wu6.endSection();
            throw th2;
        }
    }

    private void notifyFailed() {
        setNotifiedOrThrow();
        this.Y.onLoadFailed(new ou6("Failed to load resource", new ArrayList(this.b)));
        onLoadFailed();
    }

    private void onEncodeComplete() {
        if (this.m.a()) {
            releaseInternal();
        }
    }

    private void onLoadFailed() {
        if (this.m.b()) {
            releaseInternal();
        }
    }

    private void releaseInternal() {
        this.m.d();
        this.f.a();
        this.a.a();
        this.s1 = false;
        this.C = null;
        this.F = null;
        this.X = null;
        this.H = null;
        this.L = null;
        this.Y = null;
        this.g1 = null;
        this.r1 = null;
        this.l1 = null;
        this.m1 = null;
        this.o1 = null;
        this.p1 = null;
        this.q1 = null;
        this.i1 = 0L;
        this.t1 = false;
        this.k1 = null;
        this.b.clear();
        this.e.release(this);
    }

    private void runGenerators() {
        this.l1 = Thread.currentThread();
        this.i1 = k59.getLogTime();
        boolean zStartNext = false;
        while (!this.t1 && this.r1 != null && !(zStartNext = this.r1.startNext())) {
            this.g1 = getNextStage(this.g1);
            this.r1 = getNextGenerator();
            if (this.g1 == h.SOURCE) {
                reschedule();
                return;
            }
        }
        if ((this.g1 == h.FINISHED || this.t1) && !zStartNext) {
            notifyFailed();
        }
    }

    private <Data, ResourceType> jnd<R> runLoadPath(Data data, ig3 ig3Var, kz8<Data, ResourceType, R> kz8Var) throws ou6 {
        oqb optionsWithHardwareConfig = getOptionsWithHardwareConfig(ig3Var);
        com.bumptech.glide.load.data.a<Data> rewinder = this.C.getRegistry().getRewinder(data);
        try {
            return kz8Var.load(rewinder, optionsWithHardwareConfig, this.M, this.N, new c(ig3Var));
        } finally {
            rewinder.cleanup();
        }
    }

    private void runWrapped() {
        int i = a.a[this.h1.ordinal()];
        if (i == 1) {
            this.g1 = getNextStage(h.INITIALIZE);
            this.r1 = getNextGenerator();
            runGenerators();
        } else if (i == 2) {
            runGenerators();
        } else {
            if (i == 3) {
                decodeFromRetrievedData();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.h1);
        }
    }

    private void setNotifiedOrThrow() {
        Throwable th;
        this.c.throwIfRecycled();
        if (!this.s1) {
            this.s1 = true;
            return;
        }
        if (this.b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public sj3<R> a(com.bumptech.glide.c cVar, Object obj, cu4 cu4Var, md8 md8Var, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, q74 q74Var, Map<Class<?>, lng<?>> map, boolean z, boolean z2, boolean z3, oqb oqbVar, b<R> bVar, int i3) {
        this.a.v(cVar, obj, md8Var, i, i2, q74Var, cls, cls2, priority, oqbVar, map, z, z2, this.d);
        this.C = cVar;
        this.F = md8Var;
        this.H = priority;
        this.L = cu4Var;
        this.M = i;
        this.N = i2;
        this.Q = q74Var;
        this.j1 = z3;
        this.X = oqbVar;
        this.Y = bVar;
        this.Z = i3;
        this.h1 = g.INITIALIZE;
        this.k1 = obj;
        return this;
    }

    @kya
    public <Z> jnd<Z> b(ig3 ig3Var, @kya jnd<Z> jndVar) {
        jnd<Z> jndVarTransform;
        lng<Z> lngVar;
        ys4 encodeStrategy;
        md8 xe3Var;
        Class<?> cls = jndVar.get().getClass();
        wnd<Z> wndVarN = null;
        if (ig3Var != ig3.RESOURCE_DISK_CACHE) {
            lng<Z> lngVarS = this.a.s(cls);
            lngVar = lngVarS;
            jndVarTransform = lngVarS.transform(this.C, jndVar, this.M, this.N);
        } else {
            jndVarTransform = jndVar;
            lngVar = null;
        }
        if (!jndVar.equals(jndVarTransform)) {
            jndVar.recycle();
        }
        if (this.a.w(jndVarTransform)) {
            wndVarN = this.a.n(jndVarTransform);
            encodeStrategy = wndVarN.getEncodeStrategy(this.X);
        } else {
            encodeStrategy = ys4.NONE;
        }
        wnd wndVar = wndVarN;
        if (!this.Q.isResourceCacheable(!this.a.y(this.m1), ig3Var, encodeStrategy)) {
            return jndVarTransform;
        }
        if (wndVar == null) {
            throw new cfd.d(jndVarTransform.get().getClass());
        }
        int i = a.c[encodeStrategy.ordinal()];
        if (i == 1) {
            xe3Var = new xe3(this.m1, this.F);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            xe3Var = new mnd(this.a.b(), this.m1, this.F, this.M, this.N, lngVar, cls, this.X);
        }
        m49 m49VarA = m49.a(jndVarTransform);
        this.f.d(xe3Var, wndVar, m49VarA);
        return m49VarA;
    }

    public void c(boolean z) {
        if (this.m.c(z)) {
            releaseInternal();
        }
    }

    public void cancel() {
        this.t1 = true;
        mf3 mf3Var = this.r1;
        if (mf3Var != null) {
            mf3Var.cancel();
        }
    }

    public boolean d() {
        h nextStage = getNextStage(h.INITIALIZE);
        return nextStage == h.RESOURCE_CACHE || nextStage == h.DATA_CACHE;
    }

    @Override // md5.f
    @kya
    public uff getVerifier() {
        return this.c;
    }

    @Override // mf3.a
    public void onDataFetcherFailed(md8 md8Var, Exception exc, lf3<?> lf3Var, ig3 ig3Var) {
        lf3Var.cleanup();
        ou6 ou6Var = new ou6("Fetching data failed", exc);
        ou6Var.b(md8Var, ig3Var, lf3Var.getDataClass());
        this.b.add(ou6Var);
        if (Thread.currentThread() == this.l1) {
            runGenerators();
        } else {
            this.h1 = g.SWITCH_TO_SOURCE_SERVICE;
            this.Y.reschedule(this);
        }
    }

    @Override // mf3.a
    public void onDataFetcherReady(md8 md8Var, Object obj, lf3<?> lf3Var, ig3 ig3Var, md8 md8Var2) {
        this.m1 = md8Var;
        this.o1 = obj;
        this.q1 = lf3Var;
        this.p1 = ig3Var;
        this.n1 = md8Var2;
        this.u1 = md8Var != this.a.c().get(0);
        if (Thread.currentThread() != this.l1) {
            this.h1 = g.DECODE_DATA;
            this.Y.reschedule(this);
        } else {
            wu6.beginSection("DecodeJob.decodeFromRetrievedData");
            try {
                decodeFromRetrievedData();
            } finally {
                wu6.endSection();
            }
        }
    }

    @Override // mf3.a
    public void reschedule() {
        this.h1 = g.SWITCH_TO_SOURCE_SERVICE;
        this.Y.reschedule(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        wu6.beginSectionFormat("DecodeJob#run(reason=%s, model=%s)", this.h1, this.k1);
        lf3<?> lf3Var = this.q1;
        try {
            try {
                if (this.t1) {
                    notifyFailed();
                    if (lf3Var != null) {
                        lf3Var.cleanup();
                    }
                    wu6.endSection();
                    return;
                }
                runWrapped();
                if (lf3Var != null) {
                    lf3Var.cleanup();
                }
                wu6.endSection();
            } catch (Throwable th) {
                if (lf3Var != null) {
                    lf3Var.cleanup();
                }
                wu6.endSection();
                throw th;
            }
        } catch (rm1 e2) {
            throw e2;
        } catch (Throwable th2) {
            if (Log.isLoggable(v1, 3)) {
                StringBuilder sb = new StringBuilder();
                sb.append("DecodeJob threw unexpectedly, isCancelled: ");
                sb.append(this.t1);
                sb.append(", stage: ");
                sb.append(this.g1);
            }
            if (this.g1 != h.ENCODE) {
                this.b.add(th2);
                notifyFailed();
            }
            if (!this.t1) {
                throw th2;
            }
            throw th2;
        }
    }

    private void logWithTimeAndKey(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(k59.getElapsedMillis(j));
        sb.append(", load key: ");
        sb.append(this.L);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya sj3<?> sj3Var) {
        int priority = getPriority() - sj3Var.getPriority();
        return priority == 0 ? this.Z - sj3Var.Z : priority;
    }
}
