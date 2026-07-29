package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ug2 extends he2 {
    public final zh2 a;
    public final th2 b;

    public ug2(zh2 source, th2 onLift) {
        this.a = source;
        this.b = onLift;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
        try {
            this.a.subscribe(this.b.apply(observer));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            dxd.onError(th);
        }
    }
}
