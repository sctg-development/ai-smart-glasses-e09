package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class fp8 implements vm8.a {
    public static final int e = 0;

    @k1b
    public final gm6<Integer, Object> a;

    @dza
    public final gm6<Integer, Object> b;

    @k1b
    public final gm6<Integer, pdf> c;

    @dza
    public final en6<lp8, Integer, jm2, Integer, u1h> d;

    /* JADX WARN: Multi-variable type inference failed */
    public fp8(@k1b gm6<? super Integer, ? extends Object> gm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @k1b gm6<? super Integer, pdf> gm6Var3, @dza en6<? super lp8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        this.a = gm6Var;
        this.b = gm6Var2;
        this.c = gm6Var3;
        this.d = en6Var;
    }

    @dza
    public final en6<lp8, Integer, jm2, Integer, u1h> getItem() {
        return this.d;
    }

    @Override // vm8.a
    @k1b
    public gm6<Integer, Object> getKey() {
        return this.a;
    }

    @k1b
    public final gm6<Integer, pdf> getSpan() {
        return this.c;
    }

    @Override // vm8.a
    @dza
    public gm6<Integer, Object> getType() {
        return this.b;
    }
}
