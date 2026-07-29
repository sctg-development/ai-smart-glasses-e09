package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class aa4<T, K> implements yfe<T> {

    @dza
    public final yfe<T> a;

    @dza
    public final gm6<T, K> b;

    /* JADX WARN: Multi-variable type inference failed */
    public aa4(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "source");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        this.a = yfeVar;
        this.b = gm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new z94(this.a.iterator(), this.b);
    }
}
