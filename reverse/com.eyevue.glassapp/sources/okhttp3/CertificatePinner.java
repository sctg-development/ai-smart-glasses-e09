package okhttp3;

import defpackage.a80;
import defpackage.ah8;
import defpackage.bkd;
import defpackage.cb8;
import defpackage.d92;
import defpackage.dm6;
import defpackage.dza;
import defpackage.j9h;
import defpackage.jo7;
import defpackage.k1b;
import defpackage.kug;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.t82;
import defpackage.tqh;
import defpackage.u82;
import defpackage.ulf;
import defpackage.zlf;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public final class CertificatePinner {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final CertificatePinner DEFAULT = new Builder().build();

    @k1b
    private final CertificateChainCleaner certificateChainCleaner;

    @dza
    private final Set<Pin> pins;

    public static final class Builder {

        @dza
        private final List<Pin> pins = new ArrayList();

        @dza
        public final Builder add(@dza String str, @dza String... strArr) {
            t08.checkNotNullParameter(str, "pattern");
            t08.checkNotNullParameter(strArr, "pins");
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str2 = strArr[i];
                i++;
                getPins().add(new Pin(str, str2));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @dza
        public final CertificatePinner build() {
            return new CertificatePinner(d92.toSet(this.pins), null, 2, 0 == true ? 1 : 0);
        }

        @dza
        public final List<Pin> getPins() {
            return this.pins;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final String pin(@dza Certificate certificate) {
            t08.checkNotNullParameter(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return t08.stringPlus("sha256/", sha256Hash((X509Certificate) certificate).base64());
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }

        @lb8
        @dza
        public final ByteString sha1Hash(@dza X509Certificate x509Certificate) {
            t08.checkNotNullParameter(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            t08.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha1();
        }

        @lb8
        @dza
        public final ByteString sha256Hash(@dza X509Certificate x509Certificate) {
            t08.checkNotNullParameter(x509Certificate, "<this>");
            ByteString.Companion companion = ByteString.Companion;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            t08.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha256();
        }

        private Companion() {
        }
    }

    public static final class Pin {

        @dza
        private final ByteString hash;

        @dza
        private final String hashAlgorithm;

        @dza
        private final String pattern;

        public Pin(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "pattern");
            t08.checkNotNullParameter(str2, "pin");
            if ((!ulf.startsWith$default(str, "*.", false, 2, null) || zlf.indexOf$default((CharSequence) str, "*", 1, false, 4, (Object) null) != -1) && ((!ulf.startsWith$default(str, "**.", false, 2, null) || zlf.indexOf$default((CharSequence) str, "*", 2, false, 4, (Object) null) != -1) && zlf.indexOf$default((CharSequence) str, "*", 0, false, 6, (Object) null) != -1)) {
                throw new IllegalArgumentException(t08.stringPlus("Unexpected pattern: ", str).toString());
            }
            String canonicalHost = HostnamesKt.toCanonicalHost(str);
            if (canonicalHost == null) {
                throw new IllegalArgumentException(t08.stringPlus("Invalid pattern: ", str));
            }
            this.pattern = canonicalHost;
            if (ulf.startsWith$default(str2, "sha1/", false, 2, null)) {
                this.hashAlgorithm = "sha1";
                ByteString.Companion companion = ByteString.Companion;
                String strSubstring = str2.substring(5);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                ByteString byteStringDecodeBase64 = companion.decodeBase64(strSubstring);
                if (byteStringDecodeBase64 == null) {
                    throw new IllegalArgumentException(t08.stringPlus("Invalid pin hash: ", str2));
                }
                this.hash = byteStringDecodeBase64;
                return;
            }
            if (!ulf.startsWith$default(str2, "sha256/", false, 2, null)) {
                throw new IllegalArgumentException(t08.stringPlus("pins must start with 'sha256/' or 'sha1/': ", str2));
            }
            this.hashAlgorithm = "sha256";
            ByteString.Companion companion2 = ByteString.Companion;
            String strSubstring2 = str2.substring(7);
            t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            ByteString byteStringDecodeBase65 = companion2.decodeBase64(strSubstring2);
            if (byteStringDecodeBase65 == null) {
                throw new IllegalArgumentException(t08.stringPlus("Invalid pin hash: ", str2));
            }
            this.hash = byteStringDecodeBase65;
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pin)) {
                return false;
            }
            Pin pin = (Pin) obj;
            return t08.areEqual(this.pattern, pin.pattern) && t08.areEqual(this.hashAlgorithm, pin.hashAlgorithm) && t08.areEqual(this.hash, pin.hash);
        }

        @dza
        public final ByteString getHash() {
            return this.hash;
        }

        @dza
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }

        @dza
        public final String getPattern() {
            return this.pattern;
        }

        public int hashCode() {
            return (((this.pattern.hashCode() * 31) + this.hashAlgorithm.hashCode()) * 31) + this.hash.hashCode();
        }

        public final boolean matchesCertificate(@dza X509Certificate x509Certificate) {
            t08.checkNotNullParameter(x509Certificate, "certificate");
            String str = this.hashAlgorithm;
            if (t08.areEqual(str, "sha256")) {
                return t08.areEqual(this.hash, CertificatePinner.Companion.sha256Hash(x509Certificate));
            }
            if (t08.areEqual(str, "sha1")) {
                return t08.areEqual(this.hash, CertificatePinner.Companion.sha1Hash(x509Certificate));
            }
            return false;
        }

        public final boolean matchesHostname(@dza String str) {
            t08.checkNotNullParameter(str, "hostname");
            if (ulf.startsWith$default(this.pattern, "**.", false, 2, null)) {
                int length = this.pattern.length() - 3;
                int length2 = str.length() - length;
                if (!ulf.regionMatches$default(str, str.length() - length, this.pattern, 3, length, false, 16, (Object) null)) {
                    return false;
                }
                if (length2 != 0 && str.charAt(length2 - 1) != '.') {
                    return false;
                }
            } else {
                if (!ulf.startsWith$default(this.pattern, "*.", false, 2, null)) {
                    return t08.areEqual(str, this.pattern);
                }
                int length3 = this.pattern.length() - 1;
                int length4 = str.length() - length3;
                if (!ulf.regionMatches$default(str, str.length() - length3, this.pattern, 1, length3, false, 16, (Object) null) || zlf.lastIndexOf$default((CharSequence) str, jo7.c, length4 - 1, false, 4, (Object) null) != -1) {
                    return false;
                }
            }
            return true;
        }

        @dza
        public String toString() {
            return this.hashAlgorithm + tqh.j + this.hash.base64();
        }
    }

    /* JADX INFO: renamed from: okhttp3.CertificatePinner$check$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ah8 implements dm6<List<? extends X509Certificate>> {
        final /* synthetic */ String $hostname;
        final /* synthetic */ List<Certificate> $peerCertificates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends Certificate> list, String str) {
            super(0);
            this.$peerCertificates = list;
            this.$hostname = str;
        }

        @Override // defpackage.dm6
        @dza
        public final List<? extends X509Certificate> invoke() {
            CertificateChainCleaner certificateChainCleaner$okhttp = CertificatePinner.this.getCertificateChainCleaner$okhttp();
            List<Certificate> listClean = certificateChainCleaner$okhttp == null ? null : certificateChainCleaner$okhttp.clean(this.$peerCertificates, this.$hostname);
            if (listClean == null) {
                listClean = this.$peerCertificates;
            }
            List<Certificate> list = listClean;
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((X509Certificate) ((Certificate) it.next()));
            }
            return arrayList;
        }
    }

    public CertificatePinner(@dza Set<Pin> set, @k1b CertificateChainCleaner certificateChainCleaner) {
        t08.checkNotNullParameter(set, "pins");
        this.pins = set;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    @lb8
    @dza
    public static final String pin(@dza Certificate certificate) {
        return Companion.pin(certificate);
    }

    @lb8
    @dza
    public static final ByteString sha1Hash(@dza X509Certificate x509Certificate) {
        return Companion.sha1Hash(x509Certificate);
    }

    @lb8
    @dza
    public static final ByteString sha256Hash(@dza X509Certificate x509Certificate) {
        return Companion.sha256Hash(x509Certificate);
    }

    public final void check(@dza String str, @dza List<? extends Certificate> list) throws SSLPeerUnverifiedException {
        t08.checkNotNullParameter(str, "hostname");
        t08.checkNotNullParameter(list, "peerCertificates");
        check$okhttp(str, new AnonymousClass1(list, str));
    }

    public final void check$okhttp(@dza String str, @dza dm6<? extends List<? extends X509Certificate>> dm6Var) throws SSLPeerUnverifiedException {
        t08.checkNotNullParameter(str, "hostname");
        t08.checkNotNullParameter(dm6Var, "cleanedPeerCertificatesFn");
        List<Pin> listFindMatchingPins = findMatchingPins(str);
        if (listFindMatchingPins.isEmpty()) {
            return;
        }
        List<? extends X509Certificate> listInvoke = dm6Var.invoke();
        for (X509Certificate x509Certificate : listInvoke) {
            ByteString byteStringSha256Hash = null;
            ByteString byteStringSha1Hash = null;
            for (Pin pin : listFindMatchingPins) {
                String hashAlgorithm = pin.getHashAlgorithm();
                if (t08.areEqual(hashAlgorithm, "sha256")) {
                    if (byteStringSha256Hash == null) {
                        byteStringSha256Hash = Companion.sha256Hash(x509Certificate);
                    }
                    if (t08.areEqual(pin.getHash(), byteStringSha256Hash)) {
                        return;
                    }
                } else {
                    if (!t08.areEqual(hashAlgorithm, "sha1")) {
                        throw new AssertionError(t08.stringPlus("unsupported hashAlgorithm: ", pin.getHashAlgorithm()));
                    }
                    if (byteStringSha1Hash == null) {
                        byteStringSha1Hash = Companion.sha1Hash(x509Certificate);
                    }
                    if (t08.areEqual(pin.getHash(), byteStringSha1Hash)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : listInvoke) {
            sb.append("\n    ");
            sb.append(Companion.pin(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(j9h.c);
        for (Pin pin2 : listFindMatchingPins) {
            sb.append("\n    ");
            sb.append(pin2);
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof CertificatePinner) {
            CertificatePinner certificatePinner = (CertificatePinner) obj;
            if (t08.areEqual(certificatePinner.pins, this.pins) && t08.areEqual(certificatePinner.certificateChainCleaner, this.certificateChainCleaner)) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final List<Pin> findMatchingPins(@dza String str) {
        t08.checkNotNullParameter(str, "hostname");
        Set<Pin> set = this.pins;
        List<Pin> listEmptyList = t82.emptyList();
        for (Object obj : set) {
            if (((Pin) obj).matchesHostname(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                kug.asMutableList(listEmptyList).add(obj);
            }
        }
        return listEmptyList;
    }

    @k1b
    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    @dza
    public final Set<Pin> getPins() {
        return this.pins;
    }

    public int hashCode() {
        int iHashCode = (1517 + this.pins.hashCode()) * 41;
        CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        return iHashCode + (certificateChainCleaner != null ? certificateChainCleaner.hashCode() : 0);
    }

    @dza
    public final CertificatePinner withCertificateChainCleaner$okhttp(@dza CertificateChainCleaner certificateChainCleaner) {
        t08.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
        return t08.areEqual(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    @qz3(message = "replaced with {@link #check(String, List)}.", replaceWith = @bkd(expression = "check(hostname, peerCertificates.toList())", imports = {}))
    public final void check(@dza String str, @dza Certificate... certificateArr) throws SSLPeerUnverifiedException {
        t08.checkNotNullParameter(str, "hostname");
        t08.checkNotNullParameter(certificateArr, "peerCertificates");
        check(str, a80.toList(certificateArr));
    }

    public /* synthetic */ CertificatePinner(Set set, CertificateChainCleaner certificateChainCleaner, int i, oo3 oo3Var) {
        this(set, (i & 2) != 0 ? null : certificateChainCleaner);
    }
}
