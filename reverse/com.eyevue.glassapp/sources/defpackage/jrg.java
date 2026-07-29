package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jrg<T> implements Iterator<T>, cc8 {

    @dza
    public final gm6<T, Iterator<T>> a;

    @dza
    public final List<Iterator<T>> b = new ArrayList();

    @dza
    public Iterator<? extends T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public jrg(@dza Iterator<? extends T> it, @dza gm6<? super T, ? extends Iterator<? extends T>> gm6Var) {
        this.a = gm6Var;
        this.c = it;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void prepareNextIterator(T t) {
        Iterator<T> itInvoke = this.a.invoke(t);
        if (itInvoke != null && itInvoke.hasNext()) {
            this.b.add((Iterator<T>) this.c);
            this.c = itInvoke;
        } else {
            while (!this.c.hasNext() && !this.b.isEmpty()) {
                this.c = (Iterator) d92.last((List) this.b);
                y82.removeLast(this.b);
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override // java.util.Iterator
    public T next() {
        T next = this.c.next();
        prepareNextIterator(next);
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
