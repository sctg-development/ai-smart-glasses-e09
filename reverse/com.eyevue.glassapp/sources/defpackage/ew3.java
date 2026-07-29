package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class ew3<T> extends nt0<T> {
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;
    public static final int f = 16;
    public static final int m = 32;
    private static final long serialVersionUID = -5502432239815349361L;
    public final wgb<? super T> a;
    public T b;

    public ew3(wgb<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.exe
    public final void clear() {
        lazySet(32);
        this.b = null;
    }

    public final void complete(T value) {
        int i = get();
        if ((i & 54) != 0) {
            return;
        }
        wgb<? super T> wgbVar = this.a;
        if (i == 8) {
            this.b = value;
            lazySet(16);
            wgbVar.onNext(null);
        } else {
            lazySet(2);
            wgbVar.onNext(value);
        }
        if (get() != 4) {
            wgbVar.onComplete();
        }
    }

    public void dispose() {
        set(4);
        this.b = null;
    }

    public final void error(Throwable t) {
        if ((get() & 54) != 0) {
            dxd.onError(t);
        } else {
            lazySet(2);
            this.a.onError(t);
        }
    }

    @Override // defpackage.o84
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // defpackage.exe
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // defpackage.exe
    @h1b
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t = this.b;
        this.b = null;
        lazySet(32);
        return t;
    }

    @Override // defpackage.l5d
    public final int requestFusion(int mode) {
        if ((mode & 2) == 0) {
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
