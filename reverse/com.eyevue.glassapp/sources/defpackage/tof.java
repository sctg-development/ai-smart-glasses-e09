package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tof<T> extends AtomicReference<o84> implements u76<T>, o84, vof {
    private static final long serialVersionUID = -8612022020200669122L;
    public final oof<? super T> a;
    public final AtomicReference<vof> b = new AtomicReference<>();

    public tof(oof<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.vof
    public void cancel() {
        dispose();
    }

    @Override // defpackage.o84
    public void dispose() {
        bpf.cancel(this.b);
        c94.dispose(this);
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return this.b.get() == bpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        c94.dispose(this);
        this.a.onComplete();
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        c94.dispose(this);
        this.a.onError(t);
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        this.a.onNext(t);
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.setOnce(this.b, s)) {
            this.a.onSubscribe(this);
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        if (bpf.validate(n)) {
            this.b.get().request(n);
        }
    }

    public void setResource(o84 resource) {
        c94.set(this, resource);
    }
}
