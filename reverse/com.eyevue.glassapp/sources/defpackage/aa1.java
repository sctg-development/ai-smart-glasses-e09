package defpackage;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nBoringLayoutFactory.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoringLayoutFactory.android.kt\nandroidx/compose/ui/text/android/BoringLayoutFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,223:1\n1#2:224\n*E\n"})
public final class aa1 {

    @dza
    public static final aa1 a = new aa1();
    public static final int b = 0;

    private aa1() {
    }

    @dza
    public final BoringLayout create(@dza CharSequence charSequence, @dza TextPaint textPaint, int i, @dza BoringLayout.Metrics metrics, @dza Layout.Alignment alignment, boolean z, boolean z2, @k1b TextUtils.TruncateAt truncateAt, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("negative width");
        }
        if (i2 >= 0) {
            return Build.VERSION.SDK_INT >= 33 ? z91.create(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z, z2, truncateAt, i2) : ba1.create(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z, truncateAt, i2);
        }
        throw new IllegalArgumentException("negative ellipsized width");
    }

    public final boolean isFallbackLineSpacingEnabled(@dza BoringLayout boringLayout) {
        if (Build.VERSION.SDK_INT >= 33) {
            return z91.isFallbackLineSpacingEnabled(boringLayout);
        }
        return false;
    }

    @k1b
    public final BoringLayout.Metrics measure(@dza CharSequence charSequence, @dza TextPaint textPaint, @dza TextDirectionHeuristic textDirectionHeuristic) {
        return Build.VERSION.SDK_INT >= 33 ? z91.isBoring(charSequence, textPaint, textDirectionHeuristic) : ba1.isBoring(charSequence, textPaint, textDirectionHeuristic);
    }
}
