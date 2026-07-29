package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class gh2 extends ie2 {
    public final Iterable<? extends ai2> a;

    public static final class a extends AtomicBoolean implements nh2 {
        private static final long serialVersionUID = -7730517613164279224L;
        public final xm2 a;
        public final nh2 b;
        public final AtomicInteger c;

        public a(nh2 nh2Var, xm2 xm2Var, AtomicInteger atomicInteger) {
            this.b = nh2Var;
            this.a = xm2Var;
            this.c = atomicInteger;
        }

        @Override // defpackage.nh2
        public void onComplete() {
            if (this.c.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.b.onComplete();
            }
        }

        @Override // defpackage.nh2
        public void onError(Throwable th) {
            this.a.dispose();
            if (compareAndSet(false, true)) {
                this.b.onError(th);
            } else {
                exd.onError(th);
            }
        }

        @Override // defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.add(p84Var);
        }
    }

    public gh2(Iterable<? extends ai2> iterable) {
        this.a = iterable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        xm2 xm2Var = new xm2();
        nh2Var.onSubscribe(xm2Var);
        try {
            Iterator it = (Iterator) d3b.requireNonNull(this.a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            a aVar = new a(nh2Var, xm2Var, atomicInteger);
            while (!xm2Var.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        aVar.onComplete();
                        return;
                    }
                    if (xm2Var.isDisposed()) {
                        return;
                    }
                    try {
                        ai2 ai2Var = (ai2) d3b.requireNonNull(it.next(), "The iterator returned a null CompletableSource");
                        if (xm2Var.isDisposed()) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        ai2Var.subscribe(aVar);
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        xm2Var.dispose();
                        aVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    xm2Var.dispose();
                    aVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            nh2Var.onError(th3);
        }
    }
}
