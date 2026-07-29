package defpackage;

import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h7g {
    private h7g() {
    }

    public static int getLayoutDirectionFromLocale(@l1b Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }

    @kya
    public static String htmlEncode(@kya String str) {
        return TextUtils.htmlEncode(str);
    }
}
