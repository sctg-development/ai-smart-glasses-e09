package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tr9<T> extends vw5<T> {
    public final Iterable<? extends nw9<? extends T>> b;

    public static final class a<T> extends AtomicInteger implements yv9<T>, vof {
        private static final long serialVersionUID = 3520831347801429610L;
        public final oof<? super T> a;
        public final Iterator<? extends nw9<? extends T>> e;
        public long f;
        public final AtomicLong b = new AtomicLong();
        public final che d = new che();
        public final AtomicReference<Object> c = new AtomicReference<>(k0b.COMPLETE);

        public a(oof<? super T> actual, Iterator<? extends nw9<? extends T>> sources) {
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
                        long j = this.f;
                        if (j != this.b.get()) {
                            this.f = j + 1;
                            atomicReference.lazySet(null);
                            oofVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!cheVar.isDisposed()) {
                        try {
                            if (this.e.hasNext()) {
                                try {
                                    nw9<? extends T> next = this.e.next();
                                    Objects.requireNonNull(next, "The source Iterator returned a null MaybeSource");
                                    next.subscribe(this);
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    oofVar.onError(th);
                                    return;
                                }
                            } else {
                                oofVar.onComplete();
                            }
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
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

        @Override // defpackage.yv9
        public void onComplete() {
            this.c.lazySet(k0b.COMPLETE);
            a();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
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

    public tr9(Iterable<? extends nw9<? extends T>> sources) {
        this.b = sources;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        try {
            Iterator<? extends nw9<? extends T>> it = this.b.iterator();
            Objects.requireNonNull(it, "The sources Iterable returned a null Iterator");
            a aVar = new a(s, it);
            s.onSubscribe(aVar);
            aVar.a();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
