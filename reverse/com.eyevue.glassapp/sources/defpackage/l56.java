package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class l56 extends vw5<Long> {
    public final long b;
    public final long c;

    public static abstract class a extends zt0<Long> {
        private static final long serialVersionUID = -2252972430506210021L;
        public final long a;
        public long b;
        public volatile boolean c;

        public a(long index, long end) {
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
        public final cq2<? super Long> d;

        public b(cq2<? super Long> actual, long index, long end) {
            super(index, end);
            this.d = actual;
        }

        @Override // l56.a
        public void a() {
            long j = this.a;
            cq2<? super Long> cq2Var = this.d;
            for (long j2 = this.b; j2 != j; j2++) {
                if (this.c) {
                    return;
                }
                cq2Var.tryOnNext(Long.valueOf(j2));
            }
            if (this.c) {
                return;
            }
            cq2Var.onComplete();
        }

        @Override // l56.a
        public void b(long r) {
            long j = this.a;
            long j2 = this.b;
            cq2<? super Long> cq2Var = this.d;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == r || j2 == j) {
                        if (j2 == j) {
                            if (this.c) {
                                return;
                            }
                            cq2Var.onComplete();
                            return;
                        } else {
                            r = get();
                            if (j3 == r) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        if (cq2Var.tryOnNext(Long.valueOf(j2))) {
                            j3++;
                        }
                        j2++;
                    }
                }
                this.b = j2;
                r = addAndGet(-j3);
            } while (r != 0);
        }
    }

    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;
        public final oof<? super Long> d;

        public c(oof<? super Long> actual, long index, long end) {
            super(index, end);
            this.d = actual;
        }

        @Override // l56.a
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

        @Override // l56.a
        public void b(long r) {
            long j = this.a;
            long j2 = this.b;
            oof<? super Long> oofVar = this.d;
            do {
                long j3 = 0;
                while (true) {
                    if (j3 == r || j2 == j) {
                        if (j2 == j) {
                            if (this.c) {
                                return;
                            }
                            oofVar.onComplete();
                            return;
                        } else {
                            r = get();
                            if (j3 == r) {
                                break;
                            }
                        }
                    } else {
                        if (this.c) {
                            return;
                        }
                        oofVar.onNext(Long.valueOf(j2));
                        j3++;
                        j2++;
                    }
                }
                this.b = j2;
                r = addAndGet(-j3);
            } while (r != 0);
        }
    }

    public l56(long start, long count) {
        this.b = start;
        this.c = start + count;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super Long> s) {
        if (s instanceof cq2) {
            s.onSubscribe(new b((cq2) s, this.b, this.c));
        } else {
            s.onSubscribe(new c(s, this.b, this.c));
        }
    }
}
