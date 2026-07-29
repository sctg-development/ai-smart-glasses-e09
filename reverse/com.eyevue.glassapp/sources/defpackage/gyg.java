package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class gyg extends eyg implements m32<qxg>, tob<qxg> {

    @dza
    public static final a e;

    @dza
    public static final gyg f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final gyg getEMPTY() {
            return gyg.f;
        }

        private a() {
        }
    }

    static {
        oo3 oo3Var = null;
        e = new a(oo3Var);
        f = new gyg(-1, 0, oo3Var);
    }

    public /* synthetic */ gyg(int i, int i2, oo3 oo3Var) {
        this(i, i2);
    }

    @qz3(message = "Can throw an exception when it's impossible to represent the value with UInt type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: getEndExclusive-pVg5ArA$annotations, reason: not valid java name */
    public static /* synthetic */ void m2116getEndExclusivepVg5ArA$annotations() {
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m2117containsWZ4Q5Ns(((qxg) comparable).m4081unboximpl());
    }

    /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
    public boolean m2117containsWZ4Q5Ns(int i) {
        return Integer.compareUnsigned(m1750getFirstpVg5ArA(), i) <= 0 && Integer.compareUnsigned(i, m1751getLastpVg5ArA()) <= 0;
    }

    @Override // defpackage.eyg
    public boolean equals(@k1b Object obj) {
        if (obj instanceof gyg) {
            if (!isEmpty() || !((gyg) obj).isEmpty()) {
                gyg gygVar = (gyg) obj;
                if (m1750getFirstpVg5ArA() != gygVar.m1750getFirstpVg5ArA() || m1751getLastpVg5ArA() != gygVar.m1751getLastpVg5ArA()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.tob
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return qxg.m4023boximpl(m2118getEndExclusivepVg5ArA());
    }

    /* JADX INFO: renamed from: getEndExclusive-pVg5ArA, reason: not valid java name */
    public int m2118getEndExclusivepVg5ArA() {
        if (m1751getLastpVg5ArA() != -1) {
            return qxg.m4029constructorimpl(m1751getLastpVg5ArA() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return qxg.m4023boximpl(m2119getEndInclusivepVg5ArA());
    }

    /* JADX INFO: renamed from: getEndInclusive-pVg5ArA, reason: not valid java name */
    public int m2119getEndInclusivepVg5ArA() {
        return m1751getLastpVg5ArA();
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return qxg.m4023boximpl(m2120getStartpVg5ArA());
    }

    /* JADX INFO: renamed from: getStart-pVg5ArA, reason: not valid java name */
    public int m2120getStartpVg5ArA() {
        return m1750getFirstpVg5ArA();
    }

    @Override // defpackage.eyg
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m1750getFirstpVg5ArA() * 31) + m1751getLastpVg5ArA();
    }

    @Override // defpackage.eyg, defpackage.m32
    public boolean isEmpty() {
        return Integer.compareUnsigned(m1750getFirstpVg5ArA(), m1751getLastpVg5ArA()) > 0;
    }

    @Override // defpackage.eyg
    @dza
    public String toString() {
        return ((Object) qxg.m4075toStringimpl(m1750getFirstpVg5ArA())) + ".." + ((Object) qxg.m4075toStringimpl(m1751getLastpVg5ArA()));
    }

    private gyg(int i, int i2) {
        super(i, i2, 1, null);
    }
}
