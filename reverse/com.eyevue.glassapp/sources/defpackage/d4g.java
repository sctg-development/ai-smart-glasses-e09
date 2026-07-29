package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class d4g {

    @dza
    public static final a b = new a(null);
    public static final int c = m1233constructorimpl(0);
    public static final int d = m1233constructorimpl(1);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getCharacter-DRrd7Zo, reason: not valid java name */
        public final int m1239getCharacterDRrd7Zo() {
            return d4g.c;
        }

        /* JADX INFO: renamed from: getWord-DRrd7Zo, reason: not valid java name */
        public final int m1240getWordDRrd7Zo() {
            return d4g.d;
        }

        private a() {
        }
    }

    private /* synthetic */ d4g(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d4g m1232boximpl(int i) {
        return new d4g(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1233constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1234equalsimpl(int i, Object obj) {
        return (obj instanceof d4g) && i == ((d4g) obj).m1238unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1235equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1236hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1237toStringimpl(int i) {
        return "TextGranularity(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m1234equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1236hashCodeimpl(this.a);
    }

    public String toString() {
        return m1237toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1238unboximpl() {
        return this.a;
    }
}
