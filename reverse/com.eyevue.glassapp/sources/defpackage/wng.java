package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class wng<T, R> implements yfe<R> {

    @dza
    public final yfe<T> a;

    @dza
    public final gm6<T, R> b;

    public static final class a implements Iterator<R>, cc8 {
        public final Iterator<T> a;
        public final /* synthetic */ wng<T, R> b;

        public a(wng<T, R> wngVar) {
            this.b = wngVar;
            this.a = wngVar.a.iterator();
        }

        public final Iterator<T> getIterator() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) this.b.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wng(@dza yfe<? extends T> yfeVar, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "sequence");
        t08.checkNotNullParameter(gm6Var, "transformer");
        this.a = yfeVar;
        this.b = gm6Var;
    }

    @dza
    public final <E> yfe<E> flatten$kotlin_stdlib(@dza gm6<? super R, ? extends Iterator<? extends E>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "iterator");
        return new wr5(this.a, this.b, gm6Var);
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<R> iterator() {
        return new a(this);
    }
}
