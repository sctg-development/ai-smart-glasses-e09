package defpackage;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class mx5<T, C extends Collection<? super T>> extends m1<T, C> {
    public final int c;
    public final int d;
    public final sqf<C> e;

    public static final class a<T, C extends Collection<? super T>> implements u76<T>, vof {
        public final oof<? super C> a;
        public final sqf<C> b;
        public final int c;
        public C d;
        public vof e;
        public boolean f;
        public int m;

        public a(oof<? super C> actual, int size, sqf<C> bufferSupplier) {
            this.a = actual;
            this.c = size;
            this.b = bufferSupplier;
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
            this.d = null;
            if (c != null) {
                this.a.onNext(c);
            }
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.f) {
                dxd.onError(t);
                return;
            }
            this.d = null;
            this.f = true;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            C c = this.d;
            if (c == null) {
                try {
                    C c2 = this.b.get();
                    Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                    c = c2;
                    this.d = c;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.e, s)) {
                this.e = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                this.e.request(wm0.multiplyCap(n, this.c));
            }
        }
    }

    public static final class b<T, C extends Collection<? super T>> extends AtomicLong implements u76<T>, vof, j91 {
        private static final long serialVersionUID = -7370244972039324525L;
        public boolean C;
        public int F;
        public volatile boolean H;
        public long L;
        public final oof<? super C> a;
        public final sqf<C> b;
        public final int c;
        public final int d;
        public vof m;
        public final AtomicBoolean f = new AtomicBoolean();
        public final ArrayDeque<C> e = new ArrayDeque<>();

        public b(oof<? super C> actual, int size, int skip, sqf<C> bufferSupplier) {
            this.a = actual;
            this.c = size;
            this.d = skip;
            this.b = bufferSupplier;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            this.m.cancel();
        }

        @Override // defpackage.j91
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
                wm0.produced(this, j);
            }
            n4d.postComplete(this.a, this.e, this, this);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.C = true;
            this.e.clear();
            this.a.onError(t);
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
                    C c = this.b.get();
                    Objects.requireNonNull(c, "The bufferSupplier returned a null buffer");
                    arrayDeque.offer(c);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection.size() + 1 == this.c) {
                arrayDeque.poll();
                collection.add(t);
                this.L++;
                this.a.onNext(collection);
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).add(t);
            }
            if (i2 == this.d) {
                i2 = 0;
            }
            this.F = i2;
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.m, s)) {
                this.m = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (!bpf.validate(n) || n4d.postCompleteRequest(n, this.a, this.e, this, this)) {
                return;
            }
            if (this.f.get() || !this.f.compareAndSet(false, true)) {
                this.m.request(wm0.multiplyCap(this.d, n));
            } else {
                this.m.request(wm0.addCap(this.c, wm0.multiplyCap(this.d, n - 1)));
            }
        }
    }

    public static final class c<T, C extends Collection<? super T>> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -5616169793639412593L;
        public int C;
        public final oof<? super C> a;
        public final sqf<C> b;
        public final int c;
        public final int d;
        public C e;
        public vof f;
        public boolean m;

        public c(oof<? super C> actual, int size, int skip, sqf<C> bufferSupplier) {
            this.a = actual;
            this.c = size;
            this.d = skip;
            this.b = bufferSupplier;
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
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
                return;
            }
            this.m = true;
            this.e = null;
            this.a.onError(t);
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
                    C c2 = this.b.get();
                    Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                    c = c2;
                    this.e = c;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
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

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.f, s)) {
                this.f = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                if (get() != 0 || !compareAndSet(0, 1)) {
                    this.f.request(wm0.multiplyCap(this.d, n));
                    return;
                }
                this.f.request(wm0.addCap(wm0.multiplyCap(n, this.c), wm0.multiplyCap(this.d - this.c, n - 1)));
            }
        }
    }

    public mx5(vw5<T> source, int size, int skip, sqf<C> bufferSupplier) {
        super(source);
        this.c = size;
        this.d = skip;
        this.e = bufferSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super C> s) {
        int i = this.c;
        int i2 = this.d;
        if (i == i2) {
            this.b.subscribe((u76) new a(s, i, this.e));
        } else if (i2 > i) {
            this.b.subscribe((u76) new c(s, this.c, this.d, this.e));
        } else {
            this.b.subscribe((u76) new b(s, this.c, this.d, this.e));
        }
    }
}
