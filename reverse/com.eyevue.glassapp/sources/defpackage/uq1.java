package defpackage;

import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public abstract class uq1 {
    public static final /* synthetic */ uq1[] C;
    public static final uq1 c = new a("LOWER_HYPHEN", 0, ut1.is('-'), "-");
    public static final uq1 d;
    public static final uq1 e;
    public static final uq1 f;
    public static final uq1 m;
    public final ut1 a;
    public final String b;

    public final enum a extends uq1 {
        public a(String $enum$name, int $enum$ordinal, ut1 wordBoundary, String wordSeparator) {
            super($enum$name, $enum$ordinal, wordBoundary, wordSeparator, null);
        }

        @Override // defpackage.uq1
        public String b(uq1 format, String s) {
            if (format == uq1.d) {
                return s.replace('-', '_');
            }
            return format == uq1.m ? e80.toUpperCase(s.replace('-', '_')) : super.b(format, s);
        }

        @Override // defpackage.uq1
        public String d(String word) {
            return e80.toLowerCase(word);
        }
    }

    public static final class f extends rz2<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        public final uq1 c;
        public final uq1 d;

        public f(uq1 sourceFormat, uq1 targetFormat) {
            this.c = (uq1) bqc.checkNotNull(sourceFormat);
            this.d = (uq1) bqc.checkNotNull(targetFormat);
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof f)) {
                return false;
            }
            f fVar = (f) object;
            return this.c.equals(fVar.c) && this.d.equals(fVar.d);
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public String d(String s) {
            return this.d.to(this.c, s);
        }

        @Override // defpackage.rz2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String e(String s) {
            return this.c.to(this.d, s);
        }

        public int hashCode() {
            return this.c.hashCode() ^ this.d.hashCode();
        }

        public String toString() {
            return this.c + ".converterTo(" + this.d + wja.d;
        }
    }

    private static /* synthetic */ uq1[] $values() {
        return new uq1[]{c, d, e, f, m};
    }

    static {
        ut1 ut1VarIs = ut1.is('_');
        String str = j43.m;
        d = new uq1("LOWER_UNDERSCORE", 1, ut1VarIs, str) { // from class: uq1.b
            {
                a aVar = null;
            }

            @Override // defpackage.uq1
            public String b(uq1 format, String s) {
                if (format == uq1.c) {
                    return s.replace('_', '-');
                }
                return format == uq1.m ? e80.toUpperCase(s) : super.b(format, s);
            }

            @Override // defpackage.uq1
            public String d(String word) {
                return e80.toLowerCase(word);
            }
        };
        String str2 = "";
        e = new uq1("LOWER_CAMEL", 2, ut1.inRange(t2c.t, t2c.b), str2) { // from class: uq1.c
            {
                a aVar = null;
            }

            @Override // defpackage.uq1
            public String c(String word) {
                return e80.toLowerCase(word);
            }

            @Override // defpackage.uq1
            public String d(String word) {
                return uq1.firstCharOnlyToUpper(word);
            }
        };
        f = new uq1("UPPER_CAMEL", 3, ut1.inRange(t2c.t, t2c.b), str2) { // from class: uq1.d
            {
                a aVar = null;
            }

            @Override // defpackage.uq1
            public String d(String word) {
                return uq1.firstCharOnlyToUpper(word);
            }
        };
        m = new uq1("UPPER_UNDERSCORE", 4, ut1.is('_'), str) { // from class: uq1.e
            {
                a aVar = null;
            }

            @Override // defpackage.uq1
            public String b(uq1 format, String s) {
                if (format == uq1.c) {
                    return e80.toLowerCase(s.replace('_', '-'));
                }
                return format == uq1.d ? e80.toLowerCase(s) : super.b(format, s);
            }

            @Override // defpackage.uq1
            public String d(String word) {
                return e80.toUpperCase(word);
            }
        };
        C = $values();
    }

    public /* synthetic */ uq1(String str, int i, ut1 ut1Var, String str2, a aVar) {
        this(str, i, ut1Var, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return e80.toUpperCase(word.charAt(0)) + e80.toLowerCase(word.substring(1));
    }

    public static uq1 valueOf(String name) {
        return (uq1) Enum.valueOf(uq1.class, name);
    }

    public static uq1[] values() {
        return (uq1[]) C.clone();
    }

    public String b(uq1 format, String s) {
        StringBuilder sb = null;
        int length = 0;
        int iIndexIn = -1;
        while (true) {
            iIndexIn = this.a.indexIn(s, iIndexIn + 1);
            if (iIndexIn == -1) {
                break;
            }
            if (length == 0) {
                sb = new StringBuilder(s.length() + (format.b.length() * 4));
                sb.append(format.c(s.substring(length, iIndexIn)));
            } else {
                Objects.requireNonNull(sb);
                sb.append(format.d(s.substring(length, iIndexIn)));
            }
            sb.append(format.b);
            length = this.b.length() + iIndexIn;
        }
        if (length == 0) {
            return format.c(s);
        }
        Objects.requireNonNull(sb);
        sb.append(format.d(s.substring(length)));
        return sb.toString();
    }

    public String c(String word) {
        return d(word);
    }

    public rz2<String, String> converterTo(uq1 targetFormat) {
        return new f(this, targetFormat);
    }

    public abstract String d(String word);

    public final String to(uq1 format, String str) {
        bqc.checkNotNull(format);
        bqc.checkNotNull(str);
        return format == this ? str : b(format, str);
    }

    private uq1(String $enum$name, int $enum$ordinal, ut1 wordBoundary, String wordSeparator) {
        super($enum$name, $enum$ordinal);
        this.a = wordBoundary;
        this.b = wordSeparator;
    }
}
