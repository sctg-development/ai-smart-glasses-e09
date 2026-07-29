package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@db8
public final class et0 {

    @dza
    public static final a b = new a(null);
    public static final float c = m1728constructorimpl(0.5f);
    public static final float d = m1728constructorimpl(-0.5f);
    public static final float e = m1728constructorimpl(0.0f);
    public final float a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        /* JADX INFO: renamed from: getNone-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m1734getNoney9eOQZs$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSubscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m1735getSubscripty9eOQZs$annotations() {
        }

        @edf
        /* JADX INFO: renamed from: getSuperscript-y9eOQZs$annotations, reason: not valid java name */
        public static /* synthetic */ void m1736getSuperscripty9eOQZs$annotations() {
        }

        /* JADX INFO: renamed from: getNone-y9eOQZs, reason: not valid java name */
        public final float m1737getNoney9eOQZs() {
            return et0.e;
        }

        /* JADX INFO: renamed from: getSubscript-y9eOQZs, reason: not valid java name */
        public final float m1738getSubscripty9eOQZs() {
            return et0.d;
        }

        /* JADX INFO: renamed from: getSuperscript-y9eOQZs, reason: not valid java name */
        public final float m1739getSuperscripty9eOQZs() {
            return et0.c;
        }

        private a() {
        }
    }

    private /* synthetic */ et0(float f) {
        this.a = f;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ et0 m1727boximpl(float f) {
        return new et0(f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float m1728constructorimpl(float f) {
        return f;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1729equalsimpl(float f, Object obj) {
        return (obj instanceof et0) && Float.compare(f, ((et0) obj).m1733unboximpl()) == 0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1730equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1731hashCodeimpl(float f) {
        return Float.hashCode(f);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1732toStringimpl(float f) {
        return "BaselineShift(multiplier=" + f + ')';
    }

    public boolean equals(Object obj) {
        return m1729equalsimpl(this.a, obj);
    }

    public final float getMultiplier() {
        return this.a;
    }

    public int hashCode() {
        return m1731hashCodeimpl(this.a);
    }

    public String toString() {
        return m1732toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float m1733unboximpl() {
        return this.a;
    }
}
