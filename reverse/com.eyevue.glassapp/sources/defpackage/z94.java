package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class z94<T, K> extends e2<T> {

    @dza
    public final Iterator<T> c;

    @dza
    public final gm6<T, K> d;

    @dza
    public final HashSet<K> e;

    /* JADX WARN: Multi-variable type inference failed */
    public z94(@dza Iterator<? extends T> it, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(it, "source");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        this.c = it;
        this.d = gm6Var;
        this.e = new HashSet<>();
    }

    @Override // defpackage.e2
    public void a() {
        while (this.c.hasNext()) {
            T next = this.c.next();
            if (this.e.add(this.d.invoke(next))) {
                c(next);
                return;
            }
        }
        b();
    }
}
