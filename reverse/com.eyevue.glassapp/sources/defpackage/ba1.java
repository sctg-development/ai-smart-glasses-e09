package defpackage;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class ba1 {

    @dza
    public static final ba1 a = new ba1();

    private ba1() {
    }

    @lb8
    @la4
    @dza
    public static final BoringLayout create(@dza CharSequence charSequence, @dza TextPaint textPaint, int i, @dza Layout.Alignment alignment, float f, float f2, @dza BoringLayout.Metrics metrics, boolean z, @k1b TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, f, f2, metrics, z, truncateAt, i2);
    }

    @lb8
    @la4
    @k1b
    public static final BoringLayout.Metrics isBoring(@dza CharSequence charSequence, @dza TextPaint textPaint, @dza TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }
}
