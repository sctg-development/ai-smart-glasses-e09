package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class vta {

    @dza
    public static final a b = new a(null);
    public static final int c;
    public static final int d;
    public static final int e;
    public static final int f;
    public static final int g;
    public static final int h;
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @qz3(message = "This has been replaced by UserInput.", replaceWith = @bkd(expression = "NestedScrollSource.UserInput", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.UserInput"}))
        /* JADX INFO: renamed from: getDrag-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m4956getDragWNlRxjI$annotations() {
        }

        @qz3(message = "This has been replaced by SideEffect.", replaceWith = @bkd(expression = "NestedScrollSource.SideEffect", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.SideEffect"}))
        /* JADX INFO: renamed from: getFling-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m4957getFlingWNlRxjI$annotations() {
        }

        @qz3(message = "Do not use. Will be removed in the future.")
        @o55
        /* JADX INFO: renamed from: getRelocate-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m4958getRelocateWNlRxjI$annotations() {
        }

        @qz3(message = "This has been replaced by UserInput.", replaceWith = @bkd(expression = "NestedScrollSource.UserInput", imports = {"import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.UserInput"}))
        /* JADX INFO: renamed from: getWheel-WNlRxjI$annotations, reason: not valid java name */
        public static /* synthetic */ void m4959getWheelWNlRxjI$annotations() {
        }

        /* JADX INFO: renamed from: getDrag-WNlRxjI, reason: not valid java name */
        public final int m4960getDragWNlRxjI() {
            return vta.e;
        }

        /* JADX INFO: renamed from: getFling-WNlRxjI, reason: not valid java name */
        public final int m4961getFlingWNlRxjI() {
            return vta.f;
        }

        @o55
        /* JADX INFO: renamed from: getRelocate-WNlRxjI, reason: not valid java name */
        public final int m4962getRelocateWNlRxjI() {
            return vta.g;
        }

        /* JADX INFO: renamed from: getSideEffect-WNlRxjI, reason: not valid java name */
        public final int m4963getSideEffectWNlRxjI() {
            return vta.d;
        }

        /* JADX INFO: renamed from: getUserInput-WNlRxjI, reason: not valid java name */
        public final int m4964getUserInputWNlRxjI() {
            return vta.c;
        }

        /* JADX INFO: renamed from: getWheel-WNlRxjI, reason: not valid java name */
        public final int m4965getWheelWNlRxjI() {
            return vta.h;
        }

        private a() {
        }
    }

    static {
        int iM4950constructorimpl = m4950constructorimpl(1);
        c = iM4950constructorimpl;
        int iM4950constructorimpl2 = m4950constructorimpl(2);
        d = iM4950constructorimpl2;
        e = iM4950constructorimpl;
        f = iM4950constructorimpl2;
        g = m4950constructorimpl(3);
        h = iM4950constructorimpl;
    }

    private /* synthetic */ vta(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ vta m4949boximpl(int i) {
        return new vta(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4950constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4951equalsimpl(int i, Object obj) {
        return (obj instanceof vta) && i == ((vta) obj).m4955unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4952equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4953hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4954toStringimpl(int i) {
        if (m4952equalsimpl0(i, c)) {
            return "UserInput";
        }
        if (m4952equalsimpl0(i, d)) {
            return "SideEffect";
        }
        return m4952equalsimpl0(i, g) ? "Relocate" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4951equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4953hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4954toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4955unboximpl() {
        return this.a;
    }
}
