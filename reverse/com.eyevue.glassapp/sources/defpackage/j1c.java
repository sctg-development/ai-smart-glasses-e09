package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class j1c<ReqT> extends yje.a<ReqT> {
    public abstract yje.a<?> a();

    @Override // yje.a
    public void onCancel() {
        a().onCancel();
    }

    @Override // yje.a
    public void onComplete() {
        a().onComplete();
    }

    @Override // yje.a
    public void onHalfClose() {
        a().onHalfClose();
    }

    @Override // yje.a
    public void onReady() {
        a().onReady();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
