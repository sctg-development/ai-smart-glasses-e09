package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class rkc {
    public static final int l = 8;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;

    @dza
    public final List<p77> i;
    public final long j;
    public final long k;

    public /* synthetic */ rkc(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List list, long j5, long j6, oo3 oo3Var) {
        this(j, j2, j3, j4, z, f, i, z2, list, j5, j6);
    }

    /* JADX INFO: renamed from: component1-J3iCeTQ, reason: not valid java name */
    public final long m4159component1J3iCeTQ() {
        return this.a;
    }

    /* JADX INFO: renamed from: component10-F1C5BW0, reason: not valid java name */
    public final long m4160component10F1C5BW0() {
        return this.j;
    }

    /* JADX INFO: renamed from: component11-F1C5BW0, reason: not valid java name */
    public final long m4161component11F1C5BW0() {
        return this.k;
    }

    public final long component2() {
        return this.b;
    }

    /* JADX INFO: renamed from: component3-F1C5BW0, reason: not valid java name */
    public final long m4162component3F1C5BW0() {
        return this.c;
    }

    /* JADX INFO: renamed from: component4-F1C5BW0, reason: not valid java name */
    public final long m4163component4F1C5BW0() {
        return this.d;
    }

    public final boolean component5() {
        return this.e;
    }

    public final float component6() {
        return this.f;
    }

    /* JADX INFO: renamed from: component7-T8wyACA, reason: not valid java name */
    public final int m4164component7T8wyACA() {
        return this.g;
    }

    public final boolean component8() {
        return this.h;
    }

    @dza
    public final List<p77> component9() {
        return this.i;
    }

    @dza
    /* JADX INFO: renamed from: copy-rc8HELY, reason: not valid java name */
    public final rkc m4165copyrc8HELY(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, @dza List<p77> list, long j5, long j6) {
        return new rkc(j, j2, j3, j4, z, f, i, z2, list, j5, j6, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkc)) {
            return false;
        }
        rkc rkcVar = (rkc) obj;
        return mkc.m3288equalsimpl0(this.a, rkcVar.a) && this.b == rkcVar.b && kib.m2896equalsimpl0(this.c, rkcVar.c) && kib.m2896equalsimpl0(this.d, rkcVar.d) && this.e == rkcVar.e && Float.compare(this.f, rkcVar.f) == 0 && glc.m1969equalsimpl0(this.g, rkcVar.g) && this.h == rkcVar.h && t08.areEqual(this.i, rkcVar.i) && kib.m2896equalsimpl0(this.j, rkcVar.j) && kib.m2896equalsimpl0(this.k, rkcVar.k);
    }

    public final boolean getActiveHover() {
        return this.h;
    }

    public final boolean getDown() {
        return this.e;
    }

    @dza
    public final List<p77> getHistorical() {
        return this.i;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m4166getIdJ3iCeTQ() {
        return this.a;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0, reason: not valid java name */
    public final long m4167getOriginalEventPositionF1C5BW0() {
        return this.k;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m4168getPositionF1C5BW0() {
        return this.d;
    }

    /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
    public final long m4169getPositionOnScreenF1C5BW0() {
        return this.c;
    }

    public final float getPressure() {
        return this.f;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m4170getScrollDeltaF1C5BW0() {
        return this.j;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m4171getTypeT8wyACA() {
        return this.g;
    }

    public final long getUptime() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((((((((((((mkc.m3289hashCodeimpl(this.a) * 31) + Long.hashCode(this.b)) * 31) + kib.m2901hashCodeimpl(this.c)) * 31) + kib.m2901hashCodeimpl(this.d)) * 31) + Boolean.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + glc.m1970hashCodeimpl(this.g)) * 31) + Boolean.hashCode(this.h)) * 31) + this.i.hashCode()) * 31) + kib.m2901hashCodeimpl(this.j)) * 31) + kib.m2901hashCodeimpl(this.k);
    }

    @dza
    public String toString() {
        return "PointerInputEventData(id=" + ((Object) mkc.m3290toStringimpl(this.a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) kib.m2907toStringimpl(this.c)) + ", position=" + ((Object) kib.m2907toStringimpl(this.d)) + ", down=" + this.e + ", pressure=" + this.f + ", type=" + ((Object) glc.m1971toStringimpl(this.g)) + ", activeHover=" + this.h + ", historical=" + this.i + ", scrollDelta=" + ((Object) kib.m2907toStringimpl(this.j)) + ", originalEventPosition=" + ((Object) kib.m2907toStringimpl(this.k)) + ')';
    }

    private rkc(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List<p77> list, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = list;
        this.j = j5;
        this.k = j6;
    }

    public /* synthetic */ rkc(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, List list, long j5, long j6, int i2, oo3 oo3Var) {
        this(j, j2, j3, j4, z, f, i, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? new ArrayList() : list, (i2 & 512) != 0 ? kib.b.m2915getZeroF1C5BW0() : j5, (i2 & 1024) != 0 ? kib.b.m2915getZeroF1C5BW0() : j6, null);
    }
}
