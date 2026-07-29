package defpackage;

import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class r4b {
    private r4b() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void subscribe(deb<? extends T> o, wgb<? super T> observer) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        o61 o61Var = new o61(linkedBlockingQueue);
        observer.onSubscribe(o61Var);
        o.subscribe(o61Var);
        while (!o61Var.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e) {
                    o61Var.dispose();
                    observer.onError(e);
                    return;
                }
            }
            if (o61Var.isDisposed() || objPoll == o61.b || k0b.acceptFull(objPoll, observer)) {
                return;
            }
        }
    }

    public static <T> void subscribe(deb<? extends T> o) {
        y51 y51Var = new y51();
        dh8 dh8Var = new dh8(io6.emptyConsumer(), y51Var, y51Var, io6.emptyConsumer());
        o.subscribe(dh8Var);
        w51.awaitForComplete(y51Var, dh8Var);
        Throwable th = y51Var.a;
        if (th != null) {
            throw bz4.wrapOrThrow(th);
        }
    }

    public static <T> void subscribe(deb<? extends T> o, final tu2<? super T> onNext, final tu2<? super Throwable> onError, final k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        subscribe(o, new dh8(onNext, onError, onComplete, io6.emptyConsumer()));
    }
}
