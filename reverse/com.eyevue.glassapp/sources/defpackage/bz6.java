package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class bz6 implements Iterator<mn2>, cc8 {

    @dza
    public final d5f a;
    public final int b;
    public int c;
    public final int d;

    public bz6(@dza d5f d5fVar, int i, int i2) {
        this.a = d5fVar;
        this.b = i2;
        this.c = i;
        this.d = d5fVar.getVersion$runtime_release();
        if (d5fVar.getWriter$runtime_release()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void validateRead() {
        if (this.a.getVersion$runtime_release() != this.d) {
            throw new ConcurrentModificationException();
        }
    }

    public final int getEnd() {
        return this.b;
    }

    @dza
    public final d5f getTable() {
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c < this.b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Iterator
    @dza
    public mn2 next() {
        validateRead();
        int i = this.c;
        this.c = f5f.groupSize(this.a.getGroups(), i) + i;
        return new e5f(this.a, i, this.d);
    }
}
