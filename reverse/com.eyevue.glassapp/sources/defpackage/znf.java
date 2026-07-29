package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SubSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1#2:699\n*E\n"})
public final class znf<T> implements yfe<T>, fk4<T> {

    @dza
    public final yfe<T> a;
    public final int b;
    public final int c;

    public static final class a implements Iterator<T>, cc8 {
        public final Iterator<T> a;
        public int b;
        public final /* synthetic */ znf<T> c;

        public a(znf<T> znfVar) {
            this.c = znfVar;
            this.a = znfVar.a.iterator();
        }

        private final void drop() {
            while (this.b < this.c.b && this.a.hasNext()) {
                this.a.next();
                this.b++;
            }
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        public final int getPosition() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            drop();
            return this.b < this.c.c && this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            drop();
            if (this.b >= this.c.c) {
                throw new NoSuchElementException();
            }
            this.b++;
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setPosition(int i) {
            this.b = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public znf(@dza yfe<? extends T> yfeVar, int i, int i2) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        this.a = yfeVar;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i2).toString());
        }
        if (i2 >= i) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i2 + " < " + i).toString());
    }

    private final int getCount() {
        return this.c - this.b;
    }

    @Override // defpackage.fk4
    @dza
    public yfe<T> drop(int i) {
        return i >= getCount() ? kge.emptySequence() : new znf(this.a, this.b + i, this.c);
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // defpackage.fk4
    @dza
    public yfe<T> take(int i) {
        if (i >= getCount()) {
            return this;
        }
        yfe<T> yfeVar = this.a;
        int i2 = this.b;
        return new znf(yfeVar, i2, i + i2);
    }
}
