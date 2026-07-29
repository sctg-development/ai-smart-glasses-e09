package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@m55
public final class n6f implements m6f, h8g<j6f> {
    public static final int b = 8;

    @dza
    public final j6f a;

    public n6f(@dza j6f j6fVar) {
        this.a = j6fVar;
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) m6f.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) m6f.a.get(this, cVar);
    }

    @Override // y03.b
    @dza
    public y03.c<?> getKey() {
        return m6f.j0;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return m6f.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return m6f.a.plus(this, y03Var);
    }

    @Override // defpackage.h8g
    public void restoreThreadContext(@dza y03 y03Var, @k1b j6f j6fVar) {
        this.a.unsafeLeave(j6fVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.h8g
    @k1b
    public j6f updateThreadContext(@dza y03 y03Var) {
        return this.a.unsafeEnter();
    }
}
