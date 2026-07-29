package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class lx5<T, C extends Collection<? super T>> extends n1<T, C> {
    public final int c;
    public final int d;
    public final Callable<C> e;

    public static final class a<T, C extends Collection<? super T>> implements v76<T>, vof {
        public final oof<? super C> a;
        public final Callable<C> b;
        public final int c;
        public C d;
        public vof e;
        public boolean f;
        public int m;

        public a(oof<? super C> oofVar, int i, Callable<C> callable) {
            this.a = oofVar;
            this.c = i;
            this.b = callable;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.e.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            C c = this.d;
            if (c != null && !c.isEmpty()) {
                this.a.onNext(c);
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
            } else {
                this.f = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            C c = this.d;
            if (c == null) {
                try {
                    c = (C) d3b.requireNonNull(this.b.call(), "The bufferSupplier returned a null buffer");
                    this.d = c;
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            c.add(t);
            int i = this.m + 1;
            if (i != this.c) {
                this.m = i;
                return;
            }
            this.m = 0;
            this.d = null;
            this.a.onNext(c);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.e, vofVar)) {
                this.e = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                this.e.request(xm0.multiplyCap(j, this.c));
            }
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicLong implements v76<T>, vof, l91 {
        private static final long serialVersionUID = -7370244972039324525L;
        public boolean C;
        public int F;
        public volatile boolean H;
        public long L;
        public final oof<? super C> a;
        public final Callable<C> b;
        public final int c;
        public final int d;
        public vof m;
        public final AtomicBoolean f = new AtomicBoolean();
        public final ArrayDeque<C> e = new ArrayDeque<>();

        public b(oof<? super C> oofVar, int i, int i2, Callable<C> callable) {
            this.a = oofVar;
            this.c = i;
            this.d = i2;
            this.b = callable;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            this.m.cancel();
        }

        @Override // defpackage.l91
        public boolean getAsBoolean() {
            return this.H;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            long j = this.L;
            if (j != 0) {
                xm0.produced(this, j);
            }
            o4d.postComplete(this.a, this.e, this, this);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.C) {
                exd.onError(th);
                return;
            }
            this.C = true;
            this.e.clear();
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            ArrayDeque<C> arrayDeque = this.e;
            int i = this.F;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    arrayDeque.offer((C) ((Collection) d3b.requireNonNull(this.b.call(), "The bufferSupplier returned a null buffer")));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            C cPeek = arrayDeque.peek();
            if (cPeek != null && cPeek.size() + 1 == this.c) {
                arrayDeque.poll();
                cPeek.add(t);
                this.L++;
                this.a.onNext(cPeek);
            }
            Iterator<C> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().add(t);
            }
            if (i2 == this.d) {
                i2 = 0;
            }
            this.F = i2;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.m, vofVar)) {
                this.m = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (!cpf.validate(j) || o4d.postCompleteRequest(j, this.a, this.e, this, this)) {
                return;
            }
            if (this.f.get() || !this.f.compareAndSet(false, true)) {
                this.m.request(xm0.multiplyCap(this.d, j));
            } else {
                this.m.request(xm0.addCap(this.c, xm0.multiplyCap(this.d, j - 1)));
            }
        }
    }

    public static final class c<T, C extends Collection<? super T>> extends AtomicInteger implements v76<T>, vof {
        private static final long serialVersionUID = -5616169793639412593L;
        public int C;
        public final oof<? super C> a;
        public final Callable<C> b;
        public final int c;
        public final int d;
        public C e;
        public vof f;
        public boolean m;

        public c(oof<? super C> oofVar, int i, int i2, Callable<C> callable) {
            this.a = oofVar;
            this.c = i;
            this.d = i2;
            this.b = callable;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.f.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            C c = this.e;
            this.e = null;
            if (c != null) {
                this.a.onNext(c);
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.m) {
                exd.onError(th);
                return;
            }
            this.m = true;
            this.e = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            C c = this.e;
            int i = this.C;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    c = (C) d3b.requireNonNull(this.b.call(), "The bufferSupplier returned a null buffer");
                    this.e = c;
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            if (c != null) {
                c.add(t);
                if (c.size() == this.c) {
                    this.e = null;
                    this.a.onNext(c);
                }
            }
            if (i2 == this.d) {
                i2 = 0;
            }
            this.C = i2;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                if (get() != 0 || !compareAndSet(0, 1)) {
                    this.f.request(xm0.multiplyCap(this.d, j));
                    return;
                }
                this.f.request(xm0.addCap(xm0.multiplyCap(j, this.c), xm0.multiplyCap(this.d - this.c, j - 1)));
            }
        }
    }

    public lx5(ww5<T> ww5Var, int i, int i2, Callable<C> callable) {
        super(ww5Var);
        this.c = i;
        this.d = i2;
        this.e = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super C> oofVar) {
        int i = this.c;
        int i2 = this.d;
        if (i == i2) {
            this.b.subscribe((v76) new a(oofVar, i, this.e));
        } else if (i2 > i) {
            this.b.subscribe((v76) new c(oofVar, this.c, this.d, this.e));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c, this.d, this.e));
        }
    }
}
