package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class df8 {

    @dza
    public static final a b = new a(null);
    public static final int c = m1305constructorimpl(-1);
    public static final int d = m1305constructorimpl(0);
    public static final int e = m1305constructorimpl(1);
    public static final int f = m1305constructorimpl(2);
    public static final int g = m1305constructorimpl(3);
    public final int a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getCharacters-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m1311getCharactersIUNYP9k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getNone-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m1312getNoneIUNYP9k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSentences-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m1313getSentencesIUNYP9k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getUnspecified-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m1314getUnspecifiedIUNYP9k$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getWords-IUNYP9k$annotations, reason: not valid java name */
        public static /* synthetic */ void m1315getWordsIUNYP9k$annotations() {
        }

        /* JADX INFO: renamed from: getCharacters-IUNYP9k, reason: not valid java name */
        public final int m1316getCharactersIUNYP9k() {
            return df8.e;
        }

        /* JADX INFO: renamed from: getNone-IUNYP9k, reason: not valid java name */
        public final int m1317getNoneIUNYP9k() {
            return df8.d;
        }

        /* JADX INFO: renamed from: getSentences-IUNYP9k, reason: not valid java name */
        public final int m1318getSentencesIUNYP9k() {
            return df8.g;
        }

        /* JADX INFO: renamed from: getUnspecified-IUNYP9k, reason: not valid java name */
        public final int m1319getUnspecifiedIUNYP9k() {
            return df8.c;
        }

        /* JADX INFO: renamed from: getWords-IUNYP9k, reason: not valid java name */
        public final int m1320getWordsIUNYP9k() {
            return df8.f;
        }

        private a() {
        }
    }

    private /* synthetic */ df8(int i) {
        this.a = i;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ df8 m1304boximpl(int i) {
        return new df8(i);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m1305constructorimpl(int i) {
        return i;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1306equalsimpl(int i, Object obj) {
        return (obj instanceof df8) && i == ((df8) obj).m1310unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1307equalsimpl0(int i, int i2) {
        return i == i2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1308hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    @dza
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1309toStringimpl(int i) {
        if (m1307equalsimpl0(i, c)) {
            return "Unspecified";
        }
        if (m1307equalsimpl0(i, d)) {
            return "None";
        }
        if (m1307equalsimpl0(i, e)) {
            return "Characters";
        }
        if (m1307equalsimpl0(i, f)) {
            return "Words";
        }
        return m1307equalsimpl0(i, g) ? "Sentences" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m1306equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m1308hashCodeimpl(this.a);
    }

    @dza
    public String toString() {
        return m1309toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1310unboximpl() {
        return this.a;
    }
}
