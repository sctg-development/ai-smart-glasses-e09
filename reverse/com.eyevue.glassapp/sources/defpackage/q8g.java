package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class q8g<T> implements h8g<T> {
    public final T a;

    @dza
    public final ThreadLocal<T> b;

    @dza
    public final y03.c<?> c;

    public q8g(T t, @dza ThreadLocal<T> threadLocal) {
        this.a = t;
        this.b = threadLocal;
        this.c = new s8g(threadLocal);
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) h8g.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        if (!t08.areEqual(getKey(), cVar)) {
            return null;
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type E of kotlinx.coroutines.internal.ThreadLocalElement.get");
        return this;
    }

    @Override // y03.b
    @dza
    public y03.c<?> getKey() {
        return this.c;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return t08.areEqual(getKey(), cVar) ? tr4.a : this;
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return h8g.a.plus(this, y03Var);
    }

    @Override // defpackage.h8g
    public void restoreThreadContext(@dza y03 y03Var, T t) {
        this.b.set(t);
    }

    @dza
    public String toString() {
        return "ThreadLocal(value=" + this.a + ", threadLocal = " + this.b + ')';
    }

    @Override // defpackage.h8g
    public T updateThreadContext(@dza y03 y03Var) {
        T t = this.b.get();
        this.b.set(this.a);
        return t;
    }
}
