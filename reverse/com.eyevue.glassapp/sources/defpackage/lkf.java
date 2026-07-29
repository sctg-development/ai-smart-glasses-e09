package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCommentLexers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentLexers.kt\nkotlinx/serialization/json/internal/StringJsonLexerWithComments\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,219:1\n158#2:220\n*S KotlinDebug\n*F\n+ 1 CommentLexers.kt\nkotlinx/serialization/json/internal/StringJsonLexerWithComments\n*L\n66#1:220\n*E\n"})
public final class lkf extends jkf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkf(@dza String str) {
        super(str);
        t08.checkNotNullParameter(str, "source");
    }

    @Override // defpackage.jkf, defpackage.f2
    public boolean canConsumeValue() {
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= getSource().length() || iSkipWhitespaces == -1) {
            return false;
        }
        return d(getSource().charAt(iSkipWhitespaces));
    }

    @Override // defpackage.jkf, defpackage.f2
    public byte consumeNextToken() {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.a = iSkipWhitespaces + 1;
        return g2.charToTokenClass(source.charAt(iSkipWhitespaces));
    }

    @Override // defpackage.f2
    public byte peekNextToken() {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.a = iSkipWhitespaces;
        return g2.charToTokenClass(source.charAt(iSkipWhitespaces));
    }

    @Override // defpackage.jkf, defpackage.f2
    public int skipWhitespaces() {
        int i;
        int iIndexOf$default = this.a;
        if (iIndexOf$default == -1) {
            return iIndexOf$default;
        }
        String source = getSource();
        while (iIndexOf$default < source.length()) {
            char cCharAt = source.charAt(iIndexOf$default);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i = iIndexOf$default + 1) >= source.length()) {
                    break;
                }
                char cCharAt2 = source.charAt(i);
                if (cCharAt2 == '*') {
                    int iIndexOf$default2 = zlf.indexOf$default((CharSequence) source, "*/", iIndexOf$default + 2, false, 4, (Object) null);
                    if (iIndexOf$default2 == -1) {
                        this.a = source.length();
                        f2.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new bg8();
                    }
                    iIndexOf$default = iIndexOf$default2 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iIndexOf$default = zlf.indexOf$default((CharSequence) source, '\n', iIndexOf$default + 2, false, 4, (Object) null);
                    if (iIndexOf$default == -1) {
                        iIndexOf$default = source.length();
                    }
                }
            }
            iIndexOf$default++;
        }
        this.a = iIndexOf$default;
        return iIndexOf$default;
    }

    @Override // defpackage.jkf, defpackage.f2
    public void consumeNextToken(char c) {
        String source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            this.a = -1;
            g(c);
        }
        char cCharAt = source.charAt(iSkipWhitespaces);
        this.a = iSkipWhitespaces + 1;
        if (cCharAt == c) {
            return;
        }
        g(c);
    }
}
