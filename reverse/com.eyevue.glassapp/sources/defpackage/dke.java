package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dke<RespT> extends dm1<RespT> {
    public void disableAutoRequest() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isCancelled();

    @Override // defpackage.dm1
    public abstract boolean isReady();

    @Override // defpackage.dm1
    public abstract void request(int i);

    public abstract void setCompression(String str);

    @Override // defpackage.dm1
    public abstract void setMessageCompression(boolean z);

    public abstract void setOnCancelHandler(Runnable runnable);

    @h55("https://github.com/grpc/grpc-java/issues/8467")
    public void setOnCloseHandler(Runnable runnable) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.dm1
    public abstract void setOnReadyHandler(Runnable runnable);
}
