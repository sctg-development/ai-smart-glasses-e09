package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class qa1<T> extends AtomicReference<vof> implements u76<T>, vof, o84, bh8 {
    private static final long serialVersionUID = -7251123623727029452L;
    public final tu2<? super T> a;
    public final tu2<? super Throwable> b;
    public final k8 c;
    public final tu2<? super vof> d;
    public final int e;
    public int f;
    public final int m;

    public qa1(tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, tu2<? super vof> onSubscribe, int bufferSize) {
        this.a = onNext;
        this.b = onError;
        this.c = onComplete;
        this.d = onSubscribe;
        this.e = bufferSize;
        this.m = bufferSize - (bufferSize >> 2);
    }

    @Override // defpackage.vof
    public void cancel() {
        bpf.cancel(this);
    }

    @Override // defpackage.o84
    public void dispose() {
        cancel();
    }

    @Override // defpackage.bh8
    public boolean hasCustomOnError() {
        return this.b != io6.f;
    }

    @Override // defpackage.o84
    public boolean isDisposed() {
        return get() == bpf.CANCELLED;
    }

    @Override // defpackage.oof
    public void onComplete() {
        vof vofVar = get();
        bpf bpfVar = bpf.CANCELLED;
        if (vofVar != bpfVar) {
            lazySet(bpfVar);
            try {
                this.c.run();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dxd.onError(th);
            }
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable t) {
        vof vofVar = get();
        bpf bpfVar = bpf.CANCELLED;
        if (vofVar == bpfVar) {
            dxd.onError(t);
            return;
        }
        lazySet(bpfVar);
        try {
            this.b.accept(t);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(t, th));
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.a.accept(t);
            int i = this.f + 1;
            if (i == this.m) {
                this.f = 0;
                get().request(this.m);
            } else {
                this.f = i;
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // defpackage.u76, defpackage.oof
    public void onSubscribe(vof s) {
        if (bpf.setOnce(this, s)) {
            try {
                this.d.accept(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                s.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.vof
    public void request(long n) {
        get().request(n);
    }
}
