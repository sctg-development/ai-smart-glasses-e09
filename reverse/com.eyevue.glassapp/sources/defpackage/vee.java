package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class vee {
    public static final int c = 8;

    @dza
    public final see a;

    @dza
    public final Rect b;

    public vee(@dza see seeVar, @dza Rect rect) {
        this.a = seeVar;
        this.b = rect;
    }

    @dza
    public final Rect getAdjustedBounds() {
        return this.b;
    }

    @dza
    public final see getSemanticsNode() {
        return this.a;
    }
}
