package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h1c<RespT> extends l02.a<RespT> {
    public abstract l02.a<?> a();

    @Override // l02.a
    public void onClose(fhf fhfVar, bda bdaVar) {
        a().onClose(fhfVar, bdaVar);
    }

    @Override // l02.a
    public void onHeaders(bda bdaVar) {
        a().onHeaders(bdaVar);
    }

    @Override // l02.a
    public void onReady() {
        a().onReady();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
