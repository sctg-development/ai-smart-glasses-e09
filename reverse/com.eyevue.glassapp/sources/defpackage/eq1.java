package defpackage;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
public final class eq1 {

    @dza
    public static final eq1 a = new eq1();

    private eq1() {
    }

    @la4
    public final void enableZ(@dza Canvas canvas, boolean z) {
        if (z) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
