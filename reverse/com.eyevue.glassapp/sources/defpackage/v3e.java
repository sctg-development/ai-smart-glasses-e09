package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class v3e<T> extends AtomicInteger implements s5d<T> {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    private static final long serialVersionUID = -3830916580126663321L;
    public final T a;
    public final oof<? super T> b;

    public v3e(oof<? super T> oofVar, T t) {
        this.b = oofVar;
        this.a = t;
    }

    @Override // defpackage.vof
    public void cancel() {
        lazySet(2);
    }

    @Override // defpackage.fxe
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // defpackage.fxe
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.fxe
    @g1b
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.a;
    }

    @Override // defpackage.vof
    public void request(long j) {
        if (cpf.validate(j) && compareAndSet(0, 1)) {
            oof<? super T> oofVar = this.b;
            oofVar.onNext(this.a);
            if (get() != 2) {
                oofVar.onComplete();
            }
        }
    }

    @Override // defpackage.m5d
    public int requestFusion(int i) {
        return i & 1;
    }

    @Override // defpackage.fxe
    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
