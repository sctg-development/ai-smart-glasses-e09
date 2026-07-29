package defpackage;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes4.dex */
public interface di9 {
    @kya
    RectF getMaskRectF();

    @it5(from = 0.0d, to = 1.0d)
    float getMaskXPercentage();

    void setMaskXPercentage(@it5(from = 0.0d, to = 1.0d) float f);

    void setOnMaskChangedListener(@l1b umb umbVar);
}
