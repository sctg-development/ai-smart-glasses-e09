package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class wr5<T, R, E> implements yfe<E> {

    @dza
    public final yfe<T> a;

    @dza
    public final gm6<T, R> b;

    @dza
    public final gm6<R, Iterator<E>> c;

    public static final class a {

        @dza
        public static final a a = new a();
        public static final int b = 0;
        public static final int c = 1;
        public static final int d = 2;

        private a() {
        }
    }

    public static final class b implements Iterator<E>, cc8 {
        public final Iterator<T> a;
        public Iterator<? extends E> b;
        public int c;
        public final /* synthetic */ wr5<T, R, E> d;

        public b(wr5<T, R, E> wr5Var) {
            this.d = wr5Var;
            this.a = wr5Var.a.iterator();
        }

        private final boolean ensureItemIterator() {
            Iterator<? extends E> it = this.b;
            if (it != null && it.hasNext()) {
                this.c = 1;
                return true;
            }
            while (this.a.hasNext()) {
                Iterator<? extends E> it2 = (Iterator) this.d.c.invoke(this.d.b.invoke(this.a.next()));
                if (it2.hasNext()) {
                    this.b = it2;
                    this.c = 1;
                    return true;
                }
            }
            this.c = 2;
            this.b = null;
            return false;
        }

        public final Iterator<E> getItemIterator() {
            return this.b;
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        public final int getState() {
            return this.c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.c;
            if (i == 1) {
                return true;
            }
            if (i == 2) {
                return false;
            }
            return ensureItemIterator();
        }

        @Override // java.util.Iterator
        public E next() {
            int i = this.c;
            if (i == 2) {
                throw new NoSuchElementException();
            }
            if (i == 0 && !ensureItemIterator()) {
                throw new NoSuchElementException();
            }
            this.c = 0;
            Iterator<? extends E> it = this.b;
            t08.checkNotNull(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setItemIterator(Iterator<? extends E> it) {
            this.b = it;
        }

        public final void setState(int i) {
            this.c = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wr5(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var, @dza gm6<? super R, ? extends Iterator<? extends E>> gm6Var2) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        t08.checkNotNullParameter(gm6Var, "transformer");
        t08.checkNotNullParameter(gm6Var2, "iterator");
        this.a = yfeVar;
        this.b = gm6Var;
        this.c = gm6Var2;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<E> iterator() {
        return new b(this);
    }
}
