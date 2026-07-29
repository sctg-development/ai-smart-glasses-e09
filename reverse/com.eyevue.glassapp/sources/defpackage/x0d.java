package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final class x0d implements ao1 {

    @dza
    public final Future<?> a;

    public x0d(@dza Future<?> future) {
        this.a = future;
    }

    @Override // defpackage.ao1
    public void invoke(@k1b Throwable th) {
        if (th != null) {
            this.a.cancel(false);
        }
    }

    @dza
    public String toString() {
        return "CancelFutureOnCancel[" + this.a + g2.l;
    }
}
