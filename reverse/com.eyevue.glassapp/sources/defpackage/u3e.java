package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class u3e<T> extends AtomicInteger implements r5d<T> {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    private static final long serialVersionUID = -3830916580126663321L;
    public final T a;
    public final oof<? super T> b;

    public u3e(oof<? super T> subscriber, T value) {
        this.b = subscriber;
        this.a = value;
    }

    @Override // defpackage.vof
    public void cancel() {
        lazySet(2);
    }

    @Override // defpackage.exe
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // defpackage.exe
    public boolean offer(T e2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.exe
    @h1b
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.a;
    }

    @Override // defpackage.vof
    public void request(long j) {
        if (bpf.validate(j) && compareAndSet(0, 1)) {
            oof<? super T> oofVar = this.b;
            oofVar.onNext(this.a);
            if (get() != 2) {
                oofVar.onComplete();
            }
        }
    }

    @Override // defpackage.l5d
    public int requestFusion(int mode) {
        return mode & 1;
    }

    @Override // defpackage.exe
    public boolean offer(T v1, T v2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
