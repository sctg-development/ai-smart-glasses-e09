package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class uy4<E> extends eh6<E> implements Serializable {
    private static final long serialVersionUID = 0;
    public final Queue<E> a;

    @nkh
    public final int b;

    private uy4(int maxSize) {
        bqc.checkArgument(maxSize >= 0, "maxSize (%s) must >= 0", maxSize);
        this.a = new ArrayDeque(maxSize);
        this.b = maxSize;
    }

    public static <E> uy4<E> create(int maxSize) {
        return new uy4<>(maxSize);
    }

    @Override // defpackage.pf6, java.util.Collection, java.util.List
    @vn1
    public boolean add(E e) {
        bqc.checkNotNull(e);
        if (this.b == 0) {
            return true;
        }
        if (size() == this.b) {
            this.a.remove();
        }
        this.a.add(e);
        return true;
    }

    @Override // defpackage.pf6, java.util.Collection, java.util.List
    @vn1
    public boolean addAll(Collection<? extends E> collection) {
        int size = collection.size();
        if (size < this.b) {
            return b(collection);
        }
        clear();
        return e48.addAll(this, e48.skip(collection, size - this.b));
    }

    @Override // defpackage.eh6, defpackage.pf6, defpackage.ch6
    public Queue<E> m() {
        return this.a;
    }

    @Override // defpackage.eh6, java.util.Queue
    @vn1
    public boolean offer(E e) {
        return add(e);
    }

    public int remainingCapacity() {
        return this.b - size();
    }

    @Override // defpackage.pf6, java.util.Collection, java.util.Set
    @i48
    public Object[] toArray() {
        return super.toArray();
    }
}
