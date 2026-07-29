package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qo1 extends AtomicReference<ho1> implements p84 {
    private static final long serialVersionUID = 5718521705281392066L;

    public qo1(ho1 ho1Var) {
        super(ho1Var);
    }

    @Override // defpackage.p84
    public void dispose() {
        ho1 andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Exception e) {
            ez4.throwIfFatal(e);
            exd.onError(e);
        }
    }

    @Override // defpackage.p84
    public boolean isDisposed() {
        return get() == null;
    }
}
