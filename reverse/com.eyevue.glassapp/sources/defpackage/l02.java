package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l02<ReqT, RespT> {

    public static abstract class a<T> {
        public void onClose(fhf fhfVar, bda bdaVar) {
        }

        public void onHeaders(bda bdaVar) {
        }

        public void onMessage(T t) {
        }

        public void onReady() {
        }
    }

    public abstract void cancel(@i1b String str, @i1b Throwable th);

    @h55("https://github.com/grpc/grpc-java/issues/2607")
    public cc0 getAttributes() {
        return cc0.c;
    }

    public abstract void halfClose();

    public boolean isReady() {
        return true;
    }

    public abstract void request(int i);

    public abstract void sendMessage(ReqT reqt);

    public void setMessageCompression(boolean z) {
    }

    public abstract void start(a<RespT> aVar, bda bdaVar);
}
