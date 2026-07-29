package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class xf4 implements y03 {
    public final /* synthetic */ y03 a;

    @dza
    @cb8
    public final Throwable b;

    public xf4(@dza Throwable th, @dza y03 y03Var) {
        this.a = y03Var;
        this.b = th;
    }

    @Override // defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) this.a.fold(r, wm6Var);
    }

    @Override // defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) this.a.get(cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return this.a.minusKey(cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return this.a.plus(y03Var);
    }
}
