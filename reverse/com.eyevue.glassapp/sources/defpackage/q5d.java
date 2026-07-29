package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class q5d implements o5d, i4d {
    public final AtomicBoolean a = new AtomicBoolean(false);

    @Override // defpackage.i4d
    public synchronized void awaitRelease() throws InterruptedException {
        while (!this.a.get()) {
            try {
                wait();
            } catch (InterruptedException e) {
                if (!this.a.get()) {
                    zwd.w(e, "Queue's awaitRelease() has been interrupted abruptly while it wasn't released by the release() method.", new Object[0]);
                }
            }
        }
    }

    @Override // defpackage.o5d
    public synchronized void release() {
        if (this.a.compareAndSet(false, true)) {
            notify();
        }
    }
}
