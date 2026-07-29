package defpackage;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@i48
@np4
public final class btf {

    public static final class b<K, V> extends k<K, Collection<V>> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<Map.Entry<K, Collection<V>>> f;

        @tv1
        public transient Collection<Collection<V>> m;

        public b(Map<K, Collection<V>> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.k, java.util.Map
        public boolean containsValue(@tv1 Object o) {
            return values().contains(o);
        }

        @Override // btf.k, java.util.Map
        public Set<Map.Entry<K, Collection<V>>> entrySet() {
            Set<Map.Entry<K, Collection<V>>> set;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = new c(b().entrySet(), this.b);
                    }
                    set = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // btf.k, java.util.Map
        public Collection<Collection<V>> values() {
            Collection<Collection<V>> collection;
            synchronized (this.b) {
                try {
                    if (this.m == null) {
                        this.m = new d(b().values(), this.b);
                    }
                    collection = this.m;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // btf.k, java.util.Map
        @tv1
        public Collection<V> get(@tv1 Object key) {
            Collection<V> collectionTypePreservingCollection;
            synchronized (this.b) {
                Collection collection = (Collection) super.get(key);
                collectionTypePreservingCollection = collection == null ? null : btf.typePreservingCollection(collection, this.b);
            }
            return collectionTypePreservingCollection;
        }
    }

    public static final class d<V> extends f<Collection<V>> {
        private static final long serialVersionUID = 0;

        public class a extends png<Collection<V>, Collection<V>> {
            public a(Iterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Collection<V> a(Collection<V> from) {
                return btf.typePreservingCollection(from, d.this.b);
            }
        }

        public d(Collection<Collection<V>> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.f, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Collection<V>> iterator() {
            return new a(super.iterator());
        }
    }

    public static final class e<K, V> extends k<K, V> implements gz0<K, V>, Serializable {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<V> f;

        @tv1
        @zpd
        public transient gz0<V, K> m;

        @Override // btf.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public gz0<K, V> b() {
            return (gz0) super.b();
        }

        @Override // defpackage.gz0
        @tv1
        public V forcePut(@kzb K key, @kzb V value) {
            V vForcePut;
            synchronized (this.b) {
                vForcePut = a().forcePut(key, value);
            }
            return vForcePut;
        }

        @Override // defpackage.gz0
        public gz0<V, K> inverse() {
            gz0<V, K> gz0Var;
            synchronized (this.b) {
                try {
                    if (this.m == null) {
                        this.m = new e(a().inverse(), this.b, this);
                    }
                    gz0Var = this.m;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return gz0Var;
        }

        private e(gz0<K, V> delegate, @tv1 Object mutex, @tv1 gz0<V, K> inverse) {
            super(delegate, mutex);
            this.m = inverse;
        }

        @Override // btf.k, java.util.Map
        public Set<V> values() {
            Set<V> set;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = btf.r(a().values(), this.b);
                    }
                    set = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    @nkh
    public static class f<E> extends p implements Collection<E> {
        private static final long serialVersionUID = 0;

        @Override // java.util.Collection
        public boolean add(E e) {
            boolean zAdd;
            synchronized (this.b) {
                zAdd = c().add(e);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            boolean zAddAll;
            synchronized (this.b) {
                zAddAll = c().addAll(c);
            }
            return zAddAll;
        }

        @Override // btf.p
        /* JADX INFO: renamed from: b */
        public Collection<E> b() {
            return (Collection) super.b();
        }

        @Override // java.util.Collection
        public void clear() {
            synchronized (this.b) {
                c().clear();
            }
        }

        public boolean contains(@tv1 Object o) {
            boolean zContains;
            synchronized (this.b) {
                zContains = c().contains(o);
            }
            return zContains;
        }

        public boolean containsAll(Collection<?> c) {
            boolean zContainsAll;
            synchronized (this.b) {
                zContainsAll = c().containsAll(c);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = c().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator<E> iterator() {
            return c().iterator();
        }

        public boolean remove(@tv1 Object o) {
            boolean zRemove;
            synchronized (this.b) {
                zRemove = c().remove(o);
            }
            return zRemove;
        }

        public boolean removeAll(Collection<?> c) {
            boolean zRemoveAll;
            synchronized (this.b) {
                zRemoveAll = c().removeAll(c);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection<?> c) {
            boolean zRetainAll;
            synchronized (this.b) {
                zRetainAll = c().retainAll(c);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public int size() {
            int size;
            synchronized (this.b) {
                size = c().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.b) {
                array = c().toArray();
            }
            return array;
        }

        private f(Collection<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.b) {
                tArr2 = (T[]) c().toArray(tArr);
            }
            return tArr2;
        }
    }

    public static final class g<E> extends q<E> implements Deque<E> {
        private static final long serialVersionUID = 0;

        public g(Deque<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.Deque
        public void addFirst(E e) {
            synchronized (this.b) {
                b().addFirst(e);
            }
        }

        @Override // java.util.Deque
        public void addLast(E e) {
            synchronized (this.b) {
                b().addLast(e);
            }
        }

        @Override // btf.q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Deque<E> c() {
            return (Deque) super.c();
        }

        @Override // java.util.Deque
        public Iterator<E> descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.b) {
                itDescendingIterator = b().descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // java.util.Deque
        public E getFirst() {
            E first;
            synchronized (this.b) {
                first = b().getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public E getLast() {
            E last;
            synchronized (this.b) {
                last = b().getLast();
            }
            return last;
        }

        @Override // java.util.Deque
        public boolean offerFirst(E e) {
            boolean zOfferFirst;
            synchronized (this.b) {
                zOfferFirst = b().offerFirst(e);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public boolean offerLast(E e) {
            boolean zOfferLast;
            synchronized (this.b) {
                zOfferLast = b().offerLast(e);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        @tv1
        public E peekFirst() {
            E ePeekFirst;
            synchronized (this.b) {
                ePeekFirst = b().peekFirst();
            }
            return ePeekFirst;
        }

        @Override // java.util.Deque
        @tv1
        public E peekLast() {
            E ePeekLast;
            synchronized (this.b) {
                ePeekLast = b().peekLast();
            }
            return ePeekLast;
        }

        @Override // java.util.Deque
        @tv1
        public E pollFirst() {
            E ePollFirst;
            synchronized (this.b) {
                ePollFirst = b().pollFirst();
            }
            return ePollFirst;
        }

        @Override // java.util.Deque
        @tv1
        public E pollLast() {
            E ePollLast;
            synchronized (this.b) {
                ePollLast = b().pollLast();
            }
            return ePollLast;
        }

        @Override // java.util.Deque
        public E pop() {
            E ePop;
            synchronized (this.b) {
                ePop = b().pop();
            }
            return ePop;
        }

        @Override // java.util.Deque
        public void push(E e) {
            synchronized (this.b) {
                b().push(e);
            }
        }

        @Override // java.util.Deque
        public E removeFirst() {
            E eRemoveFirst;
            synchronized (this.b) {
                eRemoveFirst = b().removeFirst();
            }
            return eRemoveFirst;
        }

        @Override // java.util.Deque
        public boolean removeFirstOccurrence(@tv1 Object o) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.b) {
                zRemoveFirstOccurrence = b().removeFirstOccurrence(o);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public E removeLast() {
            E eRemoveLast;
            synchronized (this.b) {
                eRemoveLast = b().removeLast();
            }
            return eRemoveLast;
        }

        @Override // java.util.Deque
        public boolean removeLastOccurrence(@tv1 Object o) {
            boolean zRemoveLastOccurrence;
            synchronized (this.b) {
                zRemoveLastOccurrence = b().removeLastOccurrence(o);
            }
            return zRemoveLastOccurrence;
        }
    }

    @g17
    public static final class h<K, V> extends p implements Map.Entry<K, V> {
        private static final long serialVersionUID = 0;

        public h(Map.Entry<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.p
        public Map.Entry<K, V> b() {
            return (Map.Entry) super.b();
        }

        @Override // java.util.Map.Entry
        public boolean equals(@tv1 Object obj) {
            boolean zEquals;
            synchronized (this.b) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            K key;
            synchronized (this.b) {
                key = b().getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            V value;
            synchronized (this.b) {
                value = b().getValue();
            }
            return value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map.Entry
        public V setValue(V value) {
            V value2;
            synchronized (this.b) {
                value2 = b().setValue(value);
            }
            return value2;
        }
    }

    public static class i<E> extends f<E> implements List<E> {
        private static final long serialVersionUID = 0;

        public i(List<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.List
        public void add(int index, E element) {
            synchronized (this.b) {
                b().add(index, element);
            }
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            boolean zAddAll;
            synchronized (this.b) {
                zAddAll = b().addAll(index, c);
            }
            return zAddAll;
        }

        @Override // btf.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public List<E> c() {
            return (List) super.c();
        }

        @Override // java.util.Collection, java.util.List
        public boolean equals(@tv1 Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = b().equals(o);
            }
            return zEquals;
        }

        @Override // java.util.List
        public E get(int index) {
            E e;
            synchronized (this.b) {
                e = b().get(index);
            }
            return e;
        }

        @Override // java.util.Collection, java.util.List
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public int indexOf(@tv1 Object o) {
            int iIndexOf;
            synchronized (this.b) {
                iIndexOf = b().indexOf(o);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public int lastIndexOf(@tv1 Object o) {
            int iLastIndexOf;
            synchronized (this.b) {
                iLastIndexOf = b().lastIndexOf(o);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return b().listIterator();
        }

        @Override // java.util.List
        public E remove(int index) {
            E eRemove;
            synchronized (this.b) {
                eRemove = b().remove(index);
            }
            return eRemove;
        }

        @Override // java.util.List
        public E set(int index, E element) {
            E e;
            synchronized (this.b) {
                e = b().set(index, element);
            }
            return e;
        }

        @Override // java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            List<E> list;
            synchronized (this.b) {
                list = btf.list(b().subList(fromIndex, toIndex), this.b);
            }
            return list;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int index) {
            return b().listIterator(index);
        }
    }

    public static final class j<K, V> extends l<K, V> implements lw8<K, V> {
        private static final long serialVersionUID = 0;

        public j(lw8<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.l
        public lw8<K, V> b() {
            return (lw8) super.b();
        }

        @Override // btf.l, defpackage.ena
        public List<V> get(K key) {
            List<V> list;
            synchronized (this.b) {
                list = btf.list(c().get((Object) key), this.b);
            }
            return list;
        }

        @Override // btf.l, defpackage.ena
        public List<V> removeAll(@tv1 Object key) {
            List<V> listRemoveAll;
            synchronized (this.b) {
                listRemoveAll = c().removeAll(key);
            }
            return listRemoveAll;
        }

        @Override // btf.l, defpackage.ena
        public List<V> replaceValues(K key, Iterable<? extends V> values) {
            List<V> listReplaceValues;
            synchronized (this.b) {
                listReplaceValues = c().replaceValues((Object) key, (Iterable) values);
            }
            return listReplaceValues;
        }
    }

    public static class k<K, V> extends p implements Map<K, V> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<K> c;

        @tv1
        public transient Collection<V> d;

        @tv1
        public transient Set<Map.Entry<K, V>> e;

        public k(Map<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.p
        public Map<K, V> b() {
            return (Map) super.b();
        }

        @Override // java.util.Map
        public void clear() {
            synchronized (this.b) {
                b().clear();
            }
        }

        @Override // java.util.Map
        public boolean containsKey(@tv1 Object key) {
            boolean zContainsKey;
            synchronized (this.b) {
                zContainsKey = b().containsKey(key);
            }
            return zContainsKey;
        }

        public boolean containsValue(@tv1 Object value) {
            boolean zContainsValue;
            synchronized (this.b) {
                zContainsValue = b().containsValue(value);
            }
            return zContainsValue;
        }

        public Set<Map.Entry<K, V>> entrySet() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.b) {
                try {
                    if (this.e == null) {
                        this.e = btf.r(b().entrySet(), this.b);
                    }
                    set = this.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public boolean equals(@tv1 Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = b().equals(o);
            }
            return zEquals;
        }

        @tv1
        public V get(@tv1 Object key) {
            V v;
            synchronized (this.b) {
                v = b().get(key);
            }
            return v;
        }

        @Override // java.util.Map
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = btf.r(b().keySet(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        @tv1
        public V put(K key, V value) {
            V vPut;
            synchronized (this.b) {
                vPut = b().put(key, value);
            }
            return vPut;
        }

        @Override // java.util.Map
        public void putAll(Map<? extends K, ? extends V> map) {
            synchronized (this.b) {
                b().putAll(map);
            }
        }

        @Override // java.util.Map
        @tv1
        public V remove(@tv1 Object key) {
            V vRemove;
            synchronized (this.b) {
                vRemove = b().remove(key);
            }
            return vRemove;
        }

        @Override // java.util.Map
        public int size() {
            int size;
            synchronized (this.b) {
                size = b().size();
            }
            return size;
        }

        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = btf.collection(b().values(), this.b);
                    }
                    collection = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    public static class p implements Serializable {

        @g17
        @i48
        private static final long serialVersionUID = 0;
        public final Object a;
        public final Object b;

        public p(Object delegate, @tv1 Object mutex) {
            this.a = bqc.checkNotNull(delegate);
            this.b = mutex == null ? this : mutex;
        }

        @g17
        @i48
        private void writeObject(ObjectOutputStream stream) throws IOException {
            synchronized (this.b) {
                stream.defaultWriteObject();
            }
        }

        /* JADX INFO: renamed from: a */
        public Object b() {
            return this.a;
        }

        public String toString() {
            String string;
            synchronized (this.b) {
                string = this.a.toString();
            }
            return string;
        }
    }

    public static class q<E> extends f<E> implements Queue<E> {
        private static final long serialVersionUID = 0;

        public q(Queue<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.f
        public Queue<E> c() {
            return (Queue) super.c();
        }

        @Override // java.util.Queue
        public E element() {
            E eElement;
            synchronized (this.b) {
                eElement = c().element();
            }
            return eElement;
        }

        @Override // java.util.Queue
        public boolean offer(E e) {
            boolean zOffer;
            synchronized (this.b) {
                zOffer = c().offer(e);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        @tv1
        public E peek() {
            E ePeek;
            synchronized (this.b) {
                ePeek = c().peek();
            }
            return ePeek;
        }

        @Override // java.util.Queue
        @tv1
        public E poll() {
            E ePoll;
            synchronized (this.b) {
                ePoll = c().poll();
            }
            return ePoll;
        }

        @Override // java.util.Queue
        public E remove() {
            E eRemove;
            synchronized (this.b) {
                eRemove = c().remove();
            }
            return eRemove;
        }
    }

    public static final class r<E> extends i<E> implements RandomAccess {
        private static final long serialVersionUID = 0;

        public r(List<E> list, @tv1 Object mutex) {
            super(list, mutex);
        }
    }

    public static class s<E> extends f<E> implements Set<E> {
        private static final long serialVersionUID = 0;

        public s(Set<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.f
        public Set<E> c() {
            return (Set) super.c();
        }

        public boolean equals(@tv1 Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = c().equals(o);
            }
            return zEquals;
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = c().hashCode();
            }
            return iHashCode;
        }
    }

    public static class t<K, V> extends l<K, V> implements one<K, V> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<Map.Entry<K, V>> C;

        public t(one<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.l
        public one<K, V> b() {
            return (one) super.b();
        }

        @Override // btf.l, defpackage.ena
        public Set<Map.Entry<K, V>> entries() {
            Set<Map.Entry<K, V>> set;
            synchronized (this.b) {
                try {
                    if (this.C == null) {
                        this.C = btf.r(c().entries(), this.b);
                    }
                    set = this.C;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // btf.l, defpackage.ena
        public Set<V> get(K key) {
            Set<V> setR;
            synchronized (this.b) {
                setR = btf.r(c().get((Object) key), this.b);
            }
            return setR;
        }

        @Override // btf.l, defpackage.ena
        public Set<V> removeAll(@tv1 Object key) {
            Set<V> setRemoveAll;
            synchronized (this.b) {
                setRemoveAll = c().removeAll(key);
            }
            return setRemoveAll;
        }

        @Override // btf.l, defpackage.ena
        public Set<V> replaceValues(K key, Iterable<? extends V> values) {
            Set<V> setReplaceValues;
            synchronized (this.b) {
                setReplaceValues = c().replaceValues((Object) key, (Iterable) values);
            }
            return setReplaceValues;
        }
    }

    public static class u<K, V> extends k<K, V> implements SortedMap<K, V> {
        private static final long serialVersionUID = 0;

        public u(SortedMap<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.k
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SortedMap<K, V> b() {
            return (SortedMap) super.b();
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super K> comparator() {
            Comparator<? super K> comparator;
            synchronized (this.b) {
                comparator = b().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            K kFirstKey;
            synchronized (this.b) {
                kFirstKey = b().firstKey();
            }
            return kFirstKey;
        }

        public SortedMap<K, V> headMap(K toKey) {
            SortedMap<K, V> sortedMapT;
            synchronized (this.b) {
                sortedMapT = btf.t(b().headMap(toKey), this.b);
            }
            return sortedMapT;
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            K kLastKey;
            synchronized (this.b) {
                kLastKey = b().lastKey();
            }
            return kLastKey;
        }

        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            SortedMap<K, V> sortedMapT;
            synchronized (this.b) {
                sortedMapT = btf.t(b().subMap(fromKey, toKey), this.b);
            }
            return sortedMapT;
        }

        public SortedMap<K, V> tailMap(K fromKey) {
            SortedMap<K, V> sortedMapT;
            synchronized (this.b) {
                sortedMapT = btf.t(b().tailMap(fromKey), this.b);
            }
            return sortedMapT;
        }
    }

    public static class v<E> extends s<E> implements SortedSet<E> {
        private static final long serialVersionUID = 0;

        public v(SortedSet<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.SortedSet
        @tv1
        public Comparator<? super E> comparator() {
            Comparator<? super E> comparator;
            synchronized (this.b) {
                comparator = b().comparator();
            }
            return comparator;
        }

        @Override // btf.s
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SortedSet<E> c() {
            return (SortedSet) super.c();
        }

        @Override // java.util.SortedSet
        public E first() {
            E eFirst;
            synchronized (this.b) {
                eFirst = b().first();
            }
            return eFirst;
        }

        public SortedSet<E> headSet(E toElement) {
            SortedSet<E> sortedSet;
            synchronized (this.b) {
                sortedSet = btf.sortedSet(b().headSet(toElement), this.b);
            }
            return sortedSet;
        }

        @Override // java.util.SortedSet
        public E last() {
            E eLast;
            synchronized (this.b) {
                eLast = b().last();
            }
            return eLast;
        }

        public SortedSet<E> subSet(E fromElement, E toElement) {
            SortedSet<E> sortedSet;
            synchronized (this.b) {
                sortedSet = btf.sortedSet(b().subSet(fromElement, toElement), this.b);
            }
            return sortedSet;
        }

        public SortedSet<E> tailSet(E fromElement) {
            SortedSet<E> sortedSet;
            synchronized (this.b) {
                sortedSet = btf.sortedSet(b().tailSet(fromElement), this.b);
            }
            return sortedSet;
        }
    }

    public static final class x<R, C, V> extends p implements lvf<R, C, V> {

        public class a implements bn6<Map<C, V>, Map<C, V>> {
            public a() {
            }

            @Override // defpackage.bn6
            public Map<C, V> apply(Map<C, V> t) {
                return btf.j(t, x.this.b);
            }
        }

        public class b implements bn6<Map<R, V>, Map<R, V>> {
            public b() {
            }

            @Override // defpackage.bn6
            public Map<R, V> apply(Map<R, V> t) {
                return btf.j(t, x.this.b);
            }
        }

        public x(lvf<R, C, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.p
        public lvf<R, C, V> b() {
            return (lvf) super.b();
        }

        @Override // defpackage.lvf
        public Set<lvf.a<R, C, V>> cellSet() {
            Set<lvf.a<R, C, V>> setR;
            synchronized (this.b) {
                setR = btf.r(b().cellSet(), this.b);
            }
            return setR;
        }

        @Override // defpackage.lvf
        public void clear() {
            synchronized (this.b) {
                b().clear();
            }
        }

        @Override // defpackage.lvf
        public Map<R, V> column(@kzb C columnKey) {
            Map<R, V> mapJ;
            synchronized (this.b) {
                mapJ = btf.j(b().column(columnKey), this.b);
            }
            return mapJ;
        }

        @Override // defpackage.lvf
        public Set<C> columnKeySet() {
            Set<C> setR;
            synchronized (this.b) {
                setR = btf.r(b().columnKeySet(), this.b);
            }
            return setR;
        }

        @Override // defpackage.lvf
        public Map<C, Map<R, V>> columnMap() {
            Map<C, Map<R, V>> mapJ;
            synchronized (this.b) {
                mapJ = btf.j(lg9.transformValues(b().columnMap(), new b()), this.b);
            }
            return mapJ;
        }

        @Override // defpackage.lvf
        public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
            boolean zContains;
            synchronized (this.b) {
                zContains = b().contains(rowKey, columnKey);
            }
            return zContains;
        }

        @Override // defpackage.lvf
        public boolean containsColumn(@tv1 Object columnKey) {
            boolean zContainsColumn;
            synchronized (this.b) {
                zContainsColumn = b().containsColumn(columnKey);
            }
            return zContainsColumn;
        }

        @Override // defpackage.lvf
        public boolean containsRow(@tv1 Object rowKey) {
            boolean zContainsRow;
            synchronized (this.b) {
                zContainsRow = b().containsRow(rowKey);
            }
            return zContainsRow;
        }

        @Override // defpackage.lvf
        public boolean containsValue(@tv1 Object value) {
            boolean zContainsValue;
            synchronized (this.b) {
                zContainsValue = b().containsValue(value);
            }
            return zContainsValue;
        }

        @Override // defpackage.lvf
        public boolean equals(@tv1 Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.b) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        @Override // defpackage.lvf
        @tv1
        public V get(@tv1 Object rowKey, @tv1 Object columnKey) {
            V v;
            synchronized (this.b) {
                v = b().get(rowKey, columnKey);
            }
            return v;
        }

        @Override // defpackage.lvf
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // defpackage.lvf
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // defpackage.lvf
        @tv1
        public V put(@kzb R rowKey, @kzb C columnKey, @kzb V value) {
            V vPut;
            synchronized (this.b) {
                vPut = b().put(rowKey, columnKey, value);
            }
            return vPut;
        }

        @Override // defpackage.lvf
        public void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
            synchronized (this.b) {
                b().putAll(table);
            }
        }

        @Override // defpackage.lvf
        @tv1
        public V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
            V vRemove;
            synchronized (this.b) {
                vRemove = b().remove(rowKey, columnKey);
            }
            return vRemove;
        }

        @Override // defpackage.lvf
        public Map<C, V> row(@kzb R rowKey) {
            Map<C, V> mapJ;
            synchronized (this.b) {
                mapJ = btf.j(b().row(rowKey), this.b);
            }
            return mapJ;
        }

        @Override // defpackage.lvf
        public Set<R> rowKeySet() {
            Set<R> setR;
            synchronized (this.b) {
                setR = btf.r(b().rowKeySet(), this.b);
            }
            return setR;
        }

        @Override // defpackage.lvf
        public Map<R, Map<C, V>> rowMap() {
            Map<R, Map<C, V>> mapJ;
            synchronized (this.b) {
                mapJ = btf.j(lg9.transformValues(b().rowMap(), new a()), this.b);
            }
            return mapJ;
        }

        @Override // defpackage.lvf
        public int size() {
            int size;
            synchronized (this.b) {
                size = b().size();
            }
            return size;
        }

        @Override // defpackage.lvf
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.b) {
                collection = btf.collection(b().values(), this.b);
            }
            return collection;
        }
    }

    private btf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Collection<E> collection(Collection<E> collection, @tv1 Object mutex) {
        return new f(collection, mutex);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> gz0<K, V> g(gz0<K, V> gz0Var, @tv1 Object obj) {
        return ((gz0Var instanceof e) || (gz0Var instanceof dk7)) ? gz0Var : new e(gz0Var, obj, null);
    }

    public static <E> Deque<E> h(Deque<E> deque, @tv1 Object mutex) {
        return new g(deque, mutex);
    }

    public static <K, V> lw8<K, V> i(lw8<K, V> multimap, @tv1 Object mutex) {
        return ((multimap instanceof j) || (multimap instanceof kp0)) ? multimap : new j(multimap, mutex);
    }

    @nkh
    public static <K, V> Map<K, V> j(Map<K, V> map, @tv1 Object mutex) {
        return new k(map, mutex);
    }

    public static <K, V> ena<K, V> k(ena<K, V> multimap, @tv1 Object mutex) {
        return ((multimap instanceof l) || (multimap instanceof kp0)) ? multimap : new l(multimap, mutex);
    }

    public static <E> nna<E> l(nna<E> multiset, @tv1 Object mutex) {
        return ((multiset instanceof m) || (multiset instanceof cl7)) ? multiset : new m(multiset, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> List<E> list(List<E> list, @tv1 Object mutex) {
        return list instanceof RandomAccess ? new r(list, mutex) : new i(list, mutex);
    }

    @g17
    public static <K, V> NavigableMap<K, V> m(NavigableMap<K, V> navigableMap) {
        return n(navigableMap, null);
    }

    @g17
    public static <K, V> NavigableMap<K, V> n(NavigableMap<K, V> navigableMap, @tv1 Object mutex) {
        return new n(navigableMap, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @g17
    @tv1
    public static <K, V> Map.Entry<K, V> nullableSynchronizedEntry(@tv1 Map.Entry<K, V> entry, @tv1 Object mutex) {
        if (entry == null) {
            return null;
        }
        return new h(entry, mutex);
    }

    @g17
    public static <E> NavigableSet<E> o(NavigableSet<E> navigableSet) {
        return p(navigableSet, null);
    }

    @g17
    public static <E> NavigableSet<E> p(NavigableSet<E> navigableSet, @tv1 Object mutex) {
        return new o(navigableSet, mutex);
    }

    public static <E> Queue<E> q(Queue<E> queue, @tv1 Object mutex) {
        return queue instanceof q ? queue : new q(queue, mutex);
    }

    @nkh
    public static <E> Set<E> r(Set<E> set, @tv1 Object mutex) {
        return new s(set, mutex);
    }

    public static <K, V> one<K, V> s(one<K, V> multimap, @tv1 Object mutex) {
        return ((multimap instanceof t) || (multimap instanceof kp0)) ? multimap : new t(multimap, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> SortedSet<E> sortedSet(SortedSet<E> set, @tv1 Object mutex) {
        return new v(set, mutex);
    }

    public static <K, V> SortedMap<K, V> t(SortedMap<K, V> sortedMap, @tv1 Object mutex) {
        return new u(sortedMap, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Collection<E> typePreservingCollection(Collection<E> collection, @tv1 Object mutex) {
        if (collection instanceof SortedSet) {
            return sortedSet((SortedSet) collection, mutex);
        }
        if (collection instanceof Set) {
            return r((Set) collection, mutex);
        }
        return collection instanceof List ? list((List) collection, mutex) : collection(collection, mutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> Set<E> typePreservingSet(Set<E> set, @tv1 Object mutex) {
        return set instanceof SortedSet ? sortedSet((SortedSet) set, mutex) : r(set, mutex);
    }

    public static <K, V> d9f<K, V> u(d9f<K, V> multimap, @tv1 Object mutex) {
        return multimap instanceof w ? multimap : new w(multimap, mutex);
    }

    public static <R, C, V> lvf<R, C, V> v(lvf<R, C, V> table, @tv1 Object mutex) {
        return new x(table, mutex);
    }

    public static final class w<K, V> extends t<K, V> implements d9f<K, V> {
        private static final long serialVersionUID = 0;

        public w(d9f<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.t
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public d9f<K, V> c() {
            return (d9f) super.c();
        }

        @Override // defpackage.d9f
        @tv1
        public Comparator<? super V> valueComparator() {
            Comparator<? super V> comparatorValueComparator;
            synchronized (this.b) {
                comparatorValueComparator = c().valueComparator();
            }
            return comparatorValueComparator;
        }

        @Override // btf.t, btf.l, defpackage.ena
        public SortedSet<V> get(K key) {
            SortedSet<V> sortedSet;
            synchronized (this.b) {
                sortedSet = btf.sortedSet(c().get((Object) key), this.b);
            }
            return sortedSet;
        }

        @Override // btf.t, btf.l, defpackage.ena
        public SortedSet<V> removeAll(@tv1 Object key) {
            SortedSet<V> sortedSetRemoveAll;
            synchronized (this.b) {
                sortedSetRemoveAll = c().removeAll(key);
            }
            return sortedSetRemoveAll;
        }

        @Override // btf.t, btf.l, defpackage.ena
        public SortedSet<V> replaceValues(K key, Iterable<? extends V> values) {
            SortedSet<V> sortedSetReplaceValues;
            synchronized (this.b) {
                sortedSetReplaceValues = c().replaceValues((Object) key, (Iterable) values);
            }
            return sortedSetReplaceValues;
        }
    }

    public static final class c<K, V> extends s<Map.Entry<K, Collection<V>>> {
        private static final long serialVersionUID = 0;

        public class a extends png<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>> {

            /* JADX INFO: renamed from: btf$c$a$a, reason: collision with other inner class name */
            public class C0209a extends ug6<K, Collection<V>> {
                public final /* synthetic */ Map.Entry a;
                public final /* synthetic */ a b;

                public C0209a(final a this$1, final Map.Entry val$entry) {
                    this.a = val$entry;
                    this.b = this$1;
                }

                @Override // defpackage.ug6, defpackage.ch6
                /* JADX INFO: renamed from: a */
                public Map.Entry<K, Collection<V>> m() {
                    return this.a;
                }

                @Override // defpackage.ug6, java.util.Map.Entry
                public Collection<V> getValue() {
                    return btf.typePreservingCollection((Collection) this.a.getValue(), c.this.b);
                }
            }

            public a(Iterator backingIterator) {
                super(backingIterator);
            }

            @Override // defpackage.png
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, Collection<V>> a(final Map.Entry<K, Collection<V>> entry) {
                return new C0209a(this, entry);
            }
        }

        public c(Set<Map.Entry<K, Collection<V>>> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            boolean zL;
            synchronized (this.b) {
                zL = lg9.l(c(), o);
            }
            return zL;
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> c) {
            boolean zB;
            synchronized (this.b) {
                zB = p82.b(c(), c);
            }
            return zB;
        }

        @Override // btf.s, java.util.Collection, java.util.Set
        public boolean equals(@tv1 Object o) {
            boolean zA;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zA = sne.a(c(), o);
            }
            return zA;
        }

        @Override // btf.f, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, Collection<V>>> iterator() {
            return new a(super.iterator());
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            boolean zW;
            synchronized (this.b) {
                zW = lg9.w(c(), o);
            }
            return zW;
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            boolean zRemoveAll;
            synchronized (this.b) {
                zRemoveAll = f48.removeAll(c().iterator(), c);
            }
            return zRemoveAll;
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c) {
            boolean zRetainAll;
            synchronized (this.b) {
                zRetainAll = f48.retainAll(c().iterator(), c);
            }
            return zRetainAll;
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public Object[] toArray() {
            Object[] objArrF;
            synchronized (this.b) {
                objArrF = v2b.f(c());
            }
            return objArrF;
        }

        @Override // btf.f, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            T[] tArr2;
            synchronized (this.b) {
                tArr2 = (T[]) v2b.g(c(), tArr);
            }
            return tArr2;
        }
    }

    public static class l<K, V> extends p implements ena<K, V> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<K> c;

        @tv1
        public transient Collection<V> d;

        @tv1
        public transient Collection<Map.Entry<K, V>> e;

        @tv1
        public transient Map<K, Collection<V>> f;

        @tv1
        public transient nna<K> m;

        public l(ena<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // defpackage.ena
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map;
            synchronized (this.b) {
                try {
                    if (this.f == null) {
                        this.f = new b(b().asMap(), this.b);
                    }
                    map = this.f;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return map;
        }

        @Override // btf.p
        public ena<K, V> b() {
            return (ena) super.b();
        }

        @Override // defpackage.ena
        public void clear() {
            synchronized (this.b) {
                b().clear();
            }
        }

        @Override // defpackage.ena
        public boolean containsEntry(@tv1 Object key, @tv1 Object value) {
            boolean zContainsEntry;
            synchronized (this.b) {
                zContainsEntry = b().containsEntry(key, value);
            }
            return zContainsEntry;
        }

        @Override // defpackage.ena
        public boolean containsKey(@tv1 Object key) {
            boolean zContainsKey;
            synchronized (this.b) {
                zContainsKey = b().containsKey(key);
            }
            return zContainsKey;
        }

        @Override // defpackage.ena
        public boolean containsValue(@tv1 Object value) {
            boolean zContainsValue;
            synchronized (this.b) {
                zContainsValue = b().containsValue(value);
            }
            return zContainsValue;
        }

        @Override // defpackage.ena
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection;
            synchronized (this.b) {
                try {
                    if (this.e == null) {
                        this.e = btf.typePreservingCollection(b().entries(), this.b);
                    }
                    collection = this.e;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // defpackage.ena
        public boolean equals(@tv1 Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = b().equals(o);
            }
            return zEquals;
        }

        public Collection<V> get(@kzb K key) {
            Collection<V> collectionTypePreservingCollection;
            synchronized (this.b) {
                collectionTypePreservingCollection = btf.typePreservingCollection(b().get(key), this.b);
            }
            return collectionTypePreservingCollection;
        }

        @Override // defpackage.ena
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // defpackage.ena
        public boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.b) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // defpackage.ena
        public Set<K> keySet() {
            Set<K> set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = btf.typePreservingSet(b().keySet(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // defpackage.ena
        public nna<K> keys() {
            nna<K> nnaVar;
            synchronized (this.b) {
                try {
                    if (this.m == null) {
                        this.m = btf.l(b().keys(), this.b);
                    }
                    nnaVar = this.m;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return nnaVar;
        }

        @Override // defpackage.ena
        public boolean put(@kzb K key, @kzb V value) {
            boolean zPut;
            synchronized (this.b) {
                zPut = b().put(key, value);
            }
            return zPut;
        }

        @Override // defpackage.ena
        public boolean putAll(@kzb K key, Iterable<? extends V> values) {
            boolean zPutAll;
            synchronized (this.b) {
                zPutAll = b().putAll(key, values);
            }
            return zPutAll;
        }

        @Override // defpackage.ena
        public boolean remove(@tv1 Object key, @tv1 Object value) {
            boolean zRemove;
            synchronized (this.b) {
                zRemove = b().remove(key, value);
            }
            return zRemove;
        }

        public Collection<V> removeAll(@tv1 Object key) {
            Collection<V> collectionRemoveAll;
            synchronized (this.b) {
                collectionRemoveAll = b().removeAll(key);
            }
            return collectionRemoveAll;
        }

        public Collection<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
            Collection<V> collectionReplaceValues;
            synchronized (this.b) {
                collectionReplaceValues = b().replaceValues(key, values);
            }
            return collectionReplaceValues;
        }

        @Override // defpackage.ena
        public int size() {
            int size;
            synchronized (this.b) {
                size = b().size();
            }
            return size;
        }

        @Override // defpackage.ena
        public Collection<V> values() {
            Collection<V> collection;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = btf.collection(b().values(), this.b);
                    }
                    collection = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }

        @Override // defpackage.ena
        public boolean putAll(ena<? extends K, ? extends V> multimap) {
            boolean zPutAll;
            synchronized (this.b) {
                zPutAll = b().putAll(multimap);
            }
            return zPutAll;
        }
    }

    public static final class m<E> extends f<E> implements nna<E> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient Set<E> c;

        @tv1
        public transient Set<nna.a<E>> d;

        public m(nna<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // defpackage.nna
        public int add(@kzb E e, int n) {
            int iAdd;
            synchronized (this.b) {
                iAdd = b().add(e, n);
            }
            return iAdd;
        }

        @Override // btf.f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public nna<E> c() {
            return (nna) super.c();
        }

        @Override // defpackage.nna
        public int count(@tv1 Object o) {
            int iCount;
            synchronized (this.b) {
                iCount = b().count(o);
            }
            return iCount;
        }

        @Override // defpackage.nna
        public Set<E> elementSet() {
            Set<E> set;
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        this.c = btf.typePreservingSet(b().elementSet(), this.b);
                    }
                    set = this.c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // defpackage.nna
        public Set<nna.a<E>> entrySet() {
            Set<nna.a<E>> set;
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        this.d = btf.typePreservingSet(b().entrySet(), this.b);
                    }
                    set = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Collection, defpackage.nna
        public boolean equals(@tv1 Object o) {
            boolean zEquals;
            if (o == this) {
                return true;
            }
            synchronized (this.b) {
                zEquals = b().equals(o);
            }
            return zEquals;
        }

        @Override // java.util.Collection, defpackage.nna
        public int hashCode() {
            int iHashCode;
            synchronized (this.b) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // defpackage.nna
        public int remove(@tv1 Object o, int n) {
            int iRemove;
            synchronized (this.b) {
                iRemove = b().remove(o, n);
            }
            return iRemove;
        }

        @Override // defpackage.nna
        public int setCount(@kzb E element, int count) {
            int count2;
            synchronized (this.b) {
                count2 = b().setCount(element, count);
            }
            return count2;
        }

        @Override // defpackage.nna
        public boolean setCount(@kzb E element, int oldCount, int newCount) {
            boolean count;
            synchronized (this.b) {
                count = b().setCount(element, oldCount, newCount);
            }
            return count;
        }
    }

    @g17
    @nkh
    public static final class n<K, V> extends u<K, V> implements NavigableMap<K, V> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient NavigableSet<K> C;

        @tv1
        public transient NavigableSet<K> f;

        @tv1
        public transient NavigableMap<K, V> m;

        public n(NavigableMap<K, V> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> ceilingEntry(K key) {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().ceilingEntry(key), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public K ceilingKey(K key) {
            K kCeilingKey;
            synchronized (this.b) {
                kCeilingKey = c().ceilingKey(key);
            }
            return kCeilingKey;
        }

        @Override // btf.u
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableMap<K, V> b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            synchronized (this.b) {
                try {
                    NavigableSet<K> navigableSet = this.f;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetP = btf.p(c().descendingKeySet(), this.b);
                    this.f = navigableSetP;
                    return navigableSetP;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            synchronized (this.b) {
                try {
                    NavigableMap<K, V> navigableMap = this.m;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    NavigableMap<K, V> navigableMapN = btf.n(c().descendingMap(), this.b);
                    this.m = navigableMapN;
                    return navigableMapN;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> firstEntry() {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().firstEntry(), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> floorEntry(K key) {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().floorEntry(key), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public K floorKey(K key) {
            K kFloorKey;
            synchronized (this.b) {
                kFloorKey = c().floorKey(key);
            }
            return kFloorKey;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
            NavigableMap<K, V> navigableMapN;
            synchronized (this.b) {
                navigableMapN = btf.n(c().headMap(toKey, inclusive), this.b);
            }
            return navigableMapN;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> higherEntry(K key) {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().higherEntry(key), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public K higherKey(K key) {
            K kHigherKey;
            synchronized (this.b) {
                kHigherKey = c().higherKey(key);
            }
            return kHigherKey;
        }

        @Override // btf.k, java.util.Map
        public Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lastEntry() {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().lastEntry(), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> lowerEntry(K key) {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().lowerEntry(key), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public K lowerKey(K key) {
            K kLowerKey;
            synchronized (this.b) {
                kLowerKey = c().lowerKey(key);
            }
            return kLowerKey;
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            synchronized (this.b) {
                try {
                    NavigableSet<K> navigableSet = this.C;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<K> navigableSetP = btf.p(c().navigableKeySet(), this.b);
                    this.C = navigableSetP;
                    return navigableSetP;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollFirstEntry() {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().pollFirstEntry(), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        @tv1
        public Map.Entry<K, V> pollLastEntry() {
            Map.Entry<K, V> entryNullableSynchronizedEntry;
            synchronized (this.b) {
                entryNullableSynchronizedEntry = btf.nullableSynchronizedEntry(c().pollLastEntry(), this.b);
            }
            return entryNullableSynchronizedEntry;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            NavigableMap<K, V> navigableMapN;
            synchronized (this.b) {
                navigableMapN = btf.n(c().subMap(fromKey, fromInclusive, toKey, toInclusive), this.b);
            }
            return navigableMapN;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
            NavigableMap<K, V> navigableMapN;
            synchronized (this.b) {
                navigableMapN = btf.n(c().tailMap(fromKey, inclusive), this.b);
            }
            return navigableMapN;
        }

        @Override // btf.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K toKey) {
            return headMap(toKey, false);
        }

        @Override // btf.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            return subMap(fromKey, true, toKey, false);
        }

        @Override // btf.u, java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K fromKey) {
            return tailMap(fromKey, true);
        }
    }

    @g17
    @nkh
    public static final class o<E> extends v<E> implements NavigableSet<E> {
        private static final long serialVersionUID = 0;

        @tv1
        public transient NavigableSet<E> c;

        public o(NavigableSet<E> delegate, @tv1 Object mutex) {
            super(delegate, mutex);
        }

        @Override // java.util.NavigableSet
        @tv1
        public E ceiling(E e) {
            E eCeiling;
            synchronized (this.b) {
                eCeiling = b().ceiling(e);
            }
            return eCeiling;
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return b().descendingIterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            synchronized (this.b) {
                try {
                    NavigableSet<E> navigableSet = this.c;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    NavigableSet<E> navigableSetP = btf.p(b().descendingSet(), this.b);
                    this.c = navigableSetP;
                    return navigableSetP;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // btf.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public NavigableSet<E> b() {
            return (NavigableSet) super.b();
        }

        @Override // java.util.NavigableSet
        @tv1
        public E floor(E e) {
            E eFloor;
            synchronized (this.b) {
                eFloor = b().floor(e);
            }
            return eFloor;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E toElement, boolean inclusive) {
            NavigableSet<E> navigableSetP;
            synchronized (this.b) {
                navigableSetP = btf.p(b().headSet(toElement, inclusive), this.b);
            }
            return navigableSetP;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E higher(E e) {
            E eHigher;
            synchronized (this.b) {
                eHigher = b().higher(e);
            }
            return eHigher;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E lower(E e) {
            E eLower;
            synchronized (this.b) {
                eLower = b().lower(e);
            }
            return eLower;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollFirst() {
            E ePollFirst;
            synchronized (this.b) {
                ePollFirst = b().pollFirst();
            }
            return ePollFirst;
        }

        @Override // java.util.NavigableSet
        @tv1
        public E pollLast() {
            E ePollLast;
            synchronized (this.b) {
                ePollLast = b().pollLast();
            }
            return ePollLast;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            NavigableSet<E> navigableSetP;
            synchronized (this.b) {
                navigableSetP = btf.p(b().subSet(fromElement, fromInclusive, toElement, toInclusive), this.b);
            }
            return navigableSetP;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            NavigableSet<E> navigableSetP;
            synchronized (this.b) {
                navigableSetP = btf.p(b().tailSet(fromElement, inclusive), this.b);
            }
            return navigableSetP;
        }

        @Override // btf.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E toElement) {
            return headSet(toElement, false);
        }

        @Override // btf.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // btf.v, java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E fromElement, E toElement) {
            return subSet(fromElement, true, toElement, false);
        }
    }
}
