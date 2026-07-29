package defpackage;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class h6d extends zoe {

    @dza
    public final List<e92> e;

    @k1b
    public final List<Float> f;
    public final long g;
    public final float h;
    public final int i;

    public /* synthetic */ h6d(List list, List list2, long j, float f, int i, oo3 oo3Var) {
        this(list, list2, j, f, i);
    }

    @Override // defpackage.zoe
    @dza
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo1090createShaderuvyYCjk(long j) {
        float fM4818getWidthimpl;
        float fM4815getHeightimpl;
        if (oib.m3588isUnspecifiedk4lQ0M(this.g)) {
            long jM983getCenteruvyYCjk = c4f.m983getCenteruvyYCjk(j);
            fM4818getWidthimpl = kib.m2899getXimpl(jM983getCenteruvyYCjk);
            fM4815getHeightimpl = kib.m2900getYimpl(jM983getCenteruvyYCjk);
        } else {
            fM4818getWidthimpl = kib.m2899getXimpl(this.g) == Float.POSITIVE_INFINITY ? v3f.m4818getWidthimpl(j) : kib.m2899getXimpl(this.g);
            fM4815getHeightimpl = kib.m2900getYimpl(this.g) == Float.POSITIVE_INFINITY ? v3f.m4815getHeightimpl(j) : kib.m2900getYimpl(this.g);
        }
        List<e92> list = this.e;
        List<Float> list2 = this.f;
        long jOffset = oib.Offset(fM4818getWidthimpl, fM4815getHeightimpl);
        float f = this.h;
        return cpe.m1080RadialGradientShader8uybcMk(jOffset, f == Float.POSITIVE_INFINITY ? v3f.m4817getMinDimensionimpl(j) / 2 : f, list, list2, this.i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h6d)) {
            return false;
        }
        h6d h6dVar = (h6d) obj;
        return t08.areEqual(this.e, h6dVar.e) && t08.areEqual(this.f, h6dVar.f) && kib.m2896equalsimpl0(this.g, h6dVar.g) && this.h == h6dVar.h && mag.m3257equalsimpl0(this.i, h6dVar.i);
    }

    @Override // defpackage.qc1
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo2138getIntrinsicSizeNHjbRc() {
        float f = this.h;
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            return v3f.b.m4826getUnspecifiedNHjbRc();
        }
        float f2 = this.h;
        float f3 = 2;
        return c4f.Size(f2 * f3, f2 * f3);
    }

    public int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        List<Float> list = this.f;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + kib.m2901hashCodeimpl(this.g)) * 31) + Float.hashCode(this.h)) * 31) + mag.m3258hashCodeimpl(this.i);
    }

    @dza
    public String toString() {
        String str;
        String str2 = "";
        if (oib.m3586isSpecifiedk4lQ0M(this.g)) {
            str = "center=" + ((Object) kib.m2907toStringimpl(this.g)) + ", ";
        } else {
            str = "";
        }
        float f = this.h;
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            str2 = "radius=" + this.h + ", ";
        }
        return "RadialGradient(colors=" + this.e + ", stops=" + this.f + ", " + str + str2 + "tileMode=" + ((Object) mag.m3259toStringimpl(this.i)) + ')';
    }

    public /* synthetic */ h6d(List list, List list2, long j, float f, int i, int i2, oo3 oo3Var) {
        this(list, (i2 & 2) != 0 ? null : list2, j, f, (i2 & 16) != 0 ? mag.b.m3261getClamp3opZhB0() : i, null);
    }

    private h6d(List<e92> list, List<Float> list2, long j, float f, int i) {
        this.e = list;
        this.f = list2;
        this.g = j;
        this.h = f;
        this.i = i;
    }
}
