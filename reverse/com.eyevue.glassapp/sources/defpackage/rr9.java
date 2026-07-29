package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rr9<T> extends vw5<T> {
    public final nw9<? extends T>[] b;

    public static final class a<T> extends AtomicInteger implements yv9<T>, vof {
        private static final long serialVersionUID = 3520831347801429610L;
        public long C;
        public final oof<? super T> a;
        public final nw9<? extends T>[] e;
        public int m;
        public final AtomicLong b = new AtomicLong();
        public final che d = new che();
        public final AtomicReference<Object> c = new AtomicReference<>(k0b.COMPLETE);
        public final mb0 f = new mb0();

        public a(oof<? super T> actual, nw9<? extends T>[] sources) {
            this.a = actual;
            this.e = sources;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.c;
            oof<? super T> oofVar = this.a;
            che cheVar = this.d;
            while (!cheVar.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != k0b.COMPLETE) {
                        long j = this.C;
                        if (j != this.b.get()) {
                            this.C = j + 1;
                            atomicReference.lazySet(null);
                            oofVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!cheVar.isDisposed()) {
                        int i = this.m;
                        nw9<? extends T>[] nw9VarArr = this.e;
                        if (i == nw9VarArr.length) {
                            this.f.tryTerminateConsumer(this.a);
                            return;
                        } else {
                            this.m = i + 1;
                            nw9VarArr[i].subscribe(this);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.dispose();
            this.f.tryTerminateAndReport();
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.c.lazySet(k0b.COMPLETE);
            a();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.c.lazySet(k0b.COMPLETE);
            if (this.f.tryAddThrowableOrReport(e)) {
                a();
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            this.d.replace(d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.c.lazySet(value);
            a();
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.b, n);
                a();
            }
        }
    }

    public rr9(nw9<? extends T>[] sources) {
        this.b = sources;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar = new a(s, this.b);
        s.onSubscribe(aVar);
        aVar.a();
    }
}
