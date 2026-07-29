package defpackage;

import android.util.Log;
import com.bumptech.glide.Priority;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class zt4 implements bu4, eaa.a, eu4.a {
    public static final int j = 150;
    public final d78 a;
    public final du4 b;
    public final eaa c;
    public final b d;
    public final kod e;
    public final c f;
    public final a g;
    public final b9 h;
    public static final String i = "Engine";
    public static final boolean k = Log.isLoggable(i, 2);

    @mkh
    public static class a {
        public final sj3.e a;
        public final wmc.a<sj3<?>> b = md5.threadSafe(150, new C0823a());
        public int c;

        /* JADX INFO: renamed from: zt4$a$a, reason: collision with other inner class name */
        public class C0823a implements md5.d<sj3<?>> {
            public C0823a() {
            }

            @Override // md5.d
            public sj3<?> create() {
                a aVar = a.this;
                return new sj3<>(aVar.a, aVar.b);
            }
        }

        public a(sj3.e eVar) {
            this.a = eVar;
        }

        public <R> sj3<R> a(com.bumptech.glide.c cVar, Object obj, cu4 cu4Var, md8 md8Var, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, q74 q74Var, Map<Class<?>, lng<?>> map, boolean z, boolean z2, boolean z3, oqb oqbVar, sj3.b<R> bVar) {
            sj3 sj3Var = (sj3) zpc.checkNotNull(this.b.acquire());
            int i3 = this.c;
            this.c = i3 + 1;
            return sj3Var.a(cVar, obj, cu4Var, md8Var, i, i2, cls, cls2, priority, q74Var, map, z, z2, z3, oqbVar, bVar, i3);
        }
    }

    @mkh
    public static class b {
        public final pu6 a;
        public final pu6 b;
        public final pu6 c;
        public final pu6 d;
        public final bu4 e;
        public final eu4.a f;
        public final wmc.a<au4<?>> g = md5.threadSafe(150, new a());

        public class a implements md5.d<au4<?>> {
            public a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // md5.d
            public au4<?> create() {
                b bVar = b.this;
                return new au4<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(pu6 pu6Var, pu6 pu6Var2, pu6 pu6Var3, pu6 pu6Var4, bu4 bu4Var, eu4.a aVar) {
            this.a = pu6Var;
            this.b = pu6Var2;
            this.c = pu6Var3;
            this.d = pu6Var4;
            this.e = bu4Var;
            this.f = aVar;
        }

        public <R> au4<R> a(md8 md8Var, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((au4) zpc.checkNotNull(this.g.acquire())).g(md8Var, z, z2, z3, z4);
        }

        @mkh
        public void b() {
            p05.shutdownAndAwaitTermination(this.a);
            p05.shutdownAndAwaitTermination(this.b);
            p05.shutdownAndAwaitTermination(this.c);
            p05.shutdownAndAwaitTermination(this.d);
        }
    }

    public static class c implements sj3.e {
        public final o74.a a;
        public volatile o74 b;

        public c(o74.a aVar) {
            this.a = aVar;
        }

        @mkh
        public synchronized void a() {
            if (this.b == null) {
                return;
            }
            this.b.clear();
        }

        @Override // sj3.e
        public o74 getDiskCache() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new p74();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        public final au4<?> a;
        public final nnd b;

        public d(nnd nndVar, au4<?> au4Var) {
            this.b = nndVar;
            this.a = au4Var;
        }

        public void cancel() {
            synchronized (zt4.this) {
                this.a.l(this.b);
            }
        }
    }

    public zt4(eaa eaaVar, o74.a aVar, pu6 pu6Var, pu6 pu6Var2, pu6 pu6Var3, pu6 pu6Var4, boolean z) {
        this(eaaVar, aVar, pu6Var, pu6Var2, pu6Var3, pu6Var4, null, null, null, null, null, null, z);
    }

    private eu4<?> getEngineResourceFromCache(md8 md8Var) {
        jnd<?> jndVarRemove = this.c.remove(md8Var);
        if (jndVarRemove == null) {
            return null;
        }
        return jndVarRemove instanceof eu4 ? (eu4) jndVarRemove : new eu4<>(jndVarRemove, true, true, md8Var, this);
    }

    @l1b
    private eu4<?> loadFromActiveResources(md8 md8Var) {
        eu4<?> eu4VarE = this.h.e(md8Var);
        if (eu4VarE != null) {
            eu4VarE.a();
        }
        return eu4VarE;
    }

    private eu4<?> loadFromCache(md8 md8Var) {
        eu4<?> engineResourceFromCache = getEngineResourceFromCache(md8Var);
        if (engineResourceFromCache != null) {
            engineResourceFromCache.a();
            this.h.a(md8Var, engineResourceFromCache);
        }
        return engineResourceFromCache;
    }

    @l1b
    private eu4<?> loadFromMemory(cu4 cu4Var, boolean z, long j2) {
        if (!z) {
            return null;
        }
        eu4<?> eu4VarLoadFromActiveResources = loadFromActiveResources(cu4Var);
        if (eu4VarLoadFromActiveResources != null) {
            if (k) {
                logWithTimeAndKey("Loaded resource from active resources", j2, cu4Var);
            }
            return eu4VarLoadFromActiveResources;
        }
        eu4<?> eu4VarLoadFromCache = loadFromCache(cu4Var);
        if (eu4VarLoadFromCache == null) {
            return null;
        }
        if (k) {
            logWithTimeAndKey("Loaded resource from cache", j2, cu4Var);
        }
        return eu4VarLoadFromCache;
    }

    private static void logWithTimeAndKey(String str, long j2, md8 md8Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(k59.getElapsedMillis(j2));
        sb.append("ms, key: ");
        sb.append(md8Var);
    }

    private <R> d waitForExistingOrStartNewJob(com.bumptech.glide.c cVar, Object obj, md8 md8Var, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, q74 q74Var, Map<Class<?>, lng<?>> map, boolean z, boolean z2, oqb oqbVar, boolean z3, boolean z4, boolean z5, boolean z6, nnd nndVar, Executor executor, cu4 cu4Var, long j2) {
        au4<?> au4VarA = this.a.a(cu4Var, z6);
        if (au4VarA != null) {
            au4VarA.a(nndVar, executor);
            if (k) {
                logWithTimeAndKey("Added to existing load", j2, cu4Var);
            }
            return new d(nndVar, au4VarA);
        }
        au4<R> au4VarA2 = this.d.a(cu4Var, z3, z4, z5, z6);
        sj3<R> sj3VarA = this.g.a(cVar, obj, cu4Var, md8Var, i2, i3, cls, cls2, priority, q74Var, map, z, z2, z6, oqbVar, au4VarA2);
        this.a.c(cu4Var, au4VarA2);
        au4VarA2.a(nndVar, executor);
        au4VarA2.start(sj3VarA);
        if (k) {
            logWithTimeAndKey("Started new load", j2, cu4Var);
        }
        return new d(nndVar, au4VarA2);
    }

    public void clearDiskCache() {
        this.f.getDiskCache().clear();
    }

    public <R> d load(com.bumptech.glide.c cVar, Object obj, md8 md8Var, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, q74 q74Var, Map<Class<?>, lng<?>> map, boolean z, boolean z2, oqb oqbVar, boolean z3, boolean z4, boolean z5, boolean z6, nnd nndVar, Executor executor) {
        long logTime = k ? k59.getLogTime() : 0L;
        cu4 cu4VarA = this.b.a(obj, md8Var, i2, i3, map, cls, cls2, oqbVar);
        synchronized (this) {
            try {
                eu4<?> eu4VarLoadFromMemory = loadFromMemory(cu4VarA, z3, logTime);
                if (eu4VarLoadFromMemory == null) {
                    return waitForExistingOrStartNewJob(cVar, obj, md8Var, i2, i3, cls, cls2, priority, q74Var, map, z, z2, oqbVar, z3, z4, z5, z6, nndVar, executor, cu4VarA, logTime);
                }
                nndVar.onResourceReady(eu4VarLoadFromMemory, ig3.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bu4
    public synchronized void onEngineJobCancelled(au4<?> au4Var, md8 md8Var) {
        this.a.d(md8Var, au4Var);
    }

    @Override // defpackage.bu4
    public synchronized void onEngineJobComplete(au4<?> au4Var, md8 md8Var, eu4<?> eu4Var) {
        if (eu4Var != null) {
            try {
                if (eu4Var.c()) {
                    this.h.a(md8Var, eu4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(md8Var, au4Var);
    }

    @Override // eu4.a
    public void onResourceReleased(md8 md8Var, eu4<?> eu4Var) {
        this.h.d(md8Var);
        if (eu4Var.c()) {
            this.c.put(md8Var, eu4Var);
        } else {
            this.e.a(eu4Var, false);
        }
    }

    @Override // eaa.a
    public void onResourceRemoved(@kya jnd<?> jndVar) {
        this.e.a(jndVar, true);
    }

    public void release(jnd<?> jndVar) {
        if (!(jndVar instanceof eu4)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((eu4) jndVar).d();
    }

    @mkh
    public void shutdown() {
        this.d.b();
        this.f.a();
        this.h.h();
    }

    @mkh
    public zt4(eaa eaaVar, o74.a aVar, pu6 pu6Var, pu6 pu6Var2, pu6 pu6Var3, pu6 pu6Var4, d78 d78Var, du4 du4Var, b9 b9Var, b bVar, a aVar2, kod kodVar, boolean z) {
        this.c = eaaVar;
        c cVar = new c(aVar);
        this.f = cVar;
        b9 b9Var2 = b9Var == null ? new b9(z) : b9Var;
        this.h = b9Var2;
        b9Var2.g(this);
        this.b = du4Var == null ? new du4() : du4Var;
        this.a = d78Var == null ? new d78() : d78Var;
        this.d = bVar == null ? new b(pu6Var, pu6Var2, pu6Var3, pu6Var4, this, this) : bVar;
        this.g = aVar2 == null ? new a(cVar) : aVar2;
        this.e = kodVar == null ? new kod() : kodVar;
        eaaVar.setResourceRemovedListener(this);
    }
}
