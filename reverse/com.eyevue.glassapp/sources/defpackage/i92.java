package defpackage;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;

/* JADX INFO: loaded from: classes6.dex */
public class i92 extends kj4 {
    public i92(int i, int i2, int i3) {
        super(new ColorDrawable(opaqueColor(i)), i2, i3);
    }

    @m92
    public static int opaqueColor(@m92 int i) {
        return Color.alpha(i) == 0 ? i : Color.argb(255, Color.red(i), Color.green(i), Color.blue(i));
    }
}
