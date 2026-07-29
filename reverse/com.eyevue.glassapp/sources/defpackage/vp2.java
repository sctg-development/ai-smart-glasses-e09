package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class vp2 {
    public static final int a = -1640531527;
    public static final int b = 16;

    @dza
    public static final usf c = new usf("REHASH");

    @dza
    public static final ug9 d = new ug9(null);

    @dza
    public static final ug9 e = new ug9(Boolean.TRUE);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ug9 mark(Object obj) {
        if (obj == null) {
            return d;
        }
        return t08.areEqual(obj, Boolean.TRUE) ? e : new ug9(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void noImpl() {
        throw new UnsupportedOperationException("not implemented");
    }
}
