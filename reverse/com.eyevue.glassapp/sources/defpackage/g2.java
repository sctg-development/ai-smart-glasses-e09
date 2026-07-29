package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class g2 {
    public static final byte A = 10;
    public static final byte B = 127;
    public static final int C = 126;
    public static final int D = 117;
    public static final int E = 32;

    @dza
    public static final String a = "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.";

    @dza
    public static final String b = "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.";

    @dza
    public static final String c = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";

    @dza
    public static final String d = "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.";

    @dza
    public static final String e = "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.";

    @dza
    public static final String f = "null";
    public static final char g = ',';
    public static final char h = ':';
    public static final char i = '{';
    public static final char j = '}';
    public static final char k = '[';
    public static final char l = ']';
    public static final char m = '\"';
    public static final char n = '\\';
    public static final char o = 0;
    public static final char p = 'u';
    public static final byte q = 0;
    public static final byte r = 1;
    public static final byte s = 2;
    public static final byte t = 3;
    public static final byte u = 4;
    public static final byte v = 5;
    public static final byte w = 6;
    public static final byte x = 7;
    public static final byte y = 8;
    public static final byte z = 9;

    public static final byte charToTokenClass(char c2) {
        if (c2 < '~') {
            return tt1.c[c2];
        }
        return (byte) 0;
    }

    public static final char escapeToChar(int i2) {
        if (i2 < 117) {
            return tt1.b[i2];
        }
        return (char) 0;
    }

    @dza
    public static final String tokenDescription(byte b2) {
        if (b2 == 1) {
            return "quotation mark '\"'";
        }
        if (b2 == 2) {
            return "string escape sequence '\\'";
        }
        if (b2 == 4) {
            return "comma ','";
        }
        if (b2 == 5) {
            return "colon ':'";
        }
        if (b2 == 6) {
            return "start of the object '{'";
        }
        if (b2 == 7) {
            return "end of the object '}'";
        }
        if (b2 == 8) {
            return "start of the array '['";
        }
        if (b2 == 9) {
            return "end of the array ']'";
        }
        if (b2 == 10) {
            return "end of the input";
        }
        return b2 == 127 ? "invalid token" : "valid token";
    }
}
