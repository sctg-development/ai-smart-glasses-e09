package defpackage;

import android.content.res.TypedArray;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class nvg {

    @dza
    public static final nvg a = new nvg();

    private nvg() {
    }

    @lb8
    @la4
    @dza
    public static final Typeface getFont(@dza TypedArray typedArray, @rnf int i) {
        Typeface font = typedArray.getFont(i);
        t08.checkNotNull(font);
        return font;
    }
}
