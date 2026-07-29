package defpackage;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@smd(33)
public final class z91 {

    @dza
    public static final z91 a = new z91();

    private z91() {
    }

    @lb8
    @la4
    @dza
    public static final BoringLayout create(@dza CharSequence charSequence, @dza TextPaint textPaint, int i, @dza Layout.Alignment alignment, float f, float f2, @dza BoringLayout.Metrics metrics, boolean z, boolean z2, @k1b TextUtils.TruncateAt truncateAt, int i2) {
        return y91.a(charSequence, textPaint, i, alignment, f, f2, metrics, z, truncateAt, i2, z2);
    }

    @lb8
    @la4
    @k1b
    public static final BoringLayout.Metrics isBoring(@dza CharSequence charSequence, @dza TextPaint textPaint, @dza TextDirectionHeuristic textDirectionHeuristic) {
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }

    @lb8
    @la4
    public static final boolean isFallbackLineSpacingEnabled(@dza BoringLayout boringLayout) {
        return boringLayout.isFallbackLineSpacingEnabled();
    }
}
