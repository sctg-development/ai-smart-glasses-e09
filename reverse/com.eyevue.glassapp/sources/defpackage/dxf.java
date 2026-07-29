package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
public final class dxf<T> implements yfe<T> {

    @dza
    public final yfe<T> a;

    @dza
    public final gm6<T, Boolean> b;

    public static final class a implements Iterator<T>, cc8 {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ dxf<T> d;

        public a(dxf<T> dxfVar) {
            this.d = dxfVar;
            this.a = dxfVar.a.iterator();
        }

        private final void calcNext() {
            if (this.a.hasNext()) {
                T next = this.a.next();
                if (((Boolean) this.d.b.invoke(next)).booleanValue()) {
                    this.b = 1;
                    this.c = next;
                    return;
                }
            }
            this.b = 0;
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        public final T getNextItem() {
            return this.c;
        }

        public final int getNextState() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.b == -1) {
                calcNext();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.b == -1) {
                calcNext();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.c;
            this.c = null;
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setNextItem(T t) {
            this.c = t;
        }

        public final void setNextState(int i) {
            this.b = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dxf(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, Boolean> gm6Var) {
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
