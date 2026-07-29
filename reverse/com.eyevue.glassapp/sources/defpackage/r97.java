package defpackage;

import android.text.Html;
import android.text.Spanned;

/* JADX INFO: loaded from: classes.dex */
public final class r97 {
    @dza
    public static final Spanned parseAsHtml(@dza String str, int i, @k1b Html.ImageGetter imageGetter, @k1b Html.TagHandler tagHandler) {
        return n97.fromHtml(str, i, imageGetter, tagHandler);
    }

    public static /* synthetic */ Spanned parseAsHtml$default(String str, int i, Html.ImageGetter imageGetter, Html.TagHandler tagHandler, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            imageGetter = null;
        }
        if ((i2 & 4) != 0) {
            tagHandler = null;
        }
        return n97.fromHtml(str, i, imageGetter, tagHandler);
    }

    @dza
    public static final String toHtml(@dza Spanned spanned, int i) {
        return n97.toHtml(spanned, i);
    }

    public static /* synthetic */ String toHtml$default(Spanned spanned, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return n97.toHtml(spanned, i);
    }
}
