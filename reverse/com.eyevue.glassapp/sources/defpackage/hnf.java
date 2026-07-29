package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hnf implements h7f<Object> {

    @dza
    public static final hnf a = new hnf();

    private hnf() {
    }

    @Override // defpackage.h7f
    public boolean equivalent(@k1b Object obj, @k1b Object obj2) {
        return t08.areEqual(obj, obj2);
    }

    @dza
    public String toString() {
        return "StructuralEqualityPolicy";
    }
}
