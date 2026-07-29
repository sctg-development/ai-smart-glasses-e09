package defpackage;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vo6 extends AtomicReference<Future<?>> implements p84 {
    private static final long serialVersionUID = 6545242830671168775L;
    public final boolean a;

    public vo6(Future<?> future, boolean z) {
        super(future);
        this.a = z;
    }

    @Override // defpackage.p84
    public void dispose() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.a);
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        Future<?> future = get();
        return future == null || future.isDone();
    }
}
