package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes6.dex */
public final class g26<T> extends vw5<T> {
    public final Stream<T> b;

    public static abstract class a<T> extends AtomicLong implements r5d<T> {
        private static final long serialVersionUID = -9082954702547571853L;
        public Iterator<T> a;
        public AutoCloseable b;
        public volatile boolean c;
        public boolean d;

        public a(Iterator<T> iterator, AutoCloseable closeable) {
            this.a = iterator;
            this.b = closeable;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c = true;
            request(1L);
        }

        @Override // defpackage.exe
        public void clear() {
            this.a = null;
            AutoCloseable autoCloseable = this.b;
            this.b = null;
            if (autoCloseable != null) {
                g26.b(autoCloseable);
            }
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            Iterator<T> it = this.a;
            if (it == null) {
                return true;
            }
            if (!this.d || it.hasNext()) {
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
            Iterator<T> it = this.a;
            if (it == null) {
                return null;
            }
            if (!this.d) {
                this.d = true;
            } else if (!it.hasNext()) {
                clear();
                return null;
            }
            T next = this.a.next();
            Objects.requireNonNull(next, "The Stream's Iterator.next() returned a null value");
            return next;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n) && wm0.add(this, n) == 0) {
                run(n);
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            if ((mode & 1) == 0) {
                return 0;
            }
            lazySet(Long.MAX_VALUE);
            return 1;
        }

        public abstract void run(long n);

        @Override // defpackage.exe
        public boolean offer(@iya T v1, @iya T v2) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = -9082954702547571853L;
        public final cq2<? super T> e;

        public b(cq2<? super T> downstream, Iterator<T> iterator, AutoCloseable closeable) {
            super(iterator, closeable);
            this.e = downstream;
        }

        @Override // g26.a
        public void run(long n) {
            Iterator<T> it = this.a;
            cq2<? super T> cq2Var = this.e;
            long j = 0;
            while (!this.c) {
                try {
                    T next = it.next();
                    Objects.requireNonNull(next, "The Stream's Iterator returned a null value");
                    if (cq2Var.tryOnNext(next)) {
                        j++;
                    }
                    if (this.c) {
                        continue;
                    } else {
                        try {
                            if (!it.hasNext()) {
                                cq2Var.onComplete();
                                this.c = true;
                            } else if (j != n) {
                                continue;
                            } else {
                                n = get();
                                if (j != n) {
                                    continue;
                                } else if (compareAndSet(n, 0L)) {
                                    return;
                                } else {
                                    n = get();
                                }
                            }
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            cq2Var.onError(th);
                            this.c = true;
                        }
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    cq2Var.onError(th2);
                    this.c = true;
                }
            }
            clear();
        }
    }

    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -9082954702547571853L;
        public final oof<? super T> e;

        public c(oof<? super T> downstream, Iterator<T> iterator, AutoCloseable closeable) {
            super(iterator, closeable);
            this.e = downstream;
        }

        @Override // g26.a
        public void run(long n) {
            Iterator<T> it = this.a;
            oof<? super T> oofVar = this.e;
            long j = 0;
            while (!this.c) {
                try {
                    T next = it.next();
                    Objects.requireNonNull(next, "The Stream's Iterator returned a null value");
                    oofVar.onNext(next);
                    if (this.c) {
                        continue;
                    } else {
                        try {
                            if (it.hasNext()) {
                                j++;
                                if (j != n) {
                                    continue;
                                } else {
                                    n = get();
                                    if (j != n) {
                                        continue;
                                    } else if (compareAndSet(n, 0L)) {
                                        return;
                                    } else {
                                        n = get();
                                    }
                                }
                            } else {
                                oofVar.onComplete();
                                this.c = true;
                            }
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            oofVar.onError(th);
                            this.c = true;
                        }
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    oofVar.onError(th2);
                    this.c = true;
                }
            }
            clear();
        }
    }

    public g26(Stream<T> stream) {
        this.b = stream;
    }

    public static void b(AutoCloseable c2) {
        try {
            c2.close();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    public static <T> void subscribeStream(oof<? super T> s, Stream<T> stream) {
        try {
            Iterator<T> it = stream.iterator();
            if (!it.hasNext()) {
                os4.complete(s);
                b(stream);
            } else if (s instanceof cq2) {
                s.onSubscribe(new b((cq2) s, it, stream));
            } else {
                s.onSubscribe(new c(s, it, stream));
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
            b(stream);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        subscribeStream(s, this.b);
    }
}
