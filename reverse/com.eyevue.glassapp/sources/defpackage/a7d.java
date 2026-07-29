package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a7d {
    public static final float a = -1.0f;
    public static final int b = -1;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final String g = x8h.intToStringMaxRadix(0);

    @f4h
    public static a7d fromBundle(Bundle bundle) {
        int i = bundle.getInt(g, -1);
        if (i == 0) {
            return x67.fromBundle(bundle);
        }
        if (i == 1) {
            return s6c.fromBundle(bundle);
        }
        if (i == 2) {
            return ief.fromBundle(bundle);
        }
        if (i == 3) {
            return eag.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i);
    }

    public abstract boolean isRated();

    @f4h
    public abstract Bundle toBundle();
}
