package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/TakeSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1#2:699\n*E\n"})
public final class cxf<T> implements yfe<T>, fk4<T> {

    @dza
    public final yfe<T> a;
    public final int b;

    public static final class a implements Iterator<T>, cc8 {
        public int a;
        public final Iterator<T> b;

        public a(cxf<T> cxfVar) {
            this.a = cxfVar.b;
            this.b = cxfVar.a.iterator();
        }

        public final Iterator<T> getIterator() {
            return this.b;
        }

        public final int getLeft() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 && this.b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.a;
            if (i == 0) {
                throw new NoSuchElementException();
            }
            this.a = i - 1;
            return this.b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i) {
            this.a = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cxf(@dza yfe<? extends T> yfeVar, int i) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        this.a = yfeVar;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + jo7.c).toString());
    }

    @Override // defpackage.fk4
    @dza
    public yfe<T> drop(int i) {
        int i2 = this.b;
        return i >= i2 ? kge.emptySequence() : new znf(this.a, i, i2);
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // defpackage.fk4
    @dza
    public yfe<T> take(int i) {
        return i >= this.b ? this : new cxf(this.a, i);
    }
}
