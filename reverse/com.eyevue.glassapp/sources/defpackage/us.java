package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class us {

    @dza
    public static final us a = new us();

    private us() {
    }

    @la4
    @smd(26)
    @dza
    public final Typeface create(@dza Context context, int i) {
        return context.getResources().getFont(i);
    }
}
