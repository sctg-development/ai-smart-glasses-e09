package defpackage;

import java.net.SocketAddress;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public abstract class me9 {

    public static final class a {
        public final ie9<?> a;
        public final String b;

        private a(ie9<?> ie9Var, String str) {
            this.a = ie9Var;
            this.b = str;
        }

        public static a channelBuilder(ie9<?> ie9Var) {
            return new a((ie9) bqc.checkNotNull(ie9Var), null);
        }

        public static a error(String str) {
            return new a(null, (String) bqc.checkNotNull(str));
        }

        public ie9<?> getChannelBuilder() {
            return this.a;
        }

        public String getError() {
            return this.b;
        }
    }

    public static final class b extends RuntimeException {
        private static final long serialVersionUID = 1;

        public b(String str) {
            super(str);
        }
    }

    public static me9 provider() {
        me9 me9VarD = ne9.getDefaultRegistry().d();
        if (me9VarD != null) {
            return me9VarD;
        }
        throw new b("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }

    public abstract Collection<Class<? extends SocketAddress>> a();

    public abstract ie9<?> builderForAddress(String str, int i);

    public abstract ie9<?> builderForTarget(String str);

    public abstract boolean isAvailable();

    public a newChannelBuilder(String str, ds1 ds1Var) {
        return a.error("ChannelCredentials are unsupported");
    }

    public abstract int priority();
}
