package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class hk4<T> implements yfe<T> {

    @dza
    public final yfe<T> a;

    @dza
    public final gm6<T, Boolean> b;

    public static final class a implements Iterator<T>, cc8 {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ hk4<T> d;

        public a(hk4<T> hk4Var) {
            this.d = hk4Var;
            this.a = hk4Var.a.iterator();
        }

        private final void drop() {
            while (this.a.hasNext()) {
                T next = this.a.next();
                if (!((Boolean) this.d.b.invoke(next)).booleanValue()) {
                    this.c = next;
                    this.b = 1;
                    return;
                }
            }
            this.b = 0;
        }

        public final int getDropState() {
            return this.b;
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        public final T getNextItem() {
            return this.c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                drop();
            }
            return this.b == 1 || this.a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b == -1) {
                drop();
            }
            if (this.b != 1) {
                return this.a.next();
            }
            T t = this.c;
            this.c = null;
            this.b = 0;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setDropState(int i) {
            this.b = i;
        }

        public final void setNextItem(T t) {
            this.c = t;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hk4(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        t08.checkNotNullParameter(gm6Var, "predicate");
        this.a = yfeVar;
        this.b = gm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }
}
