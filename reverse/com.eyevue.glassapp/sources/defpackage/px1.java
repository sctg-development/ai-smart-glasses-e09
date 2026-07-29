package defpackage;

import android.graphics.drawable.ShapeDrawable;

/* JADX INFO: loaded from: classes5.dex */
public class px1 extends ShapeDrawable {
    public px1(int i, int i2) {
        this(i, i2, i2, i2, i2);
    }

    public px1(int i, int i2, int i3, int i4, int i5) {
        getPaint().setColor(i);
        setShape(ri4.a(i2, i3, i4, i5));
    }
}
