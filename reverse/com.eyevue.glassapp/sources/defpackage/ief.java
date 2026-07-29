package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ief extends a7d {
    public static final int j = 2;
    public static final int k = 5;
    public static final String l = x8h.intToStringMaxRadix(1);
    public static final String m = x8h.intToStringMaxRadix(2);

    @nu7(from = 1)
    public final int h;
    public final float i;

    public ief(@nu7(from = 1) int i) {
        r80.checkArgument(i > 0, "maxStars must be a positive integer");
        this.h = i;
        this.i = -1.0f;
    }

    @f4h
    public static ief fromBundle(Bundle bundle) {
        r80.checkArgument(bundle.getInt(a7d.g, -1) == 2);
        int i = bundle.getInt(l, 5);
        float f = bundle.getFloat(m, -1.0f);
        return f == -1.0f ? new ief(i) : new ief(i, f);
    }

    public boolean equals(@l1b Object obj) {
        if (!(obj instanceof ief)) {
            return false;
        }
        ief iefVar = (ief) obj;
        return this.h == iefVar.h && this.i == iefVar.i;
    }

    @nu7(from = 1)
    public int getMaxStars() {
        return this.h;
    }

    public float getStarRating() {
        return this.i;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.h), Float.valueOf(this.i));
    }

    @Override // defpackage.a7d
    public boolean isRated() {
        return this.i != -1.0f;
    }

    @Override // defpackage.a7d
    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a7d.g, 2);
        bundle.putInt(l, this.h);
        bundle.putFloat(m, this.i);
        return bundle;
    }

    public ief(@nu7(from = 1) int i, @it5(from = 0.0d) float f) {
        boolean z = false;
        r80.checkArgument(i > 0, "maxStars must be a positive integer");
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        r80.checkArgument(z, "starRating is out of range [0, maxStars]");
        this.h = i;
        this.i = f;
    }
}
