package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class ona {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends n<E> {
        public final /* synthetic */ nna c;
        public final /* synthetic */ nna d;

        /* JADX INFO: renamed from: ona$a$a, reason: collision with other inner class name */
        public class C0582a extends d2<nna.a<E>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ Iterator d;
            public final /* synthetic */ a e;

            public C0582a(final a this$0, final Iterator val$iterator1, final Iterator val$iterator2) {
                this.c = val$iterator1;
                this.d = val$iterator2;
                this.e = this$0;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public nna.a<E> computeNext() {
                if (this.c.hasNext()) {
                    nna.a aVar = (nna.a) this.c.next();
                    Object element = aVar.getElement();
                    return ona.immutableEntry(element, Math.max(aVar.getCount(), this.e.d.count(element)));
                }
                while (this.d.hasNext()) {
                    nna.a aVar2 = (nna.a) this.d.next();
                    Object element2 = aVar2.getElement();
                    if (!this.e.c.contains(element2)) {
                        return ona.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final nna val$multiset1, final nna val$multiset2) {
            super(null);
            this.c = val$multiset1;
            this.d = val$multiset2;
        }

        @Override // defpackage.g3
        public Set<E> a() {
            return sne.union(this.c.elementSet(), this.d.elementSet());
        }

        @Override // defpackage.g3
        public Iterator<E> c() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public boolean contains(@tv1 Object element) {
            return this.c.contains(element) || this.d.contains(element);
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            return Math.max(this.c.count(element), this.d.count(element));
        }

        @Override // defpackage.g3
        public Iterator<nna.a<E>> d() {
            return new C0582a(this, this.c.entrySet().iterator(), this.d.entrySet().iterator());
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty() && this.d.isEmpty();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class b<E> extends n<E> {
        public final /* synthetic */ nna c;
        public final /* synthetic */ nna d;

        public class a extends d2<nna.a<E>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ b d;

            public a(final b this$0, final Iterator val$iterator1) {
                this.c = val$iterator1;
                this.d = this$0;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public nna.a<E> computeNext() {
                while (this.c.hasNext()) {
                    nna.a aVar = (nna.a) this.c.next();
                    Object element = aVar.getElement();
                    int iMin = Math.min(aVar.getCount(), this.d.d.count(element));
                    if (iMin > 0) {
                        return ona.immutableEntry(element, iMin);
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(final nna val$multiset1, final nna val$multiset2) {
            super(null);
            this.c = val$multiset1;
            this.d = val$multiset2;
        }

        @Override // defpackage.g3
        public Set<E> a() {
            return sne.intersection(this.c.elementSet(), this.d.elementSet());
        }

        @Override // defpackage.g3
        public Iterator<E> c() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            int iCount = this.c.count(element);
            if (iCount == 0) {
                return 0;
            }
            return Math.min(iCount, this.d.count(element));
        }

        @Override // defpackage.g3
        public Iterator<nna.a<E>> d() {
            return new a(this, this.c.entrySet().iterator());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class c<E> extends n<E> {
        public final /* synthetic */ nna c;
        public final /* synthetic */ nna d;

        public class a extends d2<nna.a<E>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ Iterator d;
            public final /* synthetic */ c e;

            public a(final c this$0, final Iterator val$iterator1, final Iterator val$iterator2) {
                this.c = val$iterator1;
                this.d = val$iterator2;
                this.e = this$0;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public nna.a<E> computeNext() {
                if (this.c.hasNext()) {
                    nna.a aVar = (nna.a) this.c.next();
                    Object element = aVar.getElement();
                    return ona.immutableEntry(element, aVar.getCount() + this.e.d.count(element));
                }
                while (this.d.hasNext()) {
                    nna.a aVar2 = (nna.a) this.d.next();
                    Object element2 = aVar2.getElement();
                    if (!this.e.c.contains(element2)) {
                        return ona.immutableEntry(element2, aVar2.getCount());
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(final nna val$multiset1, final nna val$multiset2) {
            super(null);
            this.c = val$multiset1;
            this.d = val$multiset2;
        }

        @Override // defpackage.g3
        public Set<E> a() {
            return sne.union(this.c.elementSet(), this.d.elementSet());
        }

        @Override // defpackage.g3
        public Iterator<E> c() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public boolean contains(@tv1 Object element) {
            return this.c.contains(element) || this.d.contains(element);
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            return this.c.count(element) + this.d.count(element);
        }

        @Override // defpackage.g3
        public Iterator<nna.a<E>> d() {
            return new a(this, this.c.entrySet().iterator(), this.d.entrySet().iterator());
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.c.isEmpty() && this.d.isEmpty();
        }

        @Override // ona.n, java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public int size() {
            return cu7.saturatedAdd(this.c.size(), this.d.size());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class d<E> extends n<E> {
        public final /* synthetic */ nna c;
        public final /* synthetic */ nna d;

        public class a extends d2<E> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ d d;

            public a(final d this$0, final Iterator val$iterator1) {
                this.c = val$iterator1;
                this.d = this$0;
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
            public E computeNext() {
                while (this.c.hasNext()) {
                    nna.a aVar = (nna.a) this.c.next();
                    E e = (E) aVar.getElement();
                    if (aVar.getCount() > this.d.d.count(e)) {
                        return e;
                    }
                }
                return a();
            }
        }

        public class b extends d2<nna.a<E>> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ d d;

            public b(final d this$0, final Iterator val$iterator1) {
                this.c = val$iterator1;
                this.d = this$0;
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public nna.a<E> computeNext() {
                while (this.c.hasNext()) {
                    nna.a aVar = (nna.a) this.c.next();
                    Object element = aVar.getElement();
                    int count = aVar.getCount() - this.d.d.count(element);
                    if (count > 0) {
                        return ona.immutableEntry(element, count);
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final nna val$multiset1, final nna val$multiset2) {
            super(null);
            this.c = val$multiset1;
            this.d = val$multiset2;
        }

        @Override // ona.n, defpackage.g3
        public int b() {
            return f48.size(d());
        }

        @Override // defpackage.g3
        public Iterator<E> c() {
            return new a(this, this.c.entrySet().iterator());
        }

        @Override // ona.n, defpackage.g3, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            int iCount = this.c.count(element);
            if (iCount == 0) {
                return 0;
            }
            return Math.max(0, iCount - this.d.count(element));
        }

        @Override // defpackage.g3
        public Iterator<nna.a<E>> d() {
            return new b(this, this.c.entrySet().iterator());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class e<E> extends png<nna.a<E>, E> {
        public e(Iterator backingIterator) {
            super(backingIterator);
        }

        @Override // defpackage.png
        @kzb
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(nna.a<E> entry) {
            return entry.getElement();
        }
    }

    public static abstract class f<E> implements nna.a<E> {
        @Override // nna.a
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof nna.a)) {
                return false;
            }
            nna.a aVar = (nna.a) object;
            return getCount() == aVar.getCount() && v3b.equal(getElement(), aVar.getElement());
        }

        @Override // nna.a
        public int hashCode() {
            E element = getElement();
            return (element == null ? 0 : element.hashCode()) ^ getCount();
        }

        @Override // nna.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    public static final class g implements Comparator<nna.a<?>> {
        public static final Comparator<nna.a<?>> a = new g();

        private g() {
        }

        @Override // java.util.Comparator
        public int compare(nna.a<?> entry1, nna.a<?> entry2) {
            return entry2.getCount() - entry1.getCount();
        }
    }

    public static abstract class h<E> extends sne.k<E> {
        public abstract nna<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            return a().contains(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c) {
            return a().containsAll(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract Iterator<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            return a().remove(o, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    public static abstract class i<E> extends sne.k<nna.a<E>> {
        public abstract nna<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof nna.a)) {
                return false;
            }
            nna.a aVar = (nna.a) o;
            return aVar.getCount() > 0 && a().count(aVar.getElement()) == aVar.getCount();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object obj) {
            if (obj instanceof nna.a) {
                nna.a aVar = (nna.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    public static final class j<E> extends n<E> {
        public final nna<E> c;
        public final rqc<? super E> d;

        public class a implements rqc<nna.a<E>> {
            public a() {
            }

            @Override // defpackage.rqc
            public boolean apply(nna.a<E> entry) {
                return j.this.d.apply(entry.getElement());
            }
        }

        public j(nna<E> unfiltered, rqc<? super E> predicate) {
            super(null);
            this.c = (nna) bqc.checkNotNull(unfiltered);
            this.d = (rqc) bqc.checkNotNull(predicate);
        }

        @Override // defpackage.g3
        public Set<E> a() {
            return sne.filter(this.c.elementSet(), this.d);
        }

        @Override // defpackage.g3, defpackage.nna
        public int add(@kzb E element, int occurrences) {
            bqc.checkArgument(this.d.apply(element), "Element %s does not match predicate %s", element, this.d);
            return this.c.add(element, occurrences);
        }

        @Override // defpackage.g3
        public Iterator<E> c() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.nna
        public int count(@tv1 Object element) {
            int iCount = this.c.count(element);
            if (iCount <= 0 || !this.d.apply(element)) {
                return 0;
            }
            return iCount;
        }

        @Override // defpackage.g3
        public Set<nna.a<E>> createEntrySet() {
            return sne.filter(this.c.entrySet(), new a());
        }

        @Override // defpackage.g3
        public Iterator<nna.a<E>> d() {
            throw new AssertionError("should never be called");
        }

        @Override // defpackage.g3, defpackage.nna
        public int remove(@tv1 Object element, int occurrences) {
            a82.b(occurrences, "occurrences");
            if (occurrences == 0) {
                return count(element);
            }
            if (contains(element)) {
                return this.c.remove(element, occurrences);
            }
            return 0;
        }

        @Override // ona.n, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
        public i3h<E> iterator() {
            return f48.filter(this.c.iterator(), this.d);
        }
    }

    public static class k<E> extends f<E> implements Serializable {
        private static final long serialVersionUID = 0;

        @kzb
        public final E a;
        public final int b;

        public k(@kzb E element, int count) {
            this.a = element;
            this.b = count;
            a82.b(count, "count");
        }

        @Override // nna.a
        public final int getCount() {
            return this.b;
        }

        @Override // nna.a
        @kzb
        public final E getElement() {
            return this.a;
        }

        @tv1
        public k<E> nextInBucket() {
            return null;
        }
    }

    public static final class l<E> implements Iterator<E> {
        public final nna<E> a;
        public final Iterator<nna.a<E>> b;

        @tv1
        public nna.a<E> c;
        public int d;
        public int e;
        public boolean f;

        public l(nna<E> multiset, Iterator<nna.a<E>> entryIterator) {
            this.a = multiset;
            this.b = entryIterator;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.d > 0 || this.b.hasNext();
        }

        @Override // java.util.Iterator
        @kzb
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.d == 0) {
                nna.a<E> next = this.b.next();
                this.c = next;
                int count = next.getCount();
                this.d = count;
                this.e = count;
            }
            this.d--;
            this.f = true;
            nna.a<E> aVar = this.c;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            a82.e(this.f);
            if (this.e == 1) {
                this.b.remove();
            } else {
                nna<E> nnaVar = this.a;
                nna.a<E> aVar = this.c;
                Objects.requireNonNull(aVar);
                nnaVar.remove(aVar.getElement());
            }
            this.e--;
            this.f = false;
        }
    }

    public static class m<E> extends xg6<E> implements Serializable {
        private static final long serialVersionUID = 0;
        public final nna<? extends E> a;

        @tv1
        @jm8
        public transient Set<E> b;

        @tv1
        @jm8
        public transient Set<nna.a<E>> c;

        public m(nna<? extends E> delegate) {
            this.a = delegate;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean add(@kzb E element) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> elementsToAdd) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.xg6, defpackage.nna
        public Set<E> elementSet() {
            Set<E> set = this.b;
            if (set != null) {
                return set;
            }
            Set<E> setV = v();
            this.b = setV;
            return setV;
        }

        @Override // defpackage.xg6, defpackage.nna
        public Set<nna.a<E>> entrySet() {
            Set<nna.a<E>> set = this.c;
            if (set != null) {
                return set;
            }
            Set<nna.a<E>> setUnmodifiableSet = Collections.unmodifiableSet(this.a.entrySet());
            this.c = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return f48.unmodifiableIterator(this.a.iterator());
        }

        @Override // defpackage.xg6, defpackage.pf6, defpackage.ch6
        public nna<E> m() {
            return this.a;
        }

        @Override // defpackage.pf6, java.util.Collection
        public boolean remove(@tv1 Object element) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> elementsToRemove) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> elementsToRetain) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.xg6, defpackage.nna
        public int setCount(@kzb E element, int count) {
            throw new UnsupportedOperationException();
        }

        public Set<E> v() {
            return Collections.unmodifiableSet(this.a.elementSet());
        }

        @Override // defpackage.xg6, defpackage.nna
        public int add(@kzb E element, int occurrences) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.xg6, defpackage.nna
        public int remove(@tv1 Object element, int occurrences) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.xg6, defpackage.nna
        public boolean setCount(@kzb E element, int oldCount, int newCount) {
            throw new UnsupportedOperationException();
        }
    }

    public static abstract class n<E> extends g3<E> {
        private n() {
        }

        @Override // defpackage.g3
        public int b() {
            return elementSet().size();
        }

        @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            elementSet().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
        public Iterator<E> iterator() {
            return ona.f(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
        public int size() {
            return ona.g(this);
        }

        public /* synthetic */ n(a aVar) {
            this();
        }
    }

    private ona() {
    }

    public static <E> boolean a(nna<E> self, Collection<? extends E> elements) {
        bqc.checkNotNull(self);
        bqc.checkNotNull(elements);
        if (elements instanceof nna) {
            return addAllImpl(self, b(elements));
        }
        if (elements.isEmpty()) {
            return false;
        }
        return f48.addAll(self, elements.iterator());
    }

    private static <E> boolean addAllImpl(nna<E> self, nna<? extends E> elements) {
        if (elements instanceof v2) {
            return addAllImpl((nna) self, (v2) elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        for (nna.a<? extends E> aVar : elements.entrySet()) {
            self.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    public static <T> nna<T> b(Iterable<T> iterable) {
        return (nna) iterable;
    }

    public static <E> Iterator<E> c(Iterator<nna.a<E>> entryIterator) {
        return new e(entryIterator);
    }

    @vn1
    public static boolean containsOccurrences(nna<?> superMultiset, nna<?> subMultiset) {
        bqc.checkNotNull(superMultiset);
        bqc.checkNotNull(subMultiset);
        for (nna.a<?> aVar : subMultiset.entrySet()) {
            if (superMultiset.count(aVar.getElement()) < aVar.getCount()) {
                return false;
            }
        }
        return true;
    }

    public static <E> cl7<E> copyHighestCountFirst(nna<E> multiset) {
        nna.a[] aVarArr = (nna.a[]) multiset.entrySet().toArray(new nna.a[0]);
        Arrays.sort(aVarArr, g.a);
        return cl7.f(Arrays.asList(aVarArr));
    }

    public static boolean d(nna<?> multiset, @tv1 Object object) {
        if (object == multiset) {
            return true;
        }
        if (object instanceof nna) {
            nna nnaVar = (nna) object;
            if (multiset.size() == nnaVar.size() && multiset.entrySet().size() == nnaVar.entrySet().size()) {
                for (nna.a aVar : nnaVar.entrySet()) {
                    if (multiset.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> nna<E> difference(final nna<E> multiset1, final nna<?> multiset2) {
        bqc.checkNotNull(multiset1);
        bqc.checkNotNull(multiset2);
        return new d(multiset1, multiset2);
    }

    public static int e(Iterable<?> elements) {
        if (elements instanceof nna) {
            return ((nna) elements).elementSet().size();
        }
        return 11;
    }

    public static <E> Iterator<E> f(nna<E> multiset) {
        return new l(multiset, multiset.entrySet().iterator());
    }

    public static <E> nna<E> filter(nna<E> unfiltered, rqc<? super E> predicate) {
        if (!(unfiltered instanceof j)) {
            return new j(unfiltered, predicate);
        }
        j jVar = (j) unfiltered;
        return new j(jVar.c, vqc.and(jVar.d, predicate));
    }

    public static int g(nna<?> multiset) {
        Iterator<nna.a<?>> it = multiset.entrySet().iterator();
        long count = 0;
        while (it.hasNext()) {
            count += (long) it.next().getCount();
        }
        return y08.saturatedCast(count);
    }

    public static boolean h(nna<?> self, Collection<?> elementsToRemove) {
        if (elementsToRemove instanceof nna) {
            elementsToRemove = ((nna) elementsToRemove).elementSet();
        }
        return self.elementSet().removeAll(elementsToRemove);
    }

    public static boolean i(nna<?> self, Collection<?> elementsToRetain) {
        bqc.checkNotNull(elementsToRetain);
        if (elementsToRetain instanceof nna) {
            elementsToRetain = ((nna) elementsToRetain).elementSet();
        }
        return self.elementSet().retainAll(elementsToRetain);
    }

    public static <E> nna.a<E> immutableEntry(@kzb E e2, int n2) {
        return new k(e2, n2);
    }

    public static <E> nna<E> intersection(final nna<E> multiset1, final nna<?> multiset2) {
        bqc.checkNotNull(multiset1);
        bqc.checkNotNull(multiset2);
        return new b(multiset1, multiset2);
    }

    public static <E> int j(nna<E> self, @kzb E element, int count) {
        a82.b(count, "count");
        int iCount = self.count(element);
        int i2 = count - iCount;
        if (i2 > 0) {
            self.add(element, i2);
        } else if (i2 < 0) {
            self.remove(element, -i2);
        }
        return iCount;
    }

    public static <E> boolean k(nna<E> self, @kzb E element, int oldCount, int newCount) {
        a82.b(oldCount, "oldCount");
        a82.b(newCount, "newCount");
        if (self.count(element) != oldCount) {
            return false;
        }
        self.setCount(element, newCount);
        return true;
    }

    @vn1
    public static boolean removeOccurrences(nna<?> multisetToModify, Iterable<?> occurrencesToRemove) {
        if (occurrencesToRemove instanceof nna) {
            return removeOccurrences(multisetToModify, (nna<?>) occurrencesToRemove);
        }
        bqc.checkNotNull(multisetToModify);
        bqc.checkNotNull(occurrencesToRemove);
        Iterator<?> it = occurrencesToRemove.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= multisetToModify.remove(it.next());
        }
        return zRemove;
    }

    @vn1
    public static boolean retainOccurrences(nna<?> multisetToModify, nna<?> multisetToRetain) {
        return retainOccurrencesImpl(multisetToModify, multisetToRetain);
    }

    private static <E> boolean retainOccurrencesImpl(nna<E> multisetToModify, nna<?> occurrencesToRetain) {
        bqc.checkNotNull(multisetToModify);
        bqc.checkNotNull(occurrencesToRetain);
        Iterator<nna.a<E>> it = multisetToModify.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            nna.a<E> next = it.next();
            int iCount = occurrencesToRetain.count(next.getElement());
            if (iCount == 0) {
                it.remove();
            } else if (iCount < next.getCount()) {
                multisetToModify.setCount(next.getElement(), iCount);
            }
            z = true;
        }
        return z;
    }

    public static <E> nna<E> sum(final nna<? extends E> multiset1, final nna<? extends E> multiset2) {
        bqc.checkNotNull(multiset1);
        bqc.checkNotNull(multiset2);
        return new c(multiset1, multiset2);
    }

    @ye7
    public static <T, E, M extends nna<E>> Collector<T, ?, M> toMultiset(Function<? super T, E> elementFunction, ToIntFunction<? super T> countFunction, Supplier<M> multisetSupplier) {
        return y72.X(elementFunction, countFunction, multisetSupplier);
    }

    public static <E> nna<E> union(final nna<? extends E> multiset1, final nna<? extends E> multiset2) {
        bqc.checkNotNull(multiset1);
        bqc.checkNotNull(multiset2);
        return new a(multiset1, multiset2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> nna<E> unmodifiableMultiset(nna<? extends E> multiset) {
        return ((multiset instanceof m) || (multiset instanceof cl7)) ? multiset : new m((nna) bqc.checkNotNull(multiset));
    }

    public static <E> a9f<E> unmodifiableSortedMultiset(a9f<E> sortedMultiset) {
        return new m3h((a9f) bqc.checkNotNull(sortedMultiset));
    }

    @Deprecated
    public static <E> nna<E> unmodifiableMultiset(cl7<E> multiset) {
        return (nna) bqc.checkNotNull(multiset);
    }

    private static <E> boolean addAllImpl(nna<E> self, v2<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        elements.e(self);
        return true;
    }

    @vn1
    public static boolean removeOccurrences(nna<?> multisetToModify, nna<?> occurrencesToRemove) {
        bqc.checkNotNull(multisetToModify);
        bqc.checkNotNull(occurrencesToRemove);
        Iterator<nna.a<?>> it = multisetToModify.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            nna.a<?> next = it.next();
            int iCount = occurrencesToRemove.count(next.getElement());
            if (iCount >= next.getCount()) {
                it.remove();
            } else if (iCount > 0) {
                multisetToModify.remove(next.getElement(), iCount);
            }
            z = true;
        }
        return z;
    }
}
