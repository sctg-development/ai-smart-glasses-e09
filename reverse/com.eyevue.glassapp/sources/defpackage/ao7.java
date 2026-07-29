package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class ao7<T> implements Iterable<zn7<? extends T>>, cc8 {

    @dza
    public final dm6<Iterator<T>> a;

    /* JADX WARN: Multi-variable type inference failed */
    public ao7(@dza dm6<? extends Iterator<? extends T>> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "iteratorFactory");
        this.a = dm6Var;
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<zn7<T>> iterator() {
        return new bo7(this.a.invoke());
    }
}
