package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class xt1 extends vt1 implements m32<Character>, tob<Character> {

    @dza
    public static final a e = new a(null);

    @dza
    public static final xt1 f = new xt1(1, 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final xt1 getEMPTY() {
            return xt1.f;
        }

        private a() {
        }
    }

    public xt1(char c, char c2) {
        super(c, c2, 1);
    }

    @qz3(message = "Can throw an exception when it's impossible to represent the value with Char type, for example, when the range includes MAX_VALUE. It's recommended to use 'endInclusive' property that doesn't throw.")
    @noh(markerClass = {l65.class})
    @nxe(version = "1.9")
    public static /* synthetic */ void getEndExclusive$annotations() {
    }

    @Override // defpackage.m32
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return contains(((Character) comparable).charValue());
    }

    @Override // defpackage.vt1
    public boolean equals(@k1b Object obj) {
        if (obj instanceof xt1) {
            if (!isEmpty() || !((xt1) obj).isEmpty()) {
                xt1 xt1Var = (xt1) obj;
                if (getFirst() != xt1Var.getFirst() || getLast() != xt1Var.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.vt1
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * zzh.b) + getLast();
    }

    @Override // defpackage.vt1, defpackage.m32
    public boolean isEmpty() {
        return t08.compare((int) getFirst(), (int) getLast()) > 0;
    }

    @Override // defpackage.vt1
    @dza
    public String toString() {
        return getFirst() + ".." + getLast();
    }

    public boolean contains(char c) {
        return t08.compare((int) getFirst(), (int) c) <= 0 && t08.compare((int) c, (int) getLast()) <= 0;
    }

    @Override // defpackage.tob
    @dza
    public Character getEndExclusive() {
        if (getLast() != 65535) {
            return Character.valueOf((char) (getLast() + 1));
        }
        throw new IllegalStateException("Cannot return the exclusive upper bound of a range that includes MAX_VALUE.");
    }

    @Override // defpackage.m32
    @dza
    public Character getEndInclusive() {
        return Character.valueOf(getLast());
    }

    @Override // defpackage.m32
    @dza
    public Character getStart() {
        return Character.valueOf(getFirst());
    }
}
