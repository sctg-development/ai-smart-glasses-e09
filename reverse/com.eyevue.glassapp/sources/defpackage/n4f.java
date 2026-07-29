package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class n4f<T> {

    @dza
    public final jm2 a;

    private /* synthetic */ n4f(jm2 jm2Var) {
        this.a = jm2Var;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ n4f m3356boximpl(jm2 jm2Var) {
        return new n4f(jm2Var);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> jm2 m3357constructorimpl(@dza jm2 jm2Var) {
        return jm2Var;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3358equalsimpl(jm2 jm2Var, Object obj) {
        return (obj instanceof n4f) && t08.areEqual(jm2Var, ((n4f) obj).m3363unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3359equalsimpl0(jm2 jm2Var, jm2 jm2Var2) {
        return t08.areEqual(jm2Var, jm2Var2);
    }

    @o1d
    public static /* synthetic */ void getComposer$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3360hashCodeimpl(jm2 jm2Var) {
        return jm2Var.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3361toStringimpl(jm2 jm2Var) {
        return "SkippableUpdater(composer=" + jm2Var + ')';
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final void m3362updateimpl(jm2 jm2Var, @dza gm6<? super j5h<T>, u1h> gm6Var) {
        jm2Var.startReplaceableGroup(509942095);
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        jm2Var.endReplaceableGroup();
    }

    public boolean equals(Object obj) {
        return m3358equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m3360hashCodeimpl(this.a);
    }

    public String toString() {
        return m3361toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ jm2 m3363unboximpl() {
        return this.a;
    }
}
