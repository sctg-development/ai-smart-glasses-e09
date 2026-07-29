package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final class yn1 implements ao1 {

    @dza
    public final Future<?> a;

    public yn1(@dza Future<?> future) {
        this.a = future;
    }

    @Override // defpackage.ao1
    public void invoke(@k1b Throwable th) {
        this.a.cancel(false);
    }

    @dza
    public String toString() {
        return "CancelFutureOnCancel[" + this.a + g2.l;
    }
}
