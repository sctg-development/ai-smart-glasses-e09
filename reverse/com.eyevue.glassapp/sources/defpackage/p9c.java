package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface p9c<E> extends hk7<E> {

    public interface a<E> extends Collection<E>, dc8 {
        @dza
        p9c<E> build();
    }

    @dza
    p9c<E> add(E e);

    @dza
    p9c<E> addAll(@dza Collection<? extends E> collection);

    @dza
    a<E> builder();

    @dza
    p9c<E> clear();

    @dza
    p9c<E> remove(E e);

    @dza
    p9c<E> removeAll(@dza gm6<? super E, Boolean> gm6Var);

    @dza
    p9c<E> removeAll(@dza Collection<? extends E> collection);

    @dza
    p9c<E> retainAll(@dza Collection<? extends E> collection);
}
