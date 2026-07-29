package defpackage;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class w31 {

    @smd(29)
    public static class a {
        private a() {
        }

        @la4
        public static ColorFilter a(int i, Object obj) {
            return new BlendModeColorFilter(i, (BlendMode) obj);
        }
    }

    private w31() {
    }

    @l1b
    public static ColorFilter createBlendModeColorFilterCompat(int i, @kya c41 c41Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objA = d41.b.a(c41Var);
            if (objA != null) {
                return a.a(i, objA);
            }
            return null;
        }
        PorterDuff.Mode modeA = d41.a(c41Var);
        if (modeA != null) {
            return new PorterDuffColorFilter(i, modeA);
        }
        return null;
    }
}
