package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class k56 extends ww5<Long> {
    public final long b;
    public final long c;

    public static abstract class a extends au0<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final long a;
        public long b;
        public volatile boolean c;

        public a(long j, long j2) {
            this.b = j;
            this.a = j2;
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
        public final Long poll() {
            long j = this.b;
            if (j == this.a) {
                return null;
            }
            this.b = 1 + j;
            return Long.valueOf(j);
        }
    }

    public static final class b extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final dq2<? super Long> d;

        public b(dq2<? super Long> dq2Var, long j, long j2) {
            super(j, j2);
            this.d = dq2Var;
        }

        @Override // k56.a
        public void a() {
            long j = this.a;
            dq2<? super Long> dq2Var = this.d;
            for (long j2 = this.b; j2 != j; j2++) {
                if (this.c) {
                    return;
                }
                dq2Var.tryOnNext(Long.valueOf(j2));
            }
            if (this.c) {
                return;
            }
            dq2Var.onComplete();
        }

        @Override // k56.a
        public void b(long j) {
            long j2 = this.a;
            long j3 = this.b;
            dq2<? super Long> dq2Var = this.d;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j || j3 == j2) {
                        if (j3 == j2) {
                            if (this.c) {
                                return;
                            }
                            dq2Var.onComplete();
                            return;
                        } else {
                            j = get();
                            if (j4 == j) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        if (dq2Var.tryOnNext(Long.valueOf(j3))) {
                            j4++;
                        }
                        j3++;
                    }
                }
                this.b = j3;
                j = addAndGet(-j4);
            } while (j != 0);
        }
    }

    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super Long> d;

        public c(oof<? super Long> oofVar, long j, long j2) {
            super(j, j2);
            this.d = oofVar;
        }

        @Override // k56.a
        public void a() {
            long j = this.a;
            oof<? super Long> oofVar = this.d;
            for (long j2 = this.b; j2 != j; j2++) {
                if (this.c) {
                    return;
                }
                oofVar.onNext(Long.valueOf(j2));
            }
            if (this.c) {
                return;
            }
            oofVar.onComplete();
        }

        @Override // k56.a
        public void b(long j) {
            long j2 = this.a;
            long j3 = this.b;
            oof<? super Long> oofVar = this.d;
            do {
                long j4 = 0;
                while (true) {
                    if (j4 == j || j3 == j2) {
                        if (j3 == j2) {
                            if (this.c) {
                                return;
                            }
                            oofVar.onComplete();
                            return;
                        } else {
                            j = get();
                            if (j4 == j) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        oofVar.onNext(Long.valueOf(j3));
                        j4++;
                        j3++;
                    }
                }
                this.b = j3;
                j = addAndGet(-j4);
            } while (j != 0);
        }
    }

    public k56(long j, long j2) {
        this.b = j;
        this.c = j + j2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super Long> oofVar) {
        if (oofVar instanceof dq2) {
            oofVar.onSubscribe(new b((dq2) oofVar, this.b, this.c));
        } else {
            oofVar.onSubscribe(new c(oofVar, this.b, this.c));
        }
    }
}
