package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qy7
public final class mgf {

    @dza
    public static final mgf a = new mgf();

    @dza
    public static final ogf b = new bgf();
    public static final int c = 8;

    private mgf() {
    }

    @dza
    public final StaticLayout create(@dza CharSequence charSequence, @dza TextPaint textPaint, int i, int i2, int i3, @dza TextDirectionHeuristic textDirectionHeuristic, @dza Layout.Alignment alignment, @nu7(from = 0) int i4, @k1b TextUtils.TruncateAt truncateAt, @nu7(from = 0) int i5, @it5(from = 0.0d) float f, float f2, int i6, boolean z, boolean z2, int i7, int i8, int i9, int i10, @k1b int[] iArr, @k1b int[] iArr2) {
        return b.create(new qgf(charSequence, i2, i3, textPaint, i, textDirectionHeuristic, alignment, i4, truncateAt, i5, f, f2, i6, z, z2, i7, i8, i9, i10, iArr, iArr2));
    }

    public final boolean isFallbackLineSpacingEnabled(@dza StaticLayout staticLayout, boolean z) {
        return b.isFallbackLineSpacingEnabled(staticLayout, z);
    }
}
