package defpackage;

import android.text.TextUtils;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class zpc {
    private zpc() {
    }

    public static void checkArgument(boolean z, @kya String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    @kya
    public static String checkNotEmpty(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        return str;
    }

    @kya
    public static <T> T checkNotNull(@l1b T t) {
        return (T) checkNotNull(t, "Argument must not be null");
    }

    @kya
    public static <T> T checkNotNull(@l1b T t, @kya String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    @kya
    public static <T extends Collection<Y>, Y> T checkNotEmpty(@kya T t) {
        if (t.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        return t;
    }
}
