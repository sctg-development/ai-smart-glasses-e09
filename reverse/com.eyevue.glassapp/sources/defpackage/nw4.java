package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1770")
public final class nw4 {

    @h55("https://github.com/grpc/grpc-java/issues/6138")
    public static final cc0.c<String> d = cc0.c.create("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");
    public final List<SocketAddress> a;
    public final cc0 b;
    public final int c;

    @h55("https://github.com/grpc/grpc-java/issues/4972")
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public nw4(List<SocketAddress> list) {
        this(list, cc0.c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw4)) {
            return false;
        }
        nw4 nw4Var = (nw4) obj;
        if (this.a.size() != nw4Var.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (!this.a.get(i).equals(nw4Var.a.get(i))) {
                return false;
            }
        }
        return this.b.equals(nw4Var.b);
    }

    public List<SocketAddress> getAddresses() {
        return this.a;
    }

    public cc0 getAttributes() {
        return this.b;
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "[" + this.a + rc4.b + this.b + "]";
    }

    public nw4(List<SocketAddress> list, cc0 cc0Var) {
        bqc.checkArgument(!list.isEmpty(), "addrs is empty");
        List<SocketAddress> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.a = listUnmodifiableList;
        this.b = (cc0) bqc.checkNotNull(cc0Var, "attrs");
        this.c = listUnmodifiableList.hashCode();
    }

    public nw4(SocketAddress socketAddress) {
        this(socketAddress, cc0.c);
    }

    public nw4(SocketAddress socketAddress, cc0 cc0Var) {
        this((List<SocketAddress>) Collections.singletonList(socketAddress), cc0Var);
    }
}
