package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nReaderJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReaderJsonLexer.kt\nkotlinx/serialization/json/internal/ReaderJsonLexer\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,221:1\n158#2:222\n158#2:223\n158#2:224\n*S KotlinDebug\n*F\n+ 1 ReaderJsonLexer.kt\nkotlinx/serialization/json/internal/ReaderJsonLexer\n*L\n66#1:222\n133#1:223\n150#1:224\n*E\n"})
public class e9d extends f2 {

    @dza
    public final fy7 e;

    @dza
    public final char[] f;

    @cb8
    public int g;

    @dza
    public final i50 h;

    public /* synthetic */ e9d(fy7 fy7Var, char[] cArr, int i, oo3 oo3Var) {
        this(fy7Var, (i & 2) != 0 ? it1.c.take() : cArr);
    }

    private final void preload(int i) {
        char[] buffer$kotlinx_serialization_json = getSource().getBuffer$kotlinx_serialization_json();
        if (i != 0) {
            int i2 = this.a;
            q70.copyInto(buffer$kotlinx_serialization_json, buffer$kotlinx_serialization_json, 0, i2, i2 + i);
        }
        int length = getSource().length();
        while (i != length) {
            int i3 = this.e.read(buffer$kotlinx_serialization_json, i, length - i);
            if (i3 == -1) {
                getSource().trim(i);
                this.g = -1;
                break;
            }
            i += i3;
        }
        this.a = 0;
    }

    @Override // defpackage.f2
    public void a(int i, int i2) {
        StringBuilder sbC = c();
        sbC.append(getSource().getBuffer$kotlinx_serialization_json(), i, i2 - i);
        t08.checkNotNullExpressionValue(sbC, "append(...)");
    }

    @Override // defpackage.f2
    public boolean canConsumeValue() {
        ensureHaveChars();
        int i = this.a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                this.a = iPrefetchOrEof;
                return false;
            }
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = iPrefetchOrEof;
                return d(cCharAt);
            }
            i = iPrefetchOrEof + 1;
        }
    }

    @Override // defpackage.f2
    @dza
    public String consumeKeyString() {
        consumeNextToken('\"');
        int i = this.a;
        int iIndexOf = indexOf('\"', i);
        if (iIndexOf == -1) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof != -1) {
                return b(getSource(), this.a, iPrefetchOrEof);
            }
            f2.fail$kotlinx_serialization_json$default(this, (byte) 1, false, 2, null);
            throw new bg8();
        }
        for (int i2 = i; i2 < iIndexOf; i2++) {
            if (getSource().charAt(i2) == '\\') {
                return b(getSource(), this.a, i2);
            }
        }
        this.a = iIndexOf + 1;
        return substring(i, iIndexOf);
    }

    @Override // defpackage.f2
    public byte consumeNextToken() {
        ensureHaveChars();
        i50 source = getSource();
        int i = this.a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                this.a = iPrefetchOrEof;
                return (byte) 10;
            }
            int i2 = iPrefetchOrEof + 1;
            byte bCharToTokenClass = g2.charToTokenClass(source.charAt(iPrefetchOrEof));
            if (bCharToTokenClass != 3) {
                this.a = i2;
                return bCharToTokenClass;
            }
            i = i2;
        }
    }

    @Override // defpackage.f2
    public void ensureHaveChars() {
        int length = getSource().length() - this.a;
        if (length > this.g) {
            return;
        }
        preload(length);
    }

    @dza
    public final char[] getBuffer() {
        return this.f;
    }

    @dza
    public final fy7 getReader() {
        return this.e;
    }

    @Override // defpackage.f2
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i50 getSource() {
        return this.h;
    }

    @Override // defpackage.f2
    public int indexOf(char c, int i) {
        i50 source = getSource();
        int length = source.length();
        while (i < length) {
            if (source.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // defpackage.f2
    @k1b
    public String peekLeadingMatchingValue(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "keyToMatch");
        return null;
    }

    @Override // defpackage.f2
    public int prefetchOrEof(int i) {
        if (i < getSource().length()) {
            return i;
        }
        this.a = i;
        ensureHaveChars();
        return (this.a != 0 || getSource().length() == 0) ? -1 : 0;
    }

    public final void release() {
        it1.c.release(this.f);
    }

    @Override // defpackage.f2
    public int skipWhitespaces() {
        int iPrefetchOrEof;
        char cCharAt;
        int i = this.a;
        while (true) {
            iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1 || !((cCharAt = getSource().charAt(iPrefetchOrEof)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i = iPrefetchOrEof + 1;
        }
        this.a = iPrefetchOrEof;
        return iPrefetchOrEof;
    }

    @Override // defpackage.f2
    @dza
    public String substring(int i, int i2) {
        return getSource().substring(i, i2);
    }

    public e9d(@dza fy7 fy7Var, @dza char[] cArr) {
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(cArr, "buffer");
        this.e = fy7Var;
        this.f = cArr;
        this.g = 128;
        this.h = new i50(cArr);
        preload(0);
    }

    @Override // defpackage.f2
    public void consumeNextToken(char c) {
        ensureHaveChars();
        i50 source = getSource();
        int i = this.a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof != -1) {
                int i2 = iPrefetchOrEof + 1;
                char cCharAt = source.charAt(iPrefetchOrEof);
                if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                    this.a = i2;
                    if (cCharAt == c) {
                        return;
                    } else {
                        g(c);
                    }
                }
                i = i2;
            } else {
                this.a = iPrefetchOrEof;
                g(c);
                return;
            }
        }
    }
}
