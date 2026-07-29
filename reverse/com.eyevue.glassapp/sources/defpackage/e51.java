package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e51<T> extends CountDownLatch implements u76<T> {
    public T a;
    public Throwable b;
    public vof c;
    public volatile boolean d;

    public e51() {
        super(1);
    }

    public final T blockingGet() {
        if (getCount() != 0) {
            try {
                w51.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                vof vofVar = this.c;
                this.c = bpf.CANCELLED;
                if (vofVar != null) {
                    vofVar.cancel();
                }
                throw bz4.wrapOrThrow(e);
            }
        }
        Throwable th = this.b;
        if (th == null) {
            return this.a;
        }
        throw bz4.wrapOrThrow(th);
    }

    @Override // defpackage.oof
    public final void onComplete() {
        countDown();
    }

    @Override // defpackage.u76, defpackage.oof
    public final void onSubscribe(vof s) {
        if (bpf.validate(this.c, s)) {
            this.c = s;
            if (this.d) {
                return;
            }
            s.request(Long.MAX_VALUE);
            if (this.d) {
                this.c = bpf.CANCELLED;
                s.cancel();
            }
        }
    }
}
