package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
public final class xtg<T, V extends wy> implements wtg<T, V> {

    @dza
    public final gm6<T, V> a;

    @dza
    public final gm6<V, T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public xtg(@dza gm6<? super T, ? extends V> gm6Var, @dza gm6<? super V, ? extends T> gm6Var2) {
        this.a = gm6Var;
        this.b = gm6Var2;
    }

    @Override // defpackage.wtg
    @dza
    public gm6<V, T> getConvertFromVector() {
        return this.b;
    }

    @Override // defpackage.wtg
    @dza
    public gm6<T, V> getConvertToVector() {
        return this.a;
    }
}
