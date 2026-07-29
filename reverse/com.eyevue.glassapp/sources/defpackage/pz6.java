package defpackage;

import com.blankj.utilcode.util.f;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes6.dex */
public final class pz6 {

    @h55("https://github.com/grpc/grpc-java/issues/1710")
    public static final cc0.c<SocketAddress> a = cc0.c.create("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");

    @h55("https://github.com/grpc/grpc-java/issues/1710")
    public static final cc0.c<SocketAddress> b = cc0.c.create("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");

    @h55("https://github.com/grpc/grpc-java/issues/1710")
    public static final cc0.c<SSLSession> c = cc0.c.create("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    @h55("https://github.com/grpc/grpc-java/issues/4972")
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private pz6() {
    }

    private static String authorityFromHostAndPort(String str, int i) {
        try {
            return new URI(null, null, str, i, null, null, null).getAuthority();
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid host or port: " + str + f.z + i, e);
        }
    }

    public static ie9<?> newChannelBuilder(String str, ds1 ds1Var) {
        return ne9.getDefaultRegistry().c(str, ds1Var);
    }

    public static ie9<?> newChannelBuilderForAddress(String str, int i, ds1 ds1Var) {
        return newChannelBuilder(authorityFromHostAndPort(str, i), ds1Var);
    }

    public static xje<?> newServerBuilderForPort(int i, gke gkeVar) {
        return qke.getDefaultRegistry().b(i, gkeVar);
    }
}
