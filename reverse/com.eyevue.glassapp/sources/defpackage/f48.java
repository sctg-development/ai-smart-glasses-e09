package defpackage;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class f48 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements Enumeration<T> {
        public final /* synthetic */ Iterator a;

        public a(final Iterator val$iterator) {
            this.a = val$iterator;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.a.hasNext();
        }

        @Override // java.util.Enumeration
        @kzb
        public T nextElement() {
            return (T) this.a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends i3h<T> {
        public final /* synthetic */ Iterator a;

        public b(final Iterator val$iterator) {
            this.a = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            return (T) this.a.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> implements Iterator<T> {
        public Iterator<T> a = f48.f();
        public final /* synthetic */ Iterable b;

        public c(final Iterable val$iterable) {
            this.b = val$iterable;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.b.iterator().hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (!this.a.hasNext()) {
                Iterator<T> it = this.b.iterator();
                this.a = it;
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
            }
            return this.a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.a.remove();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class d<I> extends i3h<I> {
        public int a = 0;
        public final /* synthetic */ Iterator[] b;

        public d(final Iterator[] val$elements) {
            this.b = val$elements;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.length;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TI; */
        @Override // java.util.Iterator
        public Iterator next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it = this.b[this.a];
            Objects.requireNonNull(it);
            Iterator it2 = it;
            Iterator[] itArr = this.b;
            int i = this.a;
            itArr[i] = null;
            this.a = i + 1;
            return it2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class e<T> extends i3h<List<T>> {
        public final /* synthetic */ Iterator a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public e(final Iterator val$iterator, final int val$size, final boolean val$pad) {
            this.a = val$iterator;
            this.b = val$size;
            this.c = val$pad;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public List<T> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = new Object[this.b];
            int i = 0;
            while (i < this.b && this.a.hasNext()) {
                objArr[i] = this.a.next();
                i++;
            }
            for (int i2 = i; i2 < this.b; i2++) {
                objArr[i2] = null;
            }
            List<T> listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(objArr));
            return (this.c || i == this.b) ? listUnmodifiableList : listUnmodifiableList.subList(0, i);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class f<T> extends d2<T> {
        public final /* synthetic */ Iterator c;
        public final /* synthetic */ rqc d;

        public f(final Iterator val$unfiltered, final rqc val$retainIfTrue) {
            this.c = val$unfiltered;
            this.d = val$retainIfTrue;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.d2
        @tv1
        public T computeNext() {
            while (this.c.hasNext()) {
                T t = (T) this.c.next();
                if (this.d.apply(t)) {
                    return t;
                }
            }
            return a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    public class g<F, T> extends png<F, T> {
        public final /* synthetic */ bn6 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Iterator backingIterator, final bn6 val$function) {
            super(backingIterator);
            this.b = val$function;
        }

        @Override // defpackage.png
        @kzb
        public T a(@kzb F f) {
            return (T) this.b.apply(f);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class h<T> implements Iterator<T> {
        public int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Iterator c;

        public h(final int val$limitSize, final Iterator val$iterator) {
            this.b = val$limitSize;
            this.c = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b && this.c.hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.a++;
            return (T) this.c.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.c.remove();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class i<T> extends i3h<T> {
        public final /* synthetic */ Iterator a;

        public i(final Iterator val$iterator) {
            this.a = val$iterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            T t = (T) this.a.next();
            this.a.remove();
            return t;
        }

        public String toString() {
            return "Iterators.consumingIterator(...)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class j<T> extends i3h<T> {
        public final /* synthetic */ Enumeration a;

        public j(final Enumeration val$enumeration) {
            this.a = val$enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasMoreElements();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            return (T) this.a.nextElement();
        }
    }

    public static final class k<T> extends a2<T> {
        public static final l3h<Object> d = new k(new Object[0], 0);
        public final T[] c;

        public k(T[] array, int position) {
            super(array.length, position);
            this.c = array;
        }

        @Override // defpackage.a2
        @kzb
        public T get(int index) {
            return this.c[index];
        }
    }

    public static class l<T> implements Iterator<T> {

        @tv1
        public Iterator<? extends T> a;
        public Iterator<? extends T> b = f48.d();

        @tv1
        public Iterator<? extends Iterator<? extends T>> c;

        @tv1
        public Deque<Iterator<? extends Iterator<? extends T>>> d;

        public l(Iterator<? extends Iterator<? extends T>> metaIterator) {
            this.c = (Iterator) bqc.checkNotNull(metaIterator);
        }

        @tv1
        private Iterator<? extends Iterator<? extends T>> getTopMetaIterator() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.c;
                if (it != null && it.hasNext()) {
                    return this.c;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.d;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.c = this.d.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) bqc.checkNotNull(this.b)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> topMetaIterator = getTopMetaIterator();
                this.c = topMetaIterator;
                if (topMetaIterator == null) {
                    return false;
                }
                Iterator<? extends T> next = topMetaIterator.next();
                this.b = next;
                if (next instanceof l) {
                    l lVar = (l) next;
                    this.b = lVar.b;
                    if (this.d == null) {
                        this.d = new ArrayDeque();
                    }
                    this.d.addFirst(this.c);
                    if (lVar.d != null) {
                        while (!lVar.d.isEmpty()) {
                            this.d.addFirst(lVar.d.removeLast());
                        }
                    }
                    this.c = lVar.c;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.b;
            this.a = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.a;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.a = null;
        }
    }

    public enum m implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            a82.e(false);
        }
    }

    public static class n<T> extends i3h<T> {
        public final Queue<k5c<T>> a;

        public n(Iterable<? extends Iterator<? extends T>> iterators, final Comparator<? super T> itemComparator) {
            this.a = new PriorityQueue(2, new Comparator() { // from class: g48
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f48.n.lambda$new$0(itemComparator, (k5c) obj, (k5c) obj2);
                }
            });
            for (Iterator<? extends T> it : iterators) {
                if (it.hasNext()) {
                    this.a.add(f48.peekingIterator(it));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ int lambda$new$0(Comparator comparator, k5c k5cVar, k5c k5cVar2) {
            return comparator.compare(k5cVar.peek(), k5cVar2.peek());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.a.isEmpty();
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            k5c<T> k5cVarRemove = this.a.remove();
            T next = k5cVarRemove.next();
            if (k5cVarRemove.hasNext()) {
                this.a.add(k5cVarRemove);
            }
            return next;
        }
    }

    public static class o<E> implements k5c<E> {
        public final Iterator<? extends E> a;
        public boolean b;

        @tv1
        public E c;

        public o(Iterator<? extends E> iterator) {
            this.a = (Iterator) bqc.checkNotNull(iterator);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b || this.a.hasNext();
        }

        @Override // defpackage.k5c, java.util.Iterator
        @kzb
        public E next() {
            if (!this.b) {
                return this.a.next();
            }
            E e = (E) w1b.a(this.c);
            this.b = false;
            this.c = null;
            return e;
        }

        @Override // defpackage.k5c
        @kzb
        public E peek() {
            if (!this.b) {
                this.c = this.a.next();
                this.b = true;
            }
            return (E) w1b.a(this.c);
        }

        @Override // defpackage.k5c, java.util.Iterator
        public void remove() {
            bqc.checkState(!this.b, "Can't remove after you've peeked at next");
            this.a.remove();
        }
    }

    public static final class p<T> extends i3h<T> {
        public final T a;
        public boolean b;

        public p(T value) {
            this.a = value;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.b;
        }

        @Override // java.util.Iterator
        @kzb
        public T next() {
            if (this.b) {
                throw new NoSuchElementException();
            }
            this.b = true;
            return this.a;
        }
    }

    private f48() {
    }

    public static void a(int position) {
        if (position >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException("position (" + position + ") must not be negative");
    }

    @vn1
    public static <T> boolean addAll(Collection<T> addTo, Iterator<? extends T> iterator) {
        bqc.checkNotNull(addTo);
        bqc.checkNotNull(iterator);
        boolean zAdd = false;
        while (iterator.hasNext()) {
            zAdd |= addTo.add(iterator.next());
        }
        return zAdd;
    }

    @vn1
    public static int advance(Iterator<?> iterator, int numberToAdvance) {
        bqc.checkNotNull(iterator);
        int i2 = 0;
        bqc.checkArgument(numberToAdvance >= 0, "numberToAdvance must be nonnegative");
        while (i2 < numberToAdvance && iterator.hasNext()) {
            iterator.next();
            i2++;
        }
        return i2;
    }

    public static <T> boolean all(Iterator<T> iterator, rqc<? super T> predicate) {
        bqc.checkNotNull(predicate);
        while (iterator.hasNext()) {
            if (!predicate.apply(iterator.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean any(Iterator<T> iterator, rqc<? super T> predicate) {
        return indexOf(iterator, predicate) != -1;
    }

    public static <T> Enumeration<T> asEnumeration(Iterator<T> iterator) {
        bqc.checkNotNull(iterator);
        return new a(iterator);
    }

    public static void b(Iterator<?> iterator) {
        bqc.checkNotNull(iterator);
        while (iterator.hasNext()) {
            iterator.next();
            iterator.remove();
        }
    }

    public static <T> Iterator<T> c(Iterator<? extends T>... inputs) {
        for (Iterator it : (Iterator[]) bqc.checkNotNull(inputs)) {
            bqc.checkNotNull(it);
        }
        return concat(consumingForArray(inputs));
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> a2, Iterator<? extends T> b2) {
        bqc.checkNotNull(a2);
        bqc.checkNotNull(b2);
        return concat(consumingForArray(a2, b2));
    }

    private static <I extends Iterator<?>> Iterator<I> consumingForArray(I... elements) {
        return new d(elements);
    }

    public static <T> Iterator<T> consumingIterator(Iterator<T> iterator) {
        bqc.checkNotNull(iterator);
        return new i(iterator);
    }

    public static boolean contains(Iterator<?> iterator, @tv1 Object element) {
        if (element == null) {
            while (iterator.hasNext()) {
                if (iterator.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (iterator.hasNext()) {
            if (element.equals(iterator.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> Iterator<T> cycle(Iterable<T> iterable) {
        bqc.checkNotNull(iterable);
        return new c(iterable);
    }

    public static <T> i3h<T> d() {
        return e();
    }

    public static <T> l3h<T> e() {
        return (l3h<T>) k.d;
    }

    public static boolean elementsEqual(Iterator<?> iterator1, Iterator<?> iterator2) {
        while (iterator1.hasNext()) {
            if (!iterator2.hasNext() || !v3b.equal(iterator1.next(), iterator2.next())) {
                return false;
            }
        }
        return !iterator2.hasNext();
    }

    public static <T> Iterator<T> f() {
        return m.INSTANCE;
    }

    public static <T> i3h<T> filter(Iterator<T> unfiltered, rqc<? super T> retainIfTrue) {
        bqc.checkNotNull(unfiltered);
        bqc.checkNotNull(retainIfTrue);
        return new f(unfiltered, retainIfTrue);
    }

    @kzb
    public static <T> T find(Iterator<T> iterator, rqc<? super T> predicate) {
        bqc.checkNotNull(iterator);
        bqc.checkNotNull(predicate);
        while (iterator.hasNext()) {
            T next = iterator.next();
            if (predicate.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @SafeVarargs
    public static <T> i3h<T> forArray(T... array) {
        return g(array, 0);
    }

    public static <T> i3h<T> forEnumeration(Enumeration<T> enumeration) {
        bqc.checkNotNull(enumeration);
        return new j(enumeration);
    }

    public static int frequency(Iterator<?> iterator, @tv1 Object element) {
        int i2 = 0;
        while (contains(iterator, element)) {
            i2++;
        }
        return i2;
    }

    public static <T> l3h<T> g(T[] array, int position) {
        if (array.length != 0) {
            return new k(array, position);
        }
        bqc.checkPositionIndex(position, array.length);
        return e();
    }

    @kzb
    public static <T> T get(Iterator<T> iterator, int position) {
        a(position);
        int iAdvance = advance(iterator, position);
        if (iterator.hasNext()) {
            return iterator.next();
        }
        throw new IndexOutOfBoundsException("position (" + position + ") must be less than the number of elements that remained (" + iAdvance + wja.d);
    }

    @kzb
    public static <T> T getLast(Iterator<T> iterator) {
        T next;
        do {
            next = iterator.next();
        } while (iterator.hasNext());
        return next;
    }

    @kzb
    public static <T> T getNext(Iterator<? extends T> iterator, @kzb T defaultValue) {
        return iterator.hasNext() ? iterator.next() : defaultValue;
    }

    @kzb
    public static <T> T getOnlyElement(Iterator<T> iterator) {
        T next = iterator.next();
        if (!iterator.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i2 = 0; i2 < 4 && iterator.hasNext(); i2++) {
            sb.append(", ");
            sb.append(iterator.next());
        }
        if (iterator.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    @tv1
    public static <T> T h(Iterator<T> iterator) {
        if (!iterator.hasNext()) {
            return null;
        }
        T next = iterator.next();
        iterator.remove();
        return next;
    }

    public static <T> int indexOf(Iterator<T> iterator, rqc<? super T> predicate) {
        bqc.checkNotNull(predicate, "predicate");
        int i2 = 0;
        while (iterator.hasNext()) {
            if (predicate.apply(iterator.next())) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static <T> Iterator<T> limit(Iterator<T> iterator, int limitSize) {
        bqc.checkNotNull(iterator);
        bqc.checkArgument(limitSize >= 0, "limit is negative");
        return new h(limitSize, iterator);
    }

    public static <T> i3h<T> mergeSorted(Iterable<? extends Iterator<? extends T>> iterators, Comparator<? super T> comparator) {
        bqc.checkNotNull(iterators, "iterators");
        bqc.checkNotNull(comparator, "comparator");
        return new n(iterators, comparator);
    }

    public static <T> i3h<List<T>> paddedPartition(Iterator<T> iterator, int size) {
        return partitionImpl(iterator, size, true);
    }

    public static <T> i3h<List<T>> partition(Iterator<T> iterator, int size) {
        return partitionImpl(iterator, size, false);
    }

    private static <T> i3h<List<T>> partitionImpl(Iterator<T> iterator, int size, boolean pad) {
        bqc.checkNotNull(iterator);
        bqc.checkArgument(size > 0);
        return new e(iterator, size, pad);
    }

    public static <T> k5c<T> peekingIterator(Iterator<? extends T> iterator) {
        return iterator instanceof o ? (o) iterator : new o(iterator);
    }

    @vn1
    public static boolean removeAll(Iterator<?> removeFrom, Collection<?> elementsToRemove) {
        bqc.checkNotNull(elementsToRemove);
        boolean z = false;
        while (removeFrom.hasNext()) {
            if (elementsToRemove.contains(removeFrom.next())) {
                removeFrom.remove();
                z = true;
            }
        }
        return z;
    }

    @vn1
    public static <T> boolean removeIf(Iterator<T> removeFrom, rqc<? super T> predicate) {
        bqc.checkNotNull(predicate);
        boolean z = false;
        while (removeFrom.hasNext()) {
            if (predicate.apply(removeFrom.next())) {
                removeFrom.remove();
                z = true;
            }
        }
        return z;
    }

    @vn1
    public static boolean retainAll(Iterator<?> removeFrom, Collection<?> elementsToRetain) {
        bqc.checkNotNull(elementsToRetain);
        boolean z = false;
        while (removeFrom.hasNext()) {
            if (!elementsToRetain.contains(removeFrom.next())) {
                removeFrom.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> i3h<T> singletonIterator(@kzb T value) {
        return new p(value);
    }

    public static int size(Iterator<?> iterator) {
        long j2 = 0;
        while (iterator.hasNext()) {
            iterator.next();
            j2++;
        }
        return y08.saturatedCast(j2);
    }

    @g17
    public static <T> T[] toArray(Iterator<? extends T> it, Class<T> cls) {
        return (T[]) e48.toArray(dy8.newArrayList(it), cls);
    }

    public static String toString(Iterator<?> iterator) {
        StringBuilder sb = new StringBuilder();
        sb.append(g2.k);
        boolean z = true;
        while (iterator.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(iterator.next());
            z = false;
        }
        sb.append(g2.l);
        return sb.toString();
    }

    public static <F, T> Iterator<T> transform(Iterator<F> fromIterator, bn6<? super F, ? extends T> function) {
        bqc.checkNotNull(function);
        return new g(fromIterator, function);
    }

    public static <T> cqb<T> tryFind(Iterator<T> iterator, rqc<? super T> predicate) {
        bqc.checkNotNull(iterator);
        bqc.checkNotNull(predicate);
        while (iterator.hasNext()) {
            T next = iterator.next();
            if (predicate.apply(next)) {
                return cqb.of(next);
            }
        }
        return cqb.absent();
    }

    public static <T> i3h<T> unmodifiableIterator(Iterator<? extends T> iterator) {
        bqc.checkNotNull(iterator);
        return iterator instanceof i3h ? (i3h) iterator : new b(iterator);
    }

    @SafeVarargs
    public static <T> Iterator<T> cycle(T... elements) {
        return cycle(dy8.newArrayList(elements));
    }

    @kzb
    public static <T> T getLast(Iterator<? extends T> it, @kzb T t) {
        return it.hasNext() ? (T) getLast(it) : t;
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> a2, Iterator<? extends T> b2, Iterator<? extends T> c2) {
        bqc.checkNotNull(a2);
        bqc.checkNotNull(b2);
        bqc.checkNotNull(c2);
        return concat(consumingForArray(a2, b2, c2));
    }

    @g17
    public static <T> i3h<T> filter(Iterator<?> unfiltered, Class<T> desiredType) {
        return filter(unfiltered, vqc.instanceOf(desiredType));
    }

    @Deprecated
    public static <T> k5c<T> peekingIterator(k5c<T> iterator) {
        return (k5c) bqc.checkNotNull(iterator);
    }

    @Deprecated
    public static <T> i3h<T> unmodifiableIterator(i3h<T> iterator) {
        return (i3h) bqc.checkNotNull(iterator);
    }

    @kzb
    public static <T> T get(Iterator<? extends T> it, int i2, @kzb T t) {
        a(i2);
        advance(it, i2);
        return (T) getNext(it, t);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @tv1
    public static <T> T find(Iterator<? extends T> it, rqc<? super T> rqcVar, @tv1 T t) {
        bqc.checkNotNull(it);
        bqc.checkNotNull(rqcVar);
        while (it.hasNext()) {
            T next = it.next();
            if (rqcVar.apply(next)) {
                return next;
            }
        }
        return t;
    }

    public static <T> Iterator<T> concat(Iterator<? extends T> a2, Iterator<? extends T> b2, Iterator<? extends T> c2, Iterator<? extends T> d2) {
        bqc.checkNotNull(a2);
        bqc.checkNotNull(b2);
        bqc.checkNotNull(c2);
        bqc.checkNotNull(d2);
        return concat(consumingForArray(a2, b2, c2, d2));
    }

    @kzb
    public static <T> T getOnlyElement(Iterator<? extends T> it, @kzb T t) {
        return it.hasNext() ? (T) getOnlyElement(it) : t;
    }

    @SafeVarargs
    public static <T> Iterator<T> concat(Iterator<? extends T>... inputs) {
        return c((Iterator[]) Arrays.copyOf(inputs, inputs.length));
    }

    public static <T> Iterator<T> concat(Iterator<? extends Iterator<? extends T>> inputs) {
        return new l(inputs);
    }
}
