package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class bo7<T> implements Iterator<zn7<? extends T>>, cc8 {

    @dza
    public final Iterator<T> a;
    public int b;

    /* JADX WARN: Multi-variable type inference failed */
    public bo7(@dza Iterator<? extends T> it) {
        t08.checkNotNullParameter(it, "iterator");
        this.a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @dza
    public final zn7<T> next() {
        int i = this.b;
        this.b = i + 1;
        if (i < 0) {
            t82.throwIndexOverflow();
        }
        return new zn7<>(i, this.a.next());
    }
}
