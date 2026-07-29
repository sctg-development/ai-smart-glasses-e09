package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@zhe(with = g98.class)
public final class f98 extends n98 {

    @dza
    public static final f98 INSTANCE = new f98();

    @dza
    public static final String a = "null";

    private f98() {
        super(null);
    }

    @Override // defpackage.n98
    @dza
    public String getContent() {
        return a;
    }

    @Override // defpackage.n98
    public boolean isString() {
        return false;
    }

    @dza
    public final tc8<f98> serializer() {
        return g98.a;
    }
}
