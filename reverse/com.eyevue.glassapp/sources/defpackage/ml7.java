package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class ml7<E> extends gk7<E> implements Set<E> {
    public static final int d = 1073741824;
    public static final double e = 0.7d;
    public static final int f = 751619276;
    private static final long serialVersionUID = 912559;

    @tv1
    @zpd
    @jm8
    public transient qk7<E> c;

    public static class a<E> extends gk7.a<E> {

        @tv1
        @nkh
        public Object[] e;
        public int f;

        public a() {
            super(4);
        }

        private void addDeduping(E element) {
            Objects.requireNonNull(this.e);
            int length = this.e.length - 1;
            int iHashCode = element.hashCode();
            int iC = q57.c(iHashCode);
            while (true) {
                int i = iC & length;
                Object[] objArr = this.e;
                Object obj = objArr[i];
                if (obj == null) {
                    objArr[i] = element;
                    this.f += iHashCode;
                    super.add((Object) element);
                    return;
                } else if (obj.equals(element)) {
                    return;
                } else {
                    iC = i + 1;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @vn1
        public a<E> c(a<E> other) {
            if (this.e != null) {
                for (int i = 0; i < other.c; i++) {
                    Object obj = other.b[i];
                    Objects.requireNonNull(obj);
                    add(obj);
                }
            } else {
                b(other.b, other.c);
            }
            return this;
        }

        public a(int capacity, boolean makeHashTable) {
            super(capacity);
            if (makeHashTable) {
                this.e = new Object[ml7.g(capacity)];
            }
        }

        @Override // gk7.b
        public ml7<E> build() {
            ml7<E> ml7VarConstruct;
            int i = this.c;
            if (i == 0) {
                return ml7.of();
            }
            if (i == 1) {
                Object obj = this.b[0];
                Objects.requireNonNull(obj);
                return ml7.of(obj);
            }
            if (this.e == null || ml7.g(i) != this.e.length) {
                ml7VarConstruct = ml7.construct(this.c, this.b);
                this.c = ml7VarConstruct.size();
            } else {
                Object[] objArrCopyOf = ml7.shouldTrim(this.c, this.b.length) ? Arrays.copyOf(this.b, this.c) : this.b;
                int i2 = this.f;
                Object[] objArr = this.e;
                ml7VarConstruct = new mfd<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.c);
            }
            this.d = true;
            this.e = null;
            return ml7VarConstruct;
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> addAll(Iterable<? extends E> elements) {
            bqc.checkNotNull(elements);
            if (this.e != null) {
                Iterator<? extends E> it = elements.iterator();
                while (it.hasNext()) {
                    add((Object) it.next());
                }
            } else {
                super.addAll((Iterable) elements);
            }
            return this;
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> add(E element) {
            bqc.checkNotNull(element);
            if (this.e != null && ml7.g(this.c) <= this.e.length) {
                addDeduping(element);
                return this;
            }
            this.e = null;
            super.add((Object) element);
            return this;
        }

        @Override // gk7.b
        @vn1
        public a<E> addAll(Iterator<? extends E> elements) {
            bqc.checkNotNull(elements);
            while (elements.hasNext()) {
                add((Object) elements.next());
            }
            return this;
        }

        @Override // gk7.a, gk7.b
        @vn1
        public a<E> add(E... elements) {
            if (this.e != null) {
                for (E e : elements) {
                    add((Object) e);
                }
            } else {
                super.add((Object[]) elements);
            }
            return this;
        }
    }

    @i48
    public static class b implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] a;

        public b(Object[] elements) {
            this.a = elements;
        }

        public Object readResolve() {
            return ml7.copyOf(this.a);
        }
    }

    public static <E> a<E> builder() {
        return new a<>();
    }

    public static <E> a<E> builderWithExpectedSize(int expectedSize) {
        a82.b(expectedSize, "expectedSize");
        return new a<>(expectedSize, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> ml7<E> construct(int n, Object... elements) {
        if (n == 0) {
            return of();
        }
        if (n == 1) {
            Object obj = elements[0];
            Objects.requireNonNull(obj);
            return of(obj);
        }
        int iG = g(n);
        Object[] objArr = new Object[iG];
        int i = iG - 1;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < n; i4++) {
            Object objA = v2b.a(elements[i4], i4);
            int iHashCode = objA.hashCode();
            int iC = q57.c(iHashCode);
            while (true) {
                int i5 = iC & i;
                Object obj2 = objArr[i5];
                if (obj2 == null) {
                    elements[i3] = objA;
                    objArr[i5] = objA;
                    i2 += iHashCode;
                    i3++;
                    break;
                }
                if (obj2.equals(objA)) {
                    break;
                }
                iC++;
            }
        }
        Arrays.fill(elements, i3, n, (Object) null);
        if (i3 == 1) {
            Object obj3 = elements[0];
            Objects.requireNonNull(obj3);
            return new s3f(obj3);
        }
        if (g(i3) < iG / 2) {
            return construct(i3, elements);
        }
        if (shouldTrim(i3, elements.length)) {
            elements = Arrays.copyOf(elements, i3);
        }
        return new mfd(elements, i2, objArr, i, i3);
    }

    public static <E> ml7<E> copyOf(Collection<? extends E> elements) {
        if ((elements instanceof ml7) && !(elements instanceof SortedSet)) {
            ml7<E> ml7Var = (ml7) elements;
            if (!ml7Var.isPartialView()) {
                return ml7Var;
            }
        }
        Object[] array = elements.toArray();
        return construct(array.length, array);
    }

    @nkh
    public static int g(int setSize) {
        int iMax = Math.max(setSize, 2);
        if (iMax >= 751619276) {
            bqc.checkArgument(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static <E> ml7<E> of() {
        return mfd.N;
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldTrim(int actualUnique, int expectedUnique) {
        return actualUnique < (expectedUnique >> 1) + (expectedUnique >> 2);
    }

    @ye7
    public static <E> Collector<E, ?, ml7<E>> toImmutableSet() {
        return y72.R();
    }

    @Override // defpackage.gk7
    public qk7<E> asList() {
        qk7<E> qk7Var = this.c;
        if (qk7Var != null) {
            return qk7Var;
        }
        qk7<E> qk7VarH = h();
        this.c = qk7VarH;
        return qk7VarH;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if ((object instanceof ml7) && i() && ((ml7) object).i() && hashCode() != object.hashCode()) {
            return false;
        }
        return sne.a(this, object);
    }

    public qk7<E> h() {
        return qk7.e(toArray());
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return sne.b(this);
    }

    public boolean i() {
        return false;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract i3h<E> iterator();

    @Override // defpackage.gk7
    @i48
    public Object writeReplace() {
        return new b(toArray());
    }

    public static <E> ml7<E> of(E e1) {
        return new s3f(e1);
    }

    public static <E> ml7<E> of(E e1, E e2) {
        return construct(2, e1, e2);
    }

    public static <E> ml7<E> of(E e1, E e2, E e3) {
        return construct(3, e1, e2, e3);
    }

    public static <E> ml7<E> of(E e1, E e2, E e3, E e4) {
        return construct(4, e1, e2, e3, e4);
    }

    public static <E> ml7<E> copyOf(Iterable<? extends E> elements) {
        if (elements instanceof Collection) {
            return copyOf((Collection) elements);
        }
        return copyOf(elements.iterator());
    }

    public static <E> ml7<E> of(E e1, E e2, E e3, E e4, E e5) {
        return construct(5, e1, e2, e3, e4, e5);
    }

    @SafeVarargs
    public static <E> ml7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... others) {
        bqc.checkArgument(others.length <= 2147483641, "the total number of elements must fit in an int");
        int length = others.length + 6;
        Object[] objArr = new Object[length];
        objArr[0] = e1;
        objArr[1] = e2;
        objArr[2] = e3;
        objArr[3] = e4;
        objArr[4] = e5;
        objArr[5] = e6;
        System.arraycopy(others, 0, objArr, 6, others.length);
        return construct(length, objArr);
    }

    public static <E> ml7<E> copyOf(Iterator<? extends E> elements) {
        if (!elements.hasNext()) {
            return of();
        }
        E next = elements.next();
        if (!elements.hasNext()) {
            return of((Object) next);
        }
        return new a().add((Object) next).addAll((Iterator) elements).build();
    }

    public static <E> ml7<E> copyOf(E[] elements) {
        int length = elements.length;
        if (length == 0) {
            return of();
        }
        if (length != 1) {
            return construct(elements.length, (Object[]) elements.clone());
        }
        return of((Object) elements[0]);
    }
}
