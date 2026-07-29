package defpackage;

import android.os.Build;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class zbe {
    @dza
    public static final ybe createGraphemeClusterSegmentFinder(@dza CharSequence charSequence, @dza TextPaint textPaint) {
        return Build.VERSION.SDK_INT >= 29 ? new bx6(charSequence, textPaint) : new cx6(charSequence);
    }
}
