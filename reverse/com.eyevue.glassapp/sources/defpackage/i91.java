package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class i91 extends AtomicBoolean implements vof {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // defpackage.vof
    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // defpackage.vof
    public void request(long j) {
        cpf.validate(j);
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + wja.d;
    }
}
