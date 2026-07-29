package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class yje<ReqT, RespT> {

    public static abstract class a<ReqT> {
        public void onCancel() {
        }

        public void onComplete() {
        }

        public void onHalfClose() {
        }

        public void onMessage(ReqT reqt) {
        }

        public void onReady() {
        }
    }

    public abstract void close(fhf fhfVar, bda bdaVar);

    @h55("https://github.com/grpc/grpc-java/issues/1779")
    public cc0 getAttributes() {
        return cc0.c;
    }

    @i1b
    public String getAuthority() {
        return null;
    }

    public abstract hea<ReqT, RespT> getMethodDescriptor();

    @h55("https://github.com/grpc/grpc-java/issues/4692")
    public jbe getSecurityLevel() {
        return jbe.NONE;
    }

    public abstract boolean isCancelled();

    public boolean isReady() {
        return true;
    }

    public abstract void request(int i);

    public abstract void sendHeaders(bda bdaVar);

    public abstract void sendMessage(RespT respt);

    public void setCompression(String str) {
    }

    public void setMessageCompression(boolean z) {
    }
}
