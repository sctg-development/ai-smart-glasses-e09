package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class al8 implements vm8.a {
    public static final int e = 0;

    @k1b
    public final gm6<Integer, Object> a;

    @dza
    public final wm6<il8, Integer, vy6> b;

    @dza
    public final gm6<Integer, Object> c;

    @dza
    public final en6<gl8, Integer, jm2, Integer, u1h> d;

    /* JADX WARN: Multi-variable type inference failed */
    public al8(@k1b gm6<? super Integer, ? extends Object> gm6Var, @dza wm6<? super il8, ? super Integer, vy6> wm6Var, @dza gm6<? super Integer, ? extends Object> gm6Var2, @dza en6<? super gl8, ? super Integer, ? super jm2, ? super Integer, u1h> en6Var) {
        this.a = gm6Var;
        this.b = wm6Var;
        this.c = gm6Var2;
        this.d = en6Var;
    }

    @dza
    public final en6<gl8, Integer, jm2, Integer, u1h> getItem() {
        return this.d;
    }

    @Override // vm8.a
    @k1b
    public gm6<Integer, Object> getKey() {
        return this.a;
    }

    @dza
    public final wm6<il8, Integer, vy6> getSpan() {
        return this.b;
    }

    @Override // vm8.a
    @dza
    public gm6<Integer, Object> getType() {
        return this.c;
    }
}
