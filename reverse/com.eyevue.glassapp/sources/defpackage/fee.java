package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fee {

    @dza
    public static final uzc<cee> a = vn2.compositionLocalOf$default(null, a.a, 1, null);

    public static final class a extends ah8 implements dm6<cee> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final cee invoke() {
            return null;
        }
    }

    @dza
    public static final uzc<cee> getLocalSelectionRegistrar() {
        return a;
    }

    public static final boolean hasSelection(@k1b cee ceeVar, long j) {
        f89<fde> subselections;
        if (ceeVar == null || (subselections = ceeVar.getSubselections()) == null) {
            return false;
        }
        return subselections.containsKey(j);
    }
}
