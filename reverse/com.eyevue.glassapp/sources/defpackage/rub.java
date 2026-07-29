package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rub implements vm8.a {
    public static final int c = 0;

    @k1b
    public final gm6<Integer, Object> a;

    @dza
    public final en6<bvb, Integer, jm2, Integer, u1h> b;

    /* JADX WARN: Multi-variable type inference failed */
    public rub(@k1b gm6<? super Integer, ? extends Object> gm6Var, @dza en6<? super bvb, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        this.a = gm6Var;
        this.b = en6Var;
    }

    @dza
    public final en6<bvb, Integer, jm2, Integer, u1h> getItem() {
        return this.b;
    }

    @Override // vm8.a
    @k1b
    public gm6<Integer, Object> getKey() {
        return this.a;
    }
}
