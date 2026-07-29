package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@u55
public final class bng {
    public static final int e = 8;

    @dza
    public final j22 a;

    @dza
    public final l22 b;
    public final int c;

    @k1b
    public final zgc d;

    @db8
    @u55
    public static final class a {

        @dza
        public static final C0206a b = new C0206a(null);
        public static final int c = m913constructorimpl(0);
        public static final int d = m913constructorimpl(1);
        public static final int e = m913constructorimpl(2);
        public final int a;

        /* JADX INFO: renamed from: bng$a$a, reason: collision with other inner class name */
        public static final class C0206a {
            public /* synthetic */ C0206a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getClipboard-kB6V9T0, reason: not valid java name */
            public final int m919getClipboardkB6V9T0() {
                return a.e;
            }

            /* JADX INFO: renamed from: getDragAndDrop-kB6V9T0, reason: not valid java name */
            public final int m920getDragAndDropkB6V9T0() {
                return a.d;
            }

            /* JADX INFO: renamed from: getKeyboard-kB6V9T0, reason: not valid java name */
            public final int m921getKeyboardkB6V9T0() {
                return a.c;
            }

            private C0206a() {
            }
        }

        private /* synthetic */ a(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m912boximpl(int i) {
            return new a(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m913constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m914equalsimpl(int i, Object obj) {
            return (obj instanceof a) && i == ((a) obj).m918unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m915equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m916hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m917toStringimpl(int i) {
            if (m915equalsimpl0(i, c)) {
                return "Source.Keyboard";
            }
            if (m915equalsimpl0(i, d)) {
                return "Source.DragAndDrop";
            }
            if (m915equalsimpl0(i, e)) {
                return "Source.Clipboard";
            }
            return "Invalid (" + i + ')';
        }

        public boolean equals(Object obj) {
            return m914equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m916hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m917toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m918unboximpl() {
            return this.a;
        }
    }

    public /* synthetic */ bng(j22 j22Var, l22 l22Var, int i, zgc zgcVar, oo3 oo3Var) {
        this(j22Var, l22Var, i, zgcVar);
    }

    @dza
    public final j22 getClipEntry() {
        return this.a;
    }

    @dza
    public final l22 getClipMetadata() {
        return this.b;
    }

    @k1b
    public final zgc getPlatformTransferableContent() {
        return this.d;
    }

    /* JADX INFO: renamed from: getSource-kB6V9T0, reason: not valid java name */
    public final int m911getSourcekB6V9T0() {
        return this.c;
    }

    private bng(j22 j22Var, l22 l22Var, int i, zgc zgcVar) {
        this.a = j22Var;
        this.b = l22Var;
        this.c = i;
        this.d = zgcVar;
    }

    public /* synthetic */ bng(j22 j22Var, l22 l22Var, int i, zgc zgcVar, int i2, oo3 oo3Var) {
        this(j22Var, l22Var, i, (i2 & 8) != 0 ? null : zgcVar, null);
    }
}
