package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class n6b<T, U> extends w3<T, T> {
    public final im6<? super T, ? extends deb<U>> b;

    public static final class a<T, U> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final im6<? super T, ? extends deb<U>> b;
        public o84 c;
        public final AtomicReference<o84> d = new AtomicReference<>();
        public volatile long e;
        public boolean f;

        /* JADX INFO: renamed from: n6b$a$a, reason: collision with other inner class name */
        public static final class C0555a<T, U> extends i94<U> {
            public final a<T, U> b;
            public final long c;
            public final T d;
            public boolean e;
            public final AtomicBoolean f = new AtomicBoolean();

            public C0555a(a<T, U> parent, long index, T value) {
                this.b = parent;
                this.c = index;
                this.d = value;
            }

            public void b() {
                if (this.f.compareAndSet(false, true)) {
                    this.b.a(this.c, this.d);
                }
            }

            @Override // defpackage.wgb, defpackage.yv9
            public void onComplete() {
                if (this.e) {
                    return;
                }
                this.e = true;
                b();
            }

            @Override // defpackage.wgb
            public void onError(Throwable t) {
                if (this.e) {
                    dxd.onError(t);
                } else {
                    this.e = true;
                    this.b.onError(t);
                }
            }

            @Override // defpackage.wgb
            public void onNext(U t) {
                if (this.e) {
                    return;
                }
                this.e = true;
                dispose();
                b();
            }
        }

        public a(wgb<? super T> actual, im6<? super T, ? extends deb<U>> debounceSelector) {
            this.a = actual;
            this.b = debounceSelector;
        }

        public void a(long idx, T value) {
            if (idx == this.e) {
                this.a.onNext(value);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
            c94.dispose(this.d);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            o84 o84Var = this.d.get();
            if (o84Var != c94.DISPOSED) {
                C0555a c0555a = (C0555a) o84Var;
                if (c0555a != null) {
                    c0555a.b();
                }
                c94.dispose(this.d);
                this.a.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            c94.dispose(this.d);
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e + 1;
            this.e = j;
            o84 o84Var = this.d.get();
            if (o84Var != null) {
                o84Var.dispose();
            }
            try {
                deb<U> debVarApply = this.b.apply(t);
                Objects.requireNonNull(debVarApply, "The ObservableSource supplied is null");
                deb<U> debVar = debVarApply;
                C0555a c0555a = new C0555a(this, j, t);
                if (fra.a(this.d, o84Var, c0555a)) {
                    debVar.subscribe(c0555a);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dispose();
                this.a.onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public n6b(deb<T> source, im6<? super T, ? extends deb<U>> debounceSelector) {
        super(source);
        this.b = debounceSelector;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(new oie(t), this.b));
    }
}
