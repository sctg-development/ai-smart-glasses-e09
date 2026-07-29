package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qdd implements h7f<Object> {

    @dza
    public static final qdd a = new qdd();

    private qdd() {
    }

    @Override // defpackage.h7f
    public boolean equivalent(@k1b Object obj, @k1b Object obj2) {
        return obj == obj2;
    }

    @dza
    public String toString() {
        return "ReferentialEqualityPolicy";
    }
}
