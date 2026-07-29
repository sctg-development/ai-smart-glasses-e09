package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ja0 extends AtomicLong implements vof, o84 {
    private static final long serialVersionUID = 7028635084060361255L;
    public final AtomicReference<vof> a;
    public final AtomicReference<o84> b;

    public ja0() {
        this.b = new AtomicReference<>();
        this.a = new AtomicReference<>();
    }

    @Override // defpackage.vof
    public void cancel() {
        dispose();
    }

    @Override // defpackage.o84
    public void dispose() {
        bpf.cancel(this.a);
        c94.dispose(this.b);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.a.get() == bpf.CANCELLED;
    }

    public boolean replaceResource(o84 r) {
        return c94.replace(this.b, r);
    }

    @Override // defpackage.vof
    public void request(long n) {
        bpf.deferredRequest(this.a, this, n);
    }

    public boolean setResource(o84 r) {
        return c94.set(this.b, r);
    }

    public void setSubscription(vof s) {
        bpf.deferredSetOnce(this.a, this, s);
    }

    public ja0(o84 resource) {
        this();
        this.b.lazySet(resource);
    }
}
