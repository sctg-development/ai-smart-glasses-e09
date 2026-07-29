package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public abstract class x0 implements y03.b {

    @dza
    public final y03.c<?> a;

    public x0(@dza y03.c<?> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        this.a = cVar;
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) y03.b.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) y03.b.a.get(this, cVar);
    }

    @Override // y03.b
    @dza
    public y03.c<?> getKey() {
        return this.a;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return y03.b.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return y03.b.a.plus(this, y03Var);
    }
}
