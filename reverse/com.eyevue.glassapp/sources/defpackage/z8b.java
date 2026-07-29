package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class z8b<T> extends c4b<T> {
    public final Iterable<? extends T> a;

    public static final class a<T> extends xt0<T> {
        public final wgb<? super T> a;
        public final Iterator<? extends T> b;
        public volatile boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        public a(wgb<? super T> actual, Iterator<? extends T> it) {
            this.a = actual;
            this.b = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    T next = this.b.next();
                    Objects.requireNonNull(next, "The iterator returned a null value");
                    this.a.onNext(next);
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.b.hasNext()) {
                            if (isDisposed()) {
                                return;
                            }
                            this.a.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.a.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    this.a.onError(th2);
                    return;
                }
            }
        }

        @Override // defpackage.exe
        public void clear() {
            this.e = true;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.e;
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            if (this.e) {
                return null;
            }
            if (!this.f) {
                this.f = true;
            } else if (!this.b.hasNext()) {
                this.e = true;
                return null;
            }
            T next = this.b.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            return next;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }
    }

    public z8b(Iterable<? extends T> source) {
        this.a = source;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            Iterator<? extends T> it = this.a.iterator();
            try {
                if (!it.hasNext()) {
                    ur4.complete(observer);
                    return;
                }
                a aVar = new a(observer, it);
                observer.onSubscribe(aVar);
                if (aVar.d) {
                    return;
                }
                aVar.a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
            }
        } catch (Throwable th2) {
            fz4.throwIfFatal(th2);
            ur4.error(th2, observer);
        }
    }
}
