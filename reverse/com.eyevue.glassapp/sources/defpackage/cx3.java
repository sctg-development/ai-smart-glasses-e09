package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cx3 implements wfc {
    public static final int c = 8;

    @dza
    public final fc6.b a;

    @dza
    public final Object b = new Object();

    public cx3(@dza fc6.b bVar) {
        this.a = bVar;
    }

    @Override // defpackage.wfc
    @k1b
    public Object awaitLoad(@dza fc6 fc6Var, @dza uy2<Object> uy2Var) {
        return this.a.load(fc6Var);
    }

    @Override // defpackage.wfc
    @dza
    public Object getCacheKey() {
        return this.b;
    }

    @dza
    public final fc6.b getLoader$ui_text_release() {
        return this.a;
    }

    @Override // defpackage.wfc
    @dza
    public Object loadBlocking(@dza fc6 fc6Var) {
        return this.a.load(fc6Var);
    }
}
