package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fo extends w9f {
    public final int a;

    public fo(int i) {
        super(null);
        this.a = i;
    }

    public final int getGroup() {
        return this.a;
    }

    @Override // defpackage.w9f
    @dza
    public Object getIdentity(@dza d5f d5fVar) {
        return d5fVar.anchor(this.a);
    }
}
