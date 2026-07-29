package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class uo6 extends AtomicReference<Future<?>> implements o84 {
    private static final long serialVersionUID = 6545242830671168775L;
    public final boolean a;

    public uo6(Future<?> run, boolean allowInterrupt) {
        super(run);
        this.a = allowInterrupt;
    }

    @Override // defpackage.o84
    public void dispose() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.a);
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        Future<?> future = get();
        return future == null || future.isDone();
    }
}
