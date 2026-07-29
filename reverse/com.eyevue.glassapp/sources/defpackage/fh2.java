package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class fh2 extends ie2 {
    public final Iterable<? extends ai2> a;

    public fh2(Iterable<? extends ai2> iterable) {
        this.a = iterable;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        xm2 xm2Var = new xm2();
        nh2Var.onSubscribe(xm2Var);
        try {
            Iterator it = (Iterator) d3b.requireNonNull(this.a.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            nb0 nb0Var = new nb0();
            while (!xm2Var.isDisposed()) {
                try {
                    if (it.hasNext()) {
                        if (xm2Var.isDisposed()) {
                            return;
                        }
                        try {
                            ai2 ai2Var = (ai2) d3b.requireNonNull(it.next(), "The iterator returned a null CompletableSource");
                            if (xm2Var.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            ai2Var.subscribe(new dh2.a(nh2Var, xm2Var, nb0Var, atomicInteger));
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            nb0Var.addThrowable(th);
                        }
                    }
                } catch (Throwable th2) {
                    ez4.throwIfFatal(th2);
                    nb0Var.addThrowable(th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable thTerminate = nb0Var.terminate();
                    if (thTerminate == null) {
                        nh2Var.onComplete();
                        return;
                    } else {
                        nh2Var.onError(thTerminate);
                        return;
                    }
                }
                return;
            }
        } catch (Throwable th3) {
            ez4.throwIfFatal(th3);
            nh2Var.onError(th3);
        }
    }
}
