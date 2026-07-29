package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public final class qyg extends oyg implements m32<iyg>, tob<iyg> {

    @dza
    public static final a e = new a(null);

    @dza
    public static final qyg f = new qyg(-1, 0, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final qyg getEMPTY() {
            return qyg.f;
        }

        private a() {
        }
    }

    public /* synthetic */ qyg(long j, long j2, oo3 oo3Var) {
        this(j, j2);
    }

    @qz3(message = "Can throw an exception when it's impossible to represent the value with ULong type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    /* JADX INFO: renamed from: getEndExclusive-s-VKNKU$annotations, reason: not valid java name */
    public static /* synthetic */ void m4082getEndExclusivesVKNKU$annotations() {
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m4083containsVKZWuLQ(((iyg) comparable).m2399unboximpl());
    }

    /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
    public boolean m4083containsVKZWuLQ(long j) {
        return Long.compareUnsigned(m3821getFirstsVKNKU(), j) <= 0 && Long.compareUnsigned(j, m3822getLastsVKNKU()) <= 0;
    }

    @Override // defpackage.oyg
    public boolean equals(@k1b Object obj) {
        if (obj instanceof qyg) {
            if (!isEmpty() || !((qyg) obj).isEmpty()) {
                qyg qygVar = (qyg) obj;
                if (m3821getFirstsVKNKU() != qygVar.m3821getFirstsVKNKU() || m3822getLastsVKNKU() != qygVar.m3822getLastsVKNKU()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.tob
    public /* bridge */ /* synthetic */ Comparable getEndExclusive() {
        return iyg.m2341boximpl(m4084getEndExclusivesVKNKU());
    }

    /* JADX INFO: renamed from: getEndExclusive-s-VKNKU, reason: not valid java name */
    public long m4084getEndExclusivesVKNKU() {
        if (m3822getLastsVKNKU() != -1) {
            return iyg.m2347constructorimpl(m3822getLastsVKNKU() + iyg.m2347constructorimpl(((long) 1) & 4294967295L));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ Comparable getEndInclusive() {
        return iyg.m2341boximpl(m4085getEndInclusivesVKNKU());
    }

    /* JADX INFO: renamed from: getEndInclusive-s-VKNKU, reason: not valid java name */
    public long m4085getEndInclusivesVKNKU() {
        return m3822getLastsVKNKU();
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ Comparable getStart() {
        return iyg.m2341boximpl(m4086getStartsVKNKU());
    }

    /* JADX INFO: renamed from: getStart-s-VKNKU, reason: not valid java name */
    public long m4086getStartsVKNKU() {
        return m3821getFirstsVKNKU();
    }

    @Override // defpackage.oyg
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((int) iyg.m2347constructorimpl(m3821getFirstsVKNKU() ^ iyg.m2347constructorimpl(m3821getFirstsVKNKU() >>> 32))) * 31) + ((int) iyg.m2347constructorimpl(m3822getLastsVKNKU() ^ iyg.m2347constructorimpl(m3822getLastsVKNKU() >>> 32)));
    }

    @Override // defpackage.oyg, defpackage.m32
    public boolean isEmpty() {
        return Long.compareUnsigned(m3821getFirstsVKNKU(), m3822getLastsVKNKU()) > 0;
    }

    @Override // defpackage.oyg
    @dza
    public String toString() {
        return ((Object) iyg.m2393toStringimpl(m3821getFirstsVKNKU())) + ".." + ((Object) iyg.m2393toStringimpl(m3822getLastsVKNKU()));
    }

    private qyg(long j, long j2) {
        super(j, j2, 1L, null);
    }
}
