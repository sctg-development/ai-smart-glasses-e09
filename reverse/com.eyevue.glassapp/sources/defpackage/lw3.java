package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class lw3<T> extends qt0<T> {
    public static final int C = 8;
    public static final int F = 16;
    public static final int H = 32;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int m = 4;
    private static final long serialVersionUID = -2151279923272604993L;
    public final oof<? super T> a;
    public T b;

    public lw3(oof<? super T> oofVar) {
        this.a = oofVar;
    }

    public void cancel() {
        set(4);
        this.b = null;
    }

    @Override // defpackage.fxe
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void complete(T t) {
        int i = get();
        while (i != 8) {
            if ((i & (-3)) != 0) {
                return;
            }
            if (i == 2) {
                lazySet(3);
                oof<? super T> oofVar = this.a;
                oofVar.onNext(t);
                if (get() != 4) {
                    oofVar.onComplete();
                    return;
                }
                return;
            }
            this.b = t;
            if (compareAndSet(0, 1)) {
                return;
            }
            i = get();
            if (i == 4) {
                this.b = null;
                return;
            }
        }
        this.b = t;
        lazySet(16);
        oof<? super T> oofVar2 = this.a;
        oofVar2.onNext(t);
        if (get() != 4) {
            oofVar2.onComplete();
        }
    }

    public final boolean isCancelled() {
        return get() == 4;
    }

    @Override // defpackage.fxe
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // defpackage.fxe
    @g1b
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        lazySet(32);
        T t = this.b;
        this.b = null;
        return t;
    }

    @Override // defpackage.vof
    public final void request(long j) {
        T t;
        if (cpf.validate(j)) {
            do {
                int i = get();
                if ((i & (-2)) != 0) {
                    return;
                }
                if (i == 1) {
                    if (!compareAndSet(1, 3) || (t = this.b) == null) {
                        return;
                    }
                    this.b = null;
                    oof<? super T> oofVar = this.a;
                    oofVar.onNext(t);
                    if (get() != 4) {
                        oofVar.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(0, 2));
        }
    }

    @Override // defpackage.m5d
    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryCancel() {
        return getAndSet(4) != 4;
    }
}
