package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class q17 {
    private q17() {
        throw new IllegalStateException("No instances!");
    }

    public static void onComplete(oof<?> subscriber, AtomicInteger wip, mb0 errors) {
        if (wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(subscriber);
        }
    }

    public static void onError(oof<?> subscriber, Throwable ex, AtomicInteger wip, mb0 errors) {
        if (errors.tryAddThrowableOrReport(ex) && wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(subscriber);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean onNext(oof<? super T> subscriber, T value, AtomicInteger wip, mb0 errors) {
        if (wip.get() == 0 && wip.compareAndSet(0, 1)) {
            subscriber.onNext(value);
            if (wip.decrementAndGet() == 0) {
                return true;
            }
            errors.tryTerminateConsumer(subscriber);
        }
        return false;
    }

    public static void onComplete(wgb<?> observer, AtomicInteger wip, mb0 errors) {
        if (wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(observer);
        }
    }

    public static void onError(wgb<?> observer, Throwable ex, AtomicInteger wip, mb0 errors) {
        if (errors.tryAddThrowableOrReport(ex) && wip.getAndIncrement() == 0) {
            errors.tryTerminateConsumer(observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void onNext(wgb<? super T> observer, T value, AtomicInteger wip, mb0 errors) {
        if (wip.get() == 0 && wip.compareAndSet(0, 1)) {
            observer.onNext(value);
            if (wip.decrementAndGet() != 0) {
                errors.tryTerminateConsumer(observer);
            }
        }
    }
}
