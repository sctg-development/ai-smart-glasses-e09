package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
@smd(23)
public final class ep1 {

    @dza
    public static final ep1 a = new ep1();

    private ep1() {
    }

    @la4
    public final void drawTextRun(@dza Canvas canvas, @dza char[] cArr, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        canvas.drawTextRun(cArr, i, i2, i3, i4, f, f2, z, paint);
    }

    @la4
    public final void drawTextRun(@dza Canvas canvas, @dza CharSequence charSequence, int i, int i2, int i3, int i4, float f, float f2, boolean z, @dza Paint paint) {
        canvas.drawTextRun(charSequence, i, i2, i3, i4, f, f2, z, paint);
    }
}
