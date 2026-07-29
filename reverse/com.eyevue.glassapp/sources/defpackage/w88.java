package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class w88<T> implements Iterator<T>, cc8 {

    @dza
    public final j78 a;

    @dza
    public final e9d b;

    @dza
    public final t04<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public w88(@dza j78 j78Var, @dza e9d e9dVar, @dza t04<? extends T> t04Var) {
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(e9dVar, "lexer");
        t08.checkNotNullParameter(t04Var, "deserializer");
        this.a = j78Var;
        this.b = e9dVar;
        this.c = t04Var;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b.isNotEof();
    }

    @Override // java.util.Iterator
    public T next() {
        return (T) new ljf(this.a, dzh.OBJ, this.b, this.c.getDescriptor(), null).decodeSerializableValue(this.c);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
