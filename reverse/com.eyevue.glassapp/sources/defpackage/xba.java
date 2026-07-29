package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class xba<T1, T2, V> implements yfe<V> {

    @dza
    public final yfe<T1> a;

    @dza
    public final yfe<T2> b;

    @dza
    public final wm6<T1, T2, V> c;

    public static final class a implements Iterator<V>, cc8 {
        public final Iterator<T1> a;
        public final Iterator<T2> b;
        public final /* synthetic */ xba<T1, T2, V> c;

        public a(xba<T1, T2, V> xbaVar) {
            this.c = xbaVar;
            this.a = xbaVar.a.iterator();
            this.b = xbaVar.b.iterator();
        }

        public final Iterator<T1> getIterator1() {
            return this.a;
        }

        public final Iterator<T2> getIterator2() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() && this.b.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) this.c.c.invoke(this.a.next(), this.b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xba(@dza yfe<? extends T1> yfeVar, @dza yfe<? extends T2> yfeVar2, @dza wm6<? super T1, ? super T2, ? extends V> wm6Var) {
        t08.checkNotNullParameter(yfeVar, "sequence1");
        t08.checkNotNullParameter(yfeVar2, "sequence2");
        t08.checkNotNullParameter(wm6Var, "transform");
        this.a = yfeVar;
        this.b = yfeVar2;
        this.c = wm6Var;
    }

    @Override // defpackage.yfe
    @dza
    public Iterator<V> iterator() {
        return new a(this);
    }
}
