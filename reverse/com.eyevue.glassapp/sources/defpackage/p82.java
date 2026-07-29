package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class p82 {

    public static class a<E> extends AbstractCollection<E> {
        public final Collection<E> a;
        public final rqc<? super E> b;

        public a(Collection<E> unfiltered, rqc<? super E> predicate) {
            this.a = unfiltered;
            this.b = predicate;
        }

        public a<E> a(rqc<? super E> newPredicate) {
            return new a<>(this.a, vqc.and(this.b, newPredicate));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(@kzb E element) {
            bqc.checkArgument(this.b.apply(element));
            return this.a.add(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                bqc.checkArgument(this.b.apply(it.next()));
            }
            return this.a.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            e48.removeIf(this.a, this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object element) {
            if (p82.d(this.a, element)) {
                return this.b.apply(element);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return p82.b(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !e48.any(this.a, this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<E> iterator() {
            return f48.filter(this.a.iterator(), this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(@tv1 Object element) {
            return contains(element) && this.a.remove(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(final Collection<?> collection) {
            Iterator<E> it = this.a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.b.apply(next) && collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(final Collection<?> collection) {
            Iterator<E> it = this.a.iterator();
            boolean z = false;
            while (it.hasNext()) {
                E next = it.next();
                if (this.b.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator<E> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.b.apply(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return dy8.newArrayList(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) dy8.newArrayList(iterator()).toArray(tArr);
        }
    }

    public static final class b<E> extends AbstractCollection<List<E>> {
        public final qk7<E> a;
        public final Comparator<? super E> b;
        public final int c;

        public b(Iterable<E> input, Comparator<? super E> comparator) {
            qk7<E> qk7VarSortedCopyOf = qk7.sortedCopyOf(comparator, input);
            this.a = qk7VarSortedCopyOf;
            this.b = comparator;
            this.c = calculateSize(qk7VarSortedCopyOf, comparator);
        }

        private static <E> int calculateSize(List<E> sortedInputList, Comparator<? super E> comparator) {
            int i = 1;
            int iSaturatedMultiply = 1;
            int i2 = 1;
            while (i < sortedInputList.size()) {
                if (comparator.compare(sortedInputList.get(i - 1), sortedInputList.get(i)) < 0) {
                    iSaturatedMultiply = cu7.saturatedMultiply(iSaturatedMultiply, cu7.binomial(i, i2));
                    if (iSaturatedMultiply == Integer.MAX_VALUE) {
                        return Integer.MAX_VALUE;
                    }
                    i2 = 0;
                }
                i++;
                i2++;
            }
            return cu7.saturatedMultiply(iSaturatedMultiply, cu7.binomial(i, i2));
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return p82.isPermutation(this.a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new c(this.a, this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.c;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "orderedPermutationCollection(" + this.a + wja.d;
        }
    }

    public static final class c<E> extends d2<List<E>> {

        @tv1
        public List<E> c;
        public final Comparator<? super E> d;

        public c(List<E> list, Comparator<? super E> comparator) {
            this.c = dy8.newArrayList(list);
            this.d = comparator;
        }

        public void b() {
            int iD = d();
            if (iD == -1) {
                this.c = null;
                return;
            }
            Objects.requireNonNull(this.c);
            Collections.swap(this.c, iD, e(iD));
            Collections.reverse(this.c.subList(iD + 1, this.c.size()));
        }

        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<E> computeNext() {
            List<E> list = this.c;
            if (list == null) {
                return a();
            }
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) list);
            b();
            return qk7VarCopyOf;
        }

        public int d() {
            Objects.requireNonNull(this.c);
            for (int size = this.c.size() - 2; size >= 0; size--) {
                if (this.d.compare(this.c.get(size), this.c.get(size + 1)) < 0) {
                    return size;
                }
            }
            return -1;
        }

        public int e(int i) {
            Objects.requireNonNull(this.c);
            E e = this.c.get(i);
            for (int size = this.c.size() - 1; size > i; size--) {
                if (this.d.compare(e, this.c.get(size)) < 0) {
                    return size;
                }
            }
            throw new AssertionError("this statement should be unreachable");
        }
    }

    public static final class d<E> extends AbstractCollection<List<E>> {
        public final qk7<E> a;

        public d(qk7<E> input) {
            this.a = input;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object obj) {
            if (!(obj instanceof List)) {
                return false;
            }
            return p82.isPermutation(this.a, (List) obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<List<E>> iterator() {
            return new e(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return cu7.factorial(this.a.size());
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "permutations(" + this.a + wja.d;
        }
    }

    public static class e<E> extends d2<List<E>> {
        public final List<E> c;
        public final int[] d;
        public final int[] e;
        public int f;

        public e(List<E> list) {
            this.c = new ArrayList(list);
            int size = list.size();
            int[] iArr = new int[size];
            this.d = iArr;
            int[] iArr2 = new int[size];
            this.e = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 1);
            this.f = Integer.MAX_VALUE;
        }

        public void b() {
            int size = this.c.size() - 1;
            this.f = size;
            if (size == -1) {
                return;
            }
            int i = 0;
            while (true) {
                int[] iArr = this.d;
                int i2 = this.f;
                int i3 = iArr[i2];
                int i4 = this.e[i2] + i3;
                if (i4 < 0) {
                    d();
                } else if (i4 != i2 + 1) {
                    Collections.swap(this.c, (i2 - i3) + i, (i2 - i4) + i);
                    this.d[this.f] = i4;
                    return;
                } else {
                    if (i2 == 0) {
                        return;
                    }
                    i++;
                    d();
                }
            }
        }

        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<E> computeNext() {
            if (this.f <= 0) {
                return a();
            }
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) this.c);
            b();
            return qk7VarCopyOf;
        }

        public void d() {
            int[] iArr = this.e;
            int i = this.f;
            iArr[i] = -iArr[i];
            this.f = i - 1;
        }
    }

    public static class f<F, T> extends AbstractCollection<T> {
        public final Collection<F> a;
        public final bn6<? super F, ? extends T> b;

        public f(Collection<F> fromCollection, bn6<? super F, ? extends T> function) {
            this.a = (Collection) bqc.checkNotNull(fromCollection);
            this.b = (bn6) bqc.checkNotNull(function);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.transform(this.a.iterator(), this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.a.size();
        }
    }

    private p82() {
    }

    public static boolean b(Collection<?> self, Collection<?> c2) {
        Iterator<?> it = c2.iterator();
        while (it.hasNext()) {
            if (!self.contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static StringBuilder c(int size) {
        a82.b(size, MediaInformation.KEY_SIZE);
        return new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
    }

    private static <E> w2b<E> counts(Collection<E> collection) {
        w2b<E> w2bVar = new w2b<>();
        for (E e2 : collection) {
            w2bVar.put(e2, w2bVar.get(e2) + 1);
        }
        return w2bVar;
    }

    public static boolean d(Collection<?> collection, @tv1 Object object) {
        bqc.checkNotNull(collection);
        try {
            return collection.contains(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static boolean e(Collection<?> collection, @tv1 Object object) {
        bqc.checkNotNull(collection);
        try {
            return collection.remove(object);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static String f(final Collection<?> collection) {
        StringBuilder sbC = c(collection.size());
        sbC.append(g2.k);
        boolean z = true;
        for (Object obj : collection) {
            if (!z) {
                sbC.append(", ");
            }
            if (obj == collection) {
                sbC.append("(this Collection)");
            } else {
                sbC.append(obj);
            }
            z = false;
        }
        sbC.append(g2.l);
        return sbC.toString();
    }

    public static <E> Collection<E> filter(Collection<E> unfiltered, rqc<? super E> predicate) {
        return unfiltered instanceof a ? ((a) unfiltered).a(predicate) : new a((Collection) bqc.checkNotNull(unfiltered), (rqc) bqc.checkNotNull(predicate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isPermutation(List<?> first, List<?> second) {
        if (first.size() != second.size()) {
            return false;
        }
        w2b w2bVarCounts = counts(first);
        w2b w2bVarCounts2 = counts(second);
        if (first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            if (w2bVarCounts.g(i) != w2bVarCounts2.get(w2bVarCounts.f(i))) {
                return false;
            }
        }
        return true;
    }

    public static <E extends Comparable<? super E>> Collection<List<E>> orderedPermutations(Iterable<E> elements) {
        return orderedPermutations(elements, wqb.natural());
    }

    public static <E> Collection<List<E>> permutations(Collection<E> elements) {
        return new d(qk7.copyOf((Collection) elements));
    }

    public static <F, T> Collection<T> transform(Collection<F> fromCollection, bn6<? super F, T> function) {
        return new f(fromCollection, function);
    }

    public static <E> Collection<List<E>> orderedPermutations(Iterable<E> elements, Comparator<? super E> comparator) {
        return new b(elements, comparator);
    }
}
