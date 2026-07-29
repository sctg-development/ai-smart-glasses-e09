package defpackage;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class kx5 {
    private kx5() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void subscribe(p1d<? extends T> p1dVar, oof<? super T> oofVar) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        r61 r61Var = new r61(linkedBlockingQueue);
        p1dVar.subscribe(r61Var);
        while (!r61Var.isCancelled()) {
            try {
                Object objPoll = linkedBlockingQueue.poll();
                if (objPoll == null) {
                    if (r61Var.isCancelled()) {
                        return;
                    }
                    x51.verifyNonBlocking();
                    objPoll = linkedBlockingQueue.take();
                }
                if (r61Var.isCancelled() || objPoll == r61.b || j0b.acceptFull(objPoll, oofVar)) {
                    return;
                }
            } catch (InterruptedException e) {
                r61Var.cancel();
                oofVar.onError(e);
                return;
            }
        }
    }

    public static <T> void subscribe(p1d<? extends T> p1dVar) {
        z51 z51Var = new z51();
        gh8 gh8Var = new gh8(ho6.emptyConsumer(), z51Var, z51Var, ho6.l);
        p1dVar.subscribe(gh8Var);
        x51.awaitForComplete(z51Var, gh8Var);
        Throwable th = z51Var.a;
        if (th != null) {
            throw az4.wrapOrThrow(th);
        }
    }

    public static <T> void subscribe(p1d<? extends T> p1dVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        subscribe(p1dVar, new gh8(su2Var, su2Var2, j8Var, ho6.l));
    }

    public static <T> void subscribe(p1d<? extends T> p1dVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, int i) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        d3b.verifyPositive(i, "number > 0 required");
        subscribe(p1dVar, new ra1(su2Var, su2Var2, j8Var, ho6.boundedConsumer(i), i));
    }
}
