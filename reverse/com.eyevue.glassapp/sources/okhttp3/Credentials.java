package okhttp3;

import defpackage.dza;
import defpackage.gb8;
import defpackage.lb8;
import defpackage.o77;
import defpackage.t08;
import defpackage.w9a;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public final class Credentials {

    @dza
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    @lb8
    @gb8
    @dza
    public static final String basic(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, o77.c);
        t08.checkNotNullParameter(str2, "password");
        return basic$default(str, str2, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            t08.checkNotNullExpressionValue(charset, "ISO_8859_1");
        }
        return basic(str, str2, charset);
    }

    @lb8
    @gb8
    @dza
    public static final String basic(@dza String str, @dza String str2, @dza Charset charset) {
        t08.checkNotNullParameter(str, o77.c);
        t08.checkNotNullParameter(str2, "password");
        t08.checkNotNullParameter(charset, w9a.g);
        return t08.stringPlus("Basic ", ByteString.Companion.encodeString(str + ':' + str2, charset).base64());
    }
}
