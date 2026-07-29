package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class o4<T> extends i3h<T> {

    @tv1
    public T a;

    public o4(@tv1 T firstOrNull) {
        this.a = firstOrNull;
    }

    @tv1
    public abstract T a(T previous);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t = this.a;
        if (t == null) {
            throw new NoSuchElementException();
        }
        this.a = a(t);
        return t;
    }
}
