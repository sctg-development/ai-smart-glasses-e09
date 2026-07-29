package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class z16<T> extends ww5<T> {
    public final Iterable<? extends T> b;

    public static abstract class a<T> extends au0<T> {
        private static final long serialVersionUID = -2252972430506210021L;
        public Iterator<? extends T> a;
        public volatile boolean b;
        public boolean c;

        public a(Iterator<? extends T> it) {
            this.a = it;
        }

        public abstract void a();

        public abstract void b(long j);

        @Override // defpackage.vof
        public final void cancel() {
            this.b = true;
        }

        @Override // defpackage.fxe
        public final void clear() {
            this.a = null;
        }

        @Override // defpackage.fxe
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.a;
            return it == null || !it.hasNext();
        }

        @Override // defpackage.fxe
        @g1b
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
            return (T) d3b.requireNonNull(this.a.next(), "Iterator.next() returned a null value");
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

    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;
        public final dq2<? super T> d;

        public b(dq2<? super T> dq2Var, Iterator<? extends T> it) {
            super(it);
            this.d = dq2Var;
        }

        @Override // z16.a
        public void a() {
            Iterator<? extends T> it = this.a;
            dq2<? super T> dq2Var = this.d;
            while (!this.b) {
                try {
                    T next = it.next();
                    if (this.b) {
                        return;
                    }
                    if (next == null) {
                        dq2Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    dq2Var.tryOnNext(next);
                    if (this.b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.b) {
                                return;
                            }
                            dq2Var.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        dq2Var.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    dq2Var.onError(th2);
                    return;
                }
            }
        }

        @Override // z16.a
        public void b(long j) {
            Iterator<? extends T> it = this.a;
            dq2<? super T> dq2Var = this.d;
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
                                dq2Var.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zTryOnNext = dq2Var.tryOnNext(next);
                            if (this.b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.b) {
                                        return;
                                    }
                                    dq2Var.onComplete();
                                    return;
                                } else if (zTryOnNext) {
                                    j2++;
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                dq2Var.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            dq2Var.onError(th2);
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

        public c(oof<? super T> oofVar, Iterator<? extends T> it) {
            super(it);
            this.d = oofVar;
        }

        @Override // z16.a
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
                        ez4.throwIfFatal(th);
                        oofVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    oofVar.onError(th2);
                    return;
                }
            }
        }

        @Override // z16.a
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
                                ez4.throwIfFatal(th);
                                oofVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            oofVar.onError(th2);
                            return;
                        }
                    }
                }
                j = addAndGet(-j2);
            } while (j != 0);
        }
    }

    public z16(Iterable<? extends T> iterable) {
        this.b = iterable;
    }

    public static <T> void subscribe(oof<? super T> oofVar, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                ps4.complete(oofVar);
            } else if (oofVar instanceof dq2) {
                oofVar.onSubscribe(new b((dq2) oofVar, it));
            } else {
                oofVar.onSubscribe(new c(oofVar, it));
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            subscribe(oofVar, this.b.iterator());
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
