package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class coa extends e63 {
    /* JADX WARN: Multi-variable type inference failed */
    public coa() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // defpackage.e63
    @k1b
    public <T> T get(@dza e63.b<T> bVar) {
        t08.checkNotNullParameter(bVar, "key");
        return (T) getMap$lifecycle_viewmodel_release().get(bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void set(@dza e63.b<T> bVar, T t) {
        t08.checkNotNullParameter(bVar, "key");
        getMap$lifecycle_viewmodel_release().put(bVar, t);
    }

    public coa(@dza e63 e63Var) {
        t08.checkNotNullParameter(e63Var, "initialExtras");
        getMap$lifecycle_viewmodel_release().putAll(e63Var.getMap$lifecycle_viewmodel_release());
    }

    public /* synthetic */ coa(e63 e63Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? e63.a.b : e63Var);
    }
}
