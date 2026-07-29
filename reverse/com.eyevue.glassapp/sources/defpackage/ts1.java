package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@db8
public final class ts1<T> {

    @dza
    public static final b b = new b(null);

    @dza
    public static final c c = new c();

    @k1b
    public final Object a;

    public static final class a extends c {

        @cb8
        @k1b
        public final Throwable a;

        public a(@k1b Throwable th) {
            this.a = th;
        }

        public boolean equals(@k1b Object obj) {
            return (obj instanceof a) && t08.areEqual(this.a, ((a) obj).a);
        }

        public int hashCode() {
            Throwable th = this.a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // ts1.c
        @dza
        public String toString() {
            return "Closed(" + this.a + ')';
        }
    }

    @sx7
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @sx7
        @dza
        /* JADX INFO: renamed from: closed-JP2dKIU, reason: not valid java name */
        public final <E> Object m4524closedJP2dKIU(@k1b Throwable th) {
            return ts1.m4512constructorimpl(new a(th));
        }

        @sx7
        @dza
        /* JADX INFO: renamed from: failure-PtdJZtk, reason: not valid java name */
        public final <E> Object m4525failurePtdJZtk() {
            return ts1.m4512constructorimpl(ts1.c);
        }

        @sx7
        @dza
        /* JADX INFO: renamed from: success-JP2dKIU, reason: not valid java name */
        public final <E> Object m4526successJP2dKIU(E e) {
            return ts1.m4512constructorimpl(e);
        }

        private b() {
        }
    }

    public static class c {
        @dza
        public String toString() {
            return "Failed";
        }
    }

    @o1d
    private /* synthetic */ ts1(Object obj) {
        this.a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ts1 m4511boximpl(Object obj) {
        return new ts1(obj);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m4512constructorimpl(@k1b Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4513equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof ts1) && t08.areEqual(obj, ((ts1) obj2).m4523unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4514equalsimpl0(Object obj, Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    @k1b
    /* JADX INFO: renamed from: exceptionOrNull-impl, reason: not valid java name */
    public static final Throwable m4515exceptionOrNullimpl(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.a;
        }
        return null;
    }

    @o1d
    public static /* synthetic */ void getHolder$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getOrNull-impl, reason: not valid java name */
    public static final T m4516getOrNullimpl(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getOrThrow-impl, reason: not valid java name */
    public static final T m4517getOrThrowimpl(Object obj) throws Throwable {
        Throwable th;
        if (!(obj instanceof c)) {
            return obj;
        }
        if ((obj instanceof a) && (th = ((a) obj).a) != null) {
            throw th;
        }
        throw new IllegalStateException(("Trying to call 'getOrThrow' on a failed channel result: " + obj).toString());
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4518hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: isClosed-impl, reason: not valid java name */
    public static final boolean m4519isClosedimpl(Object obj) {
        return obj instanceof a;
    }

    /* JADX INFO: renamed from: isFailure-impl, reason: not valid java name */
    public static final boolean m4520isFailureimpl(Object obj) {
        return obj instanceof c;
    }

    /* JADX INFO: renamed from: isSuccess-impl, reason: not valid java name */
    public static final boolean m4521isSuccessimpl(Object obj) {
        return !(obj instanceof c);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4522toStringimpl(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m4513equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m4518hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m4522toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m4523unboximpl() {
        return this.a;
    }
}
