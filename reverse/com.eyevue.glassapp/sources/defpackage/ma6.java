package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ma6<T, U, V> extends m1<T, V> {
    public final Iterable<U> c;
    public final ez0<? super T, ? super U, ? extends V> d;

    public static final class a<T, U, V> implements u76<T>, vof {
        public final oof<? super V> a;
        public final Iterator<U> b;
        public final ez0<? super T, ? super U, ? extends V> c;
        public vof d;
        public boolean e;

        public a(oof<? super V> actual, Iterator<U> iterator, ez0<? super T, ? super U, ? extends V> zipper) {
            this.a = actual;
            this.b = iterator;
            this.c = zipper;
        }

        public void a(Throwable e) {
            fz4.throwIfFatal(e);
            this.e = true;
            this.d.cancel();
            this.a.onError(e);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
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
                        this.d.cancel();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        a(th);
                    }
                } catch (Throwable th2) {
                    a(th2);
                }
            } catch (Throwable th3) {
                a(th3);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }
    }

    public ma6(vw5<T> source, Iterable<U> other, ez0<? super T, ? super U, ? extends V> zipper) {
        super(source);
        this.c = other;
        this.d = zipper;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super V> t) {
        try {
            Iterator<U> it = this.c.iterator();
            Objects.requireNonNull(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (it2.hasNext()) {
                    this.b.subscribe((u76) new a(t, it2, this.d));
                } else {
                    os4.complete(t);
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                os4.error(th, t);
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            os4.error(th2, t);
        }
    }
}
