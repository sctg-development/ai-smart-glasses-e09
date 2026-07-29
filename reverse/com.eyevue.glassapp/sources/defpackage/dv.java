package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nAndroidStringDelegate.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidStringDelegate.android.kt\nandroidx/compose/ui/text/platform/AndroidStringDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class dv implements pgc {
    public static final int a = 0;

    @Override // defpackage.pgc
    @dza
    public String capitalize(@dza String str, @dza Locale locale) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? pu1.titlecase(cCharAt, locale) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @Override // defpackage.pgc
    @dza
    public String decapitalize(@dza String str, @dza Locale locale) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) pu1.lowercase(str.charAt(0), locale));
        String strSubstring = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @Override // defpackage.pgc
    @dza
    public String toLowerCase(@dza String str, @dza Locale locale) {
        String lowerCase = str.toLowerCase(locale);
        t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    @Override // defpackage.pgc
    @dza
    public String toUpperCase(@dza String str, @dza Locale locale) {
        String upperCase = str.toUpperCase(locale);
        t08.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }
}
