package defpackage;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class tt8 extends zoe {

    @dza
    public final List<e92> e;

    @k1b
    public final List<Float> f;
    public final long g;
    public final long h;
    public final int i;

    public /* synthetic */ tt8(List list, List list2, long j, long j2, int i, oo3 oo3Var) {
        this(list, list2, j, j2, i);
    }

    @Override // defpackage.zoe
    @dza
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public Shader mo1090createShaderuvyYCjk(long j) {
        return cpe.m1078LinearGradientShaderVjE6UOU(oib.Offset(kib.m2899getXimpl(this.g) == Float.POSITIVE_INFINITY ? v3f.m4818getWidthimpl(j) : kib.m2899getXimpl(this.g), kib.m2900getYimpl(this.g) == Float.POSITIVE_INFINITY ? v3f.m4815getHeightimpl(j) : kib.m2900getYimpl(this.g)), oib.Offset(kib.m2899getXimpl(this.h) == Float.POSITIVE_INFINITY ? v3f.m4818getWidthimpl(j) : kib.m2899getXimpl(this.h), kib.m2900getYimpl(this.h) == Float.POSITIVE_INFINITY ? v3f.m4815getHeightimpl(j) : kib.m2900getYimpl(this.h)), this.e, this.f, this.i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt8)) {
            return false;
        }
        tt8 tt8Var = (tt8) obj;
        return t08.areEqual(this.e, tt8Var.e) && t08.areEqual(this.f, tt8Var.f) && kib.m2896equalsimpl0(this.g, tt8Var.g) && kib.m2896equalsimpl0(this.h, tt8Var.h) && mag.m3257equalsimpl0(this.i, tt8Var.i);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0038  */
    @Override // defpackage.qc1
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2138getIntrinsicSizeNHjbRc() {
        float fAbs;
        float fM2899getXimpl = kib.m2899getXimpl(this.g);
        float fAbs2 = Float.NaN;
        if (Float.isInfinite(fM2899getXimpl) || Float.isNaN(fM2899getXimpl)) {
            fAbs = Float.NaN;
        } else {
            float fM2899getXimpl2 = kib.m2899getXimpl(this.h);
            if (Float.isInfinite(fM2899getXimpl2) || Float.isNaN(fM2899getXimpl2)) {
                fAbs = Float.NaN;
            } else {
                fAbs = Math.abs(kib.m2899getXimpl(this.g) - kib.m2899getXimpl(this.h));
            }
        }
        float fM2900getYimpl = kib.m2900getYimpl(this.g);
        if (!Float.isInfinite(fM2900getYimpl) && !Float.isNaN(fM2900getYimpl)) {
            float fM2900getYimpl2 = kib.m2900getYimpl(this.h);
            if (!Float.isInfinite(fM2900getYimpl2) && !Float.isNaN(fM2900getYimpl2)) {
                fAbs2 = Math.abs(kib.m2900getYimpl(this.g) - kib.m2900getYimpl(this.h));
            }
        }
        return c4f.Size(fAbs, fAbs2);
    }

    public int hashCode() {
        int iHashCode = this.e.hashCode() * 31;
        List<Float> list = this.f;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + kib.m2901hashCodeimpl(this.g)) * 31) + kib.m2901hashCodeimpl(this.h)) * 31) + mag.m3258hashCodeimpl(this.i);
    }

    @dza
    public String toString() {
        String str;
        String str2 = "";
        if (oib.m3584isFinitek4lQ0M(this.g)) {
            str = "start=" + ((Object) kib.m2907toStringimpl(this.g)) + ", ";
        } else {
            str = "";
        }
        if (oib.m3584isFinitek4lQ0M(this.h)) {
            str2 = "end=" + ((Object) kib.m2907toStringimpl(this.h)) + ", ";
        }
        return "LinearGradient(colors=" + this.e + ", stops=" + this.f + ", " + str + str2 + "tileMode=" + ((Object) mag.m3259toStringimpl(this.i)) + ')';
    }

    public /* synthetic */ tt8(List list, List list2, long j, long j2, int i, int i2, oo3 oo3Var) {
        this(list, (i2 & 2) != 0 ? null : list2, j, j2, (i2 & 16) != 0 ? mag.b.m3261getClamp3opZhB0() : i, null);
    }

    private tt8(List<e92> list, List<Float> list2, long j, long j2, int i) {
        this.e = list;
        this.f = list2;
        this.g = j;
        this.h = j2;
        this.i = i;
    }
}
