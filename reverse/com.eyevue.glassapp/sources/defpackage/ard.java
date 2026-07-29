package defpackage;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ard implements TimeInterpolator {
    public final TimeInterpolator a;

    public ard(@kya TimeInterpolator timeInterpolator) {
        this.a = timeInterpolator;
    }

    @kya
    public static TimeInterpolator of(boolean z, @kya TimeInterpolator timeInterpolator) {
        return z ? timeInterpolator : new ard(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return 1.0f - this.a.getInterpolation(f);
    }
}
