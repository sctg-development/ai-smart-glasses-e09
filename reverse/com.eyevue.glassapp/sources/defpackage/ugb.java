package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ugb<T, U, V> extends c4b<V> {
    public final c4b<? extends T> a;
    public final Iterable<U> b;
    public final ez0<? super T, ? super U, ? extends V> c;

    public static final class a<T, U, V> implements wgb<T>, o84 {
        public final wgb<? super V> a;
        public final Iterator<U> b;
        public final ez0<? super T, ? super U, ? extends V> c;
        public o84 d;
        public boolean e;

        public a(wgb<? super V> actual, Iterator<U> iterator, ez0<? super T, ? super U, ? extends V> zipper) {
            this.a = actual;
            this.b = iterator;
            this.c = zipper;
        }

        public void a(Throwable e) {
            this.e = true;
            this.d.dispose();
            this.a.onError(e);
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                U next = this.b.next();
                Objects.requireNonNull(next, "The iterator returned a null value");
                try {
                    V vApply = this.c.apply(t, next);
                    Objects.requireNonNull(vApply, "The zipper function returned a null value");
                    this.a.onNext(vApply);
                    try {
                        if (this.b.hasNext()) {
                            return;
                        }
                        this.e = true;
                        this.d.dispose();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        a(th);
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    a(th2);
                }
            } catch (Throwable th3) {
                fz4.throwIfFatal(th3);
                a(th3);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public ugb(c4b<? extends T> source, Iterable<U> other, ez0<? super T, ? super U, ? extends V> zipper) {
        this.a = source;
        this.b = other;
        this.c = zipper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super V> t) {
        try {
            Iterator<U> it = this.b.iterator();
            Objects.requireNonNull(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (it2.hasNext()) {
                    this.a.subscribe(new a(t, it2, this.c));
                } else {
                    ur4.complete(t);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, t);
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            ur4.error(th2, t);
        }
    }
}
