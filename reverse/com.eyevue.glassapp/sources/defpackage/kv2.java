package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class kv2 {

    @dza
    public static final a b = new a(null);
    public static final int c = m2986constructorimpl(1);
    public static final int d = m2986constructorimpl(3);
    public static final int e = m2986constructorimpl(4);
    public static final int f = m2986constructorimpl(2);
    public static final int g = m2986constructorimpl(0);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: from-LGGHU18$ui_release, reason: not valid java name */
        public final int m2992fromLGGHU18$ui_release(int i) {
            if (i == 0) {
                return m2995getNoneA48pgw8();
            }
            if (i == 1) {
                return m2996getTextA48pgw8();
            }
            if (i == 2) {
                return m2997getToggleA48pgw8();
            }
            if (i == 3) {
                return m2994getListA48pgw8();
            }
            if (i == 4) {
                return m2993getDateA48pgw8();
            }
            throw new IllegalArgumentException("Invalid autofill type value: " + i);
        }

        /* JADX INFO: renamed from: getDate-A48pgw8, reason: not valid java name */
        public final int m2993getDateA48pgw8() {
            return kv2.e;
        }

        /* JADX INFO: renamed from: getList-A48pgw8, reason: not valid java name */
        public final int m2994getListA48pgw8() {
            return kv2.d;
        }

        /* JADX INFO: renamed from: getNone-A48pgw8, reason: not valid java name */
        public final int m2995getNoneA48pgw8() {
            return kv2.g;
        }

        /* JADX INFO: renamed from: getText-A48pgw8, reason: not valid java name */
        public final int m2996getTextA48pgw8() {
            return kv2.c;
        }

        /* JADX INFO: renamed from: getToggle-A48pgw8, reason: not valid java name */
        public final int m2997getToggleA48pgw8() {
            return kv2.f;
        }

        private a() {
        }
    }

    private /* synthetic */ kv2(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ kv2 m2985boximpl(int i) {
        return new kv2(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2986constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2987equalsimpl(int i, Object obj) {
        return (obj instanceof kv2) && i == ((kv2) obj).m2991unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2988equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2989hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2990toStringimpl(int i) {
        return "ContentDataType(dataType=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m2987equalsimpl(this.a, obj);
    }

    public final int getDataType() {
        return this.a;
    }

    public int hashCode() {
        return m2989hashCodeimpl(this.a);
    }

    public String toString() {
        return m2990toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2991unboximpl() {
        return this.a;
    }
}
