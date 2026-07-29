package defpackage;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class lz0 {
    public static final v1g d;
    public static final char e = 8234;
    public static final char f = 8235;
    public static final char g = 8236;
    public static final char h = 8206;
    public static final char i = 8207;
    public static final String j;
    public static final String k;
    public static final String l = "";
    public static final int m = 2;
    public static final int n = 2;
    public static final lz0 o;
    public static final lz0 p;
    public static final int q = -1;
    public static final int r = 0;
    public static final int s = 1;
    public final boolean a;
    public final int b;
    public final v1g c;

    public static class b {
        public static final int f = 1792;
        public static final byte[] g = new byte[f];
        public final CharSequence a;
        public final boolean b;
        public final int c;
        public int d;
        public char e;

        static {
            for (int i = 0; i < 1792; i++) {
                g[i] = Character.getDirectionality(i);
            }
        }

        public b(CharSequence charSequence, boolean z) {
            this.a = charSequence;
            this.b = z;
            this.c = charSequence.length();
        }

        private static byte getCachedDirectionality(char c) {
            return c < 1792 ? g[c] : Character.getDirectionality(c);
        }

        private byte skipEntityBackward() {
            char cCharAt;
            int i = this.d;
            do {
                int i2 = this.d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.a;
                int i3 = i2 - 1;
                this.d = i3;
                cCharAt = charSequence.charAt(i3);
                this.e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.d = i;
            this.e = tqh.l;
            return (byte) 13;
        }

        private byte skipEntityForward() {
            char cCharAt;
            do {
                int i = this.d;
                if (i >= this.c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.a;
                this.d = i + 1;
                cCharAt = charSequence.charAt(i);
                this.e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        private byte skipTagBackward() {
            char cCharAt;
            int i = this.d;
            while (true) {
                int i2 = this.d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.a;
                int i3 = i2 - 1;
                this.d = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.d;
                        if (i4 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.a;
                        int i5 = i4 - 1;
                        this.d = i5;
                        cCharAt = charSequence2.charAt(i5);
                        this.e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.d = i;
            this.e = '>';
            return (byte) 13;
        }

        private byte skipTagForward() {
            char cCharAt;
            int i = this.d;
            while (true) {
                int i2 = this.d;
                if (i2 >= this.c) {
                    this.d = i;
                    this.e = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.a;
                this.d = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.d;
                        if (i3 >= this.c) {
                            break;
                        }
                        CharSequence charSequence2 = this.a;
                        this.d = i3 + 1;
                        cCharAt = charSequence2.charAt(i3);
                        this.e = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        public byte a() {
            char cCharAt = this.a.charAt(this.d - 1);
            this.e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.a, this.d);
                this.d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.d--;
            byte cachedDirectionality = getCachedDirectionality(this.e);
            if (!this.b) {
                return cachedDirectionality;
            }
            char c = this.e;
            if (c == '>') {
                return skipTagBackward();
            }
            return c == ';' ? skipEntityBackward() : cachedDirectionality;
        }

        public byte b() {
            char cCharAt = this.a.charAt(this.d);
            this.e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.a, this.d);
                this.d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.d++;
            byte cachedDirectionality = getCachedDirectionality(this.e);
            if (!this.b) {
                return cachedDirectionality;
            }
            char c = this.e;
            if (c == '<') {
                return skipTagForward();
            }
            return c == '&' ? skipEntityForward() : cachedDirectionality;
        }

        public int c() {
            this.d = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.d < this.c && i == 0) {
                byte b = b();
                if (b != 0) {
                    if (b == 1 || b == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b != 9) {
                        switch (b) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                    default:
                        continue;
                }
                i3--;
            }
            return 0;
        }

        public int d() {
            this.d = this.c;
            int i = 0;
            while (true) {
                int i2 = i;
                while (this.d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i == 0) {
                            return -1;
                        }
                        if (i2 == 0) {
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                i--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        v1g v1gVar = w1g.c;
        d = v1gVar;
        j = Character.toString(h);
        k = Character.toString(i);
        o = new lz0(false, 2, v1gVar);
        p = new lz0(true, 2, v1gVar);
    }

    public lz0(boolean z, int i2, v1g v1gVar) {
        this.a = z;
        this.b = i2;
        this.c = v1gVar;
    }

    public static boolean a(Locale locale) {
        return h7g.getLayoutDirectionFromLocale(locale) == 1;
    }

    private static int getEntryDir(CharSequence charSequence) {
        return new b(charSequence, false).c();
    }

    private static int getExitDir(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    public static lz0 getInstance() {
        return new a().build();
    }

    private String markAfter(CharSequence charSequence, v1g v1gVar) {
        boolean zIsRtl = v1gVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.a && (zIsRtl || getExitDir(charSequence) == 1)) {
            return j;
        }
        if (this.a) {
            return (!zIsRtl || getExitDir(charSequence) == -1) ? k : "";
        }
        return "";
    }

    private String markBefore(CharSequence charSequence, v1g v1gVar) {
        boolean zIsRtl = v1gVar.isRtl(charSequence, 0, charSequence.length());
        if (!this.a && (zIsRtl || getEntryDir(charSequence) == 1)) {
            return j;
        }
        if (this.a) {
            return (!zIsRtl || getEntryDir(charSequence) == -1) ? k : "";
        }
        return "";
    }

    public boolean getStereoReset() {
        return (this.b & 2) != 0;
    }

    public boolean isRtl(String str) {
        return isRtl((CharSequence) str);
    }

    public boolean isRtlContext() {
        return this.a;
    }

    public String unicodeWrap(String str, v1g v1gVar, boolean z) {
        if (str == null) {
            return null;
        }
        return unicodeWrap((CharSequence) str, v1gVar, z).toString();
    }

    public static final class a {
        public boolean a;
        public int b;
        public v1g c;

        public a() {
            initialize(lz0.a(Locale.getDefault()));
        }

        private static lz0 getDefaultInstanceFromContext(boolean z) {
            return z ? lz0.p : lz0.o;
        }

        private void initialize(boolean z) {
            this.a = z;
            this.c = lz0.d;
            this.b = 2;
        }

        public lz0 build() {
            return (this.b == 2 && this.c == lz0.d) ? getDefaultInstanceFromContext(this.a) : new lz0(this.a, this.b, this.c);
        }

        public a setTextDirectionHeuristic(v1g v1gVar) {
            this.c = v1gVar;
            return this;
        }

        public a stereoReset(boolean z) {
            if (z) {
                this.b |= 2;
            } else {
                this.b &= -3;
            }
            return this;
        }

        public a(boolean z) {
            initialize(z);
        }

        public a(Locale locale) {
            initialize(lz0.a(locale));
        }
    }

    public static lz0 getInstance(boolean z) {
        return new a(z).build();
    }

    public boolean isRtl(CharSequence charSequence) {
        return this.c.isRtl(charSequence, 0, charSequence.length());
    }

    public CharSequence unicodeWrap(CharSequence charSequence, v1g v1gVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = v1gVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (getStereoReset() && z) {
            spannableStringBuilder.append((CharSequence) markBefore(charSequence, zIsRtl ? w1g.b : w1g.a));
        }
        if (zIsRtl != this.a) {
            spannableStringBuilder.append(zIsRtl ? f : e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) markAfter(charSequence, zIsRtl ? w1g.b : w1g.a));
        }
        return spannableStringBuilder;
    }

    public static lz0 getInstance(Locale locale) {
        return new a(locale).build();
    }

    public String unicodeWrap(String str, v1g v1gVar) {
        return unicodeWrap(str, v1gVar, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, v1g v1gVar) {
        return unicodeWrap(charSequence, v1gVar, true);
    }

    public String unicodeWrap(String str, boolean z) {
        return unicodeWrap(str, this.c, z);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, boolean z) {
        return unicodeWrap(charSequence, this.c, z);
    }

    public String unicodeWrap(String str) {
        return unicodeWrap(str, this.c, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence) {
        return unicodeWrap(charSequence, this.c, true);
    }
}
