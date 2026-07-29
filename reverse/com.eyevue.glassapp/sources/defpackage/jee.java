package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class jee<T> implements Iterator<hee> {
    public Iterator<T> a;

    public jee(Iterator<T> it) {
        this.a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.a.remove();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public hee next() {
        return new iee(this.a.next());
    }
}
