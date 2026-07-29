package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class l89 extends j89 implements m32<Long>, tob<Long> {

    @dza
    public static final a e = new a(null);

    @dza
    public static final l89 f = new l89(1, 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final l89 getEMPTY() {
            return l89.f;
        }

        private a() {
        }
    }

    public l89(long j, long j2) {
        super(j, j2, 1L);
    }

    @qz3(message = "Can throw an exception when it's impossible to represent the value with Long type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static /* synthetic */ void getEndExclusive$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).longValue());
    }

    @Override // defpackage.j89
    public boolean equals(@k1b Object obj) {
        if (obj instanceof l89) {
            if (!isEmpty() || !((l89) obj).isEmpty()) {
                l89 l89Var = (l89) obj;
                if (getFirst() != l89Var.getFirst() || getLast() != l89Var.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.j89
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (getFirst() ^ (getFirst() >>> 32))) + (getLast() ^ (getLast() >>> 32)));
    }

    @Override // defpackage.j89, defpackage.m32
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // defpackage.j89
    @dza
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    public boolean contains(long j) {
        return getFirst() <= j && j <= getLast();
    }

    @Override // defpackage.tob
    @dza
    public Long getEndExclusive() {
        if (getLast() != Long.MAX_VALUE) {
            return Long.valueOf(getLast() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // defpackage.m32
    @dza
    public Long getEndInclusive() {
        return Long.valueOf(getLast());
    }

    @Override // defpackage.m32
    @dza
    public Long getStart() {
        return Long.valueOf(getFirst());
    }
}
