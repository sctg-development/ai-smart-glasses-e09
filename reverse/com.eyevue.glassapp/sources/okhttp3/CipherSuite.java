package okhttp3;

import com.zlw.main.recorderlib.recorder.RecordService;
import defpackage.bkd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.tqh;
import defpackage.ulf;
import defpackage.uq9;
import defpackage.uz3;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes7.dex */
public final class CipherSuite {

    @dza
    public static final Companion Companion;

    @dza
    private static final Map<String, CipherSuite> INSTANCES;

    @dza
    private static final Comparator<String> ORDER_BY_NAME;

    @dza
    @cb8
    public static final CipherSuite TLS_AES_128_CCM_8_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_AES_128_CCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_CHACHA20_POLY1305_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_DSS_WITH_DES_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DHE_RSA_WITH_DES_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_RC4_40_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_DES_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_DH_anon_WITH_RC4_128_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDHE_RSA_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_RSA_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_anon_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_ECDH_anon_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_EMPTY_RENEGOTIATION_INFO_SCSV;

    @dza
    @cb8
    public static final CipherSuite TLS_FALLBACK_SCSV;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_PSK_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_PSK_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_PSK_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_PSK_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_EXPORT_WITH_DES40_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_EXPORT_WITH_RC4_40_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_3DES_EDE_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_AES_256_GCM_SHA384;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_128_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_256_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_DES_CBC_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_NULL_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA256;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_RC4_128_MD5;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_RC4_128_SHA;

    @dza
    @cb8
    public static final CipherSuite TLS_RSA_WITH_SEED_CBC_SHA;

    @dza
    private final String javaName;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final CipherSuite init(String str, int i) {
            CipherSuite cipherSuite = new CipherSuite(str, null);
            CipherSuite.INSTANCES.put(str, cipherSuite);
            return cipherSuite;
        }

        private final String secondaryName(String str) {
            if (ulf.startsWith$default(str, "TLS_", false, 2, null)) {
                String strSubstring = str.substring(4);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                return t08.stringPlus("SSL_", strSubstring);
            }
            if (!ulf.startsWith$default(str, "SSL_", false, 2, null)) {
                return str;
            }
            String strSubstring2 = str.substring(4);
            t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            return t08.stringPlus("TLS_", strSubstring2);
        }

        @lb8
        @dza
        public final synchronized CipherSuite forJavaName(@dza String str) {
            CipherSuite cipherSuite;
            try {
                t08.checkNotNullParameter(str, "javaName");
                cipherSuite = (CipherSuite) CipherSuite.INSTANCES.get(str);
                if (cipherSuite == null) {
                    cipherSuite = (CipherSuite) CipherSuite.INSTANCES.get(secondaryName(str));
                    if (cipherSuite == null) {
                        cipherSuite = new CipherSuite(str, null);
                    }
                    CipherSuite.INSTANCES.put(str, cipherSuite);
                }
            } catch (Throwable th) {
                throw th;
            }
            return cipherSuite;
        }

        @dza
        public final Comparator<String> getORDER_BY_NAME$okhttp() {
            return CipherSuite.ORDER_BY_NAME;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        ORDER_BY_NAME = new Comparator<String>() { // from class: okhttp3.CipherSuite$Companion$ORDER_BY_NAME$1
            @Override // java.util.Comparator
            public int compare(@dza String str, @dza String str2) {
                t08.checkNotNullParameter(str, "a");
                t08.checkNotNullParameter(str2, tqh.r);
                int iMin = Math.min(str.length(), str2.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str.charAt(i);
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt != cCharAt2) {
                        return t08.compare((int) cCharAt, (int) cCharAt2) < 0 ? -1 : 1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length != length2) {
                    return length < length2 ? -1 : 1;
                }
                return 0;
            }
        };
        INSTANCES = new LinkedHashMap();
        TLS_RSA_WITH_NULL_MD5 = companion.init("SSL_RSA_WITH_NULL_MD5", 1);
        TLS_RSA_WITH_NULL_SHA = companion.init("SSL_RSA_WITH_NULL_SHA", 2);
        TLS_RSA_EXPORT_WITH_RC4_40_MD5 = companion.init("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        TLS_RSA_WITH_RC4_128_MD5 = companion.init("SSL_RSA_WITH_RC4_128_MD5", 4);
        TLS_RSA_WITH_RC4_128_SHA = companion.init("SSL_RSA_WITH_RC4_128_SHA", 5);
        TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = companion.init("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        TLS_RSA_WITH_DES_CBC_SHA = companion.init("SSL_RSA_WITH_DES_CBC_SHA", 9);
        TLS_RSA_WITH_3DES_EDE_CBC_SHA = companion.init("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = companion.init("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        TLS_DHE_DSS_WITH_DES_CBC_SHA = companion.init("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = companion.init("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = companion.init("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        TLS_DHE_RSA_WITH_DES_CBC_SHA = companion.init("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = companion.init("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = companion.init("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        TLS_DH_anon_WITH_RC4_128_MD5 = companion.init("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = companion.init("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        TLS_DH_anon_WITH_DES_CBC_SHA = companion.init("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = companion.init("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        TLS_KRB5_WITH_DES_CBC_SHA = companion.init("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        TLS_KRB5_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        TLS_KRB5_WITH_RC4_128_SHA = companion.init("TLS_KRB5_WITH_RC4_128_SHA", 32);
        TLS_KRB5_WITH_DES_CBC_MD5 = companion.init("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = companion.init("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        TLS_KRB5_WITH_RC4_128_MD5 = companion.init("TLS_KRB5_WITH_RC4_128_MD5", 36);
        TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = companion.init("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        TLS_KRB5_EXPORT_WITH_RC4_40_SHA = companion.init("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = companion.init("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = companion.init("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        TLS_RSA_WITH_AES_128_CBC_SHA = companion.init("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        TLS_DHE_DSS_WITH_AES_128_CBC_SHA = companion.init("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        TLS_DHE_RSA_WITH_AES_128_CBC_SHA = companion.init("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        TLS_DH_anon_WITH_AES_128_CBC_SHA = companion.init("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        TLS_RSA_WITH_AES_256_CBC_SHA = companion.init("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        TLS_DHE_DSS_WITH_AES_256_CBC_SHA = companion.init("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        TLS_DHE_RSA_WITH_AES_256_CBC_SHA = companion.init("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        TLS_DH_anon_WITH_AES_256_CBC_SHA = companion.init("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        TLS_RSA_WITH_NULL_SHA256 = companion.init("TLS_RSA_WITH_NULL_SHA256", 59);
        TLS_RSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        TLS_RSA_WITH_AES_256_CBC_SHA256 = companion.init("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = companion.init("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = companion.init("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = companion.init("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = companion.init("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = companion.init("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = companion.init("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", BuiltinOperator.GATHER_ND);
        TLS_DH_anon_WITH_AES_128_CBC_SHA256 = companion.init("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        TLS_DH_anon_WITH_AES_256_CBC_SHA256 = companion.init("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = companion.init("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = companion.init("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = companion.init("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        TLS_PSK_WITH_RC4_128_SHA = companion.init("TLS_PSK_WITH_RC4_128_SHA", 138);
        TLS_PSK_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        TLS_PSK_WITH_AES_128_CBC_SHA = companion.init("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        TLS_PSK_WITH_AES_256_CBC_SHA = companion.init("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        TLS_RSA_WITH_SEED_CBC_SHA = companion.init("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        TLS_RSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        TLS_RSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = companion.init("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = companion.init("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", uq9.t1);
        TLS_DH_anon_WITH_AES_128_GCM_SHA256 = companion.init("TLS_DH_anon_WITH_AES_128_GCM_SHA256", uq9.y1);
        TLS_DH_anon_WITH_AES_256_GCM_SHA384 = companion.init("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        TLS_EMPTY_RENEGOTIATION_INFO_SCSV = companion.init("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        TLS_FALLBACK_SCSV = companion.init("TLS_FALLBACK_SCSV", 22016);
        TLS_ECDH_ECDSA_WITH_NULL_SHA = companion.init("TLS_ECDH_ECDSA_WITH_NULL_SHA", RecordService.d);
        TLS_ECDH_ECDSA_WITH_RC4_128_SHA = companion.init("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        TLS_ECDHE_ECDSA_WITH_NULL_SHA = companion.init("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = companion.init("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        TLS_ECDH_RSA_WITH_NULL_SHA = companion.init("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        TLS_ECDH_RSA_WITH_RC4_128_SHA = companion.init("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        TLS_ECDHE_RSA_WITH_NULL_SHA = companion.init("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        TLS_ECDHE_RSA_WITH_RC4_128_SHA = companion.init("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        TLS_ECDH_anon_WITH_NULL_SHA = companion.init("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        TLS_ECDH_anon_WITH_RC4_128_SHA = companion.init("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = companion.init("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        TLS_ECDH_anon_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        TLS_ECDH_anon_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = companion.init("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = companion.init("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = companion.init("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = companion.init("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = companion.init("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = companion.init("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = companion.init("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = companion.init("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = companion.init("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = companion.init("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = companion.init("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = companion.init("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256 = companion.init("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        TLS_AES_128_GCM_SHA256 = companion.init("TLS_AES_128_GCM_SHA256", 4865);
        TLS_AES_256_GCM_SHA384 = companion.init("TLS_AES_256_GCM_SHA384", 4866);
        TLS_CHACHA20_POLY1305_SHA256 = companion.init("TLS_CHACHA20_POLY1305_SHA256", 4867);
        TLS_AES_128_CCM_SHA256 = companion.init("TLS_AES_128_CCM_SHA256", 4868);
        TLS_AES_128_CCM_8_SHA256 = companion.init("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public /* synthetic */ CipherSuite(String str, oo3 oo3Var) {
        this(str);
    }

    @lb8
    @dza
    public static final synchronized CipherSuite forJavaName(@dza String str) {
        return Companion.forJavaName(str);
    }

    @fb8(name = "-deprecated_javaName")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "javaName", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_javaName, reason: not valid java name */
    public final String m3637deprecated_javaName() {
        return this.javaName;
    }

    @fb8(name = "javaName")
    @dza
    public final String javaName() {
        return this.javaName;
    }

    @dza
    public String toString() {
        return this.javaName;
    }

    private CipherSuite(String str) {
        this.javaName = str;
    }
}
