package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@op4
public final class gx4 {
    public static final fx4 a = new a();

    public class a extends qt1 {
        @Override // defpackage.qt1
        @tv1
        public char[] a(char c) {
            return null;
        }

        @Override // defpackage.qt1, defpackage.fx4
        public String escape(String string) {
            return (String) bqc.checkNotNull(string);
        }
    }

    public static final class b {
        public final Map<Character, String> a;
        public char b;
        public char c;

        @tv1
        public String d;

        public class a extends j50 {

            @tv1
            public final char[] g;

            public a(Map replacementMap, char safeMin, char safeMax) {
                super((Map<Character, String>) replacementMap, safeMin, safeMax);
                this.g = b.this.d != null ? b.this.d.toCharArray() : null;
            }

            @Override // defpackage.j50
            @tv1
            public char[] c(char c) {
                return this.g;
            }
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @vn1
        public b addEscape(char c, String replacement) {
            bqc.checkNotNull(replacement);
            this.a.put(Character.valueOf(c), replacement);
            return this;
        }

        public fx4 build() {
            return new a(this.a, this.b, this.c);
        }

        @vn1
        public b setSafeRange(char safeMin, char safeMax) {
            this.b = safeMin;
            this.c = safeMax;
            return this;
        }

        @vn1
        public b setUnsafeReplacement(String unsafeReplacement) {
            this.d = unsafeReplacement;
            return this;
        }

        private b() {
            this.a = new HashMap();
            this.b = (char) 0;
            this.c = (char) 65535;
            this.d = null;
        }
    }

    private gx4() {
    }

    public static b builder() {
        return new b(null);
    }

    @tv1
    public static String computeReplacement(qt1 escaper, char c) {
        return stringOrNull(escaper.a(c));
    }

    public static fx4 nullEscaper() {
        return a;
    }

    @tv1
    private static String stringOrNull(@tv1 char[] in) {
        if (in == null) {
            return null;
        }
        return new String(in);
    }

    @tv1
    public static String computeReplacement(j1h escaper, int cp) {
        return stringOrNull(escaper.b(cp));
    }
}
