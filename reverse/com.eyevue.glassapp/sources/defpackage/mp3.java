package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class mp3 implements bd7 {
    @Override // defpackage.bd7
    public boolean acceptProvidedExtensionAsClient(String str) {
        return true;
    }

    @Override // defpackage.bd7
    public boolean acceptProvidedExtensionAsServer(String str) {
        return true;
    }

    @Override // defpackage.bd7
    public bd7 copyInstance() {
        return new mp3();
    }

    @Override // defpackage.bd7
    public void decodeFrame(jj6 jj6Var) throws b18 {
    }

    @Override // defpackage.bd7
    public void encodeFrame(jj6 jj6Var) {
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && getClass() == obj.getClass());
    }

    @Override // defpackage.bd7
    public String getProvidedExtensionAsClient() {
        return "";
    }

    @Override // defpackage.bd7
    public String getProvidedExtensionAsServer() {
        return "";
    }

    public int hashCode() {
        return getClass().hashCode();
    }

    @Override // defpackage.bd7
    public void isFrameValid(jj6 jj6Var) throws b18 {
        if (jj6Var.isRSV1() || jj6Var.isRSV2() || jj6Var.isRSV3()) {
            throw new e18("bad rsv RSV1: " + jj6Var.isRSV1() + " RSV2: " + jj6Var.isRSV2() + " RSV3: " + jj6Var.isRSV3());
        }
    }

    @Override // defpackage.bd7
    public void reset() {
    }

    @Override // defpackage.bd7
    public String toString() {
        return getClass().getSimpleName();
    }
}
