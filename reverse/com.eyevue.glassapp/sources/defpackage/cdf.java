package defpackage;

import com.squareup.okhttp.ConnectionSpec;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1785")
public final class cdf {

    public static final class a extends gke {
        public final SSLSocketFactory a;
        public final ns2 b;

        public a(SSLSocketFactory sSLSocketFactory) {
            this(sSLSocketFactory, cjb.t);
        }

        public ns2 getConnectionSpec() {
            return this.b;
        }

        public SSLSocketFactory getFactory() {
            return this.a;
        }

        public a(SSLSocketFactory sSLSocketFactory, ns2 ns2Var) {
            this.a = (SSLSocketFactory) bqc.checkNotNull(sSLSocketFactory, "factory");
            this.b = (ns2) bqc.checkNotNull(ns2Var, "connectionSpec");
        }
    }

    private cdf() {
    }

    public static gke create(SSLSocketFactory sSLSocketFactory) {
        return new a(sSLSocketFactory);
    }

    public static gke create(SSLSocketFactory sSLSocketFactory, ConnectionSpec connectionSpec) {
        return new a(sSLSocketFactory, k9h.a(connectionSpec));
    }
}
