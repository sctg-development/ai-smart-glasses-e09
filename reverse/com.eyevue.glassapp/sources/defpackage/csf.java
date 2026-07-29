package defpackage;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class csf extends zoe {
    public final long e;

    @dza
    public final List<e92> f;

    @k1b
    public final List<Float> g;

    public /* synthetic */ csf(long j, List list, List list2, oo3 oo3Var) {
        this(j, list, list2);
    }

    @Override // defpackage.zoe
    @dza
    /* JADX INFO: renamed from: createShader-uvyYCjk, reason: not valid java name */
    public Shader mo1090createShaderuvyYCjk(long j) {
        long jOffset;
        if (oib.m3588isUnspecifiedk4lQ0M(this.e)) {
            jOffset = c4f.m983getCenteruvyYCjk(j);
        } else {
            jOffset = oib.Offset(kib.m2899getXimpl(this.e) == Float.POSITIVE_INFINITY ? v3f.m4818getWidthimpl(j) : kib.m2899getXimpl(this.e), kib.m2900getYimpl(this.e) == Float.POSITIVE_INFINITY ? v3f.m4815getHeightimpl(j) : kib.m2900getYimpl(this.e));
        }
        return cpe.m1082SweepGradientShader9KIMszo(jOffset, this.f, this.g);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csf)) {
            return false;
        }
        csf csfVar = (csf) obj;
        return kib.m2896equalsimpl0(this.e, csfVar.e) && t08.areEqual(this.f, csfVar.f) && t08.areEqual(this.g, csfVar.g);
    }

    public int hashCode() {
        int iM2901hashCodeimpl = ((kib.m2901hashCodeimpl(this.e) * 31) + this.f.hashCode()) * 31;
        List<Float> list = this.g;
        return iM2901hashCodeimpl + (list != null ? list.hashCode() : 0);
    }

    @dza
    public String toString() {
        String str;
        if (oib.m3586isSpecifiedk4lQ0M(this.e)) {
            str = "center=" + ((Object) kib.m2907toStringimpl(this.e)) + ", ";
        } else {
            str = "";
        }
        return "SweepGradient(" + str + "colors=" + this.f + ", stops=" + this.g + ')';
    }

    public /* synthetic */ csf(long j, List list, List list2, int i, oo3 oo3Var) {
        this(j, list, (i & 4) != 0 ? null : list2, null);
    }

    private csf(long j, List<e92> list, List<Float> list2) {
        this.e = j;
        this.f = list;
        this.g = list2;
    }
}
