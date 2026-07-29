package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class eh2 extends he2 {
    public final Iterable<? extends zh2> a;

    public eh2(Iterable<? extends zh2> sources) {
        this.a = sources;
    }

    @Override // defpackage.he2
    public void subscribeActual(final mh2 observer) {
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        try {
            Iterator<? extends zh2> it = this.a.iterator();
            Objects.requireNonNull(it, "The source iterator returned is null");
            Iterator<? extends zh2> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            mb0 mb0Var = new mb0();
            wm2Var.add(new ch2.b(mb0Var));
            while (!wm2Var.isDisposed()) {
                try {
                    if (it2.hasNext()) {
                        if (wm2Var.isDisposed()) {
                            return;
                        }
                        try {
                            zh2 next = it2.next();
                            Objects.requireNonNull(next, "The iterator returned a null CompletableSource");
                            zh2 zh2Var = next;
                            if (wm2Var.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            zh2Var.subscribe(new ch2.a(observer, wm2Var, mb0Var, atomicInteger));
                        } catch (Throwable th) {
                            fz4.throwIfFatal(th);
                            mb0Var.tryAddThrowableOrReport(th);
                        }
                    }
                } catch (Throwable th2) {
                    fz4.throwIfFatal(th2);
                    mb0Var.tryAddThrowableOrReport(th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    mb0Var.tryTerminateConsumer(observer);
                    return;
                }
                return;
            }
        } catch (Throwable th3) {
            fz4.throwIfFatal(th3);
            observer.onError(th3);
        }
    }
}
