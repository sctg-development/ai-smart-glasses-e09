package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lu7 extends ju7 implements m32<Integer>, tob<Integer> {

    @dza
    public static final a e = new a(null);

    @dza
    public static final lu7 f = new lu7(1, 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final lu7 getEMPTY() {
            return lu7.f;
        }

        private a() {
        }
    }

    public lu7(int i, int i2) {
        super(i, i2, 1);
    }

    @qz3(message = "Can throw an exception when it's impossible to represent the value with Int type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static /* synthetic */ void getEndExclusive$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Number) comparable).intValue());
    }

    @Override // defpackage.ju7
    public boolean equals(@k1b Object obj) {
        if (obj instanceof lu7) {
            if (!isEmpty() || !((lu7) obj).isEmpty()) {
                lu7 lu7Var = (lu7) obj;
                if (getFirst() != lu7Var.getFirst() || getLast() != lu7Var.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ju7
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // defpackage.ju7, defpackage.m32
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // defpackage.ju7
    @dza
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    public boolean contains(int i) {
        return getFirst() <= i && i <= getLast();
    }

    @Override // defpackage.tob
    @dza
    public Integer getEndExclusive() {
        if (getLast() != Integer.MAX_VALUE) {
            return Integer.valueOf(getLast() + 1);
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // defpackage.m32
    @dza
    public Integer getEndInclusive() {
        return Integer.valueOf(getLast());
    }

    @Override // defpackage.m32
    @dza
    public Integer getStart() {
        return Integer.valueOf(getFirst());
    }
}
