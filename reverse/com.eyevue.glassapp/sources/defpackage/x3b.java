package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes6.dex */
public abstract class x3b {
    public static final Rect a = new Rect();
    public static final RectF b = new RectF();
    public static final Paint c = new Paint(1);

    private x3b() {
    }

    public static Paint a() {
        return c;
    }

    public static Rect b() {
        return a;
    }

    public static RectF c() {
        return b;
    }
}
