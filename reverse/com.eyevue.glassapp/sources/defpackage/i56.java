package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class i56 extends ww5<Integer> {
    public final int b;
    public final int c;

    public static abstract class a extends au0<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final int a;
        public int b;
        public volatile boolean c;

        public a(int i, int i2) {
            this.b = i;
            this.a = i2;
        }

        public abstract void a();

        public abstract void b(long j);

        @Override // defpackage.vof
        public final void cancel() {
            this.c = true;
        }

        @Override // defpackage.fxe
        public final void clear() {
            this.b = this.a;
        }

        @Override // defpackage.fxe
        public final boolean isEmpty() {
            return this.b == this.a;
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

        @Override // defpackage.fxe
        @g1b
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
        public final dq2<? super Integer> d;

        public b(dq2<? super Integer> dq2Var, int i, int i2) {
            super(i, i2);
            this.d = dq2Var;
        }

        @Override // i56.a
        public void a() {
            int i = this.a;
            dq2<? super Integer> dq2Var = this.d;
            for (int i2 = this.b; i2 != i; i2++) {
                if (this.c) {
                    return;
                }
                dq2Var.tryOnNext(Integer.valueOf(i2));
            }
            if (this.c) {
                return;
            }
            dq2Var.onComplete();
        }

        @Override // i56.a
        public void b(long j) {
            int i = this.a;
            int i2 = this.b;
            dq2<? super Integer> dq2Var = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j || i2 == i) {
                        if (i2 == i) {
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
                        if (dq2Var.tryOnNext(Integer.valueOf(i2))) {
                            j2++;
                        }
                        i2++;
                    }
                }
                this.b = i2;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super Integer> d;

        public c(oof<? super Integer> oofVar, int i, int i2) {
            super(i, i2);
            this.d = oofVar;
        }

        @Override // i56.a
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

        @Override // i56.a
        public void b(long j) {
            int i = this.a;
            int i2 = this.b;
            oof<? super Integer> oofVar = this.d;
            do {
                long j2 = 0;
                while (true) {
                    if (j2 == j || i2 == i) {
                        if (i2 == i) {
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
                        oofVar.onNext(Integer.valueOf(i2));
                        j2++;
                        i2++;
                    }
                }
                this.b = i2;
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public i56(int i, int i2) {
        this.b = i;
        this.c = i + i2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Integer> oofVar) {
        if (oofVar instanceof dq2) {
            oofVar.onSubscribe(new b((dq2) oofVar, this.b, this.c));
        } else {
            oofVar.onSubscribe(new c(oofVar, this.b, this.c));
        }
    }
}
