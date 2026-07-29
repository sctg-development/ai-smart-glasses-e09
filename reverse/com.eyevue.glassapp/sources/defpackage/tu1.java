package defpackage;

import java.nio.charset.Charset;
import org.apache.commons.compress.utils.CharsetNames;

/* JADX INFO: loaded from: classes7.dex */
public final class tu1 {

    @dza
    public static final tu1 a = new tu1();

    @dza
    @cb8
    public static final Charset b;

    @dza
    @cb8
    public static final Charset c;

    @dza
    @cb8
    public static final Charset d;

    @dza
    @cb8
    public static final Charset e;

    @dza
    @cb8
    public static final Charset f;

    @dza
    @cb8
    public static final Charset g;

    @k1b
    public static volatile Charset h;

    @k1b
    public static volatile Charset i;

    @k1b
    public static volatile Charset j;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        t08.checkNotNullExpressionValue(charsetForName, "forName(...)");
        b = charsetForName;
        Charset charsetForName2 = Charset.forName(CharsetNames.UTF_16);
        t08.checkNotNullExpressionValue(charsetForName2, "forName(...)");
        c = charsetForName2;
        Charset charsetForName3 = Charset.forName(CharsetNames.UTF_16BE);
        t08.checkNotNullExpressionValue(charsetForName3, "forName(...)");
        d = charsetForName3;
        Charset charsetForName4 = Charset.forName(CharsetNames.UTF_16LE);
        t08.checkNotNullExpressionValue(charsetForName4, "forName(...)");
        e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        t08.checkNotNullExpressionValue(charsetForName5, "forName(...)");
        f = charsetForName5;
        Charset charsetForName6 = Charset.forName(CharsetNames.ISO_8859_1);
        t08.checkNotNullExpressionValue(charsetForName6, "forName(...)");
        g = charsetForName6;
    }

    private tu1() {
    }

    @fb8(name = "UTF32")
    @dza
    public final Charset UTF32() {
        Charset charset = h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32");
        t08.checkNotNullExpressionValue(charsetForName, "forName(...)");
        h = charsetForName;
        return charsetForName;
    }

    @fb8(name = "UTF32_BE")
    @dza
    public final Charset UTF32_BE() {
        Charset charset = j;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        t08.checkNotNullExpressionValue(charsetForName, "forName(...)");
        j = charsetForName;
        return charsetForName;
    }

    @fb8(name = "UTF32_LE")
    @dza
    public final Charset UTF32_LE() {
        Charset charset = i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        t08.checkNotNullExpressionValue(charsetForName, "forName(...)");
        i = charsetForName;
        return charsetForName;
    }
}
