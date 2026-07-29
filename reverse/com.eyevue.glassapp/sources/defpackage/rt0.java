package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class rt0 implements xg8 {
    public static final long e = 1000000000000L;
    public static final int f = 1000000000;
    public static final int g = 1000000;
    public static final int h = 1000;

    @Override // defpackage.xg8
    @kya
    public String getFormattedValue(float f2) {
        if (f2 >= 1.0E12f) {
            return String.format(Locale.US, "%.1fT", Float.valueOf(f2 / 1.0E12f));
        }
        if (f2 >= 1.0E9f) {
            return String.format(Locale.US, "%.1fB", Float.valueOf(f2 / 1.0E9f));
        }
        if (f2 >= 1000000.0f) {
            return String.format(Locale.US, "%.1fM", Float.valueOf(f2 / 1000000.0f));
        }
        return f2 >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f2 / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f2));
    }
}
