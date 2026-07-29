package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c2e implements mh2 {
    public final mh2 a;
    public boolean b;

    public c2e(mh2 downstream) {
        this.a = downstream;
    }

    @Override // defpackage.mh2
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

    @Override // defpackage.mh2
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

    @Override // defpackage.mh2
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
}
