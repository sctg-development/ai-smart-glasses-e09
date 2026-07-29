package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class okc {
    public static final int n = 0;
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final float e;
    public final long f;
    public final long g;
    public final boolean h;
    public final int i;
    public final long j;

    @k1b
    public List<p77> k;
    public long l;

    @dza
    public ou2 m;

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, oo3 oo3Var) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6);
    }

    @qz3(message = "use isConsumed and consume() pair of methods instead")
    public static /* synthetic */ void getConsumed$annotations() {
    }

    @o55
    public static /* synthetic */ void getHistorical$annotations() {
    }

    private static /* synthetic */ void get_historical$annotations() {
    }

    public static /* synthetic */ void isConsumed$annotations() {
    }

    public final void consume() {
        this.m.setDownChange(true);
        this.m.setPositionChange(true);
    }

    @qz3(message = "Partial consumption has been deprecated. Use copy() instead without `consumed` parameter to create a shallow copy or a constructor to create a new PointerInputChange", replaceWith = @bkd(expression = "copy(id, currentTime, currentPosition, currentPressed, previousTime, previousPosition, previousPressed, type, scrollDelta)", imports = {}))
    @dza
    /* JADX INFO: renamed from: copy-0GkPj7c, reason: not valid java name */
    public final okc m3598copy0GkPj7c(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, @dza ou2 ou2Var, int i, long j6) {
        okc okcVar = new okc(j, j2, j3, z, this.e, j4, j5, z2, ou2Var.getDownChange() || ou2Var.getPositionChange(), i, getHistorical(), j6, this.l, null);
        this.m = ou2Var;
        return okcVar;
    }

    @qz3(level = uz3.HIDDEN, message = "Use another copy() method with scrollDelta parameter instead", replaceWith = @bkd(expression = "copy(id,currentTime, currentPosition, currentPressed, previousTime,previousPosition, previousPressed, consumed, type, this.scrollDelta)", imports = {}))
    /* JADX INFO: renamed from: copy-Ezr-O64, reason: not valid java name */
    public final /* synthetic */ okc m3599copyEzrO64(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, ou2 ou2Var, int i) {
        okc okcVar = new okc(j, j2, j3, z, this.e, j4, j5, z2, ou2Var.getDownChange() || ou2Var.getPositionChange(), i, getHistorical(), this.j, this.l, null);
        this.m = ou2Var;
        return okcVar;
    }

    @dza
    /* JADX INFO: renamed from: copy-JKmWfYY, reason: not valid java name */
    public final okc m3600copyJKmWfYY(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i, long j6) {
        return m3603copywbzehF4(j, j2, j3, z, this.e, j4, j5, z2, i, getHistorical(), j6);
    }

    @dza
    @o55
    /* JADX INFO: renamed from: copy-OHpmEuE, reason: not valid java name */
    public final okc m3601copyOHpmEuE(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i, @dza List<p77> list, long j6) {
        return m3603copywbzehF4(j, j2, j3, z, this.e, j4, j5, z2, i, list, j6);
    }

    @dza
    /* JADX INFO: renamed from: copy-Tn9QgHE, reason: not valid java name */
    public final okc m3602copyTn9QgHE(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, long j6) {
        okc okcVar = new okc(j, j2, j3, z, f, j4, j5, z2, false, i, getHistorical(), j6, this.l, null);
        okcVar.m = this.m;
        return okcVar;
    }

    @dza
    @o55
    /* JADX INFO: renamed from: copy-wbzehF4, reason: not valid java name */
    public final okc m3603copywbzehF4(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, int i, @dza List<p77> list, long j6) {
        okc okcVar = new okc(j, j2, j3, z, f, j4, j5, z2, false, i, list, j6, this.l, null);
        okcVar.m = this.m;
        return okcVar;
    }

    @dza
    public final ou2 getConsumed() {
        return this.m;
    }

    @dza
    @o55
    public final List<p77> getHistorical() {
        List<p77> list = this.k;
        return list == null ? t82.emptyList() : list;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m3604getIdJ3iCeTQ() {
        return this.a;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0$ui_release, reason: not valid java name */
    public final long m3605getOriginalEventPositionF1C5BW0$ui_release() {
        return this.l;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m3606getPositionF1C5BW0() {
        return this.c;
    }

    public final boolean getPressed() {
        return this.d;
    }

    public final float getPressure() {
        return this.e;
    }

    /* JADX INFO: renamed from: getPreviousPosition-F1C5BW0, reason: not valid java name */
    public final long m3607getPreviousPositionF1C5BW0() {
        return this.g;
    }

    public final boolean getPreviousPressed() {
        return this.h;
    }

    public final long getPreviousUptimeMillis() {
        return this.f;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m3608getScrollDeltaF1C5BW0() {
        return this.j;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m3609getTypeT8wyACA() {
        return this.i;
    }

    public final long getUptimeMillis() {
        return this.b;
    }

    public final boolean isConsumed() {
        return this.m.getDownChange() || this.m.getPositionChange();
    }

    /* JADX INFO: renamed from: setOriginalEventPosition-k-4lQ0M$ui_release, reason: not valid java name */
    public final void m3610setOriginalEventPositionk4lQ0M$ui_release(long j) {
        this.l = j;
    }

    @dza
    public String toString() {
        return "PointerInputChange(id=" + ((Object) mkc.m3290toStringimpl(this.a)) + ", uptimeMillis=" + this.b + ", position=" + ((Object) kib.m2907toStringimpl(this.c)) + ", pressed=" + this.d + ", pressure=" + this.e + ", previousUptimeMillis=" + this.f + ", previousPosition=" + ((Object) kib.m2907toStringimpl(this.g)) + ", previousPressed=" + this.h + ", isConsumed=" + isConsumed() + ", type=" + ((Object) glc.m1971toStringimpl(this.i)) + ", historical=" + getHistorical() + ",scrollDelta=" + ((Object) kib.m2907toStringimpl(this.j)) + ')';
    }

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List list, long j6, long j7, oo3 oo3Var) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, (List<p77>) list, j6, j7);
    }

    @qz3(level = uz3.HIDDEN, message = "Use another constructor with `scrollDelta` and without `ConsumedData` instead", replaceWith = @bkd(expression = "this(id, uptimeMillis, position, pressed, previousUptimeMillis, previousPosition, previousPressed, consumed.downChange || consumed.positionChange, type, Offset.Zero)", imports = {}))
    public /* synthetic */ okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, ou2 ou2Var, int i, oo3 oo3Var) {
        this(j, j2, j3, z, j4, j5, z2, ou2Var, i);
    }

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, boolean z3, int i, long j6, oo3 oo3Var) {
        this(j, j2, j3, z, j4, j5, z2, z3, i, j6);
    }

    private okc(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = f;
        this.f = j4;
        this.g = j5;
        this.h = z2;
        this.i = i;
        this.j = j6;
        this.l = kib.b.m2915getZeroF1C5BW0();
        this.m = new ou2(z3, z3);
    }

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, long j6, int i2, oo3 oo3Var) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, (i2 & 512) != 0 ? glc.b.m1976getTouchT8wyACA() : i, (i2 & 1024) != 0 ? kib.b.m2915getZeroF1C5BW0() : j6, (oo3) null);
    }

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, boolean z3, int i, long j6, int i2, oo3 oo3Var) {
        this(j, j2, j3, z, j4, j5, z2, z3, (i2 & 256) != 0 ? glc.b.m1976getTouchT8wyACA() : i, (i2 & 512) != 0 ? kib.b.m2915getZeroF1C5BW0() : j6, (oo3) null);
    }

    private okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, boolean z3, int i, long j6) {
        this(j, j2, j3, z, 1.0f, j4, j5, z2, z3, i, j6, (oo3) null);
    }

    public /* synthetic */ okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, ou2 ou2Var, int i, int i2, oo3 oo3Var) {
        this(j, j2, j3, z, j4, j5, z2, ou2Var, (i2 & 256) != 0 ? glc.b.m1976getTouchT8wyACA() : i, (oo3) null);
    }

    private okc(long j, long j2, long j3, boolean z, long j4, long j5, boolean z2, ou2 ou2Var, int i) {
        this(j, j2, j3, z, 1.0f, j4, j5, z2, ou2Var.getDownChange() || ou2Var.getPositionChange(), i, kib.b.m2915getZeroF1C5BW0(), (oo3) null);
    }

    private okc(long j, long j2, long j3, boolean z, float f, long j4, long j5, boolean z2, boolean z3, int i, List<p77> list, long j6, long j7) {
        this(j, j2, j3, z, f, j4, j5, z2, z3, i, j6, (oo3) null);
        this.k = list;
        this.l = j7;
    }
}
