package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class mfb<T, U, V> extends x3<T, T> {
    public final eeb<U> b;
    public final fm6<? super T, ? extends eeb<V>> c;
    public final eeb<? extends T> d;

    public static final class a extends AtomicReference<p84> implements vgb<Object>, p84 {
        private static final long serialVersionUID = 8708641127342403073L;
        public final d a;
        public final long b;

        public a(long j, d dVar) {
            this.b = j;
            this.a = dVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            Object obj = get();
            d94 d94Var = d94.DISPOSED;
            if (obj != d94Var) {
                lazySet(d94Var);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            Object obj = get();
            d94 d94Var = d94.DISPOSED;
            if (obj == d94Var) {
                exd.onError(th);
            } else {
                lazySet(d94Var);
                this.a.onTimeoutError(this.b, th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(Object obj) {
            p84 p84Var = (p84) get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var != d94Var) {
                p84Var.dispose();
                lazySet(d94Var);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public static final class b<T> extends AtomicReference<p84> implements vgb<T>, p84, d {
        private static final long serialVersionUID = -7508389464265974549L;
        public final vgb<? super T> a;
        public final fm6<? super T, ? extends eeb<?>> b;
        public final dhe c = new dhe();
        public final AtomicLong d = new AtomicLong();
        public final AtomicReference<p84> e = new AtomicReference<>();
        public eeb<? extends T> f;

        public b(vgb<? super T> vgbVar, fm6<? super T, ? extends eeb<?>> fm6Var, eeb<? extends T> eebVar) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.f = eebVar;
        }

        public void a(eeb<?> eebVar) {
            if (eebVar != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    eebVar.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.e);
            d94.dispose(this);
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.c.dispose();
                this.a.onComplete();
                this.c.dispose();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.d.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
                return;
            }
            this.c.dispose();
            this.a.onError(th);
            this.c.dispose();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            long j = this.d.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.d.compareAndSet(j, j2)) {
                    p84 p84Var = this.c.get();
                    if (p84Var != null) {
                        p84Var.dispose();
                    }
                    this.a.onNext(t);
                    try {
                        eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            eebVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.e.get().dispose();
                        this.d.getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.e, p84Var);
        }

        @Override // ofb.d
        public void onTimeout(long j) {
            if (this.d.compareAndSet(j, Long.MAX_VALUE)) {
                d94.dispose(this.e);
                eeb<? extends T> eebVar = this.f;
                this.f = null;
                eebVar.subscribe(new ofb.a(this.a, this));
            }
        }

        @Override // mfb.d
        public void onTimeoutError(long j, Throwable th) {
            if (!this.d.compareAndSet(j, Long.MAX_VALUE)) {
                exd.onError(th);
            } else {
                d94.dispose(this);
                this.a.onError(th);
            }
        }
    }

    public static final class c<T> extends AtomicLong implements vgb<T>, p84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final vgb<? super T> a;
        public final fm6<? super T, ? extends eeb<?>> b;
        public final dhe c = new dhe();
        public final AtomicReference<p84> d = new AtomicReference<>();

        public c(vgb<? super T> vgbVar, fm6<? super T, ? extends eeb<?>> fm6Var) {
            this.a = vgbVar;
            this.b = fm6Var;
        }

        public void a(eeb<?> eebVar) {
            if (eebVar != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    eebVar.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this.d);
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.d.get());
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.c.dispose();
                this.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                exd.onError(th);
            } else {
                this.c.dispose();
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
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
                        eeb eebVar = (eeb) d3b.requireNonNull(this.b.apply(t), "The itemTimeoutIndicator returned a null ObservableSource.");
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            eebVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.d.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.d, p84Var);
        }

        @Override // ofb.d
        public void onTimeout(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                d94.dispose(this.d);
                this.a.onError(new TimeoutException());
            }
        }

        @Override // mfb.d
        public void onTimeoutError(long j, Throwable th) {
            if (!compareAndSet(j, Long.MAX_VALUE)) {
                exd.onError(th);
            } else {
                d94.dispose(this.d);
                this.a.onError(th);
            }
        }
    }

    public interface d extends ofb.d {
        void onTimeoutError(long j, Throwable th);
    }

    public mfb(Observable<T> observable, eeb<U> eebVar, fm6<? super T, ? extends eeb<V>> fm6Var, eeb<? extends T> eebVar2) {
        super(observable);
        this.b = eebVar;
        this.c = fm6Var;
        this.d = eebVar2;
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
    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        if (this.d == null) {
            c cVar = new c(vgbVar, this.c);
            vgbVar.onSubscribe(cVar);
            cVar.a(this.b);
            this.a.subscribe(cVar);
            return;
        }
        b bVar = new b(vgbVar, this.c, this.d);
        vgbVar.onSubscribe(bVar);
        bVar.a(this.b);
        this.a.subscribe(bVar);
    }
}
