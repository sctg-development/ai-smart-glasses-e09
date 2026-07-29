package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;

/* JADX INFO: loaded from: classes.dex */
public final class hnc {
    @dza
    public static final PorterDuffColorFilter toColorFilter(@dza PorterDuff.Mode mode, int i) {
        return new PorterDuffColorFilter(i, mode);
    }

    @dza
    public static final PorterDuffXfermode toXfermode(@dza PorterDuff.Mode mode) {
        return new PorterDuffXfermode(mode);
    }
}
