package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class a26<T> extends vw5<T> {
    public final Iterable<? extends T> b;

    public static abstract class a<T> extends zt0<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        public Iterator<? extends T> a;
        public volatile boolean b;
        public boolean c;

        public a(Iterator<? extends T> it) {
            this.a = it;
        }

        public abstract void a();

        public abstract void b(long r);

        @Override // defpackage.vof
        public final void cancel() {
            this.b = true;
        }

        @Override // defpackage.exe
        public final void clear() {
            this.a = null;
        }

        @Override // defpackage.exe
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.a;
            if (it == null) {
                return true;
            }
            if (!this.c || it.hasNext()) {
                return false;
            }
            clear();
            return true;
        }

        @Override // defpackage.exe
        @h1b
        public final T poll() {
            Iterator<? extends T> it = this.a;
            if (it == null) {
                return null;
            }
            if (!this.c) {
                this.c = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.a.next();
            Objects.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // defpackage.vof
        public final void request(long n) {
            if (bpf.validate(n) && wm0.add(this, n) == 0) {
                if (n == Long.MAX_VALUE) {
                    a();
                } else {
                    b(n);
                }
            }
        }

        @Override // defpackage.l5d
        public final int requestFusion(int mode) {
            return mode & 1;
        }
    }

    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        public final cq2<? super T> d;

        public b(cq2<? super T> actual, Iterator<? extends T> it) {
            super(it);
            this.d = actual;
        }

        @Override // a26.a
        public void a() {
            Iterator<? extends T> it = this.a;
            cq2<? super T> cq2Var = this.d;
            while (!this.b) {
                try {
                    T next = it.next();
                    if (this.b) {
                        return;
                    }
                    if (next == null) {
                        cq2Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    cq2Var.tryOnNext(next);
                    if (this.b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.b) {
                                return;
                            }
                            cq2Var.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        cq2Var.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    cq2Var.onError(th2);
                    return;
                }
            }
        }

        @Override // a26.a
        public void b(long j) {
            Iterator<? extends T> it = this.a;
            cq2<? super T> cq2Var = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.b) {
                                return;
                            }
                            if (next == null) {
                                cq2Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zTryOnNext = cq2Var.tryOnNext(next);
                            if (this.b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.b) {
                                        return;
                                    }
                                    cq2Var.onComplete();
                                    return;
                                } else if (zTryOnNext) {
                                    j2++;
                                }
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                cq2Var.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            cq2Var.onError(th2);
                            return;
                        }
                    }
                }
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        public final oof<? super T> d;

        public c(oof<? super T> actual, Iterator<? extends T> it) {
            super(it);
            this.d = actual;
        }

        @Override // a26.a
        public void a() {
            Iterator<? extends T> it = this.a;
            oof<? super T> oofVar = this.d;
            while (!this.b) {
                try {
                    T next = it.next();
                    if (this.b) {
                        return;
                    }
                    if (next == null) {
                        oofVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    oofVar.onNext(next);
                    if (this.b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.b) {
                                return;
                            }
                            oofVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        oofVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    oofVar.onError(th2);
                    return;
                }
            }
        }

        @Override // a26.a
        public void b(long j) {
            Iterator<? extends T> it = this.a;
            oof<? super T> oofVar = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        j = get();
                        if (j2 == j) {
                            break;
                        }
                    } else {
                        if (this.b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.b) {
                                return;
                            }
                            if (next == null) {
                                oofVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            oofVar.onNext(next);
                            if (this.b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.b) {
                                        return;
                                    }
                                    oofVar.onComplete();
                                    return;
                                }
                                j2++;
                            } catch (Throwable th) {
                                fz4.throwIfFatal(th);
                                oofVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            oofVar.onError(th2);
                            return;
                        }
                    }
                }
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public a26(Iterable<? extends T> source) {
        this.b = source;
    }

    public static <T> void subscribe(oof<? super T> s, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                os4.complete(s);
            } else if (s instanceof cq2) {
                s.onSubscribe(new b((cq2) s, it));
            } else {
                s.onSubscribe(new c(s, it));
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            subscribe(s, this.b.iterator());
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
