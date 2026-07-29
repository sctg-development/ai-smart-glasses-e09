package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nfb<T, U, V> extends w3<T, T> {
    public final deb<U> b;
    public final im6<? super T, ? extends deb<V>> c;
    public final deb<? extends T> d;

    public static final class a extends AtomicReference<o84> implements wgb<Object>, o84 {
        private static final long serialVersionUID = 8708641127342403073L;
        public final d a;
        public final long b;

        public a(long idx, d parent) {
            this.b = idx;
            this.a = parent;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            Object obj = get();
            c94 c94Var = c94.DISPOSED;
            if (obj != c94Var) {
                lazySet(c94Var);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            Object obj = get();
            c94 c94Var = c94.DISPOSED;
            if (obj == c94Var) {
                dxd.onError(t);
            } else {
                lazySet(c94Var);
                this.a.onTimeoutError(this.b, t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            o84 o84Var = (o84) get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var != c94Var) {
                o84Var.dispose();
                lazySet(c94Var);
                this.a.onTimeout(this.b);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public static final class b<T> extends AtomicReference<o84> implements wgb<T>, o84, d {
        private static final long serialVersionUID = -7508389464265974549L;
        public final wgb<? super T> a;
        public final im6<? super T, ? extends deb<?>> b;
        public final che c = new che();
        public final AtomicLong d = new AtomicLong();
        public final AtomicReference<o84> e = new AtomicReference<>();
        public deb<? extends T> f;

        public b(wgb<? super T> actual, im6<? super T, ? extends deb<?>> itemTimeoutIndicator, deb<? extends T> fallback) {
            this.a = actual;
            this.b = itemTimeoutIndicator;
            this.f = fallback;
        }

        public void a(deb<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    firstTimeoutIndicator.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.e);
            c94.dispose(this);
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.c.dispose();
                this.a.onComplete();
                this.c.dispose();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
                return;
            }
            this.c.dispose();
            this.a.onError(t);
            this.c.dispose();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            long j = this.d.get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (this.d.compareAndSet(j, j2)) {
                    o84 o84Var = this.c.get();
                    if (o84Var != null) {
                        o84Var.dispose();
                    }
                    this.a.onNext(t);
                    try {
                        deb<?> debVarApply = this.b.apply(t);
                        Objects.requireNonNull(debVarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        deb<?> debVar = debVarApply;
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            debVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.e.get().dispose();
                        this.d.getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.e, d);
        }

        @Override // pfb.d
        public void onTimeout(long idx) {
            if (this.d.compareAndSet(idx, Long.MAX_VALUE)) {
                c94.dispose(this.e);
                deb<? extends T> debVar = this.f;
                this.f = null;
                debVar.subscribe(new pfb.a(this.a, this));
            }
        }

        @Override // nfb.d
        public void onTimeoutError(long idx, Throwable ex) {
            if (!this.d.compareAndSet(idx, Long.MAX_VALUE)) {
                dxd.onError(ex);
            } else {
                c94.dispose(this);
                this.a.onError(ex);
            }
        }
    }

    public static final class c<T> extends AtomicLong implements wgb<T>, o84, d {
        private static final long serialVersionUID = 3764492702657003550L;
        public final wgb<? super T> a;
        public final im6<? super T, ? extends deb<?>> b;
        public final che c = new che();
        public final AtomicReference<o84> d = new AtomicReference<>();

        public c(wgb<? super T> actual, im6<? super T, ? extends deb<?>> itemTimeoutIndicator) {
            this.a = actual;
            this.b = itemTimeoutIndicator;
        }

        public void a(deb<?> firstTimeoutIndicator) {
            if (firstTimeoutIndicator != null) {
                a aVar = new a(0L, this);
                if (this.c.replace(aVar)) {
                    firstTimeoutIndicator.subscribe(aVar);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.d);
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.d.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.c.dispose();
                this.a.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                dxd.onError(t);
            } else {
                this.c.dispose();
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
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
                        deb<?> debVarApply = this.b.apply(t);
                        Objects.requireNonNull(debVarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        deb<?> debVar = debVarApply;
                        a aVar = new a(j2, this);
                        if (this.c.replace(aVar)) {
                            debVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.d.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        this.a.onError(th);
                    }
                }
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.d, d);
        }

        @Override // pfb.d
        public void onTimeout(long idx) {
            if (compareAndSet(idx, Long.MAX_VALUE)) {
                c94.dispose(this.d);
                this.a.onError(new TimeoutException());
            }
        }

        @Override // nfb.d
        public void onTimeoutError(long idx, Throwable ex) {
            if (!compareAndSet(idx, Long.MAX_VALUE)) {
                dxd.onError(ex);
            } else {
                c94.dispose(this.d);
                this.a.onError(ex);
            }
        }
    }

    public interface d extends pfb.d {
        void onTimeoutError(long idx, Throwable ex);
    }

    public nfb(c4b<T> source, deb<U> firstTimeoutIndicator, im6<? super T, ? extends deb<V>> itemTimeoutIndicator, deb<? extends T> other) {
        super(source);
        this.b = firstTimeoutIndicator;
        this.c = itemTimeoutIndicator;
        this.d = other;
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
    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> wgbVar) {
        if (this.d == null) {
            c cVar = new c(wgbVar, this.c);
            wgbVar.onSubscribe(cVar);
            cVar.a(this.b);
            this.a.subscribe(cVar);
            return;
        }
        b bVar = new b(wgbVar, this.c, this.d);
        wgbVar.onSubscribe(bVar);
        bVar.a(this.b);
        this.a.subscribe(bVar);
    }
}
