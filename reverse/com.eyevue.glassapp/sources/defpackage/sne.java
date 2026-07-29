package defpackage;

import com.arthenica.ffmpegkit.MediaInformation;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class sne {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends m<E> {
        public final /* synthetic */ Set a;
        public final /* synthetic */ Set b;

        /* JADX INFO: renamed from: sne$a$a, reason: collision with other inner class name */
        public class C0647a extends d2<E> {
            public final Iterator<? extends E> c;
            public final Iterator<? extends E> d;

            public C0647a() {
                this.c = a.this.a.iterator();
                this.d = a.this.b.iterator();
            }

            @Override // defpackage.d2
            @tv1
            public E computeNext() {
                if (this.c.hasNext()) {
                    return this.c.next();
                }
                while (this.d.hasNext()) {
                    E next = this.d.next();
                    if (!a.this.a.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(final Set val$set1, final Set val$set2) {
            super(null);
            this.a = val$set1;
            this.b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object object) {
            return this.a.contains(object) || this.b.contains(object);
        }

        @Override // sne.m
        public <S extends Set<E>> S copyInto(S set) {
            set.addAll(this.a);
            set.addAll(this.b);
            return set;
        }

        @Override // sne.m
        public ml7<E> immutableCopy() {
            return new ml7.a().addAll((Iterable) this.a).addAll((Iterable) this.b).build();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.isEmpty() && this.b.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int size = this.a.size();
            Iterator<E> it = this.b.iterator();
            while (it.hasNext()) {
                if (!this.a.contains(it.next())) {
                    size++;
                }
            }
            return size;
        }

        @Override // sne.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<E> iterator() {
            return new C0647a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class b<E> extends m<E> {
        public final /* synthetic */ Set a;
        public final /* synthetic */ Set b;

        public class a extends d2<E> {
            public final Iterator<E> c;

            public a() {
                this.c = b.this.a.iterator();
            }

            @Override // defpackage.d2
            @tv1
            public E computeNext() {
                while (this.c.hasNext()) {
                    E next = this.c.next();
                    if (b.this.b.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(final Set val$set1, final Set val$set2) {
            super(null);
            this.a = val$set1;
            this.b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object object) {
            return this.a.contains(object) && this.b.contains(object);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.a.containsAll(collection) && this.b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.b, this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.b.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // sne.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<E> iterator() {
            return new a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class c<E> extends m<E> {
        public final /* synthetic */ Set a;
        public final /* synthetic */ Set b;

        public class a extends d2<E> {
            public final Iterator<E> c;

            public a() {
                this.c = c.this.a.iterator();
            }

            @Override // defpackage.d2
            @tv1
            public E computeNext() {
                while (this.c.hasNext()) {
                    E next = this.c.next();
                    if (!c.this.b.contains(next)) {
                        return next;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(final Set val$set1, final Set val$set2) {
            super(null);
            this.a = val$set1;
            this.b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object element) {
            return this.a.contains(element) && !this.b.contains(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.b.containsAll(this.a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!this.b.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // sne.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<E> iterator() {
            return new a();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class d<E> extends m<E> {
        public final /* synthetic */ Set a;
        public final /* synthetic */ Set b;

        public class a extends d2<E> {
            public final /* synthetic */ Iterator c;
            public final /* synthetic */ Iterator d;
            public final /* synthetic */ d e;

            public a(final d this$0, final Iterator val$itr1, final Iterator val$itr2) {
                this.c = val$itr1;
                this.d = val$itr2;
                this.e = this$0;
            }

            @Override // defpackage.d2
            @tv1
            public E computeNext() {
                while (this.c.hasNext()) {
                    E e = (E) this.c.next();
                    if (!this.e.b.contains(e)) {
                        return e;
                    }
                }
                while (this.d.hasNext()) {
                    E e2 = (E) this.d.next();
                    if (!this.e.a.contains(e2)) {
                        return e2;
                    }
                }
                return a();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final Set val$set1, final Set val$set2) {
            super(null);
            this.a = val$set1;
            this.b = val$set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object element) {
            return this.b.contains(element) ^ this.a.contains(element);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.a.equals(this.b);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!this.b.contains(it.next())) {
                    i++;
                }
            }
            Iterator<E> it2 = this.b.iterator();
            while (it2.hasNext()) {
                if (!this.a.contains(it2.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // sne.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public i3h<E> iterator() {
            return new a(this, this.a.iterator(), this.b.iterator());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class e<E> extends AbstractSet<Set<E>> {
        public final /* synthetic */ int a;
        public final /* synthetic */ uk7 b;

        public class a extends d2<Set<E>> {
            public final BitSet c;

            /* JADX INFO: renamed from: sne$e$a$a, reason: collision with other inner class name */
            public class C0648a extends AbstractSet<E> {
                public final /* synthetic */ BitSet a;
                public final /* synthetic */ a b;

                /* JADX INFO: renamed from: sne$e$a$a$a, reason: collision with other inner class name */
                public class C0649a extends d2<E> {
                    public int c = -1;

                    public C0649a() {
                    }

                    @Override // defpackage.d2
                    @tv1
                    public E computeNext() {
                        int iNextSetBit = C0648a.this.a.nextSetBit(this.c + 1);
                        this.c = iNextSetBit;
                        return iNextSetBit == -1 ? a() : e.this.b.keySet().asList().get(this.c);
                    }
                }

                public C0648a(final a this$1, final BitSet val$copy) {
                    this.a = val$copy;
                    this.b = this$1;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(@tv1 Object o) {
                    Integer num = (Integer) e.this.b.get(o);
                    return num != null && this.a.get(num.intValue());
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<E> iterator() {
                    return new C0649a();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return e.this.a;
                }
            }

            public a() {
                this.c = new BitSet(e.this.b.size());
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Set<E> computeNext() {
                if (this.c.isEmpty()) {
                    this.c.set(0, e.this.a);
                } else {
                    int iNextSetBit = this.c.nextSetBit(0);
                    int iNextClearBit = this.c.nextClearBit(iNextSetBit);
                    if (iNextClearBit == e.this.b.size()) {
                        return a();
                    }
                    int i = (iNextClearBit - iNextSetBit) - 1;
                    this.c.set(0, i);
                    this.c.clear(i, iNextClearBit);
                    this.c.set(iNextClearBit);
                }
                return new C0648a(this, (BitSet) this.c.clone());
            }
        }

        public e(final int val$size, final uk7 val$index) {
            this.a = val$size;
            this.b = val$index;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof Set)) {
                return false;
            }
            Set set = (Set) o;
            return set.size() == this.a && this.b.keySet().containsAll(set);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return cu7.binomial(this.b.size(), this.a);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "Sets.combinations(" + this.b.keySet() + ", " + this.a + wja.d;
        }
    }

    public static final class f<E> extends pf6<List<E>> implements Set<List<E>> {
        public final transient qk7<ml7<E>> a;
        public final transient tq1<E> b;

        public class a extends qk7<List<E>> {
            public final /* synthetic */ qk7 d;

            public a(final qk7 val$axes) {
                this.d = val$axes;
            }

            @Override // defpackage.gk7
            public boolean isPartialView() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return this.d.size();
            }

            @Override // defpackage.qk7, defpackage.gk7
            @g17
            @i48
            public Object writeReplace() {
                return super.writeReplace();
            }

            @Override // java.util.List
            public List<E> get(int i) {
                return ((ml7) this.d.get(i)).asList();
            }
        }

        private f(qk7<ml7<E>> axes, tq1<E> delegate) {
            this.a = axes;
            this.b = delegate;
        }

        public static <E> Set<List<E>> m(List<? extends Set<? extends E>> sets) {
            qk7.a aVar = new qk7.a(sets.size());
            Iterator<? extends Set<? extends E>> it = sets.iterator();
            while (it.hasNext()) {
                ml7 ml7VarCopyOf = ml7.copyOf((Collection) it.next());
                if (ml7VarCopyOf.isEmpty()) {
                    return ml7.of();
                }
                aVar.add(ml7VarCopyOf);
            }
            qk7<E> qk7VarBuild = aVar.build();
            return new f(qk7VarBuild, new tq1(new a(qk7VarBuild)));
        }

        @Override // defpackage.pf6, defpackage.ch6
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<List<E>> m() {
            return this.b;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object object) {
            if (!(object instanceof List)) {
                return false;
            }
            List list = (List) object;
            if (list.size() != this.a.size()) {
                return false;
            }
            Iterator<E> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (!this.a.get(i).contains(it.next())) {
                    return false;
                }
                i++;
            }
            return true;
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object object) {
            if (object instanceof f) {
                return this.a.equals(((f) object).a);
            }
            if (!(object instanceof Set)) {
                return false;
            }
            Set set = (Set) object;
            return size() == set.size() && containsAll(set);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int i = 1;
            int size = size() - 1;
            for (int i2 = 0; i2 < this.a.size(); i2++) {
                size = ~(~(size * 31));
            }
            i3h<ml7<E>> it = this.a.iterator();
            while (it.hasNext()) {
                ml7<E> next = it.next();
                i = ~(~((i * 31) + ((size() / next.size()) * next.hashCode())));
            }
            return ~(~(i + size));
        }
    }

    @g17
    public static class g<E> extends ah6<E> {
        public final NavigableSet<E> a;

        public g(NavigableSet<E> forward) {
            this.a = forward;
        }

        private static <T> wqb<T> reverse(Comparator<T> forward) {
            return wqb.from(forward).reverse();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E ceiling(@kzb E e) {
            return this.a.floor(e);
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator = this.a.comparator();
            return comparator == null ? wqb.natural().reverse() : reverse(comparator);
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return this.a.iterator();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return this.a;
        }

        @Override // defpackage.vh6, java.util.SortedSet
        @kzb
        public E first() {
            return this.a.last();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E floor(@kzb E e) {
            return this.a.ceiling(e);
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
            return this.a.tailSet(toElement, inclusive).descendingSet();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E higher(@kzb E e) {
            return this.a.lower(e);
        }

        @Override // defpackage.pf6, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.a.descendingIterator();
        }

        @Override // defpackage.vh6, java.util.SortedSet
        @kzb
        public E last() {
            return this.a.first();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E lower(@kzb E e) {
            return this.a.higher(e);
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E pollFirst() {
            return this.a.pollLast();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        @tv1
        public E pollLast() {
            return this.a.pollFirst();
        }

        @Override // defpackage.ah6, defpackage.vh6
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<E> m() {
            return this.a;
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
            return this.a.subSet(toElement, toInclusive, fromElement, fromInclusive).descendingSet();
        }

        @Override // defpackage.ah6, java.util.NavigableSet
        public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
            return this.a.headSet(fromElement, inclusive).descendingSet();
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return j();
        }

        @Override // defpackage.ch6, defpackage.nna
        public String toString() {
            return l();
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> headSet(@kzb E toElement) {
            return v(toElement);
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
            return q(fromElement, toElement);
        }

        @Override // defpackage.vh6, java.util.SortedSet
        public SortedSet<E> tailSet(@kzb E fromElement) {
            return C(fromElement);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) k(tArr);
        }
    }

    @g17
    public static class h<E> extends j<E> implements NavigableSet<E> {
        public h(NavigableSet<E> unfiltered, rqc<? super E> predicate) {
            super(unfiltered, predicate);
        }

        public NavigableSet<E> b() {
            return (NavigableSet) this.a;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E ceiling(@kzb E e) {
            return (E) e48.find(b().tailSet(e, true), this.b, null);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return f48.filter(b().descendingIterator(), this.b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return sne.filter((NavigableSet) b().descendingSet(), (rqc) this.b);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E floor(@kzb E e) {
            return (E) f48.find(b().headSet(e, true).descendingIterator(), this.b, null);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
            return sne.filter((NavigableSet) b().headSet(toElement, inclusive), (rqc) this.b);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E higher(@kzb E e) {
            return (E) e48.find(b().tailSet(e, false), this.b, null);
        }

        @Override // sne.j, java.util.SortedSet
        @kzb
        public E last() {
            return (E) f48.find(b().descendingIterator(), this.b);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E lower(@kzb E e) {
            return (E) f48.find(b().headSet(e, false).descendingIterator(), this.b, null);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollFirst() {
            return (E) e48.a(b(), this.b);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollLast() {
            return (E) e48.a(b().descendingSet(), this.b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
            return sne.filter((NavigableSet) b().subSet(fromElement, fromInclusive, toElement, toInclusive), (rqc) this.b);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
            return sne.filter((NavigableSet) b().tailSet(fromElement, inclusive), (rqc) this.b);
        }
    }

    public static class i<E> extends p82.a<E> implements Set<E> {
        public i(Set<E> unfiltered, rqc<? super E> predicate) {
            super(unfiltered, predicate);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object object) {
            return sne.a(this, object);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return sne.b(this);
        }
    }

    public static class j<E> extends i<E> implements SortedSet<E> {
        public j(SortedSet<E> unfiltered, rqc<? super E> predicate) {
            super(unfiltered, predicate);
        }

        @Override // java.util.SortedSet
        @tv1
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.a).comparator();
        }

        @Override // java.util.SortedSet
        @kzb
        public E first() {
            return (E) f48.find(this.a.iterator(), this.b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(@kzb E toElement) {
            return new j(((SortedSet) this.a).headSet(toElement), this.b);
        }

        @kzb
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.a;
            while (true) {
                E e = (Object) sortedSetHeadSet.last();
                if (this.b.apply(e)) {
                    return e;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(@kzb E fromElement, @kzb E toElement) {
            return new j(((SortedSet) this.a).subSet(fromElement, toElement), this.b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(@kzb E fromElement) {
            return new j(((SortedSet) this.a).tailSet(fromElement), this.b);
        }
    }

    public static abstract class k<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            return sne.c(this, c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c) {
            return super.retainAll((Collection) bqc.checkNotNull(c));
        }
    }

    public static final class l<E> extends AbstractSet<Set<E>> {
        public final uk7<E, Integer> a;

        public class a extends a2<Set<E>> {
            public a(int size) {
                super(size);
            }

            @Override // defpackage.a2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Set<E> get(final int setBits) {
                return new n(l.this.a, setBits);
            }
        }

        public l(Set<E> input) {
            bqc.checkArgument(input.size() <= 30, "Too many elements to create power set: %s > 30", input.size());
            this.a = lg9.p(input);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            if (!(obj instanceof Set)) {
                return false;
            }
            return this.a.keySet().containsAll((Set) obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object obj) {
            return obj instanceof l ? this.a.keySet().equals(((l) obj).a.keySet()) : super.equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.a.keySet().hashCode() << (this.a.size() - 1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Set<E>> iterator() {
            return new a(size());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return 1 << this.a.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return "powerSet(" + this.a + wja.d;
        }
    }

    public static abstract class m<E> extends AbstractSet<E> {
        public /* synthetic */ m(a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final boolean add(@kzb E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final boolean addAll(Collection<? extends E> newElements) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @vn1
        public <S extends Set<E>> S copyInto(S set) {
            set.addAll(this);
            return set;
        }

        public ml7<E> immutableCopy() {
            return ml7.copyOf((Collection) this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public abstract i3h<E> iterator();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final boolean remove(@tv1 Object object) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final boolean removeAll(Collection<?> oldElements) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @ka4("Always throws UnsupportedOperationException")
        @vn1
        @Deprecated
        public final boolean retainAll(Collection<?> elementsToKeep) {
            throw new UnsupportedOperationException();
        }

        private m() {
        }
    }

    public static final class n<E> extends AbstractSet<E> {
        public final uk7<E, Integer> a;
        public final int b;

        public class a extends i3h<E> {
            public final qk7<E> a;
            public int b;

            public a() {
                this.a = n.this.a.keySet().asList();
                this.b = n.this.b;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b != 0;
            }

            @Override // java.util.Iterator
            public E next() {
                int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(this.b);
                if (iNumberOfTrailingZeros == 32) {
                    throw new NoSuchElementException();
                }
                this.b &= ~(1 << iNumberOfTrailingZeros);
                return this.a.get(iNumberOfTrailingZeros);
            }
        }

        public n(uk7<E, Integer> inputSet, int mask) {
            this.a = inputSet;
            this.b = mask;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            Integer num = this.a.get(o);
            if (num != null) {
                if (((1 << num.intValue()) & this.b) != 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Integer.bitCount(this.b);
        }
    }

    public static final class o<E> extends vh6<E> implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;
        public final NavigableSet<E> a;
        public final SortedSet<E> b;

        @tv1
        @jm8
        public transient o<E> c;

        public o(NavigableSet<E> delegate) {
            this.a = (NavigableSet) bqc.checkNotNull(delegate);
            this.b = Collections.unmodifiableSortedSet(delegate);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E ceiling(@kzb E e) {
            return this.a.ceiling(e);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return f48.unmodifiableIterator(this.a.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            o<E> oVar = this.c;
            if (oVar != null) {
                return oVar;
            }
            o<E> oVar2 = new o<>(this.a.descendingSet());
            this.c = oVar2;
            oVar2.c = this;
            return oVar2;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E floor(@kzb E e) {
            return this.a.floor(e);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(@kzb E toElement, boolean inclusive) {
            return sne.unmodifiableNavigableSet(this.a.headSet(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        @tv1
        public E higher(@kzb E e) {
            return this.a.higher(e);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E lower(@kzb E e) {
            return this.a.lower(e);
        }

        @Override // defpackage.vh6, defpackage.lh6
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet<E> m() {
            return this.b;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(@kzb E fromElement, boolean fromInclusive, @kzb E toElement, boolean toInclusive) {
            return sne.unmodifiableNavigableSet(this.a.subSet(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(@kzb E fromElement, boolean inclusive) {
            return sne.unmodifiableNavigableSet(this.a.tailSet(fromElement, inclusive));
        }
    }

    private sne() {
    }

    public static boolean a(Set<?> s, @tv1 Object object) {
        if (s == object) {
            return true;
        }
        if (object instanceof Set) {
            Set set = (Set) object;
            try {
                return s.size() == set.size() && s.containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static int b(Set<?> s) {
        Iterator<?> it = s.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i2 = ~(~(i2 + (next != null ? next.hashCode() : 0)));
        }
        return i2;
    }

    public static boolean c(Set<?> set, Collection<?> collection) {
        bqc.checkNotNull(collection);
        if (collection instanceof nna) {
            collection = ((nna) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? d(set, collection.iterator()) : f48.removeAll(set.iterator(), collection);
    }

    public static <B> Set<List<B>> cartesianProduct(List<? extends Set<? extends B>> sets) {
        return f.m(sets);
    }

    public static <E> Set<Set<E>> combinations(Set<E> set, final int size) {
        uk7 uk7VarP = lg9.p(set);
        a82.b(size, MediaInformation.KEY_SIZE);
        bqc.checkArgument(size <= uk7VarP.size(), "size (%s) must be <= set.size() (%s)", size, uk7VarP.size());
        if (size == 0) {
            return ml7.of(ml7.of());
        }
        return size == uk7VarP.size() ? ml7.of(uk7VarP.keySet()) : new e(size, uk7VarP);
    }

    @g17
    @i48
    public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> collection) {
        if (collection instanceof EnumSet) {
            return EnumSet.complementOf((EnumSet) collection);
        }
        bqc.checkArgument(!collection.isEmpty(), "collection is empty; use the other version of this method");
        return makeComplementByHand(collection, collection.iterator().next().getDeclaringClass());
    }

    public static boolean d(Set<?> set, Iterator<?> iterator) {
        boolean zRemove = false;
        while (iterator.hasNext()) {
            zRemove |= set.remove(iterator.next());
        }
        return zRemove;
    }

    public static <E> m<E> difference(final Set<E> set1, final Set<?> set2) {
        bqc.checkNotNull(set1, "set1");
        bqc.checkNotNull(set2, "set2");
        return new c(set1, set2);
    }

    public static <E> Set<E> filter(Set<E> unfiltered, rqc<? super E> predicate) {
        if (unfiltered instanceof SortedSet) {
            return filter((SortedSet) unfiltered, (rqc) predicate);
        }
        if (!(unfiltered instanceof i)) {
            return new i((Set) bqc.checkNotNull(unfiltered), (rqc) bqc.checkNotNull(predicate));
        }
        i iVar = (i) unfiltered;
        return new i((Set) iVar.a, vqc.and(iVar.b, predicate));
    }

    @d17(serializable = true)
    public static <E extends Enum<E>> ml7<E> immutableEnumSet(E anElement, E... otherElements) {
        return mk7.j(EnumSet.of((Enum) anElement, (Enum[]) otherElements));
    }

    public static <E> m<E> intersection(final Set<E> set1, final Set<?> set2) {
        bqc.checkNotNull(set1, "set1");
        bqc.checkNotNull(set2, "set2");
        return new b(set1, set2);
    }

    @g17
    @i48
    private static <E extends Enum<E>> EnumSet<E> makeComplementByHand(Collection<E> collection, Class<E> type) {
        EnumSet<E> enumSetAllOf = EnumSet.allOf(type);
        enumSetAllOf.removeAll(collection);
        return enumSetAllOf;
    }

    public static <E> Set<E> newConcurrentHashSet() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @g17
    @i48
    public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
        return new CopyOnWriteArraySet<>();
    }

    public static <E extends Enum<E>> EnumSet<E> newEnumSet(Iterable<E> iterable, Class<E> elementType) {
        EnumSet<E> enumSetNoneOf = EnumSet.noneOf(elementType);
        e48.addAll(enumSetNoneOf, iterable);
        return enumSetNoneOf;
    }

    public static <E> HashSet<E> newHashSet() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> newHashSetWithExpectedSize(int expectedSize) {
        return new HashSet<>(lg9.k(expectedSize));
    }

    public static <E> Set<E> newIdentityHashSet() {
        return Collections.newSetFromMap(lg9.newIdentityHashMap());
    }

    public static <E> LinkedHashSet<E> newLinkedHashSet() {
        return new LinkedHashSet<>();
    }

    public static <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int expectedSize) {
        return new LinkedHashSet<>(lg9.k(expectedSize));
    }

    @Deprecated
    public static <E> Set<E> newSetFromMap(Map<E, Boolean> map) {
        return Collections.newSetFromMap(map);
    }

    public static <E extends Comparable> TreeSet<E> newTreeSet() {
        return new TreeSet<>();
    }

    @d17(serializable = false)
    public static <E> Set<Set<E>> powerSet(Set<E> set) {
        return new l(set);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    public static <K extends Comparable<? super K>> NavigableSet<K> subSet(NavigableSet<K> set, p6d<K> range) {
        if (set.comparator() != null && set.comparator() != wqb.natural() && range.hasLowerBound() && range.hasUpperBound()) {
            bqc.checkArgument(set.comparator().compare(range.lowerEndpoint(), range.upperEndpoint()) <= 0, "set is using a custom comparator which is inconsistent with the natural ordering.");
        }
        if (range.hasLowerBound() && range.hasUpperBound()) {
            Comparable comparableLowerEndpoint = range.lowerEndpoint();
            oa1 oa1VarLowerBoundType = range.lowerBoundType();
            oa1 oa1Var = oa1.CLOSED;
            return set.subSet(comparableLowerEndpoint, oa1VarLowerBoundType == oa1Var, range.upperEndpoint(), range.upperBoundType() == oa1Var);
        }
        if (range.hasLowerBound()) {
            return set.tailSet(range.lowerEndpoint(), range.lowerBoundType() == oa1.CLOSED);
        }
        if (range.hasUpperBound()) {
            return set.headSet(range.upperEndpoint(), range.upperBoundType() == oa1.CLOSED);
        }
        return (NavigableSet) bqc.checkNotNull(set);
    }

    public static <E> m<E> symmetricDifference(final Set<? extends E> set1, final Set<? extends E> set2) {
        bqc.checkNotNull(set1, "set1");
        bqc.checkNotNull(set2, "set2");
        return new d(set1, set2);
    }

    @g17
    @i48
    public static <E> NavigableSet<E> synchronizedNavigableSet(NavigableSet<E> navigableSet) {
        return btf.o(navigableSet);
    }

    @ye7
    public static <E extends Enum<E>> Collector<E, ?, ml7<E>> toImmutableEnumSet() {
        return y72.J();
    }

    public static <E> m<E> union(final Set<? extends E> set1, final Set<? extends E> set2) {
        bqc.checkNotNull(set1, "set1");
        bqc.checkNotNull(set2, "set2");
        return new a(set1, set2);
    }

    public static <E> NavigableSet<E> unmodifiableNavigableSet(NavigableSet<E> set) {
        return ((set instanceof gk7) || (set instanceof o)) ? set : new o(set);
    }

    @SafeVarargs
    public static <B> Set<List<B>> cartesianProduct(Set<? extends B>... sets) {
        return cartesianProduct(Arrays.asList(sets));
    }

    @d17(serializable = true)
    public static <E extends Enum<E>> ml7<E> immutableEnumSet(Iterable<E> elements) {
        if (elements instanceof mk7) {
            return (mk7) elements;
        }
        if (elements instanceof Collection) {
            Collection collection = (Collection) elements;
            return collection.isEmpty() ? ml7.of() : mk7.j(EnumSet.copyOf(collection));
        }
        Iterator<E> it = elements.iterator();
        if (!it.hasNext()) {
            return ml7.of();
        }
        EnumSet enumSetOf = EnumSet.of((Enum) it.next());
        f48.addAll(enumSetOf, it);
        return mk7.j(enumSetOf);
    }

    public static <E> Set<E> newConcurrentHashSet(Iterable<? extends E> elements) {
        Set<E> setNewConcurrentHashSet = newConcurrentHashSet();
        e48.addAll(setNewConcurrentHashSet, elements);
        return setNewConcurrentHashSet;
    }

    @g17
    @i48
    public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet(Iterable<? extends E> elements) {
        return new CopyOnWriteArraySet<>(elements instanceof Collection ? (Collection) elements : dy8.newArrayList(elements));
    }

    public static <E> HashSet<E> newHashSet(E... elements) {
        HashSet<E> hashSetNewHashSetWithExpectedSize = newHashSetWithExpectedSize(elements.length);
        Collections.addAll(hashSetNewHashSetWithExpectedSize, elements);
        return hashSetNewHashSetWithExpectedSize;
    }

    public static <E> LinkedHashSet<E> newLinkedHashSet(Iterable<? extends E> elements) {
        if (elements instanceof Collection) {
            return new LinkedHashSet<>((Collection) elements);
        }
        LinkedHashSet<E> linkedHashSetNewLinkedHashSet = newLinkedHashSet();
        e48.addAll(linkedHashSetNewLinkedHashSet, elements);
        return linkedHashSetNewLinkedHashSet;
    }

    public static <E extends Comparable> TreeSet<E> newTreeSet(Iterable<? extends E> elements) {
        TreeSet<E> treeSetNewTreeSet = newTreeSet();
        e48.addAll(treeSetNewTreeSet, elements);
        return treeSetNewTreeSet;
    }

    public static <E> HashSet<E> newHashSet(Iterable<? extends E> elements) {
        if (elements instanceof Collection) {
            return new HashSet<>((Collection) elements);
        }
        return newHashSet(elements.iterator());
    }

    public static <E> TreeSet<E> newTreeSet(Comparator<? super E> comparator) {
        return new TreeSet<>((Comparator) bqc.checkNotNull(comparator));
    }

    @g17
    @i48
    public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> collection, Class<E> type) {
        bqc.checkNotNull(collection);
        if (collection instanceof EnumSet) {
            return EnumSet.complementOf((EnumSet) collection);
        }
        return makeComplementByHand(collection, type);
    }

    public static <E> HashSet<E> newHashSet(Iterator<? extends E> elements) {
        HashSet<E> hashSetNewHashSet = newHashSet();
        f48.addAll(hashSetNewHashSet, elements);
        return hashSetNewHashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> filter(SortedSet<E> unfiltered, rqc<? super E> predicate) {
        if (unfiltered instanceof i) {
            i iVar = (i) unfiltered;
            return new j((SortedSet) iVar.a, vqc.and(iVar.b, predicate));
        }
        return new j((SortedSet) bqc.checkNotNull(unfiltered), (rqc) bqc.checkNotNull(predicate));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    public static <E> NavigableSet<E> filter(NavigableSet<E> unfiltered, rqc<? super E> predicate) {
        if (unfiltered instanceof i) {
            i iVar = (i) unfiltered;
            return new h((NavigableSet) iVar.a, vqc.and(iVar.b, predicate));
        }
        return new h((NavigableSet) bqc.checkNotNull(unfiltered), (rqc) bqc.checkNotNull(predicate));
    }
}
