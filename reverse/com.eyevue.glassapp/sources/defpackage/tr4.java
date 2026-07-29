package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public final class tr4 implements y03, Serializable {

    @dza
    public static final tr4 a = new tr4();
    private static final long serialVersionUID = 0;

    private tr4() {
    }

    private final Object readResolve() {
        return a;
    }

    @Override // defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        t08.checkNotNullParameter(wm6Var, "operation");
        return r;
    }

    @Override // defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        t08.checkNotNullParameter(cVar, "key");
        return this;
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        t08.checkNotNullParameter(y03Var, "context");
        return y03Var;
    }

    @dza
    public String toString() {
        return "EmptyCoroutineContext";
    }
}
