package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class t66<T, R> extends m1<T, R> {
    public final ez0<R, ? super T, R> c;
    public final sqf<R> d;

    public static final class a<T, R> extends AtomicInteger implements u76<T>, vof {
        private static final long serialVersionUID = -1776795561228106469L;
        public volatile boolean C;
        public Throwable F;
        public vof H;
        public R L;
        public int M;
        public final oof<? super R> a;
        public final ez0<R, ? super T, R> b;
        public final ywe<R> c;
        public final AtomicLong d;
        public final int e;
        public final int f;
        public volatile boolean m;

        public a(oof<? super R> actual, ez0<R, ? super T, R> accumulator, R value, int prefetch) {
            this.a = actual;
            this.b = accumulator;
            this.L = value;
            this.e = prefetch;
            this.f = prefetch - (prefetch >> 2);
            rcf rcfVar = new rcf(prefetch);
            this.c = rcfVar;
            rcfVar.offer(value);
            this.d = new AtomicLong();
        }

        public void a() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            ywe<R> yweVar = this.c;
            int i = this.f;
            int i2 = this.M;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.m) {
                        yweVar.clear();
                        return;
                    }
                    boolean z = this.C;
                    if (z && (th = this.F) != null) {
                        yweVar.clear();
                        oofVar.onError(th);
                        return;
                    }
                    R rPoll = yweVar.poll();
                    boolean z2 = rPoll == null;
                    if (z && z2) {
                        oofVar.onComplete();
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    oofVar.onNext(rPoll);
                    j2++;
                    i2++;
                    if (i2 == i) {
                        this.H.request(i);
                        i2 = 0;
                    }
                }
                if (j2 == j && this.C) {
                    Throwable th2 = this.F;
                    if (th2 != null) {
                        yweVar.clear();
                        oofVar.onError(th2);
                        return;
                    } else if (yweVar.isEmpty()) {
                        oofVar.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.d, j2);
                }
                this.M = i2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.m = true;
            this.H.cancel();
            if (getAndIncrement() == 0) {
                this.c.clear();
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.C) {
                return;
            }
            this.C = true;
            a();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.C) {
                dxd.onError(t);
                return;
            }
            this.F = t;
            this.C = true;
            a();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.C) {
                return;
            }
            try {
                R rApply = this.b.apply(this.L, t);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                this.L = rApply;
                this.c.offer(rApply);
                a();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.H.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.H, s)) {
                this.H = s;
                this.a.onSubscribe(this);
                s.request(this.e - 1);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                a();
            }
        }
    }

    public t66(vw5<T> source, sqf<R> seedSupplier, ez0<R, ? super T, R> accumulator) {
        super(source);
        this.c = accumulator;
        this.d = seedSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        try {
            R r = this.d.get();
            Objects.requireNonNull(r, "The seed supplied is null");
            this.b.subscribe((u76) new a(s, this.c, r, vw5.bufferSize()));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
