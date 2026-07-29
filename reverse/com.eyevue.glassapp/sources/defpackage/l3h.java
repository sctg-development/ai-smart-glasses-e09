package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class l3h<E> extends i3h<E> implements ListIterator<E> {
    @Override // java.util.ListIterator
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void add(@kzb E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void set(@kzb E e) {
        throw new UnsupportedOperationException();
    }
}
