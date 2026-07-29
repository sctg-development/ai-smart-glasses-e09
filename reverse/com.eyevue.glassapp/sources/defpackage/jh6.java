package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jh6<ReqT, RespT> extends i1c<ReqT, RespT> {

    public static abstract class a<ReqT, RespT> extends jh6<ReqT, RespT> {
        public final yje<ReqT, RespT> a;

        public a(yje<ReqT, RespT> yjeVar) {
            this.a = yjeVar;
        }

        @Override // defpackage.jh6, defpackage.i1c
        public yje<ReqT, RespT> a() {
            return this.a;
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ void close(fhf fhfVar, bda bdaVar) {
            super.close(fhfVar, bdaVar);
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        @h55("https://github.com/grpc/grpc-java/issues/1779")
        public /* bridge */ /* synthetic */ cc0 getAttributes() {
            return super.getAttributes();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ String getAuthority() {
            return super.getAuthority();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        @h55("https://github.com/grpc/grpc-java/issues/4692")
        public /* bridge */ /* synthetic */ jbe getSecurityLevel() {
            return super.getSecurityLevel();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ boolean isReady() {
            return super.isReady();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ void request(int i) {
            super.request(i);
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ void sendHeaders(bda bdaVar) {
            super.sendHeaders(bdaVar);
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        @h55("https://github.com/grpc/grpc-java/issues/1704")
        public /* bridge */ /* synthetic */ void setCompression(String str) {
            super.setCompression(str);
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public /* bridge */ /* synthetic */ void setMessageCompression(boolean z) {
            super.setMessageCompression(z);
        }

        @Override // defpackage.jh6, defpackage.i1c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Override // defpackage.i1c
    public abstract yje<ReqT, RespT> a();

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ void close(fhf fhfVar, bda bdaVar) {
        super.close(fhfVar, bdaVar);
    }

    @Override // defpackage.i1c, defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/1779")
    public /* bridge */ /* synthetic */ cc0 getAttributes() {
        return super.getAttributes();
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ String getAuthority() {
        return super.getAuthority();
    }

    @Override // defpackage.yje
    public hea<ReqT, RespT> getMethodDescriptor() {
        return a().getMethodDescriptor();
    }

    @Override // defpackage.i1c, defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/4692")
    public /* bridge */ /* synthetic */ jbe getSecurityLevel() {
        return super.getSecurityLevel();
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ boolean isCancelled() {
        return super.isCancelled();
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ boolean isReady() {
        return super.isReady();
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ void request(int i) {
        super.request(i);
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ void sendHeaders(bda bdaVar) {
        super.sendHeaders(bdaVar);
    }

    @Override // defpackage.yje
    public void sendMessage(RespT respt) {
        a().sendMessage(respt);
    }

    @Override // defpackage.i1c, defpackage.yje
    @h55("https://github.com/grpc/grpc-java/issues/1704")
    public /* bridge */ /* synthetic */ void setCompression(String str) {
        super.setCompression(str);
    }

    @Override // defpackage.i1c, defpackage.yje
    public /* bridge */ /* synthetic */ void setMessageCompression(boolean z) {
        super.setMessageCompression(z);
    }

    @Override // defpackage.i1c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
