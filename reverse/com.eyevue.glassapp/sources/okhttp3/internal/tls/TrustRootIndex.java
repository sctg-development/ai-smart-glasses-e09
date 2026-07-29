package okhttp3.internal.tls;

import defpackage.dza;
import defpackage.k1b;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes7.dex */
public interface TrustRootIndex {
    @k1b
    X509Certificate findByIssuerAndSignature(@dza X509Certificate x509Certificate);
}
