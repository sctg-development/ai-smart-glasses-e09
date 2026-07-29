package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class hdb {

    @dza
    public final jqa<u1h> a;

    private /* synthetic */ hdb(jqa jqaVar) {
        this.a = jqaVar;
    }

    /* JADX INFO: renamed from: attachToScope-impl, reason: not valid java name */
    public static final void m2157attachToScopeimpl(jqa<u1h> jqaVar) {
        jqaVar.getValue();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ hdb m2158boximpl(jqa jqaVar) {
        return new hdb(jqaVar);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static jqa<u1h> m2159constructorimpl(@dza jqa<u1h> jqaVar) {
        return jqaVar;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ jqa m2160constructorimpl$default(jqa jqaVar, int i, oo3 oo3Var) {
        if ((i & 1) != 0) {
            jqaVar = j7f.mutableStateOf(u1h.a, j7f.neverEqualPolicy());
        }
        return m2159constructorimpl(jqaVar);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2161equalsimpl(jqa<u1h> jqaVar, Object obj) {
        return (obj instanceof hdb) && t08.areEqual(jqaVar, ((hdb) obj).m2166unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2162equalsimpl0(jqa<u1h> jqaVar, jqa<u1h> jqaVar2) {
        return t08.areEqual(jqaVar, jqaVar2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2163hashCodeimpl(jqa<u1h> jqaVar) {
        return jqaVar.hashCode();
    }

    /* JADX INFO: renamed from: invalidateScope-impl, reason: not valid java name */
    public static final void m2164invalidateScopeimpl(jqa<u1h> jqaVar) {
        jqaVar.setValue(u1h.a);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2165toStringimpl(jqa<u1h> jqaVar) {
        return "ObservableScopeInvalidator(state=" + jqaVar + ')';
    }

    public boolean equals(Object obj) {
        return m2161equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2163hashCodeimpl(this.a);
    }

    public String toString() {
        return m2165toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ jqa m2166unboximpl() {
        return this.a;
    }
}
