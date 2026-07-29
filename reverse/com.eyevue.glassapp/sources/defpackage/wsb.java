package defpackage;

import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface wsb {
    public static final float a = 1.0f;
    public static final Pair<Float, Float> b;
    public static final Pair<Float, Float> c;
    public static final Pair<Float, Float> d;
    public static final float e = 0.0f;
    public static final float f = 1.0f;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        b = Pair.create(fValueOf, fValueOf);
        c = Pair.create(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        d = Pair.create(fValueOf2, fValueOf2);
    }

    default float getAlphaScale() {
        return 1.0f;
    }

    default Pair<Float, Float> getBackgroundFrameAnchor() {
        return b;
    }

    default float getHdrLuminanceMultiplier() {
        return 1.0f;
    }

    default Pair<Float, Float> getOverlayFrameAnchor() {
        return c;
    }

    default float getRotationDegrees() {
        return 0.0f;
    }

    default Pair<Float, Float> getScale() {
        return d;
    }
}
