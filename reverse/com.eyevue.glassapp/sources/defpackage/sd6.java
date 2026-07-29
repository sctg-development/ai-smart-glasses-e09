package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class sd6 {

    @dza
    public static final sd6 a = new sd6();
    public static final int b = 0;

    private sd6() {
    }

    public final int getFontWeightAdjustment(@dza Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return td6.a.fontWeightAdjustment(context);
        }
        return 0;
    }
}
