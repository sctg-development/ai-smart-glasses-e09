package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class s16<T> extends vw5<T> {
    public final T[] b;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        public final cq2<? super T> d;

        public a(cq2<? super T> actual, T[] array) {
            super(array);
            this.d = actual;
        }

        @Override // s16.c
        public void a() {
            T[] tArr = this.a;
            int length = tArr.length;
            cq2<? super T> cq2Var = this.d;
            for (int i = this.b; i != length; i++) {
                if (this.c) {
                    return;
                }
                T t = tArr[i];
                if (t == null) {
                    cq2Var.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                cq2Var.tryOnNext(t);
            }
            if (this.c) {
                return;
            }
            cq2Var.onComplete();
        }

        @Override // s16.c
        public void b(long r) {
            T[] tArr = this.a;
            int length = tArr.length;
            int i = this.b;
            cq2<? super T> cq2Var = this.d;
            do {
                long j = 0;
                while (true) {
                    if (j == r || i == length) {
                        if (i == length) {
                            if (this.c) {
                                return;
                            }
                            cq2Var.onComplete();
                            return;
                        } else {
                            r = get();
                            if (j == r) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        T t = tArr[i];
                        if (t == null) {
                            cq2Var.onError(new NullPointerException("The element at index " + i + " is null"));
                            return;
                        }
                        if (cq2Var.tryOnNext(t)) {
                            j++;
                        }
                        i++;
                    }
                }
                this.b = i;
                r = addAndGet(-j);
            } while (r != 0);
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super T> d;

        public b(oof<? super T> actual, T[] array) {
            super(array);
            this.d = actual;
        }

        @Override // s16.c
        public void a() {
            T[] tArr = this.a;
            int length = tArr.length;
            oof<? super T> oofVar = this.d;
            for (int i = this.b; i != length; i++) {
                if (this.c) {
                    return;
                }
                T t = tArr[i];
                if (t == null) {
                    oofVar.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                oofVar.onNext(t);
            }
            if (this.c) {
                return;
            }
            oofVar.onComplete();
        }

        @Override // s16.c
        public void b(long r) {
            T[] tArr = this.a;
            int length = tArr.length;
            int i = this.b;
            oof<? super T> oofVar = this.d;
            do {
                long j = 0;
                while (true) {
                    if (j == r || i == length) {
                        if (i == length) {
                            if (this.c) {
                                return;
                            }
                            oofVar.onComplete();
                            return;
                        } else {
                            r = get();
                            if (j == r) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        T t = tArr[i];
                        if (t == null) {
                            oofVar.onError(new NullPointerException("The element at index " + i + " is null"));
                            return;
                        }
                        oofVar.onNext(t);
                        j++;
                        i++;
                    }
                }
                this.b = i;
                r = addAndGet(-j);
            } while (r != 0);
        }
    }

    public static abstract class c<T> extends zt0<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final T[] a;
        public int b;
        public volatile boolean c;

        public c(T[] array) {
            this.a = array;
        }

        public abstract void a();

        public abstract void b(long r);

        @Override // defpackage.vof
        public final void cancel() {
            this.c = true;
        }

        @Override // defpackage.exe
        public final void clear() {
            this.b = this.a.length;
        }

        @Override // defpackage.exe
        public final boolean isEmpty() {
            return this.b == this.a.length;
        }

        @Override // defpackage.exe
        @h1b
        public final T poll() {
            int i = this.b;
            T[] tArr = this.a;
            if (i == tArr.length) {
                return null;
            }
            this.b = i + 1;
            T t = tArr[i];
            Objects.requireNonNull(t, "array element is null");
            return t;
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

    public s16(T[] array) {
        this.b = array;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (s instanceof cq2) {
            s.onSubscribe(new a((cq2) s, this.b));
        } else {
            s.onSubscribe(new b(s, this.b));
        }
    }
}
