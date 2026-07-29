package defpackage;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class f96<T, U, V> extends n1<T, T> {
    public final p1d<U> c;
    public final fm6<? super T, ? extends p1d<V>> d;
    public final p1d<? extends T> e;

    public static final class a extends AtomicReference<vof> implements v76<Object>, p84 {
        private static final long serialVersionUID = 8708641127342403073L;
        public final c a;
        public final long b;

        public a(long j, c cVar) {
            this.b = j;
            this.a = cVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            cpf.cancel(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            Object obj = get();
            cpf cpfVar = cpf.CANCELLED;
            if (obj != cpfVar) {
                lazySet(cpfVar);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            Object obj = get();
            cpf cpfVar = cpf.CANCELLED;
            if (obj == cpfVar) {
                exd.onError(th);
            } else {
                lazySet(cpfVar);
                this.a.onTimeoutError(this.b, th);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            vof vofVar = (vof) get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                vofVar.cancel();
                lazySet(cpfVar);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public static final class b<T> extends xof implements v76<T>, c {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> F;
        public final fm6<? super T, ? extends p1d<?>> H;
        public final dhe L;
        public final AtomicReference<vof> M;
        public final AtomicLong N;
        public p1d<? extends T> Q;
        public long X;

        public b(oof<? super T> oofVar, fm6<? super T, ? extends p1d<?>> fm6Var, p1d<? extends T> p1dVar) {
            super(true);
            this.F = oofVar;
            this.H = fm6Var;
            this.L = new dhe();
            this.M = new AtomicReference<>();
            this.Q = p1dVar;
            this.N = new AtomicLong();
        }

        public void c(p1d<?> p1dVar) {
            if (p1dVar != null) {
                a aVar = new a(0L, this);
                if (this.L.replace(aVar)) {
                    p1dVar.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.xof, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.N.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.L.dispose();
                this.F.onComplete();
                this.L.dispose();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.N.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.L.dispose();
            this.F.onError(th);
            this.L.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.N.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.N.compareAndSet(j, j2)) {
                    p84 p84Var = this.L.get();
                    if (p84Var != null) {
                        p84Var.dispose();
                    }
                    this.X++;
                    this.F.onNext(t);
                    try {
                        p1d p1dVar = (p1d) d3b.requireNonNull(this.H.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
                        a aVar = new a(j2, this);
                        if (this.L.replace(aVar)) {
                            p1dVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.M.get().cancel();
                        this.N.getAndSet(Long.MAX_VALUE);
                        this.F.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this.M, vofVar)) {
                setSubscription(vofVar);
            }
        }

        @Override // h96.d
        public void onTimeout(long j) {
            if (this.N.compareAndSet(j, Long.MAX_VALUE)) {
                cpf.cancel(this.M);
                p1d<? extends T> p1dVar = this.Q;
                this.Q = null;
                long j2 = this.X;
                if (j2 != 0) {
                    produced(j2);
                }
                p1dVar.subscribe(new h96.a(this.F, this));
            }
        }

        @Override // f96.c
        public void onTimeoutError(long j, Throwable th) {
            if (!this.N.compareAndSet(j, Long.MAX_VALUE)) {
                exd.onError(th);
            } else {
                cpf.cancel(this.M);
                this.F.onError(th);
            }
        }
    }

    public interface c extends h96.d {
        void onTimeoutError(long j, Throwable th);
    }

    public static final class d<T> extends AtomicLong implements v76<T>, vof, c {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> a;
        public final fm6<? super T, ? extends p1d<?>> b;
        public final dhe c = new dhe();
        public final AtomicReference<vof> d = new AtomicReference<>();
        public final AtomicLong e = new AtomicLong();

        public d(oof<? super T> oofVar, fm6<? super T, ? extends p1d<?>> fm6Var) {
            this.a = oofVar;
            this.b = fm6Var;
        }

        public void a(p1d<?> p1dVar) {
            if (p1dVar != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    p1dVar.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this.d);
            this.c.dispose();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.c.dispose();
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
            } else {
                this.c.dispose();
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    p84 p84Var = this.c.get();
                    if (p84Var != null) {
                        p84Var.dispose();
                    }
                    this.a.onNext(t);
                    try {
                        p1d p1dVar = (p1d) d3b.requireNonNull(this.b.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            p1dVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.d.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.deferredSetOnce(this.d, this.e, vofVar);
        }

        @Override // h96.d
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                cpf.cancel(this.d);
                this.a.onError(new TimeoutException());
            }
        }

        @Override // f96.c
        public void onTimeoutError(long j, Throwable th) {
            if (!compareAndSet(j, Long.MAX_VALUE)) {
                exd.onError(th);
            } else {
                cpf.cancel(this.d);
                this.a.onError(th);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            cpf.deferredRequest(this.d, this.e, j);
        }
    }

    public f96(ww5<T> ww5Var, p1d<U> p1dVar, fm6<? super T, ? extends p1d<V>> fm6Var, p1d<? extends T> p1dVar2) {
        super(ww5Var);
        this.c = p1dVar;
        this.d = fm6Var;
        this.e = p1dVar2;
    }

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
    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (this.e == null) {
            d dVar = new d(oofVar, this.d);
            oofVar.onSubscribe(dVar);
            dVar.a(this.c);
            this.b.subscribe((v76) dVar);
            return;
        }
        b bVar = new b(oofVar, this.d, this.e);
        oofVar.onSubscribe(bVar);
        bVar.c(this.c);
        this.b.subscribe((v76) bVar);
    }
}
