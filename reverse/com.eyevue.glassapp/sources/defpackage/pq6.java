package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class pq6<T> implements yfe<T> {

    @dza
    public final dm6<T> a;

    @dza
    public final gm6<T, T> b;

    public static final class a implements Iterator<T>, cc8 {
        public T a;
        public int b = -2;
        public final /* synthetic */ pq6<T> c;

        public a(pq6<T> pq6Var) {
            this.c = pq6Var;
        }

        private final void calcNext() {
            T t;
            if (this.b == -2) {
                t = (T) this.c.a.invoke();
            } else {
                gm6 gm6Var = this.c.b;
                T t2 = this.a;
                t08.checkNotNull(t2);
                t = (T) gm6Var.invoke(t2);
            }
            this.a = t;
            this.b = t == null ? 0 : 1;
        }

        public final T getNextItem() {
            return this.a;
        }

        public final int getNextState() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b < 0) {
                calcNext();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b < 0) {
                calcNext();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.a;
            t08.checkNotNull(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(T t) {
            this.a = t;
        }

        public final void setNextState(int i) {
            this.b = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pq6(@dza dm6<? extends T> dm6Var, @dza gm6<? super T, ? extends T> gm6Var) {
        t08.checkNotNullParameter(dm6Var, "getInitialValue");
        t08.checkNotNullParameter(gm6Var, "getNextValue");
        this.a = dm6Var;
        this.b = gm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }
}
