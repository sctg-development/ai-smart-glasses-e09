package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class cz6 {

    @dza
    public static final a b = new a(null);
    public static final int c = m1136constructorimpl(0);
    public static final int d = m1136constructorimpl(1);
    public static final int e = m1136constructorimpl(2);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: getGroup-ULZAiWs, reason: not valid java name */
        public final int m1144getGroupULZAiWs() {
            return cz6.c;
        }

        /* JADX INFO: renamed from: getNode-ULZAiWs, reason: not valid java name */
        public final int m1145getNodeULZAiWs() {
            return cz6.d;
        }

        /* JADX INFO: renamed from: getReusableNode-ULZAiWs, reason: not valid java name */
        public final int m1146getReusableNodeULZAiWs() {
            return cz6.e;
        }

        private a() {
        }
    }

    private /* synthetic */ cz6(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ cz6 m1135boximpl(int i) {
        return new cz6(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1136constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1137equalsimpl(int i, Object obj) {
        return (obj instanceof cz6) && i == ((cz6) obj).m1143unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1138equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1139hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: isNode-impl, reason: not valid java name */
    public static final boolean m1140isNodeimpl(int i) {
        return i != b.m1144getGroupULZAiWs();
    }

    /* JADX INFO: renamed from: isReusable-impl, reason: not valid java name */
    public static final boolean m1141isReusableimpl(int i) {
        return i != b.m1145getNodeULZAiWs();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1142toStringimpl(int i) {
        return "GroupKind(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m1137equalsimpl(this.a, obj);
    }

    public final int getValue() {
        return this.a;
    }

    public int hashCode() {
        return m1139hashCodeimpl(this.a);
    }

    public String toString() {
        return m1142toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1143unboximpl() {
        return this.a;
    }
}
