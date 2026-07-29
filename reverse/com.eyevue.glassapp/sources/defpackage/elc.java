package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class elc {
    public final int a;

    private /* synthetic */ elc(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ elc m1698boximpl(int i) {
        return new elc(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1699constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1700equalsimpl(int i, Object obj) {
        return (obj instanceof elc) && i == ((elc) obj).m1704unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1701equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1702hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1703toStringimpl(int i) {
        return "PointerKeyboardModifiers(packedValue=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m1700equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1702hashCodeimpl(this.a);
    }

    public String toString() {
        return m1703toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1704unboximpl() {
        return this.a;
    }
}
