package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class s84<T> extends AtomicReference<vof> implements u76<T>, o84, bh8 {
    private static final long serialVersionUID = 8924480688481408726L;
    public final AtomicReference<v84> a;
    public final tu2<? super T> b;
    public final tu2<? super Throwable> c;
    public final k8 d;

    public s84(v84 composite, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete) {
        this.b = onNext;
        this.c = onError;
        this.d = onComplete;
        this.a = new AtomicReference<>(composite);
    }

    public void a() {
        v84 andSet = this.a.getAndSet(null);
        if (andSet != null) {
            andSet.delete(this);
        }
    }

    @Override // defpackage.o84
    public void dispose() {
        bpf.cancel(this);
        a();
    }

    @Override // defpackage.bh8
    public boolean hasCustomOnError() {
        return this.c != io6.f;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return bpf.CANCELLED == get();
    }

    @Override // defpackage.oof
    public void onComplete() {
        vof vofVar = get();
        bpf bpfVar = bpf.CANCELLED;
        if (vofVar != bpfVar) {
            lazySet(bpfVar);
            try {
                this.d.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
        a();
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        vof vofVar = get();
        bpf bpfVar = bpf.CANCELLED;
        if (vofVar != bpfVar) {
            lazySet(bpfVar);
            try {
                this.c.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(new an2(t, th));
            }
        } else {
            dxd.onError(t);
        }
        a();
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (get() != bpf.CANCELLED) {
            try {
                this.b.accept(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.setOnce(this, s)) {
            s.request(Long.MAX_VALUE);
        }
    }
}
