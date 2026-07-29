package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n02<ReqT> extends dm1<ReqT> {
    public abstract void cancel(@i1b String str, @i1b Throwable th);

    public void disableAutoRequestWithInitial(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.dm1
    public abstract boolean isReady();

    @Override // defpackage.dm1
    public abstract void request(int i);

    @Override // defpackage.dm1
    public abstract void setMessageCompression(boolean z);

    @Override // defpackage.dm1
    public abstract void setOnReadyHandler(Runnable runnable);
}
