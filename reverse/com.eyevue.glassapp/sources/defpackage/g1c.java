package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g1c<ReqT, RespT> extends l02<ReqT, RespT> {
    public abstract l02<?, ?> a();

    @Override // defpackage.l02
    public void cancel(@i1b String str, @i1b Throwable th) {
        a().cancel(str, th);
    }

    @Override // defpackage.l02
    public cc0 getAttributes() {
        return a().getAttributes();
    }

    @Override // defpackage.l02
    public void halfClose() {
        a().halfClose();
    }

    @Override // defpackage.l02
    public boolean isReady() {
        return a().isReady();
    }

    @Override // defpackage.l02
    public void request(int i) {
        a().request(i);
    }

    @Override // defpackage.l02
    public void setMessageCompression(boolean z) {
        a().setMessageCompression(z);
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", a()).toString();
    }
}
