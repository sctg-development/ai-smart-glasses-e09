package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f51<T> extends CountDownLatch implements v76<T> {
    public T a;
    public Throwable b;
    public vof c;
    public volatile boolean d;

    public f51() {
        super(1);
    }

    public final T blockingGet() {
        if (getCount() != 0) {
            try {
                x51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                vof vofVar = this.c;
                this.c = cpf.CANCELLED;
                if (vofVar != null) {
                    vofVar.cancel();
                }
                throw az4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw az4.wrapOrThrow(th);
    }

    @Override // defpackage.oof
    public final void onComplete() {
        countDown();
    }

    @Override // defpackage.v76, defpackage.oof
    public final void onSubscribe(vof vofVar) {
        if (cpf.validate(this.c, vofVar)) {
            this.c = vofVar;
            if (this.d) {
                return;
            }
            vofVar.request(Long.MAX_VALUE);
            if (this.d) {
                this.c = cpf.CANCELLED;
                vofVar.cancel();
            }
        }
    }
}
