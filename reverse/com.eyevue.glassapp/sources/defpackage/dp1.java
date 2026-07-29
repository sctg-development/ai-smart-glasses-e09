package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class dp1 {

    public interface a {
        void run(@kya Canvas canvas);
    }

    private dp1() {
    }

    public static int saveLayerAlpha(@kya Canvas canvas, @l1b RectF rectF, int i) {
        return canvas.saveLayerAlpha(rectF, i);
    }

    public static int saveLayerAlpha(@kya Canvas canvas, float f, float f2, float f3, float f4, int i) {
        return canvas.saveLayerAlpha(f, f2, f3, f4, i);
    }
}
