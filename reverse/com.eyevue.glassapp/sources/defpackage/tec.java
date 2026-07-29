package defpackage;

import android.graphics.Canvas;
import android.graphics.Picture;

/* JADX INFO: loaded from: classes.dex */
public final class tec {
    @dza
    public static final Picture record(@dza Picture picture, int i, int i2, @dza gm6<? super Canvas, u1h> gm6Var) {
        Canvas canvasBeginRecording = picture.beginRecording(i, i2);
        try {
            gm6Var.invoke(canvasBeginRecording);
            return picture;
        } finally {
            wp7.finallyStart(1);
            picture.endRecording();
            wp7.finallyEnd(1);
        }
    }
}
