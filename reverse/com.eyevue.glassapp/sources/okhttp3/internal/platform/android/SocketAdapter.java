package okhttp3.internal.platform.android;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public interface SocketAdapter {

    public static final class DefaultImpls {
        public static boolean matchesSocketFactory(@dza SocketAdapter socketAdapter, @dza SSLSocketFactory sSLSocketFactory) {
            t08.checkNotNullParameter(socketAdapter, "this");
            t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
            return false;
        }

        @k1b
        public static X509TrustManager trustManager(@dza SocketAdapter socketAdapter, @dza SSLSocketFactory sSLSocketFactory) {
            t08.checkNotNullParameter(socketAdapter, "this");
            t08.checkNotNullParameter(sSLSocketFactory, "sslSocketFactory");
            return null;
        }
    }

    void configureTlsExtensions(@dza SSLSocket sSLSocket, @k1b String str, @dza List<? extends Protocol> list);

    @k1b
    String getSelectedProtocol(@dza SSLSocket sSLSocket);

    boolean isSupported();

    boolean matchesSocket(@dza SSLSocket sSLSocket);

    boolean matchesSocketFactory(@dza SSLSocketFactory sSLSocketFactory);

    @k1b
    X509TrustManager trustManager(@dza SSLSocketFactory sSLSocketFactory);
}
