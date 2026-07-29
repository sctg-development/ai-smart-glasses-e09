package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class ifh {
    public static final int e = 0;
    public static final int f = 0;
    public static final float g = 1.0f;
    public static final ifh h = new ifh(0, 0);
    public static final String i = x8h.intToStringMaxRadix(0);
    public static final String j = x8h.intToStringMaxRadix(1);
    public static final String k = x8h.intToStringMaxRadix(3);

    @nu7(from = 0)
    public final int a;

    @nu7(from = 0)
    public final int b;

    @nu7(from = 0, to = 359)
    @Deprecated
    public final int c;

    @it5(from = 0.0d, fromInclusive = false)
    public final float d;

    @f4h
    public ifh(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        this(i2, i3, 1.0f);
    }

    @f4h
    public static ifh fromBundle(Bundle bundle) {
        return new ifh(bundle.getInt(i, 0), bundle.getInt(j, 0), bundle.getFloat(k, 1.0f));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ifh)) {
            return false;
        }
        ifh ifhVar = (ifh) obj;
        return this.a == ifhVar.a && this.b == ifhVar.b && this.d == ifhVar.d;
    }

    public int hashCode() {
        return ((((217 + this.a) * 31) + this.b) * 31) + Float.floatToRawIntBits(this.d);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i2 = this.a;
        if (i2 != 0) {
            bundle.putInt(i, i2);
        }
        int i3 = this.b;
        if (i3 != 0) {
            bundle.putInt(j, i3);
        }
        float f2 = this.d;
        if (f2 != 1.0f) {
            bundle.putFloat(k, f2);
        }
        return bundle;
    }

    @f4h
    public ifh(@nu7(from = 0) int i2, @nu7(from = 0) int i3, @it5(from = 0.0d, fromInclusive = false) float f2) {
        this.a = i2;
        this.b = i3;
        this.c = 0;
        this.d = f2;
    }

    @f4h
    @Deprecated
    public ifh(@nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0, to = 359) int i4, @it5(from = 0.0d, fromInclusive = false) float f2) {
        this(i2, i3, f2);
    }
}
