package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface mbc<E> extends nl7<E>, p9c<E> {

    public interface a<E> extends Set<E>, p9c.a<E>, nc8 {
        @Override // p9c.a
        @dza
        mbc<E> build();
    }

    @dza
    mbc<E> add(E e);

    @dza
    mbc<E> addAll(@dza Collection<? extends E> collection);

    @dza
    a<E> builder();

    @dza
    mbc<E> clear();

    @dza
    mbc<E> remove(E e);

    @dza
    mbc<E> removeAll(@dza gm6<? super E, Boolean> gm6Var);

    @dza
    mbc<E> removeAll(@dza Collection<? extends E> collection);

    @dza
    mbc<E> retainAll(@dza Collection<? extends E> collection);
}
