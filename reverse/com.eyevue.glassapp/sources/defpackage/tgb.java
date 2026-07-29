package defpackage;

import io.reactivex.Observable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class tgb<T, U, V> extends Observable<V> {
    public final Observable<? extends T> a;
    public final Iterable<U> b;
    public final fz0<? super T, ? super U, ? extends V> c;

    public static final class a<T, U, V> implements vgb<T>, p84 {
        public final vgb<? super V> a;
        public final Iterator<U> b;
        public final fz0<? super T, ? super U, ? extends V> c;
        public p84 d;
        public boolean e;

        public a(vgb<? super V> vgbVar, Iterator<U> it, fz0<? super T, ? super U, ? extends V> fz0Var) {
            this.a = vgbVar;
            this.b = it;
            this.c = fz0Var;
        }

        public void a(Throwable th) {
            this.e = true;
            this.d.dispose();
            this.a.onError(th);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                try {
                    this.a.onNext(d3b.requireNonNull(this.c.apply(t, d3b.requireNonNull(this.b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.b.hasNext()) {
                            return;
                        }
                        this.e = true;
                        this.d.dispose();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        a(th);
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    a(th2);
                }
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                a(th3);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.d, p84Var)) {
                this.d = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public tgb(Observable<? extends T> observable, Iterable<U> iterable, fz0<? super T, ? super U, ? extends V> fz0Var) {
        this.a = observable;
        this.b = iterable;
        this.c = fz0Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super V> vgbVar) {
        try {
            Iterator it = (Iterator) d3b.requireNonNull(this.b.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.a.subscribe(new a(vgbVar, it, this.c));
                } else {
                    vr4.complete(vgbVar);
                }
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                vr4.error(th, vgbVar);
            }
        } catch (Throwable th2) {
            ez4.throwIfFatal(th2);
            vr4.error(th2, vgbVar);
        }
    }
}
