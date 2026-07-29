package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class r16<T> extends ww5<T> {
    public final T[] b;

    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        public final dq2<? super T> d;

        public a(dq2<? super T> dq2Var, T[] tArr) {
            super(tArr);
            this.d = dq2Var;
        }

        @Override // r16.c
        public void a() {
            T[] tArr = this.a;
            int length = tArr.length;
            dq2<? super T> dq2Var = this.d;
            for (int i = this.b; i != length; i++) {
                if (this.c) {
                    return;
                }
                T t = tArr[i];
                if (t == null) {
                    dq2Var.onError(new NullPointerException("The element at index " + i + " is null"));
                    return;
                }
                dq2Var.tryOnNext(t);
            }
            if (this.c) {
                return;
            }
            dq2Var.onComplete();
        }

        @Override // r16.c
        public void b(long j) {
            T[] tArr = this.a;
            int length = tArr.length;
            int i = this.b;
            dq2<? super T> dq2Var = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j || i == length) {
                        if (i == length) {
                            if (this.c) {
                                return;
                            }
                            dq2Var.onComplete();
                            return;
                        } else {
                            j = get();
                            if (j2 == j) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        T t = tArr[i];
                        if (t == null) {
                            dq2Var.onError(new NullPointerException("The element at index " + i + " is null"));
                            return;
                        }
                        if (dq2Var.tryOnNext(t)) {
                            j2++;
                        }
                        i++;
                    }
                }
                this.b = i;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super T> d;

        public b(oof<? super T> oofVar, T[] tArr) {
            super(tArr);
            this.d = oofVar;
        }

        @Override // r16.c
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

        @Override // r16.c
        public void b(long j) {
            T[] tArr = this.a;
            int length = tArr.length;
            int i = this.b;
            oof<? super T> oofVar = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j || i == length) {
                        if (i == length) {
                            if (this.c) {
                                return;
                            }
                            oofVar.onComplete();
                            return;
                        } else {
                            j = get();
                            if (j2 == j) {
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
                        j2++;
                        i++;
                    }
                }
                this.b = i;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public static abstract class c<T> extends au0<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final T[] a;
        public int b;
        public volatile boolean c;

        public c(T[] tArr) {
            this.a = tArr;
        }

        public abstract void a();

        public abstract void b(long j);

        @Override // defpackage.vof
        public final void cancel() {
            this.c = true;
        }

        @Override // defpackage.fxe
        public final void clear() {
            this.b = this.a.length;
        }

        @Override // defpackage.fxe
        public final boolean isEmpty() {
            return this.b == this.a.length;
        }

        @Override // defpackage.fxe
        @g1b
        public final T poll() {
            int i = this.b;
            T[] tArr = this.a;
            if (i == tArr.length) {
                return null;
            }
            this.b = i + 1;
            return (T) d3b.requireNonNull(tArr[i], "array element is null");
        }

        @Override // defpackage.vof
        public final void request(long j) {
            if (cpf.validate(j) && xm0.add(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j);
                }
            }
        }

        @Override // defpackage.m5d
        public final int requestFusion(int i) {
            return i & 1;
        }
    }

    public r16(T[] tArr) {
        this.b = tArr;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (oofVar instanceof dq2) {
            oofVar.onSubscribe(new a((dq2) oofVar, this.b));
        } else {
            oofVar.onSubscribe(new b(oofVar, this.b));
        }
    }
}
