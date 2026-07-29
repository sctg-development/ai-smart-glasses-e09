package okhttp3;

import defpackage.ah8;
import defpackage.bkd;
import defpackage.d92;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.kk8;
import defpackage.lb8;
import defpackage.mm8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.t82;
import defpackage.u82;
import defpackage.uz3;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
public final class Handshake {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private final CipherSuite cipherSuite;

    @dza
    private final List<Certificate> localCertificates;

    @dza
    private final kk8 peerCertificates$delegate;

    @dza
    private final TlsVersion tlsVersion;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private final List<Certificate> toImmutableList(Certificate[] certificateArr) {
            return certificateArr != null ? Util.immutableListOf(Arrays.copyOf(certificateArr, certificateArr.length)) : t82.emptyList();
        }

        @fb8(name = "-deprecated_get")
        @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "sslSession.handshake()", imports = {}))
        @dza
        /* JADX INFO: renamed from: -deprecated_get, reason: not valid java name */
        public final Handshake m3658deprecated_get(@dza SSLSession sSLSession) throws IOException {
            t08.checkNotNullParameter(sSLSession, "sslSession");
            return get(sSLSession);
        }

        @lb8
        @fb8(name = "get")
        @dza
        public final Handshake get(@dza SSLSession sSLSession) throws IOException {
            List<Certificate> listEmptyList;
            t08.checkNotNullParameter(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (t08.areEqual(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : t08.areEqual(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException(t08.stringPlus("cipherSuite == ", cipherSuite));
            }
            CipherSuite cipherSuiteForJavaName = CipherSuite.Companion.forJavaName(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (t08.areEqual("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            TlsVersion tlsVersionForJavaName = TlsVersion.Companion.forJavaName(protocol);
            try {
                listEmptyList = toImmutableList(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listEmptyList = t82.emptyList();
            }
            return new Handshake(tlsVersionForJavaName, cipherSuiteForJavaName, toImmutableList(sSLSession.getLocalCertificates()), new Handshake$Companion$handshake$1(listEmptyList));
        }

        private Companion() {
        }

        @lb8
        @dza
        public final Handshake get(@dza TlsVersion tlsVersion, @dza CipherSuite cipherSuite, @dza List<? extends Certificate> list, @dza List<? extends Certificate> list2) {
            t08.checkNotNullParameter(tlsVersion, "tlsVersion");
            t08.checkNotNullParameter(cipherSuite, "cipherSuite");
            t08.checkNotNullParameter(list, "peerCertificates");
            t08.checkNotNullParameter(list2, "localCertificates");
            return new Handshake(tlsVersion, cipherSuite, Util.toImmutableList(list2), new Handshake$Companion$get$1(Util.toImmutableList(list)));
        }
    }

    /* JADX INFO: renamed from: okhttp3.Handshake$peerCertificates$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ah8 implements dm6<List<? extends Certificate>> {
        final /* synthetic */ dm6<List<Certificate>> $peerCertificatesFn;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(dm6<? extends List<? extends Certificate>> dm6Var) {
            super(0);
            this.$peerCertificatesFn = dm6Var;
        }

        @Override // defpackage.dm6
        @dza
        public final List<? extends Certificate> invoke() {
            try {
                return this.$peerCertificatesFn.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return t82.emptyList();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Handshake(@dza TlsVersion tlsVersion, @dza CipherSuite cipherSuite, @dza List<? extends Certificate> list, @dza dm6<? extends List<? extends Certificate>> dm6Var) {
        t08.checkNotNullParameter(tlsVersion, "tlsVersion");
        t08.checkNotNullParameter(cipherSuite, "cipherSuite");
        t08.checkNotNullParameter(list, "localCertificates");
        t08.checkNotNullParameter(dm6Var, "peerCertificatesFn");
        this.tlsVersion = tlsVersion;
        this.cipherSuite = cipherSuite;
        this.localCertificates = list;
        this.peerCertificates$delegate = mm8.lazy(new AnonymousClass2(dm6Var));
    }

    @lb8
    @fb8(name = "get")
    @dza
    public static final Handshake get(@dza SSLSession sSLSession) throws IOException {
        return Companion.get(sSLSession);
    }

    private final String getName(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        t08.checkNotNullExpressionValue(type, "type");
        return type;
    }

    @fb8(name = "-deprecated_cipherSuite")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "cipherSuite", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_cipherSuite, reason: not valid java name */
    public final CipherSuite m3652deprecated_cipherSuite() {
        return this.cipherSuite;
    }

    @fb8(name = "-deprecated_localCertificates")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "localCertificates", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_localCertificates, reason: not valid java name */
    public final List<Certificate> m3653deprecated_localCertificates() {
        return this.localCertificates;
    }

    @fb8(name = "-deprecated_localPrincipal")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "localPrincipal", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_localPrincipal, reason: not valid java name */
    public final Principal m3654deprecated_localPrincipal() {
        return localPrincipal();
    }

    @fb8(name = "-deprecated_peerCertificates")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "peerCertificates", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_peerCertificates, reason: not valid java name */
    public final List<Certificate> m3655deprecated_peerCertificates() {
        return peerCertificates();
    }

    @fb8(name = "-deprecated_peerPrincipal")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "peerPrincipal", imports = {}))
    @k1b
    /* JADX INFO: renamed from: -deprecated_peerPrincipal, reason: not valid java name */
    public final Principal m3656deprecated_peerPrincipal() {
        return peerPrincipal();
    }

    @fb8(name = "-deprecated_tlsVersion")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "tlsVersion", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_tlsVersion, reason: not valid java name */
    public final TlsVersion m3657deprecated_tlsVersion() {
        return this.tlsVersion;
    }

    @fb8(name = "cipherSuite")
    @dza
    public final CipherSuite cipherSuite() {
        return this.cipherSuite;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof Handshake) {
            Handshake handshake = (Handshake) obj;
            if (handshake.tlsVersion == this.tlsVersion && t08.areEqual(handshake.cipherSuite, this.cipherSuite) && t08.areEqual(handshake.peerCertificates(), peerCertificates()) && t08.areEqual(handshake.localCertificates, this.localCertificates)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.tlsVersion.hashCode()) * 31) + this.cipherSuite.hashCode()) * 31) + peerCertificates().hashCode()) * 31) + this.localCertificates.hashCode();
    }

    @fb8(name = "localCertificates")
    @dza
    public final List<Certificate> localCertificates() {
        return this.localCertificates;
    }

    @fb8(name = "localPrincipal")
    @k1b
    public final Principal localPrincipal() {
        Object objFirstOrNull = d92.firstOrNull((List<? extends Object>) this.localCertificates);
        X509Certificate x509Certificate = objFirstOrNull instanceof X509Certificate ? (X509Certificate) objFirstOrNull : null;
        if (x509Certificate == null) {
            return null;
        }
        return x509Certificate.getSubjectX500Principal();
    }

    @fb8(name = "peerCertificates")
    @dza
    public final List<Certificate> peerCertificates() {
        return (List) this.peerCertificates$delegate.getValue();
    }

    @fb8(name = "peerPrincipal")
    @k1b
    public final Principal peerPrincipal() {
        Object objFirstOrNull = d92.firstOrNull((List<? extends Object>) peerCertificates());
        X509Certificate x509Certificate = objFirstOrNull instanceof X509Certificate ? (X509Certificate) objFirstOrNull : null;
        if (x509Certificate == null) {
            return null;
        }
        return x509Certificate.getSubjectX500Principal();
    }

    @fb8(name = "tlsVersion")
    @dza
    public final TlsVersion tlsVersion() {
        return this.tlsVersion;
    }

    @dza
    public String toString() {
        List<Certificate> listPeerCertificates = peerCertificates();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(listPeerCertificates, 10));
        Iterator<T> it = listPeerCertificates.iterator();
        while (it.hasNext()) {
            arrayList.add(getName((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{tlsVersion=");
        sb.append(this.tlsVersion);
        sb.append(" cipherSuite=");
        sb.append(this.cipherSuite);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List<Certificate> list = this.localCertificates;
        ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(getName((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    @lb8
    @dza
    public static final Handshake get(@dza TlsVersion tlsVersion, @dza CipherSuite cipherSuite, @dza List<? extends Certificate> list, @dza List<? extends Certificate> list2) {
        return Companion.get(tlsVersion, cipherSuite, list, list2);
    }
}
