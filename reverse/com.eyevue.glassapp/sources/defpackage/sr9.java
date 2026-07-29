package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sr9<T> extends ww5<T> {
    public final Iterable<? extends ow9<? extends T>> b;

    public static final class a<T> extends AtomicInteger implements zv9<T>, vof {
        private static final long serialVersionUID = 3520831347801429610L;
        public final oof<? super T> a;
        public final Iterator<? extends ow9<? extends T>> e;
        public long f;
        public final AtomicLong b = new AtomicLong();
        public final dhe d = new dhe();
        public final AtomicReference<Object> c = new AtomicReference<>(j0b.COMPLETE);

        public a(oof<? super T> oofVar, Iterator<? extends ow9<? extends T>> it) {
            this.a = oofVar;
            this.e = it;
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
                        long j = this.f;
                        if (j != this.b.get()) {
                            this.f = j + 1;
                            atomicReference.lazySet(null);
                            oofVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!dheVar.isDisposed()) {
                        try {
                            if (this.e.hasNext()) {
                                try {
                                    ((ow9) d3b.requireNonNull(this.e.next(), "The source Iterator returned a null MaybeSource")).subscribe(this);
                                } catch (Throwable th) {
                                    ez4.throwIfFatal(th);
                                    oofVar.onError(th);
                                    return;
                                }
                            } else {
                                oofVar.onComplete();
                            }
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            oofVar.onError(th2);
                            return;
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
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c.lazySet(j0b.COMPLETE);
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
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

    public sr9(Iterable<? extends ow9<? extends T>> iterable) {
        this.b = iterable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            a aVar = new a(oofVar, (Iterator) d3b.requireNonNull(this.b.iterator(), "The sources Iterable returned a null Iterator"));
            oofVar.onSubscribe(aVar);
            aVar.a();
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
