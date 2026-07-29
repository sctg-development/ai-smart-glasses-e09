package defpackage;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: loaded from: classes3.dex */
public final class py6 {
    public static final int a = 8388608;
    public static final int b = 8388611;
    public static final int c = 8388613;
    public static final int d = 8388615;

    private py6() {
    }

    public static void apply(int i, int i2, int i3, @kya Rect rect, @kya Rect rect2, int i4) {
        Gravity.apply(i, i2, i3, rect, rect2, i4);
    }

    public static void applyDisplay(int i, @kya Rect rect, @kya Rect rect2, int i2) {
        Gravity.applyDisplay(i, rect, rect2, i2);
    }

    public static int getAbsoluteGravity(int i, int i2) {
        return Gravity.getAbsoluteGravity(i, i2);
    }

    public static void apply(int i, int i2, int i3, @kya Rect rect, int i4, int i5, @kya Rect rect2, int i6) {
        Gravity.apply(i, i2, i3, rect, i4, i5, rect2, i6);
    }
}
