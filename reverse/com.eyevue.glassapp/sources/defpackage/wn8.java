package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class wn8 implements vm8.a {
    public static final int d = 0;

    @k1b
    public final gm6<Integer, Object> a;

    @dza
    public final gm6<Integer, Object> b;

    @dza
    public final en6<km8, Integer, jm2, Integer, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public wn8(@k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super km8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        this.a = gm6Var;
        this.b = gm6Var2;
        this.c = en6Var;
    }

    @dza
    public final en6<km8, Integer, jm2, Integer, u1h> getItem() {
        return this.c;
    }

    @Override // vm8.a
    @k1b
    public gm6<Integer, Object> getKey() {
        return this.a;
    }

    @Override // vm8.a
    @dza
    public gm6<Integer, Object> getType() {
        return this.b;
    }
}
