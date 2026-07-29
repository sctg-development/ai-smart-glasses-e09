package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public abstract class pke {

    public static final class a {
        public final xje<?> a;
        public final String b;

        private a(xje<?> xjeVar, String str) {
            this.a = xjeVar;
            this.b = str;
        }

        public static a error(String str) {
            return new a(null, (String) bqc.checkNotNull(str));
        }

        public static a serverBuilder(xje<?> xjeVar) {
            return new a((xje) bqc.checkNotNull(xjeVar), null);
        }

        public String getError() {
            return this.b;
        }

        public xje<?> getServerBuilder() {
            return this.a;
        }
    }

    public static pke provider() {
        pke pkeVarC = qke.getDefaultRegistry().c();
        if (pkeVarC != null) {
            return pkeVarC;
        }
        throw new me9.b("No functional server found. Try adding a dependency on the grpc-netty or grpc-netty-shaded artifact");
    }

    public abstract xje<?> a(int i);

    public abstract boolean b();

    public a c(int i, gke gkeVar) {
        return a.error("ServerCredentials are unsupported");
    }

    public abstract int d();
}
