package defpackage;

import java.io.Closeable;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public interface h22 extends Closeable {

    public static final class a {
        public os1 a;
        public String b = "unknown-authority";
        public cc0 c = cc0.c;

        @i1b
        public String d;

        @i1b
        public ia7 e;

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b.equals(aVar.b) && this.c.equals(aVar.c) && v3b.equal(this.d, aVar.d) && v3b.equal(this.e, aVar.e);
        }

        public String getAuthority() {
            return this.b;
        }

        public os1 getChannelLogger() {
            return this.a;
        }

        public cc0 getEagAttributes() {
            return this.c;
        }

        @i1b
        public ia7 getHttpConnectProxiedSocketAddress() {
            return this.e;
        }

        @i1b
        public String getUserAgent() {
            return this.d;
        }

        public int hashCode() {
            return v3b.hashCode(this.b, this.c, this.d, this.e);
        }

        public a setAuthority(String str) {
            this.b = (String) bqc.checkNotNull(str, "authority");
            return this;
        }

        public a setChannelLogger(os1 os1Var) {
            this.a = os1Var;
            return this;
        }

        public a setEagAttributes(cc0 cc0Var) {
            bqc.checkNotNull(cc0Var, "eagAttributes");
            this.c = cc0Var;
            return this;
        }

        public a setHttpConnectProxiedSocketAddress(@i1b ia7 ia7Var) {
            this.e = ia7Var;
            return this;
        }

        public a setUserAgent(@i1b String str) {
            this.d = str;
            return this;
        }
    }

    public static final class b {
        public final h22 a;

        @i1b
        public final zl1 b;

        public b(h22 h22Var, @i1b zl1 zl1Var) {
            this.a = (h22) bqc.checkNotNull(h22Var, "transportFactory");
            this.b = zl1Var;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    ScheduledExecutorService getScheduledExecutorService();

    Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes();

    sr2 newClientTransport(SocketAddress socketAddress, a aVar, os1 os1Var);

    @aw1
    @i1b
    b swapChannelCredentials(ds1 ds1Var);
}
