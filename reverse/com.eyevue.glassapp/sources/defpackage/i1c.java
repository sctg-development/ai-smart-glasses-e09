package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i1c<ReqT, RespT> extends yje<ReqT, RespT> {
    public abstract yje<?, ?> a();

    @Override // defpackage.yje
    public void close(fhf fhfVar, bda bdaVar) {
        a().close(fhfVar, bdaVar);
    }

    @Override // defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/1779")
    public cc0 getAttributes() {
        return a().getAttributes();
    }

    @Override // defpackage.yje
    public String getAuthority() {
        return a().getAuthority();
    }

    @Override // defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/4692")
    public jbe getSecurityLevel() {
        return a().getSecurityLevel();
    }

    @Override // defpackage.yje
    public boolean isCancelled() {
        return a().isCancelled();
    }

    @Override // defpackage.yje
    public boolean isReady() {
        return a().isReady();
    }

    @Override // defpackage.yje
    public void request(int i) {
        a().request(i);
    }

    @Override // defpackage.yje
    public void sendHeaders(bda bdaVar) {
        a().sendHeaders(bdaVar);
    }

    @Override // defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/1704")
    public void setCompression(String str) {
        a().setCompression(str);
    }

    @Override // defpackage.yje
    public void setMessageCompression(boolean z) {
        a().setMessageCompression(z);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
