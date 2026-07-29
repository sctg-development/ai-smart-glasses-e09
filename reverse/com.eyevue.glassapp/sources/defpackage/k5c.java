package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@ma4("Use Iterators.peekingIterator")
@np4
public interface k5c<E> extends Iterator<E> {
    @Override // java.util.Iterator
    @vn1
    @kzb
    E next();

    @kzb
    E peek();

    @Override // java.util.Iterator
    void remove();
}
