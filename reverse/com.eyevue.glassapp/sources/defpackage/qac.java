package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface qac<E> extends pk7<E>, p9c<E> {

    public interface a<E> extends List<E>, p9c.a<E>, gc8 {
        @Override // p9c.a
        @dza
        qac<E> build();
    }

    @dza
    qac<E> add(int i, E e);

    @dza
    qac<E> add(E e);

    @dza
    qac<E> addAll(int i, @dza Collection<? extends E> collection);

    @dza
    qac<E> addAll(@dza Collection<? extends E> collection);

    @dza
    a<E> builder();

    @dza
    qac<E> clear();

    @dza
    qac<E> remove(E e);

    @dza
    qac<E> removeAll(@dza gm6<? super E, Boolean> gm6Var);

    @dza
    qac<E> removeAll(@dza Collection<? extends E> collection);

    @dza
    qac<E> removeAt(int i);

    @dza
    qac<E> retainAll(@dza Collection<? extends E> collection);

    @dza
    qac<E> set(int i, E e);
}
