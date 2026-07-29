package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/2861")
@e9g
public abstract class xke extends vif {

    public static abstract class a {
        public abstract xke newServerStreamTracer(String str, bda bdaVar);
    }

    @Deprecated
    public static final class b<ReqT, RespT> extends jh6<ReqT, RespT> {
        public final c<ReqT, RespT> a;

        private b(c<ReqT, RespT> cVar) {
            this.a = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <ReqT, RespT> b<ReqT, RespT> create(c<ReqT, RespT> cVar) {
            return new b<>(cVar);
        }

        @Override // defpackage.jh6, defpackage.i1c
        public yje<ReqT, RespT> a() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public cc0 getAttributes() {
            return this.a.getAttributes();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public String getAuthority() {
            return this.a.getAuthority();
        }

        @Override // defpackage.jh6, defpackage.yje
        public hea<ReqT, RespT> getMethodDescriptor() {
            return this.a.getMethodDescriptor();
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public boolean isCancelled() {
            return false;
        }

        @Override // defpackage.jh6, defpackage.i1c, defpackage.yje
        public boolean isReady() {
            return false;
        }
    }

    public static abstract class c<ReqT, RespT> {
        public abstract cc0 getAttributes();

        @i1b
        public abstract String getAuthority();

        public abstract hea<ReqT, RespT> getMethodDescriptor();
    }

    public ax2 filterContext(ax2 ax2Var) {
        return ax2Var;
    }

    public void serverCallStarted(c<?, ?> cVar) {
        serverCallStarted(b.create(cVar));
    }

    @Deprecated
    public void serverCallStarted(yje<?, ?> yjeVar) {
    }
}
