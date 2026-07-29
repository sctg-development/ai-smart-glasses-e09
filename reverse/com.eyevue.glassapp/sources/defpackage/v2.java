package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class v2<E> extends g3<E> implements Serializable {

    @g17
    @i48
    private static final long serialVersionUID = 0;
    public transient w2b<E> c;
    public transient long d;

    public class a extends v2<E>.c<E> {
        public a() {
            super();
        }

        @Override // v2.c
        @kzb
        public E a(int entryIndex) {
            return v2.this.c.f(entryIndex);
        }
    }

    public class b extends v2<E>.c<nna.a<E>> {
        public b() {
            super();
        }

        @Override // v2.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public nna.a<E> a(int entryIndex) {
            return v2.this.c.e(entryIndex);
        }
    }

    public abstract class c<T> implements Iterator<T> {
        public int a;
        public int b = -1;
        public int c;

        public c() {
            this.a = v2.this.c.d();
            this.c = v2.this.c.d;
        }

        private void checkForConcurrentModification() {
            if (v2.this.c.d != this.c) {
                throw new ConcurrentModificationException();
            }
        }

        @kzb
        public abstract T a(int entryIndex);

        @Override // java.util.Iterator
        public boolean hasNext() {
            checkForConcurrentModification();
            return this.a >= 0;
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tA = a(this.a);
            int i = this.a;
            this.b = i;
            this.a = v2.this.c.l(i);
            return tA;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            a82.e(this.b != -1);
            v2 v2Var = v2.this;
            v2Var.d -= (long) v2Var.c.n(this.b);
            this.a = v2.this.c.m(this.a, this.b);
            this.b = -1;
            this.c = v2.this.c.d;
        }
    }

    public v2(int distinctElements) {
        this.c = f(distinctElements);
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int iH = die.h(stream);
        this.c = f(3);
        die.g(this, stream, iH);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        die.k(this, stream);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public final int add(@kzb E element, int occurrences) {
        if (occurrences == 0) {
            return count(element);
        }
        bqc.checkArgument(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iH = this.c.h(element);
        if (iH == -1) {
            this.c.put(element, occurrences);
            this.d += (long) occurrences;
            return 0;
        }
        int iG = this.c.g(iH);
        long j = occurrences;
        long j2 = ((long) iG) + j;
        bqc.checkArgument(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.c.p(iH, (int) j2);
        this.d += j;
        return iG;
    }

    @Override // defpackage.g3
    public final int b() {
        return this.c.q();
    }

    @Override // defpackage.g3
    public final Iterator<E> c() {
        return new a();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.c.clear();
        this.d = 0L;
    }

    @Override // defpackage.nna
    public final int count(@tv1 Object element) {
        return this.c.get(element);
    }

    @Override // defpackage.g3
    public final Iterator<nna.a<E>> d() {
        return new b();
    }

    public void e(nna<? super E> nnaVar) {
        bqc.checkNotNull(nnaVar);
        int iD = this.c.d();
        while (iD >= 0) {
            nnaVar.add(this.c.f(iD), this.c.g(iD));
            iD = this.c.l(iD);
        }
    }

    public abstract w2b<E> f(int distinctElements);

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
    public final Iterator<E> iterator() {
        return ona.f(this);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public final int remove(@tv1 Object element, int occurrences) {
        if (occurrences == 0) {
            return count(element);
        }
        bqc.checkArgument(occurrences > 0, "occurrences cannot be negative: %s", occurrences);
        int iH = this.c.h(element);
        if (iH == -1) {
            return 0;
        }
        int iG = this.c.g(iH);
        if (iG > occurrences) {
            this.c.p(iH, iG - occurrences);
        } else {
            this.c.n(iH);
            occurrences = iG;
        }
        this.d -= (long) occurrences;
        return iG;
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public final int setCount(@kzb E element, int count) {
        a82.b(count, "count");
        w2b<E> w2bVar = this.c;
        int iRemove = count == 0 ? w2bVar.remove(element) : w2bVar.put(element, count);
        this.d += (long) (count - iRemove);
        return iRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public final int size() {
        return y08.saturatedCast(this.d);
    }

    @Override // defpackage.g3, defpackage.nna
    public final boolean setCount(@kzb E element, int oldCount, int newCount) {
        a82.b(oldCount, "oldCount");
        a82.b(newCount, "newCount");
        int iH = this.c.h(element);
        if (iH == -1) {
            if (oldCount != 0) {
                return false;
            }
            if (newCount > 0) {
                this.c.put(element, newCount);
                this.d += (long) newCount;
            }
            return true;
        }
        if (this.c.g(iH) != oldCount) {
            return false;
        }
        if (newCount == 0) {
            this.c.n(iH);
            this.d -= (long) oldCount;
        } else {
            this.c.p(iH, newCount);
            this.d += (long) (newCount - oldCount);
        }
        return true;
    }
}
