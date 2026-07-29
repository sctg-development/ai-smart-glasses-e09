package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
@smd(30)
public final class pp1 {

    @dza
    public static final pp1 a = new pp1();

    private pp1() {
    }

    @la4
    public final boolean quickReject(@dza Canvas canvas, @dza RectF rectF) {
        return canvas.quickReject(rectF);
    }

    @la4
    public final boolean quickReject(@dza Canvas canvas, @dza Path path) {
        return canvas.quickReject(path);
    }

    @la4
    public final boolean quickReject(@dza Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.quickReject(f, f2, f3, f4);
    }
}
