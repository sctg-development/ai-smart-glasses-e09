package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class mf6 implements e22 {
    public abstract e22 a();

    @Override // defpackage.e22
    public void closed(fhf fhfVar, e22.a aVar, bda bdaVar) {
        a().closed(fhfVar, aVar, bdaVar);
    }

    @Override // defpackage.e22
    public void headersRead(bda bdaVar) {
        a().headersRead(bdaVar);
    }

    @Override // defpackage.pif
    public void messagesAvailable(pif.a aVar) {
        a().messagesAvailable(aVar);
    }

    @Override // defpackage.pif
    public void onReady() {
        a().onReady();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
