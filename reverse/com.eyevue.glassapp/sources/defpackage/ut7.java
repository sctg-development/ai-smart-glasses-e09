package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ut7 implements Iterator<Integer>, cc8 {
    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Integer next() {
        return Integer.valueOf(nextInt());
    }

    public abstract int nextInt();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @dza
    public final Integer next() {
        return Integer.valueOf(nextInt());
    }
}
