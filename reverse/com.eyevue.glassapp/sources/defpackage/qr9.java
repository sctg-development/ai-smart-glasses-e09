package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qr9<T> extends ww5<T> {
    public final ow9<? extends T>[] b;

    public static final class a<T> extends AtomicInteger implements zv9<T>, vof {
        private static final long serialVersionUID = 3520831347801429610L;
        public long C;
        public final oof<? super T> a;
        public final ow9<? extends T>[] e;
        public int m;
        public final AtomicLong b = new AtomicLong();
        public final dhe d = new dhe();
        public final AtomicReference<Object> c = new AtomicReference<>(j0b.COMPLETE);
        public final nb0 f = new nb0();

        public a(oof<? super T> oofVar, ow9<? extends T>[] ow9VarArr) {
            this.a = oofVar;
            this.e = ow9VarArr;
        }

        public void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.c;
            oof<? super T> oofVar = this.a;
            dhe dheVar = this.d;
            while (!dheVar.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != j0b.COMPLETE) {
                        long j = this.C;
                        if (j != this.b.get()) {
                            this.C = j + 1;
                            atomicReference.lazySet(null);
                            oofVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!dheVar.isDisposed()) {
                        int i = this.m;
                        ow9<? extends T>[] ow9VarArr = this.e;
                        if (i == ow9VarArr.length) {
                            if (this.f.get() != null) {
                                oofVar.onError(this.f.terminate());
                                return;
                            } else {
                                oofVar.onComplete();
                                return;
                            }
                        }
                        this.m = i + 1;
                        ow9VarArr[i].subscribe(this);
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
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c.lazySet(j0b.COMPLETE);
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c.lazySet(j0b.COMPLETE);
            if (this.f.addThrowable(th)) {
                a();
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.d.replace(p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.c.lazySet(t);
            a();
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.b, j);
                a();
            }
        }
    }

    public qr9(ow9<? extends T>[] ow9VarArr) {
        this.b = ow9VarArr;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a aVar = new a(oofVar, this.b);
        oofVar.onSubscribe(aVar);
        aVar.a();
    }
}
