package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class i3h<E> implements Iterator<E> {
    @Override // java.util.Iterator
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
