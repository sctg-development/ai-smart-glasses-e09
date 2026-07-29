package defpackage;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public class def<R, C, V> extends fef<R, C, V> implements ztd<R, C, V> {
    private static final long serialVersionUID = 0;

    public class b extends fef<R, C, V>.h implements SortedMap<R, Map<C, V>> {
        private b() {
            super();
        }

        @Override // lg9.r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SortedSet<R> createKeySet() {
            return new lg9.g0(this);
        }

        @Override // java.util.SortedMap
        @tv1
        public Comparator<? super R> comparator() {
            return def.this.sortedBackingMap().comparator();
        }

        @Override // java.util.SortedMap
        public R firstKey() {
            return (R) def.this.sortedBackingMap().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> headMap(R toKey) {
            bqc.checkNotNull(toKey);
            return new def(def.this.sortedBackingMap().headMap(toKey), def.this.d).rowMap();
        }

        @Override // java.util.SortedMap
        public R lastKey() {
            return (R) def.this.sortedBackingMap().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> subMap(R fromKey, R toKey) {
            bqc.checkNotNull(fromKey);
            bqc.checkNotNull(toKey);
            return new def(def.this.sortedBackingMap().subMap(fromKey, toKey), def.this.d).rowMap();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> tailMap(R fromKey) {
            bqc.checkNotNull(fromKey);
            return new def(def.this.sortedBackingMap().tailMap(fromKey), def.this.d).rowMap();
        }

        @Override // lg9.r0, java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public SortedSet<R> keySet() {
            return (SortedSet) super.keySet();
        }
    }

    public def(SortedMap<R, Map<C, V>> backingMap, qqf<? extends Map<C, V>> factory) {
        super(backingMap, factory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SortedMap<R, Map<C, V>> sortedBackingMap() {
        return (SortedMap) this.c;
    }

    @Override // defpackage.fef
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public SortedMap<R, Map<C, V>> i() {
        return new b();
    }

    @Override // defpackage.fef, defpackage.k5, defpackage.lvf
    public SortedSet<R> rowKeySet() {
        return (SortedSet) rowMap().keySet();
    }

    @Override // defpackage.fef, defpackage.lvf
    public SortedMap<R, Map<C, V>> rowMap() {
        return (SortedMap) super.rowMap();
    }
}
