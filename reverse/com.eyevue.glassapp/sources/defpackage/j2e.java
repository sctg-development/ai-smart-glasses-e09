package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class j2e<T> implements yv9<T> {
    public final yv9<? super T> a;
    public boolean b;

    public j2e(yv9<? super T> downstream) {
        this.a = downstream;
    }

    @Override // defpackage.yv9
    public void onComplete() {
        if (this.b) {
            return;
        }
        try {
            this.a.onComplete();
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }

    @Override // defpackage.yv9, defpackage.l1f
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

    @Override // defpackage.yv9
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

    @Override // defpackage.yv9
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
