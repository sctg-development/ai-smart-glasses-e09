package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jf6<ReqT, RespT> extends g1c<ReqT, RespT> {

    public static abstract class a<ReqT, RespT> extends jf6<ReqT, RespT> {
        public final l02<ReqT, RespT> a;

        public a(l02<ReqT, RespT> l02Var) {
            this.a = l02Var;
        }

        @Override // defpackage.jf6, defpackage.g1c
        public l02<ReqT, RespT> a() {
            return this.a;
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ void cancel(@i1b String str, @i1b Throwable th) {
            super.cancel(str, th);
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ cc0 getAttributes() {
            return super.getAttributes();
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ void halfClose() {
            super.halfClose();
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ boolean isReady() {
            return super.isReady();
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ void request(int i) {
            super.request(i);
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public /* bridge */ /* synthetic */ void setMessageCompression(boolean z) {
            super.setMessageCompression(z);
        }

        @Override // defpackage.jf6, defpackage.g1c
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Override // defpackage.g1c
    public abstract l02<ReqT, RespT> a();

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ void cancel(@i1b String str, @i1b Throwable th) {
        super.cancel(str, th);
    }

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ cc0 getAttributes() {
        return super.getAttributes();
    }

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ void halfClose() {
        super.halfClose();
    }

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ boolean isReady() {
        return super.isReady();
    }

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ void request(int i) {
        super.request(i);
    }

    @Override // defpackage.l02
    public void sendMessage(ReqT reqt) {
        a().sendMessage(reqt);
    }

    @Override // defpackage.g1c, defpackage.l02
    public /* bridge */ /* synthetic */ void setMessageCompression(boolean z) {
        super.setMessageCompression(z);
    }

    @Override // defpackage.l02
    public void start(l02.a<RespT> aVar, bda bdaVar) {
        a().start(aVar, bdaVar);
    }

    @Override // defpackage.g1c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
