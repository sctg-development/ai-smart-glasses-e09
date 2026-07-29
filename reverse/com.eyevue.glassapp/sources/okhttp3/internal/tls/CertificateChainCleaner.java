package okhttp3.internal.tls;

import defpackage.dza;
import defpackage.oo3;
import defpackage.t08;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CertificateChainCleaner {

    @dza
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final CertificateChainCleaner get(@dza X509TrustManager x509TrustManager) {
            t08.checkNotNullParameter(x509TrustManager, "trustManager");
            return Platform.Companion.get().buildCertificateChainCleaner(x509TrustManager);
        }

        private Companion() {
        }

        @dza
        public final CertificateChainCleaner get(@dza X509Certificate... x509CertificateArr) {
            t08.checkNotNullParameter(x509CertificateArr, "caCerts");
            return new BasicCertificateChainCleaner(new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length)));
        }
    }

    @dza
    public abstract List<Certificate> clean(@dza List<? extends Certificate> list, @dza String str) throws SSLPeerUnverifiedException;
}
