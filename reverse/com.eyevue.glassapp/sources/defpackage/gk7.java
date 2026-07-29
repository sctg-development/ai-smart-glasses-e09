package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@ma4("Use ImmutableList.of or another implementation")
@np4
public abstract class gk7<E> extends AbstractCollection<E> implements Serializable {
    public static final int a = 1296;
    public static final Object[] b = new Object[0];
    private static final long serialVersionUID = 912559;

    public static abstract class a<E> extends b<E> {
        public Object[] b;
        public int c;
        public boolean d;

        public a(int initialCapacity) {
            a82.b(initialCapacity, "initialCapacity");
            this.b = new Object[initialCapacity];
            this.c = 0;
        }

        private void ensureRoomFor(int newElements) {
            Object[] objArr = this.b;
            int iA = b.a(objArr.length, this.c + newElements);
            if (iA > objArr.length || this.d) {
                this.b = Arrays.copyOf(this.b, iA);
                this.d = false;
            }
        }

        @Override // gk7.b
        @vn1
        public b<E> addAll(Iterable<? extends E> elements) {
            if (elements instanceof Collection) {
                Collection collection = (Collection) elements;
                ensureRoomFor(collection.size());
                if (collection instanceof gk7) {
                    this.c = ((gk7) collection).a(this.b, this.c);
                    return this;
                }
            }
            super.addAll(elements);
            return this;
        }

        public final void b(Object[] elements, int n) {
            v2b.c(elements, n);
            ensureRoomFor(n);
            System.arraycopy(elements, 0, this.b, this.c, n);
            this.c += n;
        }

        @Override // gk7.b
        @vn1
        public a<E> add(E element) {
            bqc.checkNotNull(element);
            ensureRoomFor(1);
            Object[] objArr = this.b;
            int i = this.c;
            this.c = i + 1;
            objArr[i] = element;
            return this;
        }

        @Override // gk7.b
        @vn1
        public b<E> add(E... elements) {
            b(elements, elements.length);
            return this;
        }
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @vn1
    public int a(Object[] dst, int offset) {
        i3h<E> it = iterator();
        while (it.hasNext()) {
            dst[offset] = it.next();
            offset++;
        }
        return offset;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean addAll(Collection<? extends E> newElements) {
        throw new UnsupportedOperationException();
    }

    public qk7<E> asList() {
        return isEmpty() ? qk7.of() : qk7.e(toArray());
    }

    @tv1
    public Object[] b() {
        return null;
    }

    public int c() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public abstract boolean contains(@tv1 Object object);

    public int d() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isPartialView();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract i3h<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean remove(@tv1 Object object) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean removeAll(Collection<?> oldElements) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean retainAll(Collection<?> elementsToKeep) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @ye7
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @i48
    public final Object[] toArray() {
        return toArray(b);
    }

    @g17
    @i48
    public Object writeReplace() {
        return new qk7.d(toArray());
    }

    @ma4
    public static abstract class b<E> {
        public static final int a = 4;

        public static int a(int oldCapacity, int minCapacity) {
            if (minCapacity < 0) {
                throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
            }
            if (minCapacity <= oldCapacity) {
                return oldCapacity;
            }
            int iHighestOneBit = oldCapacity + (oldCapacity >> 1) + 1;
            if (iHighestOneBit < minCapacity) {
                iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
            }
            if (iHighestOneBit < 0) {
                return Integer.MAX_VALUE;
            }
            return iHighestOneBit;
        }

        @vn1
        public abstract b<E> add(E element);

        @vn1
        public b<E> add(E... elements) {
            for (E e : elements) {
                add(e);
            }
            return this;
        }

        @vn1
        public b<E> addAll(Iterable<? extends E> elements) {
            Iterator<? extends E> it = elements.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }

        public abstract gk7<E> build();

        @vn1
        public b<E> addAll(Iterator<? extends E> elements) {
            while (elements.hasNext()) {
                add(elements.next());
            }
            return this;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @vn1
    public final <T> T[] toArray(T[] tArr) {
        bqc.checkNotNull(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] objArrB = b();
            if (objArrB != null) {
                return (T[]) qfc.a(objArrB, d(), c(), tArr);
            }
            tArr = (T[]) v2b.newArray(tArr, size);
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        a(tArr, 0);
        return tArr;
    }
}
