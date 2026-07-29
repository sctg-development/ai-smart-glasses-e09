package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final class zn1 extends a78 {

    @dza
    public final Future<?> e;

    public zn1(@dza Future<?> future) {
        this.e = future;
    }

    @Override // defpackage.a78
    public boolean getOnCancelling() {
        return false;
    }

    @Override // defpackage.a78
    public void invoke(@k1b Throwable th) {
        if (th == null || this.e.isDone()) {
            return;
        }
        this.e.cancel(false);
    }
}
