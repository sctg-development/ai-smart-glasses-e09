package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextLayoutResultProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResultProxy.kt\nandroidx/compose/foundation/text/TextLayoutResultProxy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public final class e5g {
    public static final int d = 8;

    @dza
    public final d5g a;

    @k1b
    public ri8 b;

    @k1b
    public ri8 c;

    public e5g(@dza d5g d5gVar, @k1b ri8 ri8Var, @k1b ri8 ri8Var2) {
        this.a = d5gVar;
        this.b = ri8Var;
        this.c = ri8Var2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX INFO: renamed from: coercedInVisibleBoundsOfInputText-MK-Hz9U, reason: not valid java name */
    private final long m1535coercedInVisibleBoundsOfInputTextMKHz9U(long j) {
        ocd zero;
        ri8 ri8Var = this.b;
        if (ri8Var == null) {
            zero = ocd.e.getZero();
        } else {
            if (ri8Var.isAttached()) {
                ri8 ri8Var2 = this.c;
                zero = null;
                if (ri8Var2 != null) {
                    zero = ri8.localBoundingBoxOf$default(ri8Var2, ri8Var, false, 2, null);
                }
            } else {
                zero = ocd.e.getZero();
            }
            if (zero == null) {
                zero = ocd.e.getZero();
            }
        }
        return f5g.m1767coerceIn3MmeM6k(j, zero);
    }

    public static /* synthetic */ int getLineEnd$default(e5g e5gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return e5gVar.getLineEnd(i, z);
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k$default, reason: not valid java name */
    public static /* synthetic */ int m1536getOffsetForPosition3MmeM6k$default(e5g e5gVar, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return e5gVar.m1537getOffsetForPosition3MmeM6k(j, z);
    }

    @k1b
    public final ri8 getDecorationBoxCoordinates() {
        return this.c;
    }

    @k1b
    public final ri8 getInnerTextFieldCoordinates() {
        return this.b;
    }

    public final int getLineEnd(int i, boolean z) {
        return this.a.getLineEnd(i, z);
    }

    public final int getLineForVerticalPosition(float f) {
        return this.a.getLineForVerticalPosition(kib.m2900getYimpl(m1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release(m1535coercedInVisibleBoundsOfInputTextMKHz9U(oib.Offset(0.0f, f)))));
    }

    /* JADX INFO: renamed from: getOffsetForPosition-3MmeM6k, reason: not valid java name */
    public final int m1537getOffsetForPosition3MmeM6k(long j, boolean z) {
        if (z) {
            j = m1535coercedInVisibleBoundsOfInputTextMKHz9U(j);
        }
        return this.a.m1243getOffsetForPositionk4lQ0M(m1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release(j));
    }

    @dza
    public final d5g getValue() {
        return this.a;
    }

    /* JADX INFO: renamed from: isPositionOnText-k-4lQ0M, reason: not valid java name */
    public final boolean m1538isPositionOnTextk4lQ0M(long j) {
        long jM1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release = m1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release(m1535coercedInVisibleBoundsOfInputTextMKHz9U(j));
        int lineForVerticalPosition = this.a.getLineForVerticalPosition(kib.m2900getYimpl(jM1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release));
        return kib.m2899getXimpl(jM1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release) >= this.a.getLineLeft(lineForVerticalPosition) && kib.m2899getXimpl(jM1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release) <= this.a.getLineRight(lineForVerticalPosition);
    }

    public final void setDecorationBoxCoordinates(@k1b ri8 ri8Var) {
        this.c = ri8Var;
    }

    public final void setInnerTextFieldCoordinates(@k1b ri8 ri8Var) {
        this.b = ri8Var;
    }

    /* JADX INFO: renamed from: translateDecorationToInnerCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m1539translateDecorationToInnerCoordinatesMKHz9U$foundation_release(long j) {
        ri8 ri8Var;
        ri8 ri8Var2 = this.b;
        if (ri8Var2 == null) {
            return j;
        }
        if (!ri8Var2.isAttached()) {
            ri8Var2 = null;
        }
        if (ri8Var2 == null || (ri8Var = this.c) == null) {
            return j;
        }
        ri8 ri8Var3 = ri8Var.isAttached() ? ri8Var : null;
        return ri8Var3 == null ? j : ri8Var2.mo1627localPositionOfR5De75A(ri8Var3, j);
    }

    /* JADX INFO: renamed from: translateInnerToDecorationCoordinates-MK-Hz9U$foundation_release, reason: not valid java name */
    public final long m1540translateInnerToDecorationCoordinatesMKHz9U$foundation_release(long j) {
        ri8 ri8Var;
        ri8 ri8Var2 = this.b;
        if (ri8Var2 == null) {
            return j;
        }
        if (!ri8Var2.isAttached()) {
            ri8Var2 = null;
        }
        if (ri8Var2 == null || (ri8Var = this.c) == null) {
            return j;
        }
        ri8 ri8Var3 = ri8Var.isAttached() ? ri8Var : null;
        return ri8Var3 == null ? j : ri8Var3.mo1627localPositionOfR5De75A(ri8Var2, j);
    }

    public /* synthetic */ e5g(d5g d5gVar, ri8 ri8Var, ri8 ri8Var2, int i, oo3 oo3Var) {
        this(d5gVar, (i & 2) != 0 ? null : ri8Var, (i & 4) != 0 ? null : ri8Var2);
    }
}
