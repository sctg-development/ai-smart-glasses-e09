package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes6.dex */
public final class ia7 extends l0d {
    private static final long serialVersionUID = 0;
    public final SocketAddress a;
    public final InetSocketAddress b;

    @i1b
    public final String c;

    @i1b
    public final String d;

    public static final class b {
        public SocketAddress a;
        public InetSocketAddress b;

        @i1b
        public String c;

        @i1b
        public String d;

        public ia7 build() {
            return new ia7(this.a, this.b, this.c, this.d);
        }

        public b setPassword(@i1b String str) {
            this.d = str;
            return this;
        }

        public b setProxyAddress(SocketAddress socketAddress) {
            this.a = (SocketAddress) bqc.checkNotNull(socketAddress, "proxyAddress");
            return this;
        }

        public b setTargetAddress(InetSocketAddress inetSocketAddress) {
            this.b = (InetSocketAddress) bqc.checkNotNull(inetSocketAddress, "targetAddress");
            return this;
        }

        public b setUsername(@i1b String str) {
            this.c = str;
            return this;
        }

        private b() {
        }
    }

    public static b newBuilder() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ia7)) {
            return false;
        }
        ia7 ia7Var = (ia7) obj;
        return v3b.equal(this.a, ia7Var.a) && v3b.equal(this.b, ia7Var.b) && v3b.equal(this.c, ia7Var.c) && v3b.equal(this.d, ia7Var.d);
    }

    @i1b
    public String getPassword() {
        return this.d;
    }

    public SocketAddress getProxyAddress() {
        return this.a;
    }

    public InetSocketAddress getTargetAddress() {
        return this.b;
    }

    @i1b
    public String getUsername() {
        return this.c;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return tia.toStringHelper(this).add("proxyAddr", this.a).add("targetAddr", this.b).add(o77.c, this.c).add("hasPassword", this.d != null).toString();
    }

    private ia7(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, @i1b String str, @i1b String str2) {
        bqc.checkNotNull(socketAddress, "proxyAddress");
        bqc.checkNotNull(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            bqc.checkState(!((InetSocketAddress) socketAddress).isUnresolved(), "The proxy address %s is not resolved", socketAddress);
        }
        this.a = socketAddress;
        this.b = inetSocketAddress;
        this.c = str;
        this.d = str2;
    }
}
