package defpackage;

import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes6.dex */
public final class ns2 {
    public static final kx1[] e;
    public static final ns2 f;
    public static final ns2 g;
    public static final ns2 h;
    public final boolean a;
    public final String[] b;
    public final String[] c;
    public final boolean d;

    static {
        kx1[] kx1VarArr = {kx1.TLS_AES_128_GCM_SHA256, kx1.TLS_AES_256_GCM_SHA384, kx1.TLS_CHACHA20_POLY1305_SHA256, kx1.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, kx1.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, kx1.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, kx1.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, kx1.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, kx1.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, kx1.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, kx1.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, kx1.TLS_RSA_WITH_AES_128_GCM_SHA256, kx1.TLS_RSA_WITH_AES_256_GCM_SHA384, kx1.TLS_RSA_WITH_AES_128_CBC_SHA, kx1.TLS_RSA_WITH_AES_256_CBC_SHA, kx1.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        e = kx1VarArr;
        b bVarCipherSuites = new b(true).cipherSuites(kx1VarArr);
        pdg pdgVar = pdg.TLS_1_3;
        pdg pdgVar2 = pdg.TLS_1_2;
        ns2 ns2VarBuild = bVarCipherSuites.tlsVersions(pdgVar, pdgVar2).supportsTlsExtensions(true).build();
        f = ns2VarBuild;
        g = new b(ns2VarBuild).tlsVersions(pdgVar, pdgVar2, pdg.TLS_1_1, pdg.TLS_1_0).supportsTlsExtensions(true).build();
        h = new b(false).build();
    }

    private static <T> boolean contains(T[] tArr, T t) {
        for (T t2 : tArr) {
            if (b9h.equal(t, t2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean nonEmptyIntersection(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                if (contains(strArr2, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    private ns2 supportedSpec(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        if (this.b != null) {
            enabledCipherSuites = (String[]) b9h.intersect(String.class, this.b, sSLSocket.getEnabledCipherSuites());
        } else {
            enabledCipherSuites = null;
        }
        if (z && Arrays.asList(sSLSocket.getSupportedCipherSuites()).contains("TLS_FALLBACK_SCSV")) {
            if (enabledCipherSuites == null) {
                enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            }
            int length = enabledCipherSuites.length;
            String[] strArr = new String[length + 1];
            System.arraycopy(enabledCipherSuites, 0, strArr, 0, enabledCipherSuites.length);
            strArr[length] = "TLS_FALLBACK_SCSV";
            enabledCipherSuites = strArr;
        }
        return new b(this).cipherSuites(enabledCipherSuites).tlsVersions((String[]) b9h.intersect(String.class, this.c, sSLSocket.getEnabledProtocols())).build();
    }

    public void apply(SSLSocket sSLSocket, boolean z) {
        ns2 ns2VarSupportedSpec = supportedSpec(sSLSocket, z);
        sSLSocket.setEnabledProtocols(ns2VarSupportedSpec.c);
        String[] strArr = ns2VarSupportedSpec.b;
        if (strArr != null) {
            sSLSocket.setEnabledCipherSuites(strArr);
        }
    }

    public List<kx1> cipherSuites() {
        String[] strArr = this.b;
        if (strArr == null) {
            return null;
        }
        kx1[] kx1VarArr = new kx1[strArr.length];
        int i = 0;
        while (true) {
            String[] strArr2 = this.b;
            if (i >= strArr2.length) {
                return b9h.immutableList(kx1VarArr);
            }
            kx1VarArr[i] = kx1.forJavaName(strArr2[i]);
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ns2)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ns2 ns2Var = (ns2) obj;
        boolean z = this.a;
        if (z != ns2Var.a) {
            return false;
        }
        return !z || (Arrays.equals(this.b, ns2Var.b) && Arrays.equals(this.c, ns2Var.c) && this.d == ns2Var.d);
    }

    public int hashCode() {
        if (this.a) {
            return ((((527 + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c)) * 31) + (!this.d ? 1 : 0);
        }
        return 17;
    }

    public boolean isCompatible(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        if (!nonEmptyIntersection(this.c, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        if (this.b == null) {
            return sSLSocket.getEnabledCipherSuites().length > 0;
        }
        return nonEmptyIntersection(this.b, sSLSocket.getEnabledCipherSuites());
    }

    public boolean isTls() {
        return this.a;
    }

    public boolean supportsTlsExtensions() {
        return this.d;
    }

    public List<pdg> tlsVersions() {
        pdg[] pdgVarArr = new pdg[this.c.length];
        int i = 0;
        while (true) {
            String[] strArr = this.c;
            if (i >= strArr.length) {
                return b9h.immutableList(pdgVarArr);
            }
            pdgVarArr[i] = pdg.forJavaName(strArr[i]);
            i++;
        }
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        List<kx1> listCipherSuites = cipherSuites();
        return "ConnectionSpec(cipherSuites=" + (listCipherSuites == null ? "[use default]" : listCipherSuites.toString()) + ", tlsVersions=" + tlsVersions() + ", supportsTlsExtensions=" + this.d + wja.d;
    }

    public static final class b {
        public boolean a;
        public String[] b;
        public String[] c;
        public boolean d;

        public b(boolean z) {
            this.a = z;
        }

        public ns2 build() {
            return new ns2(this);
        }

        public b cipherSuites(kx1... kx1VarArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[kx1VarArr.length];
            for (int i = 0; i < kx1VarArr.length; i++) {
                strArr[i] = kx1VarArr[i].a;
            }
            this.b = strArr;
            return this;
        }

        public b supportsTlsExtensions(boolean z) {
            if (!this.a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.d = z;
            return this;
        }

        public b tlsVersions(pdg... pdgVarArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (pdgVarArr.length == 0) {
                throw new IllegalArgumentException("At least one TlsVersion is required");
            }
            String[] strArr = new String[pdgVarArr.length];
            for (int i = 0; i < pdgVarArr.length; i++) {
                strArr[i] = pdgVarArr[i].a;
            }
            this.c = strArr;
            return this;
        }

        public b(ns2 ns2Var) {
            this.a = ns2Var.a;
            this.b = ns2Var.b;
            this.c = ns2Var.c;
            this.d = ns2Var.d;
        }

        public b cipherSuites(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr == null) {
                this.b = null;
            } else {
                this.b = (String[]) strArr.clone();
            }
            return this;
        }

        public b tlsVersions(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr == null) {
                this.c = null;
            } else {
                this.c = (String[]) strArr.clone();
            }
            return this;
        }
    }

    private ns2(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
    }
}
