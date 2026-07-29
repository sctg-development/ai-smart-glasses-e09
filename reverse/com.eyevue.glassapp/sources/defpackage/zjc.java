package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class zjc {
    public final int a;

    private /* synthetic */ zjc(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ zjc m5617boximpl(int i) {
        return new zjc(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m5618constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5619equalsimpl(int i, Object obj) {
        return (obj instanceof zjc) && i == ((zjc) obj).m5623unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5620equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5621hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5622toStringimpl(int i) {
        return "PointerButtons(packedValue=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m5619equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m5621hashCodeimpl(this.a);
    }

    public String toString() {
        return m5622toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m5623unboximpl() {
        return this.a;
    }
}
