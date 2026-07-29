package defpackage;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class khc {
    public static final khc d = new khc(1.0f);
    public static final String e = x8h.intToStringMaxRadix(0);
    public static final String f = x8h.intToStringMaxRadix(1);
    public final float a;
    public final float b;
    public final int c;

    public khc(@it5(from = 0.0d, fromInclusive = false) float f2) {
        this(f2, 1.0f);
    }

    @f4h
    public static khc fromBundle(Bundle bundle) {
        return new khc(bundle.getFloat(e, 1.0f), bundle.getFloat(f, 1.0f));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || khc.class != obj.getClass()) {
            return false;
        }
        khc khcVar = (khc) obj;
        return this.a == khcVar.a && this.b == khcVar.b;
    }

    @f4h
    public long getMediaTimeUsForPlayoutTimeMs(long j) {
        return j * ((long) this.c);
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.b);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putFloat(e, this.a);
        bundle.putFloat(f, this.b);
        return bundle;
    }

    public String toString() {
        return x8h.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.a), Float.valueOf(this.b));
    }

    @vv1
    @f4h
    public khc withPitch(@it5(from = 0.0d, fromInclusive = false) float f2) {
        return new khc(this.a, f2);
    }

    @vv1
    public khc withSpeed(@it5(from = 0.0d, fromInclusive = false) float f2) {
        return new khc(f2, this.b);
    }

    public khc(@it5(from = 0.0d, fromInclusive = false) float f2, @it5(from = 0.0d, fromInclusive = false) float f3) {
        r80.checkArgument(f2 > 0.0f);
        r80.checkArgument(f3 > 0.0f);
        this.a = f2;
        this.b = f3;
        this.c = Math.round(f2 * 1000.0f);
    }
}
