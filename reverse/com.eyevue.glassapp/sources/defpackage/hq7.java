package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class hq7 {
    public static final int c = 0;

    @dza
    public final efc a;

    @dza
    public final an6<String, jm2, Integer, u1h> b;

    /* JADX WARN: Multi-variable type inference failed */
    public hq7(@dza efc efcVar, @dza an6<? super String, ? super jm2, ? super Integer, u1h> an6Var) {
        this.a = efcVar;
        this.b = an6Var;
    }

    @dza
    public final an6<String, jm2, Integer, u1h> getChildren() {
        return this.b;
    }

    @dza
    public final efc getPlaceholder() {
        return this.a;
    }
}
