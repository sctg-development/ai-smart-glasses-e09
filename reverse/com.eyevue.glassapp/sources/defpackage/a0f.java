package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class a0f<T, R> extends c4b<R> {
    public final n2f<T> a;
    public final im6<? super T, ? extends Iterable<? extends R>> b;

    public static final class a<T, R> extends nt0<R> implements l1f<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        public final wgb<? super R> a;
        public final im6<? super T, ? extends Iterable<? extends R>> b;
        public o84 c;
        public volatile Iterator<? extends R> d;
        public volatile boolean e;
        public boolean f;

        public a(wgb<? super R> actual, im6<? super T, ? extends Iterable<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.exe
        public void clear() {
            this.d = null;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e = true;
            this.c.dispose();
            this.c = c94.DISPOSED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d == null;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.c = c94.DISPOSED;
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            wgb<? super R> wgbVar = this.a;
            try {
                Iterator<? extends R> it = this.b.apply(t).iterator();
                if (!it.hasNext()) {
                    wgbVar.onComplete();
                    return;
                }
                if (this.f) {
                    this.d = it;
                    wgbVar.onNext(null);
                    wgbVar.onComplete();
                    return;
                }
                while (!this.e) {
                    try {
                        wgbVar.onNext(it.next());
                        if (this.e) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                wgbVar.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            wgbVar.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        wgbVar.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                fz4.throwIfFatal(th3);
                this.a.onError(th3);
            }
        }

        @Override // defpackage.exe
        @h1b
        public R poll() {
            Iterator<? extends R> it = this.d;
            if (it == null) {
                return null;
            }
            R next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.d = null;
            }
            return next;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 2) == 0) {
                return 0;
            }
            this.f = true;
            return 2;
        }
    }

    public a0f(n2f<T> source, im6<? super T, ? extends Iterable<? extends R>> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
