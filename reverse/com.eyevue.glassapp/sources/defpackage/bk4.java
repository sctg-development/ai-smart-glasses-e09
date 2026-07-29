package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/DropSequence\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,698:1\n1#2:699\n*E\n"})
public final class bk4<T> implements yfe<T>, fk4<T> {

    @dza
    public final yfe<T> a;
    public final int b;

    public static final class a implements Iterator<T>, cc8 {
        public final Iterator<T> a;
        public int b;

        public a(bk4<T> bk4Var) {
            this.a = bk4Var.a.iterator();
            this.b = bk4Var.b;
        }

        private final void drop() {
            while (this.b > 0 && this.a.hasNext()) {
                this.a.next();
                this.b--;
            }
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        public final int getLeft() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            drop();
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            drop();
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setLeft(int i) {
            this.b = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bk4(@dza yfe<? extends T> yfeVar, int i) {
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
        int i2 = this.b + i;
        return i2 < 0 ? new bk4(this, i) : new bk4(this.a, i2);
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }

    @Override // defpackage.fk4
    @dza
    public yfe<T> take(int i) {
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new cxf(this, i) : new znf(this.a, i2, i3);
    }
}
