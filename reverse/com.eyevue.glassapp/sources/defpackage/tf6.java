package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class tf6 implements cca.b {
    public abstract cca.b a();

    @Override // cca.b
    public void bytesRead(int i) {
        a().bytesRead(i);
    }

    @Override // cca.b
    public void deframeFailed(Throwable th) {
        a().deframeFailed(th);
    }

    @Override // cca.b
    public void deframerClosed(boolean z) {
        a().deframerClosed(z);
    }

    @Override // cca.b
    public void messagesAvailable(pif.a aVar) {
        a().messagesAvailable(aVar);
    }
}
