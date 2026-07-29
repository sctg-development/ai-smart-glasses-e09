package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class o2e<T> implements l1f<T> {
    public final l1f<? super T> a;
    public boolean b;

    public o2e(l1f<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.l1f
    public void onError(@iya Throwable e) {
        if (this.b) {
            dxd.onError(e);
            return;
        }
        try {
            this.a.onError(e);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(new an2(e, th));
        }
    }

    @Override // defpackage.l1f
    public void onSubscribe(@iya o84 d) {
        try {
            this.a.onSubscribe(d);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            this.b = true;
            d.dispose();
            dxd.onError(th);
        }
    }

    @Override // defpackage.l1f
    public void onSuccess(@iya T t) {
        if (this.b) {
            return;
        }
        try {
            this.a.onSuccess(t);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }
}
