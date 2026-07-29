package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class r17 {
    private r17() {
        throw new IllegalStateException("No instances!");
    }

    public static void onComplete(oof<?> oofVar, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = nb0Var.terminate();
            if (thTerminate != null) {
                oofVar.onError(thTerminate);
            } else {
                oofVar.onComplete();
            }
        }
    }

    public static void onError(oof<?> oofVar, Throwable th, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (!nb0Var.addThrowable(th)) {
            exd.onError(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            oofVar.onError(nb0Var.terminate());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void onNext(oof<? super T> oofVar, T t, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            oofVar.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = nb0Var.terminate();
                if (thTerminate != null) {
                    oofVar.onError(thTerminate);
                } else {
                    oofVar.onComplete();
                }
            }
        }
    }

    public static void onComplete(vgb<?> vgbVar, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = nb0Var.terminate();
            if (thTerminate != null) {
                vgbVar.onError(thTerminate);
            } else {
                vgbVar.onComplete();
            }
        }
    }

    public static void onError(vgb<?> vgbVar, Throwable th, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (nb0Var.addThrowable(th)) {
            if (atomicInteger.getAndIncrement() == 0) {
                vgbVar.onError(nb0Var.terminate());
                return;
            }
            return;
        }
        exd.onError(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void onNext(vgb<? super T> vgbVar, T t, AtomicInteger atomicInteger, nb0 nb0Var) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            vgbVar.onNext(t);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = nb0Var.terminate();
                if (thTerminate != null) {
                    vgbVar.onError(thTerminate);
                } else {
                    vgbVar.onComplete();
                }
            }
        }
    }
}
