package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j56 extends vw5<Integer> {
    public final int b;
    public final int c;

    public static abstract class a extends zt0<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final int a;
        public int b;
        public volatile boolean c;

        public a(int index, int end) {
            this.b = index;
            this.a = end;
        }

        public abstract void a();

        public abstract void b(long r);

        @Override // defpackage.vof
        public final void cancel() {
            this.c = true;
        }

        @Override // defpackage.exe
        public final void clear() {
            this.b = this.a;
        }

        @Override // defpackage.exe
        public final boolean isEmpty() {
            return this.b == this.a;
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

        @Override // defpackage.exe
        @h1b
        public final Integer poll() {
            int i = this.b;
            if (i == this.a) {
                return null;
            }
            this.b = i + 1;
            return Integer.valueOf(i);
        }
    }

    public static final class b extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final cq2<? super Integer> d;

        public b(cq2<? super Integer> actual, int index, int end) {
            super(index, end);
            this.d = actual;
        }

        @Override // j56.a
        public void a() {
            int i = this.a;
            cq2<? super Integer> cq2Var = this.d;
            for (int i2 = this.b; i2 != i; i2++) {
                if (this.c) {
                    return;
                }
                cq2Var.tryOnNext(Integer.valueOf(i2));
            }
            if (this.c) {
                return;
            }
            cq2Var.onComplete();
        }

        @Override // j56.a
        public void b(long r) {
            int i = this.a;
            int i2 = this.b;
            cq2<? super Integer> cq2Var = this.d;
            do {
                long j = 0;
                while (true) {
                    if (j == r || i2 == i) {
                        if (i2 == i) {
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
                        if (cq2Var.tryOnNext(Integer.valueOf(i2))) {
                            j++;
                        }
                        i2++;
                    }
                }
                this.b = i2;
                r = addAndGet(-j);
            } while (r != 0);
        }
    }

    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super Integer> d;

        public c(oof<? super Integer> actual, int index, int end) {
            super(index, end);
            this.d = actual;
        }

        @Override // j56.a
        public void a() {
            int i = this.a;
            oof<? super Integer> oofVar = this.d;
            for (int i2 = this.b; i2 != i; i2++) {
                if (this.c) {
                    return;
                }
                oofVar.onNext(Integer.valueOf(i2));
            }
            if (this.c) {
                return;
            }
            oofVar.onComplete();
        }

        @Override // j56.a
        public void b(long r) {
            int i = this.a;
            int i2 = this.b;
            oof<? super Integer> oofVar = this.d;
            do {
                long j = 0;
                while (true) {
                    if (j == r || i2 == i) {
                        if (i2 == i) {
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
                        oofVar.onNext(Integer.valueOf(i2));
                        j++;
                        i2++;
                    }
                }
                this.b = i2;
                r = addAndGet(-j);
            } while (r != 0);
        }
    }

    public j56(int start, int count) {
        this.b = start;
        this.c = start + count;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Integer> s) {
        if (s instanceof cq2) {
            s.onSubscribe(new b((cq2) s, this.b, this.c));
        } else {
            s.onSubscribe(new c(s, this.b, this.c));
        }
    }
}
