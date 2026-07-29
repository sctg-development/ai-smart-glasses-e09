package okio;

import defpackage.dza;
import defpackage.fb8;

/* JADX INFO: renamed from: okio.-DeprecatedUpgrade, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "-DeprecatedUpgrade")
public final class DeprecatedUpgrade {

    @dza
    private static final DeprecatedOkio Okio = DeprecatedOkio.INSTANCE;

    @dza
    private static final DeprecatedUtf8 Utf8 = DeprecatedUtf8.INSTANCE;

    @dza
    public static final DeprecatedOkio getOkio() {
        return Okio;
    }

    @dza
    public static final DeprecatedUtf8 getUtf8() {
        return Utf8;
    }
}
