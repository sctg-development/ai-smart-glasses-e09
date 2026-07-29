package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStringJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringJsonLexer.kt\nkotlinx/serialization/json/internal/StringJsonLexer\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n158#2:130\n158#2:131\n158#2:132\n158#2:133\n1863#3,2:134\n*S KotlinDebug\n*F\n+ 1 StringJsonLexer.kt\nkotlinx/serialization/json/internal/StringJsonLexer\n*L\n23#1:130\n38#1:131\n57#1:132\n73#1:133\n109#1:134,2\n*E\n"})
public class jkf extends f2 {

    @dza
    public final String e;

    public jkf(@dza String str) {
        t08.checkNotNullParameter(str, "source");
        this.e = str;
    }

    @Override // defpackage.f2
    public boolean canConsumeValue() {
        int i = this.a;
        if (i == -1) {
            return false;
        }
        String source = getSource();
        while (i < source.length()) {
            char cCharAt = source.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i;
                return d(cCharAt);
            }
            i++;
        }
        this.a = i;
        return false;
    }

    @Override // defpackage.f2
    @dza
    public String consumeKeyString() {
        consumeNextToken('\"');
        int i = this.a;
        int iIndexOf$default = zlf.indexOf$default((CharSequence) getSource(), '\"', i, false, 4, (Object) null);
        if (iIndexOf$default == -1) {
            consumeStringLenient();
            fail$kotlinx_serialization_json((byte) 1, false);
            throw new bg8();
        }
        for (int i2 = i; i2 < iIndexOf$default; i2++) {
            if (getSource().charAt(i2) == '\\') {
                return b(getSource(), this.a, i2);
            }
        }
        this.a = iIndexOf$default + 1;
        String strSubstring = getSource().substring(i, iIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // defpackage.f2
    public byte consumeNextToken() {
        String source = getSource();
        int i = this.a;
        while (i != -1 && i < source.length()) {
            int i2 = i + 1;
            char cCharAt = source.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i2;
                return g2.charToTokenClass(cCharAt);
            }
            i = i2;
        }
        this.a = source.length();
        return (byte) 10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f2
    public void consumeStringChunked(boolean z, @dza gm6<? super String, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "consumeChunk");
        Iterator<T> it = gmf.chunked(z ? consumeStringLenient() : consumeString(), 16384).iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
    }

    @Override // defpackage.f2
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String getSource() {
        return this.e;
    }

    @Override // defpackage.f2
    @k1b
    public String peekLeadingMatchingValue(@dza String str, boolean z) {
        t08.checkNotNullParameter(str, "keyToMatch");
        int i = this.a;
        try {
            if (consumeNextToken() == 6 && t08.areEqual(peekString(z), str)) {
                discardPeeked();
                if (consumeNextToken() == 5) {
                    return peekString(z);
                }
            }
            return null;
        } finally {
            this.a = i;
            discardPeeked();
        }
    }

    @Override // defpackage.f2
    public int prefetchOrEof(int i) {
        if (i < getSource().length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.f2
    public int skipWhitespaces() {
        char cCharAt;
        int i = this.a;
        if (i == -1) {
            return i;
        }
        String source = getSource();
        while (i < source.length() && ((cCharAt = source.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.a = i;
        return i;
    }

    @Override // defpackage.f2
    public void consumeNextToken(char c) {
        if (this.a == -1) {
            g(c);
        }
        String source = getSource();
        int i = this.a;
        while (i < source.length()) {
            int i2 = i + 1;
            char cCharAt = source.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i2;
                if (cCharAt == c) {
                    return;
                } else {
                    g(c);
                }
            }
            i = i2;
        }
        this.a = -1;
        g(c);
    }
}
