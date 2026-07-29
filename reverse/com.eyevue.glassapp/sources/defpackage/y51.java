package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public final class y51 extends CountDownLatch implements tu2<Throwable>, k8 {
    public Throwable a;

    public y51() {
        super(1);
    }

    @Override // defpackage.k8
    public void run() {
        countDown();
    }

    @Override // defpackage.tu2
    public void accept(Throwable e) {
        this.a = e;
        countDown();
    }
}
