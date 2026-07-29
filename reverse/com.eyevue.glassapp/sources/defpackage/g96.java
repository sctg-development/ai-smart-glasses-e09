package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class g96<T, U, V> extends m1<T, T> {
    public final p1d<U> c;
    public final im6<? super T, ? extends p1d<V>> d;
    public final p1d<? extends T> e;

    public static final class a extends AtomicReference<vof> implements u76<Object>, o84 {
        private static final long serialVersionUID = 8708641127342403073L;
        public final c a;
        public final long b;

        public a(long idx, c parent) {
            this.b = idx;
            this.a = parent;
        }

        @Override // defpackage.o84
        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            Object obj = get();
            bpf bpfVar = bpf.CANCELLED;
            if (obj != bpfVar) {
                lazySet(bpfVar);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            Object obj = get();
            bpf bpfVar = bpf.CANCELLED;
            if (obj == bpfVar) {
                dxd.onError(t);
            } else {
                lazySet(bpfVar);
                this.a.onTimeoutError(this.b, t);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            vof vofVar = (vof) get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                vofVar.cancel();
                lazySet(bpfVar);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public static final class b<T> extends wof implements u76<T>, c {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> F;
        public final im6<? super T, ? extends p1d<?>> H;
        public final che L;
        public final AtomicReference<vof> M;
        public final AtomicLong N;
        public p1d<? extends T> Q;
        public long X;

        public b(oof<? super T> actual, im6<? super T, ? extends p1d<?>> itemTimeoutIndicator, p1d<? extends T> fallback) {
            super(true);
            this.F = actual;
            this.H = itemTimeoutIndicator;
            this.L = new che();
            this.M = new AtomicReference<>();
            this.Q = fallback;
            this.N = new AtomicLong();
        }

        public void c(p1d<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                a aVar = new a(0L, this);
                if (this.L.replace(aVar)) {
                    firstTimeoutIndicator.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.wof, defpackage.vof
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
        public void onError(Throwable t) {
            if (this.N.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.L.dispose();
            this.F.onError(t);
            this.L.dispose();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = this.N.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.N.compareAndSet(j, j2)) {
                    o84 o84Var = this.L.get();
                    if (o84Var != null) {
                        o84Var.dispose();
                    }
                    this.X++;
                    this.F.onNext(t);
                    try {
                        p1d<?> p1dVarApply = this.H.apply(t);
                        Objects.requireNonNull(p1dVarApply, "The itemTimeoutIndicator returned a null Publisher.");
                        p1d<?> p1dVar = p1dVarApply;
                        a aVar = new a(j2, this);
                        if (this.L.replace(aVar)) {
                            p1dVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.M.get().cancel();
                        this.N.getAndSet(Long.MAX_VALUE);
                        this.F.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this.M, s)) {
                setSubscription(s);
            }
        }

        @Override // i96.d
        public void onTimeout(long idx) {
            if (this.N.compareAndSet(idx, Long.MAX_VALUE)) {
                bpf.cancel(this.M);
                p1d<? extends T> p1dVar = this.Q;
                this.Q = null;
                long j = this.X;
                if (j != 0) {
                    produced(j);
                }
                p1dVar.subscribe(new i96.a(this.F, this));
            }
        }

        @Override // g96.c
        public void onTimeoutError(long idx, Throwable ex) {
            if (!this.N.compareAndSet(idx, Long.MAX_VALUE)) {
                dxd.onError(ex);
            } else {
                bpf.cancel(this.M);
                this.F.onError(ex);
            }
        }
    }

    public interface c extends i96.d {
        void onTimeoutError(long idx, Throwable ex);
    }

    public static final class d<T> extends AtomicLong implements u76<T>, vof, c {
        private static final long serialVersionUID = 3764492702657003550L;
        public final oof<? super T> a;
        public final im6<? super T, ? extends p1d<?>> b;
        public final che c = new che();
        public final AtomicReference<vof> d = new AtomicReference<>();
        public final AtomicLong e = new AtomicLong();

        public d(oof<? super T> actual, im6<? super T, ? extends p1d<?>> itemTimeoutIndicator) {
            this.a = actual;
            this.b = itemTimeoutIndicator;
        }

        public void a(p1d<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    firstTimeoutIndicator.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this.d);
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
        public void onError(Throwable t) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
            } else {
                this.c.dispose();
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    o84 o84Var = this.c.get();
                    if (o84Var != null) {
                        o84Var.dispose();
                    }
                    this.a.onNext(t);
                    try {
                        p1d<?> p1dVarApply = this.b.apply(t);
                        Objects.requireNonNull(p1dVarApply, "The itemTimeoutIndicator returned a null Publisher.");
                        p1d<?> p1dVar = p1dVarApply;
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            p1dVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.d.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.deferredSetOnce(this.d, this.e, s);
        }

        @Override // i96.d
        public void onTimeout(long idx) {
            if (compareAndSet(idx, Long.MAX_VALUE)) {
                bpf.cancel(this.d);
                this.a.onError(new TimeoutException());
            }
        }

        @Override // g96.c
        public void onTimeoutError(long idx, Throwable ex) {
            if (!compareAndSet(idx, Long.MAX_VALUE)) {
                dxd.onError(ex);
            } else {
                bpf.cancel(this.d);
                this.a.onError(ex);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            bpf.deferredRequest(this.d, this.e, n);
        }
    }

    public g96(vw5<T> source, p1d<U> firstTimeoutIndicator, im6<? super T, ? extends p1d<V>> itemTimeoutIndicator, p1d<? extends T> other) {
        super(source);
        this.c = firstTimeoutIndicator;
        this.d = itemTimeoutIndicator;
        this.e = other;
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
    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> oofVar) {
        if (this.e == null) {
            d dVar = new d(oofVar, this.d);
            oofVar.onSubscribe(dVar);
            dVar.a(this.c);
            this.b.subscribe((u76) dVar);
            return;
        }
        b bVar = new b(oofVar, this.d, this.e);
        oofVar.onSubscribe(bVar);
        bVar.c(this.c);
        this.b.subscribe((u76) bVar);
    }
}
