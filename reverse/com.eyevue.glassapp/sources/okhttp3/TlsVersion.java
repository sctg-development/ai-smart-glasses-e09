package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;

/* JADX INFO: loaded from: classes7.dex */
public enum TlsVersion {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private final String javaName;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @lb8
        @dza
        public final TlsVersion forJavaName(@dza String str) {
            t08.checkNotNullParameter(str, "javaName");
            int iHashCode = str.hashCode();
            if (iHashCode != 79201641) {
                if (iHashCode != 79923350) {
                    switch (iHashCode) {
                        case -503070503:
                            if (str.equals("TLSv1.1")) {
                                return TlsVersion.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (str.equals("TLSv1.2")) {
                                return TlsVersion.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (str.equals("TLSv1.3")) {
                                return TlsVersion.TLS_1_3;
                            }
                            break;
                    }
                } else if (str.equals("TLSv1")) {
                    return TlsVersion.TLS_1_0;
                }
            } else if (str.equals("SSLv3")) {
                return TlsVersion.SSL_3_0;
            }
            throw new IllegalArgumentException(t08.stringPlus("Unexpected TLS version: ", str));
        }

        private Companion() {
        }
    }

    TlsVersion(String str) {
        this.javaName = str;
    }

    @lb8
    @dza
    public static final TlsVersion forJavaName(@dza String str) {
        return Companion.forJavaName(str);
    }

    @fb8(name = "-deprecated_javaName")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "javaName", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_javaName, reason: not valid java name */
    public final String m3744deprecated_javaName() {
        return this.javaName;
    }

    @fb8(name = "javaName")
    @dza
    public final String javaName() {
        return this.javaName;
    }
}
