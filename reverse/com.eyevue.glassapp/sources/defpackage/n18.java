package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n18 {

    @dza
    public final nad a;
    public final int b;

    @k1b
    public Object c;

    public n18(@dza nad nadVar, int i, @k1b Object obj) {
        this.a = nadVar;
        this.b = i;
        this.c = obj;
    }

    @k1b
    public final Object getInstances() {
        return this.c;
    }

    public final int getLocation() {
        return this.b;
    }

    @dza
    public final nad getScope() {
        return this.a;
    }

    public final boolean isInvalid() {
        return this.a.isInvalidFor(this.c);
    }

    public final void setInstances(@k1b Object obj) {
        this.c = obj;
    }
}
