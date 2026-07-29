package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.qz3;
import defpackage.svg;
import defpackage.t08;
import defpackage.uz3;

/* JADX INFO: renamed from: okio.-DeprecatedUtf8, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@qz3(message = "changed in Okio 2.x")
public final class DeprecatedUtf8 {

    @dza
    public static final DeprecatedUtf8 INSTANCE = new DeprecatedUtf8();

    private DeprecatedUtf8() {
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.utf8Size()", imports = {"okio.utf8Size"}))
    public final long size(@dza String str) {
        t08.checkNotNullParameter(str, svg.b.e);
        return Utf8.size$default(str, 0, 0, 3, null);
    }

    @qz3(level = uz3.ERROR, message = "moved to extension function", replaceWith = @bkd(expression = "string.utf8Size(beginIndex, endIndex)", imports = {"okio.utf8Size"}))
    public final long size(@dza String str, int i, int i2) {
        t08.checkNotNullParameter(str, svg.b.e);
        return Utf8.size(str, i, i2);
    }
}
