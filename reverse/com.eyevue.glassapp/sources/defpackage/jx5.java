package defpackage;

import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class jx5 {
    private jx5() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void subscribe(p1d<? extends T> source, oof<? super T> subscriber) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        q61 q61Var = new q61(linkedBlockingQueue);
        source.subscribe(q61Var);
        while (!q61Var.isCancelled()) {
            try {
                Object objPoll = linkedBlockingQueue.poll();
                if (objPoll == null) {
                    if (q61Var.isCancelled()) {
                        return;
                    }
                    w51.verifyNonBlocking();
                    objPoll = linkedBlockingQueue.take();
                }
                if (q61Var.isCancelled() || objPoll == q61.b || k0b.acceptFull(objPoll, subscriber)) {
                    return;
                }
            } catch (InterruptedException e) {
                q61Var.cancel();
                subscriber.onError(e);
                return;
            }
        }
    }

    public static <T> void subscribe(p1d<? extends T> source) {
        y51 y51Var = new y51();
        fh8 fh8Var = new fh8(io6.emptyConsumer(), y51Var, y51Var, io6.k);
        source.subscribe(fh8Var);
        w51.awaitForComplete(y51Var, fh8Var);
        Throwable th = y51Var.a;
        if (th != null) {
            throw bz4.wrapOrThrow(th);
        }
    }

    public static <T> void subscribe(p1d<? extends T> o, final tu2<? super T> onNext, final tu2<? super Throwable> onError, final k8 onComplete) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        subscribe(o, new fh8(onNext, onError, onComplete, io6.k));
    }

    public static <T> void subscribe(p1d<? extends T> o, final tu2<? super T> onNext, final tu2<? super Throwable> onError, final k8 onComplete, int bufferSize) {
        Objects.requireNonNull(onNext, "onNext is null");
        Objects.requireNonNull(onError, "onError is null");
        Objects.requireNonNull(onComplete, "onComplete is null");
        e3b.verifyPositive(bufferSize, "number > 0 required");
        subscribe(o, new qa1(onNext, onError, onComplete, io6.boundedConsumer(bufferSize), bufferSize));
    }
}
