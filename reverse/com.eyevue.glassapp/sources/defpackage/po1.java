package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class po1 extends AtomicReference<io1> implements o84 {
    private static final long serialVersionUID = 5718521705281392066L;

    public po1(io1 cancellable) {
        super(cancellable);
    }

    @Override // defpackage.o84
    public void dispose() {
        io1 andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == null;
    }
}
