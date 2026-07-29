package okhttp3.internal.platform.android;

import defpackage.dza;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes7.dex */
public final class StandardAndroidSocketAdapter extends AndroidSocketAdapter {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private final Class<?> paramClass;

    @dza
    private final Class<? super SSLSocketFactory> sslSocketFactoryClass;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ SocketAdapter buildIfSupported$default(Companion companion, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return companion.buildIfSupported(str);
        }

        @k1b
        public final SocketAdapter buildIfSupported(@dza String str) {
            t08.checkNotNullParameter(str, "packageName");
            try {
                Class<?> cls = Class.forName(t08.stringPlus(str, ".OpenSSLSocketImpl"));
                Class<?> cls2 = Class.forName(t08.stringPlus(str, ".OpenSSLSocketFactoryImpl"));
                Class<?> cls3 = Class.forName(t08.stringPlus(str, ".SSLParametersImpl"));
                t08.checkNotNullExpressionValue(cls3, "paramsClass");
                return new StandardAndroidSocketAdapter(cls, cls2, cls3);
            } catch (Exception e) {
                Platform.Companion.get().log("unable to load android socket classes", 5, e);
                return null;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardAndroidSocketAdapter(@dza Class<? super SSLSocket> cls, @dza Class<? super SSLSocketFactory> cls2, @dza Class<?> cls3) {
        super(cls);
        t08.checkNotNullParameter(cls, "sslSocketClass");
        t08.checkNotNullParameter(cls2, "sslSocketFactoryClass");
        t08.checkNotNullParameter(cls3, "paramClass");
        this.sslSocketFactoryClass = cls2;
        this.paramClass = cls3;
    }

    @Override // okhttp3.internal.platform.android.AndroidSocketAdapter, okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocketFactory(@dza SSLSocketFactory sSLSocketFactory) {
        t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
        return this.sslSocketFactoryClass.isInstance(sSLSocketFactory);
    }

    @Override // okhttp3.internal.platform.android.AndroidSocketAdapter, okhttp3.internal.platform.android.SocketAdapter
    @k1b
    public X509TrustManager trustManager(@dza SSLSocketFactory sSLSocketFactory) throws IllegalAccessException {
        t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
        Object fieldOrNull = Util.readFieldOrNull(sSLSocketFactory, this.paramClass, "sslParameters");
        t08.checkNotNull(fieldOrNull);
        X509TrustManager x509TrustManager = (X509TrustManager) Util.readFieldOrNull(fieldOrNull, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager == null ? (X509TrustManager) Util.readFieldOrNull(fieldOrNull, X509TrustManager.class, "trustManager") : x509TrustManager;
    }
}
