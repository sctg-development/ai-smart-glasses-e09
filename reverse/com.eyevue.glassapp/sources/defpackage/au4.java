package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class au4<R> implements sj3.b<R>, md5.f {
    public static final c o1 = new c();
    public final pu6 C;
    public final pu6 F;
    public final pu6 H;
    public final AtomicInteger L;
    public md8 M;
    public boolean N;
    public boolean Q;
    public boolean X;
    public boolean Y;
    public jnd<?> Z;
    public final e a;
    public final uff b;
    public final eu4.a c;
    public final wmc.a<au4<?>> d;
    public final c e;
    public final bu4 f;
    public ig3 g1;
    public boolean h1;
    public ou6 i1;
    public boolean j1;
    public eu4<?> k1;
    public sj3<R> l1;
    public final pu6 m;
    public volatile boolean m1;
    public boolean n1;

    public class a implements Runnable {
        public final nnd a;

        public a(nnd nndVar) {
            this.a = nndVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (au4.this) {
                    try {
                        if (au4.this.a.b(this.a)) {
                            au4.this.b(this.a);
                        }
                        au4.this.e();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final nnd a;

        public b(nnd nndVar) {
            this.a = nndVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (au4.this) {
                    try {
                        if (au4.this.a.b(this.a)) {
                            au4.this.k1.a();
                            au4.this.c(this.a);
                            au4.this.l(this.a);
                        }
                        au4.this.e();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @mkh
    public static class c {
        public <R> eu4<R> build(jnd<R> jndVar, boolean z, md8 md8Var, eu4.a aVar) {
            return new eu4<>(jndVar, z, true, md8Var, aVar);
        }
    }

    public static final class d {
        public final nnd a;
        public final Executor b;

        public d(nnd nndVar, Executor executor) {
            this.a = nndVar;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {
        public final List<d> a;

        public e() {
            this(new ArrayList(2));
        }

        private static d defaultCallbackAndExecutor(nnd nndVar) {
            return new d(nndVar, p05.directExecutor());
        }

        public void a(nnd nndVar, Executor executor) {
            this.a.add(new d(nndVar, executor));
        }

        public boolean b(nnd nndVar) {
            return this.a.contains(defaultCallbackAndExecutor(nndVar));
        }

        public e c() {
            return new e(new ArrayList(this.a));
        }

        public void clear() {
            this.a.clear();
        }

        public void d(nnd nndVar) {
            this.a.remove(defaultCallbackAndExecutor(nndVar));
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        @kya
        public Iterator<d> iterator() {
            return this.a.iterator();
        }

        public int size() {
            return this.a.size();
        }

        public e(List<d> list) {
            this.a = list;
        }
    }

    public au4(pu6 pu6Var, pu6 pu6Var2, pu6 pu6Var3, pu6 pu6Var4, bu4 bu4Var, eu4.a aVar, wmc.a<au4<?>> aVar2) {
        this(pu6Var, pu6Var2, pu6Var3, pu6Var4, bu4Var, aVar, aVar2, o1);
    }

    private pu6 getActiveSourceExecutor() {
        if (this.Q) {
            return this.F;
        }
        return this.X ? this.H : this.C;
    }

    private boolean isDone() {
        return this.j1 || this.h1 || this.m1;
    }

    private synchronized void release() {
        if (this.M == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.M = null;
        this.k1 = null;
        this.Z = null;
        this.j1 = false;
        this.m1 = false;
        this.h1 = false;
        this.n1 = false;
        this.l1.c(false);
        this.l1 = null;
        this.i1 = null;
        this.g1 = null;
        this.d.release(this);
    }

    public synchronized void a(nnd nndVar, Executor executor) {
        try {
            this.b.throwIfRecycled();
            this.a.a(nndVar, executor);
            if (this.h1) {
                f(1);
                executor.execute(new b(nndVar));
            } else if (this.j1) {
                f(1);
                executor.execute(new a(nndVar));
            } else {
                zpc.checkArgument(!this.m1, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @k07("this")
    public void b(nnd nndVar) {
        try {
            nndVar.onLoadFailed(this.i1);
        } catch (Throwable th) {
            throw new rm1(th);
        }
    }

    @k07("this")
    public void c(nnd nndVar) {
        try {
            nndVar.onResourceReady(this.k1, this.g1, this.n1);
        } catch (Throwable th) {
            throw new rm1(th);
        }
    }

    public void d() {
        if (isDone()) {
            return;
        }
        this.m1 = true;
        this.l1.cancel();
        this.f.onEngineJobCancelled(this, this.M);
    }

    public void e() {
        eu4<?> eu4Var;
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                zpc.checkArgument(isDone(), "Not yet complete!");
                int iDecrementAndGet = this.L.decrementAndGet();
                zpc.checkArgument(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    eu4Var = this.k1;
                    release();
                } else {
                    eu4Var = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eu4Var != null) {
            eu4Var.d();
        }
    }

    public synchronized void f(int i) {
        eu4<?> eu4Var;
        zpc.checkArgument(isDone(), "Not yet complete!");
        if (this.L.getAndAdd(i) == 0 && (eu4Var = this.k1) != null) {
            eu4Var.a();
        }
    }

    @mkh
    public synchronized au4<R> g(md8 md8Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.M = md8Var;
        this.N = z;
        this.Q = z2;
        this.X = z3;
        this.Y = z4;
        return this;
    }

    @Override // md5.f
    @kya
    public uff getVerifier() {
        return this.b;
    }

    public synchronized boolean h() {
        return this.m1;
    }

    public void i() {
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                if (this.m1) {
                    release();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.j1) {
                    throw new IllegalStateException("Already failed once");
                }
                this.j1 = true;
                md8 md8Var = this.M;
                e eVarC = this.a.c();
                f(eVarC.size() + 1);
                this.f.onEngineJobComplete(this, md8Var, null);
                for (d dVar : eVarC) {
                    dVar.b.execute(new a(dVar.a));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void j() {
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                if (this.m1) {
                    this.Z.recycle();
                    release();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.h1) {
                    throw new IllegalStateException("Already have resource");
                }
                this.k1 = this.e.build(this.Z, this.N, this.M, this.c);
                this.h1 = true;
                e eVarC = this.a.c();
                f(eVarC.size() + 1);
                this.f.onEngineJobComplete(this, this.M, this.k1);
                for (d dVar : eVarC) {
                    dVar.b.execute(new b(dVar.a));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean k() {
        return this.Y;
    }

    public synchronized void l(nnd nndVar) {
        try {
            this.b.throwIfRecycled();
            this.a.d(nndVar);
            if (this.a.isEmpty()) {
                d();
                if (this.h1 || this.j1) {
                    if (this.L.get() == 0) {
                        release();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // sj3.b
    public void onLoadFailed(ou6 ou6Var) {
        synchronized (this) {
            this.i1 = ou6Var;
        }
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sj3.b
    public void onResourceReady(jnd<R> jndVar, ig3 ig3Var, boolean z) {
        synchronized (this) {
            this.Z = jndVar;
            this.g1 = ig3Var;
            this.n1 = z;
        }
        j();
    }

    @Override // sj3.b
    public void reschedule(sj3<?> sj3Var) {
        getActiveSourceExecutor().execute(sj3Var);
    }

    public synchronized void start(sj3<R> sj3Var) {
        try {
            this.l1 = sj3Var;
            (sj3Var.d() ? this.m : getActiveSourceExecutor()).execute(sj3Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    @mkh
    public au4(pu6 pu6Var, pu6 pu6Var2, pu6 pu6Var3, pu6 pu6Var4, bu4 bu4Var, eu4.a aVar, wmc.a<au4<?>> aVar2, c cVar) {
        this.a = new e();
        this.b = uff.newInstance();
        this.L = new AtomicInteger();
        this.m = pu6Var;
        this.C = pu6Var2;
        this.F = pu6Var3;
        this.H = pu6Var4;
        this.f = bu4Var;
        this.c = aVar;
        this.d = aVar2;
        this.e = cVar;
    }
}
