package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Only used by deprecated APIs in this file, remove with them.")
@smd(26)
public final class su {

    @dza
    public static final su a = new su();

    private su() {
    }

    @la4
    @smd(26)
    @dza
    public final Typeface create(@dza Context context, int i) {
        return context.getResources().getFont(i);
    }
}
