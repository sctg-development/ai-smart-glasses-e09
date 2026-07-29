package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tfd extends w9f {

    @dza
    public final w9f a;
    public final int b;

    public tfd(@dza w9f w9fVar, int i) {
        super(null);
        this.a = w9fVar;
        this.b = i;
    }

    @Override // defpackage.w9f
    @dza
    public Object getIdentity(@dza d5f d5fVar) {
        return new y9f(this.a.getIdentity(d5fVar), this.b);
    }

    public final int getIndex() {
        return this.b;
    }

    @dza
    public final w9f getParent() {
        return this.a;
    }
}
