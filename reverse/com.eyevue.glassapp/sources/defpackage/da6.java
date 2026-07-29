package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class da6<T> extends n1<T, ww5<T>> {
    public final int C;
    public final boolean F;
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final d6e f;
    public final long m;

    public static final class a<T> extends s4d<T, Object, ww5<T>> implements vof {
        public final long P1;
        public final TimeUnit Q1;
        public final d6e R1;
        public final int S1;
        public final boolean T1;
        public final long U1;
        public final d6e.c V1;
        public long W1;
        public long X1;
        public vof Y1;
        public f1h<T> Z1;
        public volatile boolean a2;
        public final dhe b2;

        /* JADX INFO: renamed from: da6$a$a, reason: collision with other inner class name */
        public static final class RunnableC0317a implements Runnable {
            public final long a;
            public final a<?> b;

            public RunnableC0317a(long j, a<?> aVar) {
                this.a = j;
                this.b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a<?> aVar = this.b;
                if (aVar.M1) {
                    aVar.a2 = true;
                } else {
                    aVar.L1.offer(this);
                }
                if (aVar.enter()) {
                    aVar.e();
                }
            }
        }

        public a(oof<? super ww5<T>> oofVar, long j, TimeUnit timeUnit, d6e d6eVar, int i, long j2, boolean z) {
            super(oofVar, new cla());
            this.b2 = new dhe();
            this.P1 = j;
            this.Q1 = timeUnit;
            this.R1 = d6eVar;
            this.S1 = i;
            this.U1 = j2;
            this.T1 = z;
            if (z) {
                this.V1 = d6eVar.createWorker();
            } else {
                this.V1 = null;
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
        }

        public void disposeTimer() {
            this.b2.dispose();
            d6e.c cVar = this.V1;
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
        public void e() {
            f1h<T> f1hVarCreate;
            fxe fxeVar = this.L1;
            oof<? super V> oofVar = this.K1;
            f1h<T> f1hVar = this.Z1;
            int iLeave = 1;
            while (!this.a2) {
                boolean z = this.N1;
                Object objPoll = fxeVar.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof RunnableC0317a;
                if (z && (z2 || z3)) {
                    this.Z1 = null;
                    fxeVar.clear();
                    Throwable th = this.O1;
                    if (th != null) {
                        ((f1h) f1hVar).onError(th);
                    } else {
                        ((f1h) f1hVar).onComplete();
                    }
                    disposeTimer();
                    return;
                }
                if (z2) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else {
                    int i = iLeave;
                    if (z3) {
                        RunnableC0317a runnableC0317a = (RunnableC0317a) objPoll;
                        if (!this.T1 || this.X1 == runnableC0317a.a) {
                            f1hVar = f1hVar;
                            ((f1h) f1hVar).onComplete();
                            this.W1 = 0L;
                            f1hVarCreate = f1h.create(this.S1);
                            this.Z1 = f1hVarCreate;
                            long jRequested = requested();
                            if (jRequested == 0) {
                                this.Z1 = null;
                                this.L1.clear();
                                this.Y1.cancel();
                                oofVar.onError(new rfa("Could not deliver first window due to lack of requests."));
                                disposeTimer();
                                return;
                            }
                            oofVar.onNext(f1hVarCreate);
                            if (jRequested != Long.MAX_VALUE) {
                                f1hVar = f1hVarCreate;
                                produced(1L);
                                f1hVar = f1hVarCreate;
                            }
                        }
                    } else {
                        ((f1h) f1hVar).onNext(j0b.getValue(objPoll));
                        long j = this.W1 + 1;
                        if (j >= this.U1) {
                            this.X1++;
                            this.W1 = 0L;
                            ((f1h) f1hVar).onComplete();
                            long jRequested2 = requested();
                            if (jRequested2 == 0) {
                                this.Z1 = null;
                                this.Y1.cancel();
                                this.K1.onError(new rfa("Could not deliver window due to lack of requests"));
                                disposeTimer();
                                return;
                            }
                            f1h<T> f1hVarCreate2 = f1h.create(this.S1);
                            this.Z1 = f1hVarCreate2;
                            this.K1.onNext(f1hVarCreate2);
                            if (jRequested2 != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            f1hVar = f1hVarCreate2;
                            if (this.T1) {
                                this.b2.get().dispose();
                                d6e.c cVar = this.V1;
                                RunnableC0317a runnableC0317a2 = new RunnableC0317a(this.X1, this);
                                long j2 = this.P1;
                                this.b2.replace(cVar.schedulePeriodically(runnableC0317a2, j2, j2, this.Q1));
                                f1hVar = f1hVarCreate2;
                            }
                        } else {
                            this.W1 = j;
                            f1hVar = f1hVar;
                        }
                    }
                    f1hVar = f1hVarCreate;
                    f1hVar = f1hVar;
                    iLeave = i;
                }
            }
            this.Y1.cancel();
            fxeVar.clear();
            disposeTimer();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.N1 = true;
            if (enter()) {
                e();
            }
            this.K1.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.O1 = th;
            this.N1 = true;
            if (enter()) {
                e();
            }
            this.K1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.a2) {
                return;
            }
            if (fastEnter()) {
                f1h<T> f1hVar = this.Z1;
                f1hVar.onNext(t);
                long j = this.W1 + 1;
                if (j >= this.U1) {
                    this.X1++;
                    this.W1 = 0L;
                    f1hVar.onComplete();
                    long jRequested = requested();
                    if (jRequested == 0) {
                        this.Z1 = null;
                        this.Y1.cancel();
                        this.K1.onError(new rfa("Could not deliver window due to lack of requests"));
                        disposeTimer();
                        return;
                    }
                    f1h<T> f1hVarCreate = f1h.create(this.S1);
                    this.Z1 = f1hVarCreate;
                    this.K1.onNext(f1hVarCreate);
                    if (jRequested != Long.MAX_VALUE) {
                        produced(1L);
                    }
                    if (this.T1) {
                        this.b2.get().dispose();
                        d6e.c cVar = this.V1;
                        RunnableC0317a runnableC0317a = new RunnableC0317a(this.X1, this);
                        long j2 = this.P1;
                        this.b2.replace(cVar.schedulePeriodically(runnableC0317a, j2, j2, this.Q1));
                    }
                } else {
                    this.W1 = j;
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.L1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            e();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            p84 p84VarSchedulePeriodicallyDirect;
            if (cpf.validate(this.Y1, vofVar)) {
                this.Y1 = vofVar;
                oof<? super V> oofVar = this.K1;
                oofVar.onSubscribe(this);
                if (this.M1) {
                    return;
                }
                f1h<T> f1hVarCreate = f1h.create(this.S1);
                this.Z1 = f1hVarCreate;
                long jRequested = requested();
                if (jRequested == 0) {
                    this.M1 = true;
                    vofVar.cancel();
                    oofVar.onError(new rfa("Could not deliver initial window due to lack of requests."));
                    return;
                }
                oofVar.onNext(f1hVarCreate);
                if (jRequested != Long.MAX_VALUE) {
                    produced(1L);
                }
                RunnableC0317a runnableC0317a = new RunnableC0317a(this.X1, this);
                if (this.T1) {
                    d6e.c cVar = this.V1;
                    long j = this.P1;
                    p84VarSchedulePeriodicallyDirect = cVar.schedulePeriodically(runnableC0317a, j, j, this.Q1);
                } else {
                    d6e d6eVar = this.R1;
                    long j2 = this.P1;
                    p84VarSchedulePeriodicallyDirect = d6eVar.schedulePeriodicallyDirect(runnableC0317a, j2, j2, this.Q1);
                }
                if (this.b2.replace(p84VarSchedulePeriodicallyDirect)) {
                    vofVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }
    }

    public static final class b<T> extends s4d<T, Object, ww5<T>> implements v76<T>, vof, Runnable {
        public static final Object X1 = new Object();
        public final long P1;
        public final TimeUnit Q1;
        public final d6e R1;
        public final int S1;
        public vof T1;
        public f1h<T> U1;
        public final dhe V1;
        public volatile boolean W1;

        public b(oof<? super ww5<T>> oofVar, long j, TimeUnit timeUnit, d6e d6eVar, int i) {
            super(oofVar, new cla());
            this.V1 = new dhe();
            this.P1 = j;
            this.Q1 = timeUnit;
            this.R1 = d6eVar;
            this.S1 = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [f1h<T>] */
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
            fxe fxeVar = this.L1;
            oof<? super V> oofVar = this.K1;
            f1h<T> f1hVar = this.U1;
            int iLeave = 1;
            while (true) {
                boolean z = this.W1;
                boolean z2 = this.N1;
                Object objPoll = fxeVar.poll();
                if (z2 && (objPoll == null || objPoll == X1)) {
                    break;
                }
                if (objPoll == null) {
                    iLeave = leave(-iLeave);
                    if (iLeave == 0) {
                        return;
                    }
                } else if (objPoll == X1) {
                    f1hVar.onComplete();
                    if (z) {
                        this.T1.cancel();
                    } else {
                        f1hVar = (f1h<T>) f1h.create(this.S1);
                        this.U1 = f1hVar;
                        long jRequested = requested();
                        if (jRequested == 0) {
                            this.U1 = null;
                            this.L1.clear();
                            this.T1.cancel();
                            oofVar.onError(new rfa("Could not deliver first window due to lack of requests."));
                            this.V1.dispose();
                            return;
                        }
                        oofVar.onNext(f1hVar);
                        if (jRequested != Long.MAX_VALUE) {
                            produced(1L);
                        }
                    }
                } else {
                    f1hVar.onNext(j0b.getValue(objPoll));
                }
            }
            this.U1 = null;
            fxeVar.clear();
            Throwable th = this.O1;
            if (th != null) {
                f1hVar.onError(th);
            } else {
                f1hVar.onComplete();
            }
            this.V1.dispose();
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.N1 = true;
            if (enter()) {
                c();
            }
            this.K1.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.O1 = th;
            this.N1 = true;
            if (enter()) {
                c();
            }
            this.K1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.W1) {
                return;
            }
            if (fastEnter()) {
                this.U1.onNext(t);
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.L1.offer((U) j0b.next(t));
                if (!enter()) {
                    return;
                }
            }
            c();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.T1, vofVar)) {
                this.T1 = vofVar;
                this.U1 = f1h.create(this.S1);
                oof<? super V> oofVar = this.K1;
                oofVar.onSubscribe(this);
                long jRequested = requested();
                if (jRequested == 0) {
                    this.M1 = true;
                    vofVar.cancel();
                    oofVar.onError(new rfa("Could not deliver first window due to lack of requests."));
                    return;
                }
                oofVar.onNext(this.U1);
                if (jRequested != Long.MAX_VALUE) {
                    produced(1L);
                }
                if (this.M1) {
                    return;
                }
                dhe dheVar = this.V1;
                d6e d6eVar = this.R1;
                long j = this.P1;
                if (dheVar.replace(d6eVar.schedulePeriodicallyDirect(this, j, j, this.Q1))) {
                    vofVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.M1) {
                this.W1 = true;
            }
            this.L1.offer((U) X1);
            if (enter()) {
                c();
            }
        }
    }

    public static final class c<T> extends s4d<T, Object, ww5<T>> implements vof, Runnable {
        public final long P1;
        public final long Q1;
        public final TimeUnit R1;
        public final d6e.c S1;
        public final int T1;
        public final List<f1h<T>> U1;
        public vof V1;
        public volatile boolean W1;

        public final class a implements Runnable {
            public final f1h<T> a;

            public a(f1h<T> f1hVar) {
                this.a = f1hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.c(this.a);
            }
        }

        public static final class b<T> {
            public final f1h<T> a;
            public final boolean b;

            public b(f1h<T> f1hVar, boolean z) {
                this.a = f1hVar;
                this.b = z;
            }
        }

        public c(oof<? super ww5<T>> oofVar, long j, long j2, TimeUnit timeUnit, d6e.c cVar, int i) {
            super(oofVar, new cla());
            this.P1 = j;
            this.Q1 = j2;
            this.R1 = timeUnit;
            this.S1 = cVar;
            this.T1 = i;
            this.U1 = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void c(f1h<T> f1hVar) {
            this.L1.offer((U) new b(f1hVar, false));
            if (enter()) {
                d();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            this.M1 = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void d() {
            fxe fxeVar = this.L1;
            oof<? super V> oofVar = this.K1;
            List<f1h<T>> list = this.U1;
            int iLeave = 1;
            while (!this.W1) {
                boolean z = this.N1;
                Object objPoll = fxeVar.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof b;
                if (z && (z2 || z3)) {
                    fxeVar.clear();
                    Throwable th = this.O1;
                    if (th != null) {
                        Iterator<f1h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<f1h<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    this.S1.dispose();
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
                        if (list.isEmpty() && this.M1) {
                            this.W1 = true;
                        }
                    } else if (!this.M1) {
                        long jRequested = requested();
                        if (jRequested != 0) {
                            f1h<T> f1hVarCreate = f1h.create(this.T1);
                            list.add(f1hVarCreate);
                            oofVar.onNext(f1hVarCreate);
                            if (jRequested != Long.MAX_VALUE) {
                                produced(1L);
                            }
                            this.S1.schedule(new a(f1hVarCreate), this.P1, this.R1);
                        } else {
                            oofVar.onError(new rfa("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<f1h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.V1.cancel();
            fxeVar.clear();
            list.clear();
            this.S1.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.N1 = true;
            if (enter()) {
                d();
            }
            this.K1.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.O1 = th;
            this.N1 = true;
            if (enter()) {
                d();
            }
            this.K1.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (fastEnter()) {
                Iterator<f1h<T>> it = this.U1.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (leave(-1) == 0) {
                    return;
                }
            } else {
                this.L1.offer((U) t);
                if (!enter()) {
                    return;
                }
            }
            d();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.V1, vofVar)) {
                this.V1 = vofVar;
                this.K1.onSubscribe(this);
                if (this.M1) {
                    return;
                }
                long jRequested = requested();
                if (jRequested == 0) {
                    vofVar.cancel();
                    this.K1.onError(new rfa("Could not emit the first window due to lack of requests"));
                    return;
                }
                f1h<T> f1hVarCreate = f1h.create(this.T1);
                this.U1.add(f1hVarCreate);
                this.K1.onNext(f1hVarCreate);
                if (jRequested != Long.MAX_VALUE) {
                    produced(1L);
                }
                this.S1.schedule(new a(f1hVarCreate), this.P1, this.R1);
                d6e.c cVar = this.S1;
                long j = this.Q1;
                cVar.schedulePeriodically(this, j, j, this.R1);
                vofVar.request(Long.MAX_VALUE);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            requested(j);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object bVar = new b(f1h.create(this.T1), true);
            if (!this.M1) {
                this.L1.offer((U) bVar);
            }
            if (enter()) {
                d();
            }
        }
    }

    public da6(ww5<T> ww5Var, long j, long j2, TimeUnit timeUnit, d6e d6eVar, long j3, int i, boolean z) {
        super(ww5Var);
        this.c = j;
        this.d = j2;
        this.e = timeUnit;
        this.f = d6eVar;
        this.m = j3;
        this.C = i;
        this.F = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super ww5<T>> oofVar) {
        vie vieVar = new vie(oofVar);
        long j = this.c;
        long j2 = this.d;
        if (j != j2) {
            this.b.subscribe((v76) new c(vieVar, j, j2, this.e, this.f.createWorker(), this.C));
            return;
        }
        long j3 = this.m;
        if (j3 == Long.MAX_VALUE) {
            this.b.subscribe((v76) new b(vieVar, this.c, this.e, this.f, this.C));
        } else {
            this.b.subscribe((v76) new a(vieVar, j, this.e, this.f, this.C, j3, this.F));
        }
    }
}
