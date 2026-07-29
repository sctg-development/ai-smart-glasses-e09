package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class lgb<T> extends x3<T, Observable<T>> {
    public final boolean C;
    public final long b;
    public final long c;
    public final TimeUnit d;
    public final d6e e;
    public final long f;
    public final int m;

    public static final class a<T> extends q4d<T, Object, Observable<T>> implements p84 {
        public final TimeUnit A1;
        public final d6e B1;
        public final int C1;
        public final boolean D1;
        public final long E1;
        public final d6e.c F1;
        public long G1;
        public long H1;
        public p84 I1;
        public i1h<T> J1;
        public volatile boolean K1;
        public final dhe L1;
        public final long z1;

        /* JADX INFO: renamed from: lgb$a$a, reason: collision with other inner class name */
        public static final class RunnableC0506a implements Runnable {
            public final long a;
            public final a<?> b;

            public RunnableC0506a(long j, a<?> aVar) {
                this.a = j;
                this.b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a<?> aVar = this.b;
                if (aVar.w1) {
                    aVar.K1 = true;
                } else {
                    aVar.v1.offer(this);
                }
                if (aVar.enter()) {
                    aVar.f();
                }
            }
        }

        public a(vgb<? super Observable<T>> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar, int i, long j2, boolean z) {
            super(vgbVar, new cla());
            this.L1 = new dhe();
            this.z1 = j;
            this.A1 = timeUnit;
            this.B1 = d6eVar;
            this.C1 = i;
            this.E1 = j2;
            this.D1 = z;
            if (z) {
                this.F1 = d6eVar.createWorker();
            } else {
                this.F1 = null;
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            this.w1 = true;
        }

        public void e() {
            d94.dispose(this.L1);
            d6e.c cVar = this.F1;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void f() {
            cla claVar = (cla) this.v1;
            vgb<? super V> vgbVar = this.u1;
            i1h<T> i1hVar = this.J1;
            int iLeave = 1;
            while (!this.K1) {
                boolean z = this.x1;
                Object objPoll = claVar.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof RunnableC0506a;
                if (z && (z2 || z3)) {
                    this.J1 = null;
                    claVar.clear();
                    Throwable th = this.y1;
                    if (th != null) {
                        i1hVar.onError(th);
                    } else {
                        i1hVar.onComplete();
                    }
                    e();
                    return;
                }
                if (z2) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (z3) {
                    RunnableC0506a runnableC0506a = (RunnableC0506a) objPoll;
                    if (!this.D1 || this.H1 == runnableC0506a.a) {
                        i1hVar.onComplete();
                        this.G1 = 0L;
                        i1hVar = (i1h<T>) i1h.create(this.C1);
                        this.J1 = i1hVar;
                        vgbVar.onNext(i1hVar);
                    }
                } else {
                    i1hVar.onNext(j0b.getValue(objPoll));
                    long j = this.G1 + 1;
                    if (j >= this.E1) {
                        this.H1++;
                        this.G1 = 0L;
                        i1hVar.onComplete();
                        i1hVar = (i1h<T>) i1h.create(this.C1);
                        this.J1 = i1hVar;
                        this.u1.onNext(i1hVar);
                        if (this.D1) {
                            p84 p84Var = this.L1.get();
                            p84Var.dispose();
                            d6e.c cVar = this.F1;
                            RunnableC0506a runnableC0506a2 = new RunnableC0506a(this.H1, this);
                            long j2 = this.z1;
                            p84 p84VarSchedulePeriodically = cVar.schedulePeriodically(runnableC0506a2, j2, j2, this.A1);
                            if (!this.L1.compareAndSet(p84Var, p84VarSchedulePeriodically)) {
                                p84VarSchedulePeriodically.dispose();
                            }
                        }
                    } else {
                        this.G1 = j;
                    }
                }
            }
            this.I1.dispose();
            claVar.clear();
            e();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.x1 = true;
            if (enter()) {
                f();
            }
            this.u1.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.y1 = th;
            this.x1 = true;
            if (enter()) {
                f();
            }
            this.u1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.K1) {
                return;
            }
            if (fastEnter()) {
                i1h<T> i1hVar = this.J1;
                i1hVar.onNext(t);
                long j = this.G1 + 1;
                if (j >= this.E1) {
                    this.H1++;
                    this.G1 = 0L;
                    i1hVar.onComplete();
                    i1h<T> i1hVarCreate = i1h.create(this.C1);
                    this.J1 = i1hVarCreate;
                    this.u1.onNext(i1hVarCreate);
                    if (this.D1) {
                        this.L1.get().dispose();
                        d6e.c cVar = this.F1;
                        RunnableC0506a runnableC0506a = new RunnableC0506a(this.H1, this);
                        long j2 = this.z1;
                        d94.replace(this.L1, cVar.schedulePeriodically(runnableC0506a, j2, j2, this.A1));
                    }
                } else {
                    this.G1 = j;
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.v1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            f();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            p84 p84VarSchedulePeriodicallyDirect;
            if (d94.validate(this.I1, p84Var)) {
                this.I1 = p84Var;
                vgb<? super V> vgbVar = this.u1;
                vgbVar.onSubscribe(this);
                if (this.w1) {
                    return;
                }
                i1h<T> i1hVarCreate = i1h.create(this.C1);
                this.J1 = i1hVarCreate;
                vgbVar.onNext(i1hVarCreate);
                RunnableC0506a runnableC0506a = new RunnableC0506a(this.H1, this);
                if (this.D1) {
                    d6e.c cVar = this.F1;
                    long j = this.z1;
                    p84VarSchedulePeriodicallyDirect = cVar.schedulePeriodically(runnableC0506a, j, j, this.A1);
                } else {
                    d6e d6eVar = this.B1;
                    long j2 = this.z1;
                    p84VarSchedulePeriodicallyDirect = d6eVar.schedulePeriodicallyDirect(runnableC0506a, j2, j2, this.A1);
                }
                this.L1.replace(p84VarSchedulePeriodicallyDirect);
            }
        }
    }

    public static final class b<T> extends q4d<T, Object, Observable<T>> implements vgb<T>, p84, Runnable {
        public static final Object H1 = new Object();
        public final TimeUnit A1;
        public final d6e B1;
        public final int C1;
        public p84 D1;
        public i1h<T> E1;
        public final dhe F1;
        public volatile boolean G1;
        public final long z1;

        public b(vgb<? super Observable<T>> vgbVar, long j, TimeUnit timeUnit, d6e d6eVar, int i) {
            super(vgbVar, new cla());
            this.F1 = new dhe();
            this.z1 = j;
            this.A1 = timeUnit;
            this.B1 = d6eVar;
            this.C1 = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void c() {
            cla claVar = (cla) this.v1;
            vgb<? super V> vgbVar = this.u1;
            i1h<T> i1hVar = this.E1;
            int iLeave = 1;
            while (true) {
                boolean z = this.G1;
                boolean z2 = this.x1;
                Object objPoll = claVar.poll();
                if (z2 && (objPoll == null || objPoll == H1)) {
                    break;
                }
                if (objPoll == null) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll == H1) {
                    i1hVar.onComplete();
                    if (z) {
                        this.D1.dispose();
                    } else {
                        i1hVar = (i1h<T>) i1h.create(this.C1);
                        this.E1 = i1hVar;
                        vgbVar.onNext(i1hVar);
                    }
                } else {
                    i1hVar.onNext(j0b.getValue(objPoll));
                }
            }
            this.E1 = null;
            claVar.clear();
            Throwable th = this.y1;
            if (th != null) {
                i1hVar.onError(th);
            } else {
                i1hVar.onComplete();
            }
            this.F1.dispose();
        }

        @Override // defpackage.p84
        public void dispose() {
            this.w1 = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.x1 = true;
            if (enter()) {
                c();
            }
            this.u1.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.y1 = th;
            this.x1 = true;
            if (enter()) {
                c();
            }
            this.u1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.G1) {
                return;
            }
            if (fastEnter()) {
                this.E1.onNext(t);
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.v1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            c();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.D1, p84Var)) {
                this.D1 = p84Var;
                this.E1 = i1h.create(this.C1);
                vgb<? super V> vgbVar = this.u1;
                vgbVar.onSubscribe(this);
                vgbVar.onNext(this.E1);
                if (this.w1) {
                    return;
                }
                d6e d6eVar = this.B1;
                long j = this.z1;
                this.F1.replace(d6eVar.schedulePeriodicallyDirect(this, j, j, this.A1));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.w1) {
                this.G1 = true;
            }
            this.v1.offer((U) H1);
            if (enter()) {
                c();
            }
        }
    }

    public static final class c<T> extends q4d<T, Object, Observable<T>> implements p84, Runnable {
        public final long A1;
        public final TimeUnit B1;
        public final d6e.c C1;
        public final int D1;
        public final List<i1h<T>> E1;
        public p84 F1;
        public volatile boolean G1;
        public final long z1;

        public final class a implements Runnable {
            public final i1h<T> a;

            public a(i1h<T> i1hVar) {
                this.a = i1hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.c(this.a);
            }
        }

        public static final class b<T> {
            public final i1h<T> a;
            public final boolean b;

            public b(i1h<T> i1hVar, boolean z) {
                this.a = i1hVar;
                this.b = z;
            }
        }

        public c(vgb<? super Observable<T>> vgbVar, long j, long j2, TimeUnit timeUnit, d6e.c cVar, int i) {
            super(vgbVar, new cla());
            this.z1 = j;
            this.A1 = j2;
            this.B1 = timeUnit;
            this.C1 = cVar;
            this.D1 = i;
            this.E1 = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void c(i1h<T> i1hVar) {
            this.v1.offer((U) new b(i1hVar, false));
            if (enter()) {
                d();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void d() {
            cla claVar = (cla) this.v1;
            vgb<? super V> vgbVar = this.u1;
            List<i1h<T>> list = this.E1;
            int iLeave = 1;
            while (!this.G1) {
                boolean z = this.x1;
                Object objPoll = claVar.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof b;
                if (z && (z2 || z3)) {
                    claVar.clear();
                    Throwable th = this.y1;
                    if (th != null) {
                        Iterator<i1h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<i1h<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    this.C1.dispose();
                    return;
                }
                if (z2) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (z3) {
                    b bVar = (b) objPoll;
                    if (!bVar.b) {
                        list.remove(bVar.a);
                        bVar.a.onComplete();
                        if (list.isEmpty() && this.w1) {
                            this.G1 = true;
                        }
                    } else if (!this.w1) {
                        i1h<T> i1hVarCreate = i1h.create(this.D1);
                        list.add(i1hVarCreate);
                        vgbVar.onNext(i1hVarCreate);
                        this.C1.schedule(new a(i1hVarCreate), this.z1, this.B1);
                    }
                } else {
                    Iterator<i1h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.F1.dispose();
            claVar.clear();
            list.clear();
            this.C1.dispose();
        }

        @Override // defpackage.p84
        public void dispose() {
            this.w1 = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.w1;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.x1 = true;
            if (enter()) {
                d();
            }
            this.u1.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.y1 = th;
            this.x1 = true;
            if (enter()) {
                d();
            }
            this.u1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb
        public void onNext(T t) {
            if (fastEnter()) {
                Iterator<i1h<T>> it = this.E1.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.v1.offer((U) t);
                if (!enter()) {
                    return;
                }
            }
            d();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.F1, p84Var)) {
                this.F1 = p84Var;
                this.u1.onSubscribe(this);
                if (this.w1) {
                    return;
                }
                i1h<T> i1hVarCreate = i1h.create(this.D1);
                this.E1.add(i1hVarCreate);
                this.u1.onNext(i1hVarCreate);
                this.C1.schedule(new a(i1hVarCreate), this.z1, this.B1);
                d6e.c cVar = this.C1;
                long j = this.A1;
                cVar.schedulePeriodically(this, j, j, this.B1);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object bVar = new b(i1h.create(this.D1), true);
            if (!this.w1) {
                this.v1.offer((U) bVar);
            }
            if (enter()) {
                d();
            }
        }
    }

    public lgb(eeb<T> eebVar, long j, long j2, TimeUnit timeUnit, d6e d6eVar, long j3, int i, boolean z) {
        super(eebVar);
        this.b = j;
        this.c = j2;
        this.d = timeUnit;
        this.e = d6eVar;
        this.f = j3;
        this.m = i;
        this.C = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Observable<T>> vgbVar) {
        pie pieVar = new pie(vgbVar);
        long j = this.b;
        long j2 = this.c;
        if (j != j2) {
            this.a.subscribe(new c(pieVar, j, j2, this.d, this.e.createWorker(), this.m));
            return;
        }
        long j3 = this.f;
        if (j3 == Long.MAX_VALUE) {
            this.a.subscribe(new b(pieVar, this.b, this.d, this.e, this.m));
        } else {
            this.a.subscribe(new a(pieVar, j, this.d, this.e, this.m, j3, this.C));
        }
    }
}
