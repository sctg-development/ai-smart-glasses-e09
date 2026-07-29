package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCommentLexers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentLexers.kt\nkotlinx/serialization/json/internal/ReaderJsonLexerWithComments\n+ 2 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n1#1,219:1\n158#2:220\n*S KotlinDebug\n*F\n+ 1 CommentLexers.kt\nkotlinx/serialization/json/internal/ReaderJsonLexerWithComments\n*L\n204#1:220\n*E\n"})
public final class g9d extends e9d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9d(@dza fy7 fy7Var, @dza char[] cArr) {
        super(fy7Var, cArr);
        t08.checkNotNullParameter(fy7Var, "reader");
        t08.checkNotNullParameter(cArr, "buffer");
    }

    private final zvb<Integer, Boolean> handleComment(int i) {
        int i2 = i + 2;
        char cCharAt = getSource().charAt(i + 1);
        if (cCharAt != '*') {
            if (cCharAt != '/') {
                return rtg.to(Integer.valueOf(i), Boolean.FALSE);
            }
            int iPrefetchOrEof = i2;
            while (i != -1) {
                int iIndexOf$default = zlf.indexOf$default((CharSequence) getSource(), '\n', iPrefetchOrEof, false, 4, (Object) null);
                if (iIndexOf$default != -1) {
                    return rtg.to(Integer.valueOf(iIndexOf$default + 1), Boolean.TRUE);
                }
                iPrefetchOrEof = prefetchOrEof(getSource().length());
                i = iPrefetchOrEof;
            }
            return rtg.to(-1, Boolean.TRUE);
        }
        boolean z = false;
        int iPrefetchWithinThreshold = i2;
        while (i != -1) {
            int iIndexOf$default2 = zlf.indexOf$default((CharSequence) getSource(), "*/", iPrefetchWithinThreshold, false, 4, (Object) null);
            if (iIndexOf$default2 != -1) {
                return rtg.to(Integer.valueOf(iIndexOf$default2 + 2), Boolean.TRUE);
            }
            if (getSource().charAt(getSource().length() - 1) == '*') {
                iPrefetchWithinThreshold = prefetchWithinThreshold(getSource().length() - 1);
                if (z) {
                    break;
                }
                z = true;
            } else {
                iPrefetchWithinThreshold = prefetchOrEof(getSource().length());
            }
            i = iPrefetchWithinThreshold;
        }
        this.a = getSource().length();
        f2.fail$default(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
        throw new bg8();
    }

    private final int prefetchWithinThreshold(int i) {
        if (getSource().length() - i > this.g) {
            return i;
        }
        this.a = i;
        ensureHaveChars();
        return (this.a != 0 || getSource().length() == 0) ? -1 : 0;
    }

    @Override // defpackage.e9d, defpackage.f2
    public boolean canConsumeValue() {
        ensureHaveChars();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= getSource().length() || iSkipWhitespaces == -1) {
            return false;
        }
        return d(getSource().charAt(iSkipWhitespaces));
    }

    @Override // defpackage.e9d, defpackage.f2
    public void consumeNextToken(char c) {
        ensureHaveChars();
        i50 source = getSource();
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

    @Override // defpackage.f2
    public byte peekNextToken() {
        ensureHaveChars();
        i50 source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.a = iSkipWhitespaces;
        return g2.charToTokenClass(source.charAt(iSkipWhitespaces));
    }

    @Override // defpackage.e9d, defpackage.f2
    public int skipWhitespaces() {
        int iPrefetchOrEof;
        int i = this.a;
        while (true) {
            iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                break;
            }
            char cCharAt = getSource().charAt(iPrefetchOrEof);
            if (cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t') {
                i = iPrefetchOrEof + 1;
            } else {
                if (cCharAt != '/' || iPrefetchOrEof + 1 >= getSource().length()) {
                    break;
                }
                zvb<Integer, Boolean> zvbVarHandleComment = handleComment(iPrefetchOrEof);
                int iIntValue = zvbVarHandleComment.component1().intValue();
                if (!zvbVarHandleComment.component2().booleanValue()) {
                    iPrefetchOrEof = iIntValue;
                    break;
                }
                i = iIntValue;
            }
        }
        this.a = iPrefetchOrEof;
        return iPrefetchOrEof;
    }

    @Override // defpackage.e9d, defpackage.f2
    public byte consumeNextToken() {
        ensureHaveChars();
        i50 source = getSource();
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1) {
            return (byte) 10;
        }
        this.a = iSkipWhitespaces + 1;
        return g2.charToTokenClass(source.charAt(iSkipWhitespaces));
    }
}
