package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAbstractJsonLexer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,747:1\n739#1,5:748\n1#2:753\n*S KotlinDebug\n*F\n+ 1 AbstractJsonLexer.kt\nkotlinx/serialization/json/internal/AbstractJsonLexer\n*L\n216#1:748,5\n*E\n"})
public abstract class f2 {

    @cb8
    public int a;

    @k1b
    public String c;

    @dza
    @cb8
    public final m98 b = new m98();

    @dza
    public StringBuilder d = new StringBuilder();

    private final int appendEsc(int i) {
        int iPrefetchOrEof = prefetchOrEof(i);
        if (iPrefetchOrEof == -1) {
            fail$default(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new bg8();
        }
        int i2 = iPrefetchOrEof + 1;
        char cCharAt = getSource().charAt(iPrefetchOrEof);
        if (cCharAt == 'u') {
            return appendHex(getSource(), i2);
        }
        char cEscapeToChar = g2.escapeToChar(cCharAt);
        if (cEscapeToChar != 0) {
            this.d.append(cEscapeToChar);
            return i2;
        }
        fail$default(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new bg8();
    }

    private final int appendEscape(int i, int i2) {
        a(i, i2);
        return appendEsc(i2 + 1);
    }

    private final int appendHex(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.d.append((char) ((fromHexChar(charSequence, i) << 12) + (fromHexChar(charSequence, i + 1) << 8) + (fromHexChar(charSequence, i + 2) << 4) + fromHexChar(charSequence, i + 3)));
            return i2;
        }
        this.a = i;
        ensureHaveChars();
        if (this.a + 4 < charSequence.length()) {
            return appendHex(charSequence, this.a);
        }
        fail$default(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new bg8();
    }

    private final void consumeBooleanLiteral(String str, int i) {
        if (getSource().length() - i < str.length()) {
            fail$default(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new bg8();
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (getSource().charAt(i + i2) | ' ')) {
                fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6, null);
                throw new bg8();
            }
        }
        this.a = i + str.length();
    }

    private static final double consumeNumericLiteral$calculateExponent(long j, boolean z) {
        if (!z) {
            return Math.pow(10.0d, -j);
        }
        if (z) {
            return Math.pow(10.0d, j);
        }
        throw new ixa();
    }

    private final String decodedString(int i, int i2) {
        a(i, i2);
        String string = this.d.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        this.d.setLength(0);
        return string;
    }

    public static /* synthetic */ Void fail$default(f2 f2Var, String str, int i, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i2 & 2) != 0) {
            i = f2Var.a;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return f2Var.fail(str, i, str2);
    }

    public static /* synthetic */ Void fail$kotlinx_serialization_json$default(f2 f2Var, byte b, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return f2Var.fail$kotlinx_serialization_json(b, z);
    }

    private final int fromHexChar(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        fail$default(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new bg8();
    }

    private final boolean insideString(boolean z, char c) {
        if (z) {
            if (g2.charToTokenClass(c) != 0) {
                return false;
            }
        } else if (c == '\"') {
            return false;
        }
        return true;
    }

    public static /* synthetic */ void require$kotlinx_serialization_json$default(f2 f2Var, boolean z, int i, dm6 dm6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: require");
        }
        if ((i2 & 2) != 0) {
            i = f2Var.a;
        }
        int i3 = i;
        t08.checkNotNullParameter(dm6Var, ax4.h);
        if (z) {
            return;
        }
        fail$default(f2Var, (String) dm6Var.invoke(), i3, null, 4, null);
        throw new bg8();
    }

    private final String takePeeked() {
        String str = this.c;
        t08.checkNotNull(str);
        this.c = null;
        return str;
    }

    public static /* synthetic */ boolean tryConsumeNull$default(f2 f2Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        return f2Var.tryConsumeNull(z);
    }

    private final boolean wasUnquotedString() {
        return getSource().charAt(this.a - 1) != '\"';
    }

    private final <T> T withPositionRollback(dm6<? extends T> dm6Var) {
        int i = this.a;
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            this.a = i;
            wp7.finallyEnd(1);
        }
    }

    private final void writeRange(int i, int i2, boolean z, gm6<? super String, u1h> gm6Var) {
        if (z) {
            gm6Var.invoke(decodedString(i, i2));
        } else {
            gm6Var.invoke(substring(i, i2));
        }
    }

    public void a(int i, int i2) {
        this.d.append(getSource(), i, i2);
    }

    @dza
    public final String b(@dza CharSequence charSequence, int i, int i2) {
        int iPrefetchOrEof;
        t08.checkNotNullParameter(charSequence, "source");
        char cCharAt = charSequence.charAt(i2);
        boolean z = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                iPrefetchOrEof = prefetchOrEof(appendEscape(i, i2));
                if (iPrefetchOrEof == -1) {
                    fail$default(this, "Unexpected EOF", iPrefetchOrEof, null, 4, null);
                    throw new bg8();
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    a(i, i2);
                    iPrefetchOrEof = prefetchOrEof(i2);
                    if (iPrefetchOrEof == -1) {
                        fail$default(this, "Unexpected EOF", iPrefetchOrEof, null, 4, null);
                        throw new bg8();
                    }
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i2);
            }
            z = true;
            i = iPrefetchOrEof;
            i2 = i;
            cCharAt = charSequence.charAt(i2);
        }
        String strSubstring = !z ? substring(i, i2) : decodedString(i, i2);
        this.a = i2 + 1;
        return strSubstring;
    }

    @dza
    public final StringBuilder c() {
        return this.d;
    }

    public abstract boolean canConsumeValue();

    public final boolean consumeBoolean() {
        return consumeBoolean(skipWhitespaces());
    }

    public final boolean consumeBooleanLenient() {
        boolean z;
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces == getSource().length()) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new bg8();
        }
        if (getSource().charAt(iSkipWhitespaces) == '\"') {
            iSkipWhitespaces++;
            z = true;
        } else {
            z = false;
        }
        boolean zConsumeBoolean = consumeBoolean(iSkipWhitespaces);
        if (z) {
            if (this.a == getSource().length()) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new bg8();
            }
            if (getSource().charAt(this.a) != '\"') {
                fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new bg8();
            }
            this.a++;
        }
        return zConsumeBoolean;
    }

    @dza
    public abstract String consumeKeyString();

    public abstract byte consumeNextToken();

    public final byte consumeNextToken(byte b) {
        byte bConsumeNextToken = consumeNextToken();
        if (bConsumeNextToken == b) {
            return bConsumeNextToken;
        }
        fail$kotlinx_serialization_json$default(this, b, false, 2, null);
        throw new bg8();
    }

    public abstract void consumeNextToken(char c);

    public final long consumeNumericLiteral() {
        boolean z;
        boolean z2;
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        if (iPrefetchOrEof >= getSource().length() || iPrefetchOrEof == -1) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new bg8();
        }
        if (getSource().charAt(iPrefetchOrEof) == '\"') {
            iPrefetchOrEof++;
            if (iPrefetchOrEof == getSource().length()) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new bg8();
            }
            z = true;
        } else {
            z = false;
        }
        int i = iPrefetchOrEof;
        long j = 0;
        long j2 = 0;
        boolean z3 = false;
        boolean z4 = false;
        loop0: while (true) {
            z2 = false;
            while (true) {
                if (i == getSource().length()) {
                    break loop0;
                }
                char cCharAt = getSource().charAt(i);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z3) {
                    if (i == iPrefetchOrEof) {
                        fail$default(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        throw new bg8();
                    }
                    i++;
                    z3 = true;
                } else if (cCharAt != '-' || !z3) {
                    if (cCharAt != '+' || !z3) {
                        if (cCharAt != '-') {
                            if (g2.charToTokenClass(cCharAt) != 0) {
                                break loop0;
                            }
                            i++;
                            int i2 = cCharAt - '0';
                            if (i2 < 0 || i2 >= 10) {
                                fail$default(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                throw new bg8();
                            }
                            if (z3) {
                                j2 = (j2 * ((long) 10)) + ((long) i2);
                            } else {
                                j = (j * ((long) 10)) - ((long) i2);
                                if (j > 0) {
                                    fail$default(this, "Numeric value overflow", 0, null, 6, null);
                                    throw new bg8();
                                }
                            }
                        } else {
                            if (i != iPrefetchOrEof) {
                                fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                throw new bg8();
                            }
                            i++;
                            z4 = true;
                        }
                    } else {
                        if (i == iPrefetchOrEof) {
                            fail$default(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            throw new bg8();
                        }
                        i++;
                    }
                }
                z2 = true;
            }
            if (i == iPrefetchOrEof) {
                fail$default(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                throw new bg8();
            }
            i++;
        }
        boolean z5 = i != iPrefetchOrEof;
        if (iPrefetchOrEof == i || (z4 && iPrefetchOrEof == i - 1)) {
            fail$default(this, "Expected numeric literal", 0, null, 6, null);
            throw new bg8();
        }
        if (z) {
            if (!z5) {
                fail$default(this, "EOF", 0, null, 6, null);
                throw new bg8();
            }
            if (getSource().charAt(i) != '\"') {
                fail$default(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new bg8();
            }
            i++;
        }
        this.a = i;
        if (z3) {
            double dConsumeNumericLiteral$calculateExponent = j * consumeNumericLiteral$calculateExponent(j2, z2);
            if (dConsumeNumericLiteral$calculateExponent > 9.223372036854776E18d || dConsumeNumericLiteral$calculateExponent < -9.223372036854776E18d) {
                fail$default(this, "Numeric value overflow", 0, null, 6, null);
                throw new bg8();
            }
            if (Math.floor(dConsumeNumericLiteral$calculateExponent) != dConsumeNumericLiteral$calculateExponent) {
                fail$default(this, "Can't convert " + dConsumeNumericLiteral$calculateExponent + " to Long", 0, null, 6, null);
                throw new bg8();
            }
            j = (long) dConsumeNumericLiteral$calculateExponent;
        }
        if (z4) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        fail$default(this, "Numeric value overflow", 0, null, 6, null);
        throw new bg8();
    }

    @dza
    public final String consumeString() {
        return this.c != null ? takePeeked() : consumeKeyString();
    }

    public void consumeStringChunked(boolean z, @dza gm6<? super String, u1h> gm6Var) {
        int i;
        int iPrefetchOrEof;
        t08.checkNotNullParameter(gm6Var, "consumeChunk");
        byte bPeekNextToken = peekNextToken();
        if (!z || bPeekNextToken == 0) {
            if (!z) {
                consumeNextToken('\"');
            }
            int i2 = this.a;
            char cCharAt = getSource().charAt(i2);
            boolean z2 = false;
            int i3 = i2;
            while (insideString(z, cCharAt)) {
                if (z || cCharAt != '\\') {
                    int i4 = i3 + 1;
                    i = i2;
                    iPrefetchOrEof = i4;
                } else {
                    iPrefetchOrEof = prefetchOrEof(appendEscape(i2, i3));
                    z2 = true;
                    i = iPrefetchOrEof;
                }
                if (iPrefetchOrEof >= getSource().length()) {
                    writeRange(i, iPrefetchOrEof, z2, gm6Var);
                    int iPrefetchOrEof2 = prefetchOrEof(iPrefetchOrEof);
                    if (iPrefetchOrEof2 == -1) {
                        fail$default(this, "EOF", iPrefetchOrEof2, null, 4, null);
                        throw new bg8();
                    }
                    z2 = false;
                    i2 = iPrefetchOrEof2;
                    i3 = i2;
                } else {
                    int i5 = i;
                    i3 = iPrefetchOrEof;
                    i2 = i5;
                }
                cCharAt = getSource().charAt(i3);
            }
            writeRange(i2, i3, z2, gm6Var);
            this.a = i3;
            if (z) {
                return;
            }
            consumeNextToken('\"');
        }
    }

    @dza
    public final String consumeStringLenient() {
        if (this.c != null) {
            return takePeeked();
        }
        int iSkipWhitespaces = skipWhitespaces();
        if (iSkipWhitespaces >= getSource().length() || iSkipWhitespaces == -1) {
            fail$default(this, "EOF", iSkipWhitespaces, null, 4, null);
            throw new bg8();
        }
        byte bCharToTokenClass = g2.charToTokenClass(getSource().charAt(iSkipWhitespaces));
        if (bCharToTokenClass == 1) {
            return consumeString();
        }
        if (bCharToTokenClass != 0) {
            fail$default(this, "Expected beginning of the string, but got " + getSource().charAt(iSkipWhitespaces), 0, null, 6, null);
            throw new bg8();
        }
        boolean z = false;
        while (g2.charToTokenClass(getSource().charAt(iSkipWhitespaces)) == 0) {
            iSkipWhitespaces++;
            if (iSkipWhitespaces >= getSource().length()) {
                a(this.a, iSkipWhitespaces);
                int iPrefetchOrEof = prefetchOrEof(iSkipWhitespaces);
                if (iPrefetchOrEof == -1) {
                    this.a = iSkipWhitespaces;
                    return decodedString(0, 0);
                }
                iSkipWhitespaces = iPrefetchOrEof;
                z = true;
            }
        }
        String strSubstring = !z ? substring(this.a, iSkipWhitespaces) : decodedString(this.a, iSkipWhitespaces);
        this.a = iSkipWhitespaces;
        return strSubstring;
    }

    @dza
    public final String consumeStringLenientNotNull() {
        String strConsumeStringLenient = consumeStringLenient();
        if (!t08.areEqual(strConsumeStringLenient, "null") || !wasUnquotedString()) {
            return strConsumeStringLenient;
        }
        fail$default(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new bg8();
    }

    public final boolean d(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    public final void discardPeeked() {
        this.c = null;
    }

    public final boolean e(char c) {
        return c == ' ' || c == '\n' || c == '\r' || c == '\t';
    }

    public void ensureHaveChars() {
    }

    public final void expectEof() {
        if (consumeNextToken() == 10) {
            return;
        }
        fail$default(this, "Expected EOF after parsing, but had " + getSource().charAt(this.a - 1) + " instead", 0, null, 6, null);
        throw new bg8();
    }

    public final void f(@dza StringBuilder sb) {
        t08.checkNotNullParameter(sb, "<set-?>");
        this.d = sb;
    }

    @dza
    public final Void fail(@dza String str, int i, @dza String str2) {
        String str3;
        t08.checkNotNullParameter(str, ax4.h);
        t08.checkNotNullParameter(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw q88.JsonDecodingException(i, str + " at path: " + this.b.getPath() + str3, getSource());
    }

    @dza
    public final Void fail$kotlinx_serialization_json(byte b, boolean z) {
        String str = g2.tokenDescription(b);
        int i = z ? this.a - 1 : this.a;
        fail$default(this, "Expected " + str + ", but had '" + ((this.a == getSource().length() || i < 0) ? "EOF" : String.valueOf(getSource().charAt(i))) + "' instead", i, null, 4, null);
        throw new bg8();
    }

    public final void failOnUnknownKey(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        fail("Encountered an unknown key '" + str + '\'', zlf.lastIndexOf$default((CharSequence) substring(0, this.a), str, 0, false, 6, (Object) null), g2.d);
        throw new bg8();
    }

    public final void g(char c) {
        int i = this.a;
        if (i > 0 && c == '\"') {
            try {
                this.a = i - 1;
                String strConsumeStringLenient = consumeStringLenient();
                this.a = i;
                if (t08.areEqual(strConsumeStringLenient, "null")) {
                    fail("Expected string literal but 'null' literal was found", this.a - 1, g2.b);
                    throw new bg8();
                }
            } catch (Throwable th) {
                this.a = i;
                throw th;
            }
        }
        fail$kotlinx_serialization_json$default(this, g2.charToTokenClass(c), false, 2, null);
        throw new bg8();
    }

    @dza
    public abstract CharSequence getSource();

    public int indexOf(char c, int i) {
        return zlf.indexOf$default(getSource(), c, i, false, 4, (Object) null);
    }

    public final boolean isNotEof() {
        return peekNextToken() != 10;
    }

    @k1b
    public abstract String peekLeadingMatchingValue(@dza String str, boolean z);

    public byte peekNextToken() {
        CharSequence source = getSource();
        int i = this.a;
        while (true) {
            int iPrefetchOrEof = prefetchOrEof(i);
            if (iPrefetchOrEof == -1) {
                this.a = iPrefetchOrEof;
                return (byte) 10;
            }
            char cCharAt = source.charAt(iPrefetchOrEof);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.a = iPrefetchOrEof;
                return g2.charToTokenClass(cCharAt);
            }
            i = iPrefetchOrEof + 1;
        }
    }

    @k1b
    public final String peekString(boolean z) {
        String strConsumeString;
        byte bPeekNextToken = peekNextToken();
        if (z) {
            if (bPeekNextToken != 1 && bPeekNextToken != 0) {
                return null;
            }
            strConsumeString = consumeStringLenient();
        } else {
            if (bPeekNextToken != 1) {
                return null;
            }
            strConsumeString = consumeString();
        }
        this.c = strConsumeString;
        return strConsumeString;
    }

    public abstract int prefetchOrEof(int i);

    public final void require$kotlinx_serialization_json(boolean z, int i, @dza dm6<String> dm6Var) {
        t08.checkNotNullParameter(dm6Var, ax4.h);
        if (z) {
            return;
        }
        fail$default(this, dm6Var.invoke(), i, null, 4, null);
        throw new bg8();
    }

    public final void skipElement(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte bPeekNextToken = peekNextToken();
        if (bPeekNextToken != 8 && bPeekNextToken != 6) {
            consumeStringLenient();
            return;
        }
        while (true) {
            byte bPeekNextToken2 = peekNextToken();
            if (bPeekNextToken2 != 1) {
                if (bPeekNextToken2 == 8 || bPeekNextToken2 == 6) {
                    arrayList.add(Byte.valueOf(bPeekNextToken2));
                } else if (bPeekNextToken2 == 9) {
                    if (((Number) d92.last((List) arrayList)).byteValue() != 8) {
                        throw q88.JsonDecodingException(this.a, "found ] instead of } at path: " + this.b, getSource());
                    }
                    y82.removeLast(arrayList);
                } else if (bPeekNextToken2 == 7) {
                    if (((Number) d92.last((List) arrayList)).byteValue() != 6) {
                        throw q88.JsonDecodingException(this.a, "found } instead of ] at path: " + this.b, getSource());
                    }
                    y82.removeLast(arrayList);
                } else if (bPeekNextToken2 == 10) {
                    fail$default(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new bg8();
                }
                consumeNextToken();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z) {
                consumeStringLenient();
            } else {
                consumeKeyString();
            }
        }
    }

    public abstract int skipWhitespaces();

    @dza
    public String substring(int i, int i2) {
        return getSource().subSequence(i, i2).toString();
    }

    @dza
    public String toString() {
        return "JsonReader(source='" + ((Object) getSource()) + "', currentPosition=" + this.a + ')';
    }

    public final boolean tryConsumeComma() {
        int iSkipWhitespaces = skipWhitespaces();
        CharSequence source = getSource();
        if (iSkipWhitespaces >= source.length() || iSkipWhitespaces == -1 || source.charAt(iSkipWhitespaces) != ',') {
            return false;
        }
        this.a++;
        return true;
    }

    public final boolean tryConsumeNull(boolean z) {
        int iPrefetchOrEof = prefetchOrEof(skipWhitespaces());
        int length = getSource().length() - iPrefetchOrEof;
        if (length < 4 || iPrefetchOrEof == -1) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != getSource().charAt(iPrefetchOrEof + i)) {
                return false;
            }
        }
        if (length > 4 && g2.charToTokenClass(getSource().charAt(iPrefetchOrEof + 4)) == 0) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.a = iPrefetchOrEof + 4;
        return true;
    }

    private final boolean consumeBoolean(int i) {
        int iPrefetchOrEof = prefetchOrEof(i);
        if (iPrefetchOrEof >= getSource().length() || iPrefetchOrEof == -1) {
            fail$default(this, "EOF", 0, null, 6, null);
            throw new bg8();
        }
        int i2 = iPrefetchOrEof + 1;
        int iCharAt = getSource().charAt(iPrefetchOrEof) | ' ';
        if (iCharAt == 102) {
            consumeBooleanLiteral("alse", i2);
            return false;
        }
        if (iCharAt == 116) {
            consumeBooleanLiteral("rue", i2);
            return true;
        }
        fail$default(this, "Expected valid boolean literal prefix, but had '" + consumeStringLenient() + '\'', 0, null, 6, null);
        throw new bg8();
    }
}
