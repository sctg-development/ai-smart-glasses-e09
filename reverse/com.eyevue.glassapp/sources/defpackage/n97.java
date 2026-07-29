package defpackage;

import android.text.Html;
import android.text.Spanned;

/* JADX INFO: loaded from: classes.dex */
@nrf({"InlinedApi"})
public final class n97 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 8;
    public static final int g = 16;
    public static final int h = 32;
    public static final int i = 256;
    public static final int j = 0;
    public static final int k = 63;

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static Spanned a(String str, int i) {
            return Html.fromHtml(str, i);
        }

        @la4
        public static Spanned b(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            return Html.fromHtml(str, i, imageGetter, tagHandler);
        }

        @la4
        public static String c(Spanned spanned, int i) {
            return Html.toHtml(spanned, i);
        }
    }

    private n97() {
    }

    @kya
    public static Spanned fromHtml(@kya String str, int i2) {
        return a.a(str, i2);
    }

    @kya
    public static String toHtml(@kya Spanned spanned, int i2) {
        return a.c(spanned, i2);
    }

    @kya
    public static Spanned fromHtml(@kya String str, int i2, @l1b Html.ImageGetter imageGetter, @l1b Html.TagHandler tagHandler) {
        return a.b(str, i2, imageGetter, tagHandler);
    }
}
