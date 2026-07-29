package defpackage;

import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class e47 {
    public static final int a = -1;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 6;
    public static final int g = 3;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 12;
    public static final int l = 13;
    public static final int m = 16;
    public static final int n = 17;
    public static final int o = 21;
    public static final int p = 22;
    public static final int q = 23;
    public static final int r = 24;
    public static final int s = 25;
    public static final int t = 26;
    public static final int u = 27;

    @mkh
    public static final int v = 0;

    @mkh
    public static final int w = 27;
    public static final int x = 1;

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private e47() {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002c  */
    /* JADX WARN: Code duplicated, block: B:25:0x002e  */
    public static int a(int i2) {
        if (i2 == -1) {
            return -1;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = 6;
        if (i3 < 34) {
            switch (i2) {
                case 21:
                case 23:
                case 26:
                    i2 = 6;
                    break;
                case 22:
                case 24:
                case 27:
                    i2 = 4;
                    break;
                case 25:
                    i2 = 0;
                    break;
            }
        }
        if (i3 >= 30) {
            i4 = i2;
        } else if (i2 == 12) {
            i4 = 1;
        } else if (i2 != 13) {
            if (i2 == 16) {
                i4 = 1;
            } else if (i2 != 17) {
                i4 = i2;
            } else {
                i4 = 0;
            }
        }
        if (i3 >= 27 || !(i4 == 7 || i4 == 8 || i4 == 9)) {
            return i4;
        }
        return -1;
    }
}
