package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "CharsetsKt")
public final class vu1 {
    @bq7
    private static final Charset charset(String str) {
        t08.checkNotNullParameter(str, "charsetName");
        Charset charsetForName = Charset.forName(str);
        t08.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return charsetForName;
    }
}
