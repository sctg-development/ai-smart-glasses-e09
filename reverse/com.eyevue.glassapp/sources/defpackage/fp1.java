package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class fp1 {

    @dza
    public static final fp1 a = new fp1();

    private fp1() {
    }

    @la4
    public final boolean clipOutPath(@dza Canvas canvas, @dza Path path) {
        return canvas.clipOutPath(path);
    }

    @la4
    public final boolean clipOutRect(@dza Canvas canvas, @dza RectF rectF) {
        return canvas.clipOutRect(rectF);
    }

    @la4
    public final boolean clipOutRect(@dza Canvas canvas, @dza Rect rect) {
        return canvas.clipOutRect(rect);
    }

    @la4
    public final boolean clipOutRect(@dza Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.clipOutRect(f, f2, f3, f4);
    }

    @la4
    public final boolean clipOutRect(@dza Canvas canvas, int i, int i2, int i3, int i4) {
        return canvas.clipOutRect(i, i2, i3, i4);
    }
}
