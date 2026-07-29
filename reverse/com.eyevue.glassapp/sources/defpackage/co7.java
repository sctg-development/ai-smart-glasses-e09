package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class co7<T> implements yfe<zn7<? extends T>> {

    @dza
    public final yfe<T> a;

    public static final class a implements Iterator<zn7<? extends T>>, cc8 {
        public final Iterator<T> a;
        public int b;

        public a(co7<T> co7Var) {
            this.a = co7Var.a.iterator();
        }

        public final int getIndex() {
            return this.b;
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.b = i;
        }

        @Override // java.util.Iterator
        public zn7<T> next() {
            int i = this.b;
            this.b = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            return new zn7<>(i, this.a.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public co7(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        this.a = yfeVar;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<zn7<T>> iterator() {
        return new a(this);
    }
}
