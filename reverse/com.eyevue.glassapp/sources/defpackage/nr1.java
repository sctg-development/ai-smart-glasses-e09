package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class nr1 {

    @dza
    public final int[] a;

    private /* synthetic */ nr1(int[] iArr) {
        this.a = iArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ nr1 m3461boximpl(int[] iArr) {
        return new nr1(iArr);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m3462constructorimpl(@dza int[] iArr) {
        return iArr;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3463equalsimpl(int[] iArr, Object obj) {
        return (obj instanceof nr1) && t08.areEqual(iArr, ((nr1) obj).m3470unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3464equalsimpl0(int[] iArr, int[] iArr2) {
        return t08.areEqual(iArr, iArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final int m3465getimpl(int[] iArr, int i) {
        return iArr[i + m3466getMidimpl(iArr)];
    }

    /* JADX INFO: renamed from: getMid-impl, reason: not valid java name */
    private static final int m3466getMidimpl(int[] iArr) {
        return iArr.length / 2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3467hashCodeimpl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m3468setimpl(int[] iArr, int i, int i2) {
        iArr[i + m3466getMidimpl(iArr)] = i2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3469toStringimpl(int[] iArr) {
        return "CenteredArray(data=" + Arrays.toString(iArr) + ')';
    }

    public boolean equals(Object obj) {
        return m3463equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3467hashCodeimpl(this.a);
    }

    public String toString() {
        return m3469toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int[] m3470unboximpl() {
        return this.a;
    }
}
