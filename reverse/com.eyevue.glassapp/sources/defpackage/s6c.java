package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class s6c extends a7d {
    public static final int i = 1;
    public static final String j = x8h.intToStringMaxRadix(1);
    public final float h;

    public s6c() {
        this.h = -1.0f;
    }

    @f4h
    public static s6c fromBundle(Bundle bundle) {
        r80.checkArgument(bundle.getInt(a7d.g, -1) == 1);
        float f = bundle.getFloat(j, -1.0f);
        return f == -1.0f ? new s6c() : new s6c(f);
    }

    public boolean equals(@l1b Object obj) {
        return (obj instanceof s6c) && this.h == ((s6c) obj).h;
    }

    public float getPercent() {
        return this.h;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.h));
    }

    @Override // defpackage.a7d
    public boolean isRated() {
        return this.h != -1.0f;
    }

    @Override // defpackage.a7d
    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a7d.g, 1);
        bundle.putFloat(j, this.h);
        return bundle;
    }

    public s6c(@it5(from = 0.0d, to = za2.b) float f) {
        r80.checkArgument(f >= 0.0f && f <= 100.0f, "percent must be in the range of [0, 100]");
        this.h = f;
    }
}
