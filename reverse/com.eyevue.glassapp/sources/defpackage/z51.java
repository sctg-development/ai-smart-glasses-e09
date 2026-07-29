package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public final class z51 extends CountDownLatch implements su2<Throwable>, j8 {
    public Throwable a;

    public z51() {
        super(1);
    }

    @Override // defpackage.j8
    public void run() {
        countDown();
    }

    @Override // defpackage.su2
    public void accept(Throwable th) {
        this.a = th;
        countDown();
    }
}
