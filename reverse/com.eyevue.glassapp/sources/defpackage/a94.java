package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final class a94 implements b94 {

    @dza
    public final Future<?> a;

    public a94(@dza Future<?> future) {
        this.a = future;
    }

    @Override // defpackage.b94
    public void dispose() {
        this.a.cancel(false);
    }

    @dza
    public String toString() {
        return "DisposableFutureHandle[" + this.a + g2.l;
    }
}
