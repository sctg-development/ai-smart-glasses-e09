package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nContextMenuState.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuState.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,77:1\n81#2:78\n107#2,2:79\n*S KotlinDebug\n*F\n+ 1 ContextMenuState.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState\n*L\n34#1:78\n34#1:79,2\n*E\n"})
public final class sx2 {
    public static final int b = 0;

    @dza
    public final jqa a;

    @ddf(parameters = 1)
    public static abstract class a {
        public static final int a = 0;

        /* JADX INFO: renamed from: sx2$a$a, reason: collision with other inner class name */
        @ddf(parameters = 1)
        public static final class C0657a extends a {

            @dza
            public static final C0657a b = new C0657a();
            public static final int c = 0;

            private C0657a() {
                super(null);
            }

            @dza
            public String toString() {
                return "Closed";
            }
        }

        @p9f({"SMAP\nContextMenuState.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuState.android.kt\nandroidx/compose/foundation/contextmenu/ContextMenuState$Status$Open\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
        @ddf(parameters = 1)
        public static final class b extends a {
            public static final int c = 0;
            public final long b;

            public /* synthetic */ b(long j, oo3 oo3Var) {
                this(j);
            }

            public boolean equals(@k1b Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof b) {
                    return kib.m2896equalsimpl0(this.b, ((b) obj).b);
                }
                return false;
            }

            /* JADX INFO: renamed from: getOffset-F1C5BW0, reason: not valid java name */
            public final long m4456getOffsetF1C5BW0() {
                return this.b;
            }

            public int hashCode() {
                return kib.m2901hashCodeimpl(this.b);
            }

            @dza
            public String toString() {
                return "Open(offset=" + ((Object) kib.m2907toStringimpl(this.b)) + ')';
            }

            private b(long j) {
                super(null);
                this.b = j;
                if (!oib.m3586isSpecifiedk4lQ0M(j)) {
                    throw new IllegalStateException(tx2.a);
                }
            }
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sx2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public boolean equals(@k1b Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sx2) {
            return t08.areEqual(((sx2) obj).getStatus(), getStatus());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final a getStatus() {
        return (a) this.a.getValue();
    }

    public int hashCode() {
        return getStatus().hashCode();
    }

    public final void setStatus(@dza a aVar) {
        this.a.setValue(aVar);
    }

    @dza
    public String toString() {
        return "ContextMenuState(status=" + getStatus() + ')';
    }

    public sx2(@dza a aVar) {
        this.a = o7f.mutableStateOf$default(aVar, null, 2, null);
    }

    public /* synthetic */ sx2(a aVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? a.C0657a.b : aVar);
    }
}
