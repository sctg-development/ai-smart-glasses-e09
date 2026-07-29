package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public class fef<R, C, V> extends k5<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;

    @i17
    public final Map<R, Map<C, V>> c;

    @i17
    public final qqf<? extends Map<C, V>> d;

    @tv1
    @jm8
    public transient Set<C> e;

    @tv1
    @jm8
    public transient Map<R, Map<C, V>> f;

    @tv1
    @jm8
    public transient fef<R, C, V>.f m;

    public class b implements Iterator<lvf.a<R, C, V>> {
        public final Iterator<Map.Entry<R, Map<C, V>>> a;

        @tv1
        public Map.Entry<R, Map<C, V>> b;
        public Iterator<Map.Entry<C, V>> c;

        private b() {
            this.a = fef.this.c.entrySet().iterator();
            this.c = f48.f();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a.hasNext() || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.c.remove();
            Map.Entry<R, Map<C, V>> entry = this.b;
            Objects.requireNonNull(entry);
            if (entry.getValue().isEmpty()) {
                this.a.remove();
                this.b = null;
            }
        }

        @Override // java.util.Iterator
        public lvf.a<R, C, V> next() {
            if (!this.c.hasNext()) {
                Map.Entry<R, Map<C, V>> next = this.a.next();
                this.b = next;
                this.c = next.getValue().entrySet().iterator();
            }
            Objects.requireNonNull(this.b);
            Map.Entry<C, V> next2 = this.c.next();
            return owf.immutableCell(this.b.getKey(), next2.getKey(), next2.getValue());
        }
    }

    public class c extends lg9.r0<R, V> {
        public final C d;

        public class a extends sne.k<Map.Entry<R, V>> {
            private a() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                c.this.b(vqc.alwaysTrue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object o) {
                if (!(o instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) o;
                return fef.this.containsMapping(entry.getKey(), c.this.d, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                c cVar = c.this;
                return !fef.this.containsColumn(cVar.d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return fef.this.removeMapping(entry.getKey(), c.this.d, entry.getValue());
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c) {
                return c.this.b(vqc.not(vqc.in(c)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                Iterator<Map<C, V>> it = fef.this.c.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().containsKey(c.this.d)) {
                        i++;
                    }
                }
                return i;
            }
        }

        public class b extends d2<Map.Entry<R, V>> {
            public final Iterator<Map.Entry<R, Map<C, V>>> c;

            public class a extends y2<R, V> {
                public final /* synthetic */ Map.Entry a;
                public final /* synthetic */ b b;

                public a(final b this$2, final Map.Entry val$entry) {
                    this.a = val$entry;
                    this.b = this$2;
                }

                @Override // defpackage.y2, java.util.Map.Entry
                public R getKey() {
                    return (R) this.a.getKey();
                }

                @Override // defpackage.y2, java.util.Map.Entry
                public V getValue() {
                    return (V) ((Map) this.a.getValue()).get(c.this.d);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.y2, java.util.Map.Entry
                public V setValue(V v) {
                    return (V) w1b.a(((Map) this.a.getValue()).put(c.this.d, bqc.checkNotNull(v)));
                }
            }

            private b() {
                this.c = fef.this.c.entrySet().iterator();
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<R, V> computeNext() {
                while (this.c.hasNext()) {
                    Map.Entry<R, Map<C, V>> next = this.c.next();
                    if (next.getValue().containsKey(c.this.d)) {
                        return new a(this, next);
                    }
                }
                return a();
            }
        }

        /* JADX INFO: renamed from: fef$c$c, reason: collision with other inner class name */
        public class C0358c extends lg9.b0<R, V> {
            public C0358c() {
                super(c.this);
            }

            @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object obj) {
                c cVar = c.this;
                return fef.this.contains(obj, cVar.d);
            }

            @Override // lg9.b0, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object obj) {
                c cVar = c.this;
                return fef.this.remove(obj, cVar.d) != null;
            }

            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(final Collection<?> c) {
                return c.this.b(lg9.t(vqc.not(vqc.in(c))));
            }
        }

        public class d extends lg9.q0<R, V> {
            public d() {
                super(c.this);
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tv1 Object obj) {
                return obj != null && c.this.b(lg9.I(vqc.equalTo(obj)));
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(final Collection<?> c) {
                return c.this.b(lg9.I(vqc.in(c)));
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(final Collection<?> c) {
                return c.this.b(lg9.I(vqc.not(vqc.in(c))));
            }
        }

        public c(C c) {
            this.d = (C) bqc.checkNotNull(c);
        }

        @Override // lg9.r0
        public Collection<V> a() {
            return new d();
        }

        @vn1
        public boolean b(rqc<? super Map.Entry<R, V>> predicate) {
            Iterator<Map.Entry<R, Map<C, V>>> it = fef.this.c.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v = value.get(this.d);
                if (v != null && predicate.apply(lg9.immutableEntry(next.getKey(), v))) {
                    value.remove(this.d);
                    if (value.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return fef.this.contains(key, this.d);
        }

        @Override // lg9.r0
        public Set<Map.Entry<R, V>> createEntrySet() {
            return new a();
        }

        @Override // lg9.r0
        public Set<R> createKeySet() {
            return new C0358c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object obj) {
            return (V) fef.this.get(obj, this.d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V put(R r, V v) {
            return (V) fef.this.put(r, this.d, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object obj) {
            return (V) fef.this.remove(obj, this.d);
        }
    }

    public class d extends d2<C> {
        public final Map<C, V> c;
        public final Iterator<Map<C, V>> d;
        public Iterator<Map.Entry<C, V>> e;

        private d() {
            this.c = fef.this.d.get();
            this.d = fef.this.c.values().iterator();
            this.e = f48.d();
        }

        @Override // defpackage.d2
        @tv1
        public C computeNext() {
            while (true) {
                if (this.e.hasNext()) {
                    Map.Entry<C, V> next = this.e.next();
                    if (!this.c.containsKey(next.getKey())) {
                        this.c.put(next.getKey(), next.getValue());
                        return next.getKey();
                    }
                } else {
                    if (!this.d.hasNext()) {
                        return a();
                    }
                    this.e = this.d.next().entrySet().iterator();
                }
            }
        }
    }

    public class e extends fef<R, C, V>.i<C> {
        private e() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object obj) {
            return fef.this.containsColumn(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return fef.this.h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object obj) {
            boolean z = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = fef.this.c.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            bqc.checkNotNull(c);
            Iterator<Map<C, V>> it = fef.this.c.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (f48.removeAll(next.keySet().iterator(), c)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> c) {
            bqc.checkNotNull(c);
            Iterator<Map<C, V>> it = fef.this.c.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(c)) {
                    if (next.isEmpty()) {
                        it.remove();
                    }
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return f48.size(iterator());
        }
    }

    public class f extends lg9.r0<C, Map<R, V>> {

        public final class a extends fef<R, C, V>.i<Map.Entry<C, Map<R, V>>> {

            /* JADX INFO: renamed from: fef$f$a$a, reason: collision with other inner class name */
            public class C0359a implements bn6<C, Map<R, V>> {
                public C0359a() {
                }

                @Override // defpackage.bn6
                public Map<R, V> apply(C columnKey) {
                    return fef.this.column(columnKey);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!fef.this.containsColumn(entry.getKey())) {
                    return false;
                }
                Map<R, V> map = f.this.get(entry.getKey());
                Objects.requireNonNull(map);
                return map.equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                return lg9.i(fef.this.columnKeySet(), new C0359a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object obj) {
                if (!contains(obj) || !(obj instanceof Map.Entry)) {
                    return false;
                }
                fef.this.removeColumn(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // sne.k, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> c) {
                bqc.checkNotNull(c);
                return sne.d(this, c.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // sne.k, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> c) {
                bqc.checkNotNull(c);
                boolean z = false;
                for (Object obj : dy8.newArrayList(fef.this.columnKeySet().iterator())) {
                    if (!c.contains(lg9.immutableEntry(obj, fef.this.column(obj)))) {
                        fef.this.removeColumn(obj);
                        z = true;
                    }
                }
                return z;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return fef.this.columnKeySet().size();
            }
        }

        public class b extends lg9.q0<C, Map<R, V>> {
            public b() {
                super(f.this);
            }

            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean remove(@tv1 Object obj) {
                for (Map.Entry<C, Map<R, V>> entry : f.this.entrySet()) {
                    if (entry.getValue().equals(obj)) {
                        fef.this.removeColumn(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> c) {
                bqc.checkNotNull(c);
                boolean z = false;
                for (Object obj : dy8.newArrayList(fef.this.columnKeySet().iterator())) {
                    if (c.contains(fef.this.column(obj))) {
                        fef.this.removeColumn(obj);
                        z = true;
                    }
                }
                return z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // lg9.q0, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> c) {
                bqc.checkNotNull(c);
                boolean z = false;
                for (Object obj : dy8.newArrayList(fef.this.columnKeySet().iterator())) {
                    if (!c.contains(fef.this.column(obj))) {
                        fef.this.removeColumn(obj);
                        z = true;
                    }
                }
                return z;
            }
        }

        private f() {
        }

        @Override // lg9.r0
        public Collection<Map<R, V>> a() {
            return new b();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return fef.this.containsColumn(key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<C, Map<R, V>>> createEntrySet() {
            return new a();
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public Set<C> keySet() {
            return fef.this.columnKeySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Map<R, V> get(@tv1 Object key) {
            if (!fef.this.containsColumn(key)) {
                return null;
            }
            fef fefVar = fef.this;
            Objects.requireNonNull(key);
            return fefVar.column(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Map<R, V> remove(@tv1 Object key) {
            if (fef.this.containsColumn(key)) {
                return fef.this.removeColumn(key);
            }
            return null;
        }
    }

    public class g extends lg9.a0<C, V> {
        public final R a;

        @tv1
        public Map<C, V> b;

        public class a implements Iterator<Map.Entry<C, V>> {
            public final /* synthetic */ Iterator a;
            public final /* synthetic */ g b;

            public a(final g this$1, final Iterator val$iterator) {
                this.a = val$iterator;
                this.b = this$1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
                this.b.c();
            }

            @Override // java.util.Iterator
            public Map.Entry<C, V> next() {
                return this.b.e((Map.Entry) this.a.next());
            }
        }

        public class b extends ug6<C, V> {
            public final /* synthetic */ Map.Entry a;
            public final /* synthetic */ g b;

            public b(final g this$1, final Map.Entry val$entry) {
                this.a = val$entry;
                this.b = this$1;
            }

            @Override // defpackage.ug6, defpackage.ch6
            /* JADX INFO: renamed from: a */
            public Map.Entry<C, V> m() {
                return this.a;
            }

            @Override // defpackage.ug6, java.util.Map.Entry
            public boolean equals(@tv1 Object object) {
                return b(object);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ug6, java.util.Map.Entry
            public V setValue(V v) {
                return (V) super.setValue(bqc.checkNotNull(v));
            }
        }

        public g(R r) {
            this.a = (R) bqc.checkNotNull(r);
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<C, V>> a() {
            d();
            Map<C, V> map = this.b;
            return map == null ? f48.f() : new a(this, map.entrySet().iterator());
        }

        @tv1
        public Map<C, V> b() {
            return fef.this.c.get(this.a);
        }

        public void c() {
            d();
            Map<C, V> map = this.b;
            if (map == null || !map.isEmpty()) {
                return;
            }
            fef.this.c.remove(this.a);
            this.b = null;
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            d();
            Map<C, V> map = this.b;
            if (map != null) {
                map.clear();
            }
            c();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            Map<C, V> map;
            d();
            return (key == null || (map = this.b) == null || !lg9.x(map, key)) ? false : true;
        }

        public final void d() {
            Map<C, V> map = this.b;
            if (map == null || (map.isEmpty() && fef.this.c.containsKey(this.a))) {
                this.b = b();
            }
        }

        public Map.Entry<C, V> e(final Map.Entry<C, V> entry) {
            return new b(this, entry);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object obj) {
            Map<C, V> map;
            d();
            if (obj == null || (map = this.b) == null) {
                return null;
            }
            return (V) lg9.y(map, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V put(C c, V v) {
            bqc.checkNotNull(c);
            bqc.checkNotNull(v);
            Map<C, V> map = this.b;
            return (map == null || map.isEmpty()) ? (V) fef.this.put(this.a, c, v) : this.b.put(c, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object obj) {
            d();
            Map<C, V> map = this.b;
            if (map == null) {
                return null;
            }
            V v = (V) lg9.z(map, obj);
            c();
            return v;
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            d();
            Map<C, V> map = this.b;
            if (map == null) {
                return 0;
            }
            return map.size();
        }
    }

    public class h extends lg9.r0<R, Map<C, V>> {

        public final class a extends fef<R, C, V>.i<Map.Entry<R, Map<C, V>>> {

            /* JADX INFO: renamed from: fef$h$a$a, reason: collision with other inner class name */
            public class C0360a implements bn6<R, Map<C, V>> {
                public C0360a() {
                }

                @Override // defpackage.bn6
                public Map<C, V> apply(R rowKey) {
                    return fef.this.row(rowKey);
                }
            }

            private a() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(@tv1 Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && p82.d(fef.this.c.entrySet(), entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return lg9.i(fef.this.c.keySet(), new C0360a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(@tv1 Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && fef.this.c.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return fef.this.c.size();
            }
        }

        public h() {
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return fef.this.containsRow(key);
        }

        @Override // lg9.r0
        public Set<Map.Entry<R, Map<C, V>>> createEntrySet() {
            return new a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Map<C, V> get(@tv1 Object key) {
            if (!fef.this.containsRow(key)) {
                return null;
            }
            fef fefVar = fef.this;
            Objects.requireNonNull(key);
            return fefVar.row(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public Map<C, V> remove(@tv1 Object key) {
            if (key == null) {
                return null;
            }
            return fef.this.c.remove(key);
        }
    }

    public abstract class i<T> extends sne.k<T> {
        private i() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            fef.this.c.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return fef.this.c.isEmpty();
        }
    }

    public fef(Map<R, Map<C, V>> backingMap, qqf<? extends Map<C, V>> factory) {
        this.c = backingMap;
        this.d = factory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean containsMapping(@tv1 Object rowKey, @tv1 Object columnKey, @tv1 Object value) {
        return value != null && value.equals(get(rowKey, columnKey));
    }

    private Map<C, V> getOrCreate(R rowKey) {
        Map<C, V> map = this.c.get(rowKey);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = this.d.get();
        this.c.put(rowKey, map2);
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @vn1
    public Map<R, V> removeColumn(@tv1 Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V vRemove = next.getValue().remove(obj);
            if (vRemove != null) {
                linkedHashMap.put(next.getKey(), vRemove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean removeMapping(@tv1 Object rowKey, @tv1 Object columnKey, @tv1 Object value) {
        if (!containsMapping(rowKey, columnKey, value)) {
            return false;
        }
        remove(rowKey, columnKey);
        return true;
    }

    @Override // defpackage.k5
    public Iterator<lvf.a<R, C, V>> a() {
        return new b();
    }

    @Override // defpackage.k5, defpackage.lvf
    public Set<lvf.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // defpackage.k5, defpackage.lvf
    public void clear() {
        this.c.clear();
    }

    @Override // defpackage.lvf
    public Map<R, V> column(C columnKey) {
        return new c(columnKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public Set<C> columnKeySet() {
        Set<C> set = this.e;
        if (set != null) {
            return set;
        }
        e eVar = new e();
        this.e = eVar;
        return eVar;
    }

    @Override // defpackage.lvf
    public Map<C, Map<R, V>> columnMap() {
        fef<R, C, V>.f fVar = this.m;
        if (fVar != null) {
            return fVar;
        }
        fef<R, C, V>.f fVar2 = new f();
        this.m = fVar2;
        return fVar2;
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        return (rowKey == null || columnKey == null || !super.contains(rowKey, columnKey)) ? false : true;
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsColumn(@tv1 Object columnKey) {
        if (columnKey == null) {
            return false;
        }
        Iterator<Map<C, V>> it = this.c.values().iterator();
        while (it.hasNext()) {
            if (lg9.x(it.next(), columnKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsRow(@tv1 Object rowKey) {
        return rowKey != null && lg9.x(this.c, rowKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsValue(@tv1 Object value) {
        return value != null && super.containsValue(value);
    }

    @Override // defpackage.k5, defpackage.lvf
    @tv1
    public V get(@tv1 Object obj, @tv1 Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.get(obj, obj2);
    }

    public Iterator<C> h() {
        return new d();
    }

    public Map<R, Map<C, V>> i() {
        return new h();
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // defpackage.k5, defpackage.lvf
    @vn1
    @tv1
    public V put(R rowKey, C columnKey, V value) {
        bqc.checkNotNull(rowKey);
        bqc.checkNotNull(columnKey);
        bqc.checkNotNull(value);
        return getOrCreate(rowKey).put(columnKey, value);
    }

    @Override // defpackage.k5, defpackage.lvf
    @vn1
    @tv1
    public V remove(@tv1 Object obj, @tv1 Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) lg9.y(this.c, obj)) == null) {
            return null;
        }
        V v = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.c.remove(obj);
        }
        return v;
    }

    @Override // defpackage.lvf
    public Map<C, V> row(R rowKey) {
        return new g(rowKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    @Override // defpackage.lvf
    public Map<R, Map<C, V>> rowMap() {
        Map<R, Map<C, V>> map = this.f;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> mapI = i();
        this.f = mapI;
        return mapI;
    }

    @Override // defpackage.lvf
    public int size() {
        Iterator<Map<C, V>> it = this.c.values().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().size();
        }
        return size;
    }

    @Override // defpackage.k5, defpackage.lvf
    public Collection<V> values() {
        return super.values();
    }
}
