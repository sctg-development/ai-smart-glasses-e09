package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class lf6 implements d22 {
    public abstract d22 a();

    @Override // defpackage.d22
    public void appendTimeoutInsight(fs7 fs7Var) {
        a().appendTimeoutInsight(fs7Var);
    }

    @Override // defpackage.d22
    public void cancel(fhf fhfVar) {
        a().cancel(fhfVar);
    }

    @Override // defpackage.fif
    public void flush() {
        a().flush();
    }

    @Override // defpackage.d22
    public cc0 getAttributes() {
        return a().getAttributes();
    }

    @Override // defpackage.d22
    public void halfClose() {
        a().halfClose();
    }

    @Override // defpackage.fif
    public boolean isReady() {
        return a().isReady();
    }

    @Override // defpackage.fif
    public void optimizeForDirectExecutor() {
        a().optimizeForDirectExecutor();
    }

    @Override // defpackage.fif
    public void request(int i) {
        a().request(i);
    }

    @Override // defpackage.d22
    public void setAuthority(String str) {
        a().setAuthority(str);
    }

    @Override // defpackage.fif
    public void setCompressor(mo2 mo2Var) {
        a().setCompressor(mo2Var);
    }

    @Override // defpackage.d22
    public void setDeadline(ii3 ii3Var) {
        a().setDeadline(ii3Var);
    }

    @Override // defpackage.d22
    public void setDecompressorRegistry(gk3 gk3Var) {
        a().setDecompressorRegistry(gk3Var);
    }

    @Override // defpackage.d22
    public void setFullStreamDecompression(boolean z) {
        a().setFullStreamDecompression(z);
    }

    @Override // defpackage.d22
    public void setMaxInboundMessageSize(int i) {
        a().setMaxInboundMessageSize(i);
    }

    @Override // defpackage.d22
    public void setMaxOutboundMessageSize(int i) {
        a().setMaxOutboundMessageSize(i);
    }

    @Override // defpackage.fif
    public void setMessageCompression(boolean z) {
        a().setMessageCompression(z);
    }

    @Override // defpackage.d22
    public void start(e22 e22Var) {
        a().start(e22Var);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }

    @Override // defpackage.fif
    public void writeMessage(InputStream inputStream) {
        a().writeMessage(inputStream);
    }
}
