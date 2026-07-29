package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class fw3<T> extends ot0<T> {
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;
    public static final int f = 16;
    public static final int m = 32;
    private static final long serialVersionUID = -5502432239815349361L;
    public final vgb<? super T> a;
    public T b;

    public fw3(vgb<? super T> vgbVar) {
        this.a = vgbVar;
    }

    @Override // defpackage.fxe
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        vgb<? super T> vgbVar = this.a;
        if (i == 8) {
            this.b = t;
            lazySet(16);
            vgbVar.onNext(null);
        } else {
            lazySet(2);
            vgbVar.onNext(t);
        }
        if (get() != 4) {
            vgbVar.onComplete();
        }
    }

    public void dispose() {
        set(4);
        this.b = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            exd.onError(th);
        } else {
            lazySet(2);
            this.a.onError(th);
        }
    }

    @Override // defpackage.p84
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // defpackage.fxe
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // defpackage.fxe
    @g1b
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.b;
        this.b = null;
        lazySet(32);
        return t;
    }

    @Override // defpackage.m5d
    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.a.onComplete();
    }
}
