package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class d9b<T> extends c4b<T> {
    public final Stream<T> a;

    public static final class a<T> implements j4d<T> {
        public final wgb<? super T> a;
        public Iterator<T> b;
        public AutoCloseable c;
        public volatile boolean d;
        public boolean e;
        public boolean f;

        public a(wgb<? super T> downstream, Iterator<T> iterator, AutoCloseable closeable) {
            this.a = downstream;
            this.b = iterator;
            this.c = closeable;
        }

        @Override // defpackage.exe
        public void clear() {
            this.b = null;
            AutoCloseable autoCloseable = this.c;
            this.c = null;
            if (autoCloseable != null) {
                d9b.a(autoCloseable);
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d = true;
            run();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d;
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            Iterator<T> it = this.b;
            if (it == null) {
                return true;
            }
            if (!this.e || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // defpackage.exe
        public boolean offer(@iya T value) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.exe
        @h1b
        public T poll() {
            Iterator<T> it = this.b;
            if (it == null) {
                return null;
            }
            if (!this.e) {
                this.e = true;
            } else if (!it.hasNext()) {
                clear();
                return null;
            }
            T next = this.b.next();
            Objects.requireNonNull(next, "The Stream's Iterator.next() returned a null value");
            return next;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
                return 0;
            }
            this.f = true;
            return 1;
        }

        public void run() {
            if (this.f) {
                return;
            }
            Iterator<T> it = this.b;
            wgb<? super T> wgbVar = this.a;
            while (!this.d) {
                try {
                    T next = it.next();
                    Objects.requireNonNull(next, "The Stream's Iterator.next returned a null value");
                    if (!this.d) {
                        wgbVar.onNext(next);
                        if (!this.d) {
                            try {
                                if (!it.hasNext()) {
                                    wgbVar.onComplete();
                                    this.d = true;
                                }
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                wgbVar.onError(th);
                                this.d = true;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    wgbVar.onError(th2);
                    this.d = true;
                }
            }
            clear();
        }

        @Override // defpackage.exe
        public boolean offer(@iya T v1, @iya T v2) {
            throw new UnsupportedOperationException();
        }
    }

    public d9b(Stream<T> stream) {
        this.a = stream;
    }

    public static void a(AutoCloseable c) {
        try {
            c.close();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    public static <T> void subscribeStream(wgb<? super T> observer, Stream<T> stream) {
        try {
            Iterator<T> it = stream.iterator();
            if (!it.hasNext()) {
                ur4.complete(observer);
                a(stream);
            } else {
                a aVar = new a(observer, it, stream);
                observer.onSubscribe(aVar);
                aVar.run();
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
            a(stream);
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        subscribeStream(observer, this.a);
    }
}
