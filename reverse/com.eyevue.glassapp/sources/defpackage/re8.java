package defpackage;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class re8 extends ld8 {
    public static final float E = 20.0f;
    public int D = ld8.f;

    public abstract void e(int layoutWidth, int layoutHeight, float start_x, float start_y, float end_x, float end_y);

    public abstract float f();

    public abstract float g();

    @Override // defpackage.ld8
    public void getAttributeNames(HashSet<String> attributes) {
    }

    public abstract boolean intersects(int layoutWidth, int layoutHeight, RectF start, RectF end, float x, float y);

    public abstract void positionAttributes(View view, RectF start, RectF end, float x, float y, String[] attribute, float[] value);
}
