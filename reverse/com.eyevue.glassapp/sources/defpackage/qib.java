package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nOffsetMappingCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OpArray\n*L\n1#1,416:1\n1#2:417\n390#3,21:418\n*S KotlinDebug\n*F\n+ 1 OffsetMappingCalculator.kt\nandroidx/compose/foundation/text/input/internal/OffsetMappingCalculator\n*L\n298#1:418,21\n*E\n"})
public final class qib {
    public static final int c = 8;

    @dza
    public int[] a = oob.m3787constructorimpl(10);
    public int b;

    /* JADX INFO: renamed from: map-fzxv0v0, reason: not valid java name */
    private final long m3970mapfzxv0v0(int i, boolean z) {
        int i2;
        int[] iArr = this.a;
        int i3 = this.b;
        if (i3 < 0) {
            i2 = i;
        } else if (z) {
            int i4 = 0;
            int iMin = i;
            while (i4 < i3) {
                int i5 = i4 * 3;
                int i6 = iArr[i5];
                int i7 = iArr[i5 + 1];
                int i8 = iArr[i5 + 2];
                long jM3971mapStepC6uMEY = m3971mapStepC6uMEY(iMin, i6, i7, i8, z);
                long jM3971mapStepC6uMEY2 = m3971mapStepC6uMEY(i, i6, i7, i8, z);
                i4++;
                iMin = Math.min(e6g.m1553getStartimpl(jM3971mapStepC6uMEY), e6g.m1553getStartimpl(jM3971mapStepC6uMEY2));
                i = Math.max(e6g.m1548getEndimpl(jM3971mapStepC6uMEY), e6g.m1548getEndimpl(jM3971mapStepC6uMEY2));
            }
            i2 = i;
            i = iMin;
        } else {
            int i9 = i3 - 1;
            int iMin2 = i;
            while (-1 < i9) {
                int i10 = i9 * 3;
                int i11 = iArr[i10];
                int i12 = iArr[i10 + 1];
                int i13 = iArr[i10 + 2];
                long jM3971mapStepC6uMEY3 = m3971mapStepC6uMEY(iMin2, i11, i12, i13, z);
                long jM3971mapStepC6uMEY4 = m3971mapStepC6uMEY(i, i11, i12, i13, z);
                i9--;
                iMin2 = Math.min(e6g.m1553getStartimpl(jM3971mapStepC6uMEY3), e6g.m1553getStartimpl(jM3971mapStepC6uMEY4));
                i = Math.max(e6g.m1548getEndimpl(jM3971mapStepC6uMEY3), e6g.m1548getEndimpl(jM3971mapStepC6uMEY4));
            }
            i2 = i;
            i = iMin2;
        }
        return f6g.TextRange(i, i2);
    }

    /* JADX INFO: renamed from: mapStep-C6u-MEY, reason: not valid java name */
    private final long m3971mapStepC6uMEY(int i, int i2, int i3, int i4, boolean z) {
        int i5 = z ? i3 : i4;
        if (z) {
            i3 = i4;
        }
        if (i < i2) {
            return f6g.TextRange(i);
        }
        if (i == i2) {
            return i5 == 0 ? f6g.TextRange(i2, i3 + i2) : f6g.TextRange(i2);
        }
        if (i < i2 + i5) {
            return i3 == 0 ? f6g.TextRange(i2) : f6g.TextRange(i2, i3 + i2);
        }
        return f6g.TextRange((i - i5) + i3);
    }

    /* JADX INFO: renamed from: mapFromDest--jx7JFs, reason: not valid java name */
    public final long m3972mapFromDestjx7JFs(int i) {
        return m3970mapfzxv0v0(i, false);
    }

    /* JADX INFO: renamed from: mapFromSource--jx7JFs, reason: not valid java name */
    public final long m3973mapFromSourcejx7JFs(int i) {
        return m3970mapfzxv0v0(i, true);
    }

    public final void recordEditOperation(int i, int i2, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException(("Expected newLen to be ≥ 0, was " + i3).toString());
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(iMin, i2) - iMin;
        if (iMax >= 2 || iMax != i3) {
            int i4 = this.b + 1;
            if (i4 > oob.m3794getSizeimpl(this.a)) {
                this.a = oob.m3789copyOfpSmdads(this.a, Math.max(i4 * 2, oob.m3794getSizeimpl(this.a) * 2));
            }
            oob.m3796setimpl(this.a, this.b, iMin, iMax, i3);
            this.b = i4;
        }
    }
}
