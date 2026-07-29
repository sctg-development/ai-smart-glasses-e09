package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class scd {
    @qz3(message = "Converting Rect to android.graphics.Rect is lossy, and requires rounding. The behavior of toAndroidRect() truncates to an integral Rect, but you should choose the method of rounding most suitable for your use case.", replaceWith = @bkd(expression = "android.graphics.Rect(left.toInt(), top.toInt(), right.toInt(), bottom.toInt())", imports = {}))
    @dza
    public static final Rect toAndroidRect(@dza ocd ocdVar) {
        return new Rect((int) ocdVar.getLeft(), (int) ocdVar.getTop(), (int) ocdVar.getRight(), (int) ocdVar.getBottom());
    }

    @dza
    public static final RectF toAndroidRectF(@dza ocd ocdVar) {
        return new RectF(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getRight(), ocdVar.getBottom());
    }

    @dza
    public static final ru7 toComposeIntRect(@dza Rect rect) {
        return new ru7(rect.left, rect.top, rect.right, rect.bottom);
    }

    @dza
    public static final ocd toComposeRect(@dza Rect rect) {
        return new ocd(rect.left, rect.top, rect.right, rect.bottom);
    }

    @dza
    public static final Rect toAndroidRect(@dza ru7 ru7Var) {
        return new Rect(ru7Var.getLeft(), ru7Var.getTop(), ru7Var.getRight(), ru7Var.getBottom());
    }

    @dza
    public static final ocd toComposeRect(@dza RectF rectF) {
        return new ocd(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
