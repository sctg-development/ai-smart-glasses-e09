package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class z5f {

    @dza
    public final int[] a;

    private /* synthetic */ z5f(int[] iArr) {
        this.a = iArr;
    }

    /* JADX INFO: renamed from: addDiagonalToStack-impl, reason: not valid java name */
    public static final void m5581addDiagonalToStackimpl(int[] iArr, @dza av7 av7Var) {
        if (!m5589getHasAdditionOrRemovalimpl(iArr)) {
            av7Var.pushDiagonal(m5591getStartXimpl(iArr), m5592getStartYimpl(iArr), m5587getEndXimpl(iArr) - m5591getStartXimpl(iArr));
            return;
        }
        if (m5590getReverseimpl(iArr)) {
            av7Var.pushDiagonal(m5591getStartXimpl(iArr), m5592getStartYimpl(iArr), m5586getDiagonalSizeimpl(iArr));
        } else if (m5594isAdditionimpl(iArr)) {
            av7Var.pushDiagonal(m5591getStartXimpl(iArr), m5592getStartYimpl(iArr) + 1, m5586getDiagonalSizeimpl(iArr));
        } else {
            av7Var.pushDiagonal(m5591getStartXimpl(iArr) + 1, m5592getStartYimpl(iArr), m5586getDiagonalSizeimpl(iArr));
        }
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ z5f m5582boximpl(int[] iArr) {
        return new z5f(iArr);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m5583constructorimpl(@dza int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5584equalsimpl(int[] iArr, Object obj) {
        return (obj instanceof z5f) && t08.areEqual(iArr, ((z5f) obj).m5596unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5585equalsimpl0(int[] iArr, int[] iArr2) {
        return t08.areEqual(iArr, iArr2);
    }

    /* JADX INFO: renamed from: getDiagonalSize-impl, reason: not valid java name */
    public static final int m5586getDiagonalSizeimpl(int[] iArr) {
        return Math.min(m5587getEndXimpl(iArr) - m5591getStartXimpl(iArr), m5588getEndYimpl(iArr) - m5592getStartYimpl(iArr));
    }

    /* JADX INFO: renamed from: getEndX-impl, reason: not valid java name */
    public static final int m5587getEndXimpl(int[] iArr) {
        return iArr[2];
    }

    /* JADX INFO: renamed from: getEndY-impl, reason: not valid java name */
    public static final int m5588getEndYimpl(int[] iArr) {
        return iArr[3];
    }

    /* JADX INFO: renamed from: getHasAdditionOrRemoval-impl, reason: not valid java name */
    private static final boolean m5589getHasAdditionOrRemovalimpl(int[] iArr) {
        return m5588getEndYimpl(iArr) - m5592getStartYimpl(iArr) != m5587getEndXimpl(iArr) - m5591getStartXimpl(iArr);
    }

    /* JADX INFO: renamed from: getReverse-impl, reason: not valid java name */
    public static final boolean m5590getReverseimpl(int[] iArr) {
        return iArr[4] != 0;
    }

    /* JADX INFO: renamed from: getStartX-impl, reason: not valid java name */
    public static final int m5591getStartXimpl(int[] iArr) {
        return iArr[0];
    }

    /* JADX INFO: renamed from: getStartY-impl, reason: not valid java name */
    public static final int m5592getStartYimpl(int[] iArr) {
        return iArr[1];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5593hashCodeimpl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: isAddition-impl, reason: not valid java name */
    private static final boolean m5594isAdditionimpl(int[] iArr) {
        return m5588getEndYimpl(iArr) - m5592getStartYimpl(iArr) > m5587getEndXimpl(iArr) - m5591getStartXimpl(iArr);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5595toStringimpl(int[] iArr) {
        return "Snake(" + m5591getStartXimpl(iArr) + g2.g + m5592getStartYimpl(iArr) + g2.g + m5587getEndXimpl(iArr) + g2.g + m5588getEndYimpl(iArr) + g2.g + m5590getReverseimpl(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m5584equalsimpl(this.a, obj);
    }

    @dza
    public final int[] getData() {
        return this.a;
    }

    public int hashCode() {
        return m5593hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m5595toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int[] m5596unboximpl() {
        return this.a;
    }
}
