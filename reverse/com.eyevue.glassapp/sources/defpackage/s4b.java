package defpackage;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes6.dex */
public final class s4b {
    private s4b() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> void subscribe(eeb<? extends T> eebVar, vgb<? super T> vgbVar) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        p61 p61Var = new p61(linkedBlockingQueue);
        vgbVar.onSubscribe(p61Var);
        eebVar.subscribe(p61Var);
        while (!p61Var.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e) {
                    p61Var.dispose();
                    vgbVar.onError(e);
                    return;
                }
            }
            if (p61Var.isDisposed() || objPoll == p61.b || j0b.acceptFull(objPoll, vgbVar)) {
                return;
            }
        }
    }

    public static <T> void subscribe(eeb<? extends T> eebVar) {
        z51 z51Var = new z51();
        eh8 eh8Var = new eh8(ho6.emptyConsumer(), z51Var, z51Var, ho6.emptyConsumer());
        eebVar.subscribe(eh8Var);
        x51.awaitForComplete(z51Var, eh8Var);
        Throwable th = z51Var.a;
        if (th != null) {
            throw az4.wrapOrThrow(th);
        }
    }

    public static <T> void subscribe(eeb<? extends T> eebVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var) {
        d3b.requireNonNull(su2Var, "onNext is null");
        d3b.requireNonNull(su2Var2, "onError is null");
        d3b.requireNonNull(j8Var, "onComplete is null");
        subscribe(eebVar, new eh8(su2Var, su2Var2, j8Var, ho6.emptyConsumer()));
    }
}
