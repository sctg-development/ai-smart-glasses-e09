package defpackage;

import android.graphics.Color;

/* JADX INFO: loaded from: classes6.dex */
public abstract class db2 {
    private db2() {
    }

    @m92
    public static int applyAlpha(@m92 int i, @nu7(from = 0, to = n5e.d) int i2) {
        return (i & 16777215) | (i2 << 24);
    }

    @m92
    public static int blend(@m92 int i, @m92 int i2, @it5(from = 0.0d, to = 1.0d) float f) {
        float f2 = 1.0f - f;
        return Color.rgb((int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((f2 * Color.blue(i)) + (f * Color.blue(i2))));
    }
}
