package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xq5 implements aja {

    @dza
    public static final xq5 a = new xq5();

    private xq5() {
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) aja.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) aja.a.get(this, cVar);
    }

    @Override // defpackage.aja
    public float getScaleFactor() {
        return 1.0f;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return aja.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return aja.a.plus(this, y03Var);
    }
}
