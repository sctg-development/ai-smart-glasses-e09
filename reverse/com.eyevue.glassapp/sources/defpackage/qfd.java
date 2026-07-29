package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class qfd<R, C, V> extends em7<R, C, V> {

    public final class b extends yn7<lvf.a<R, C, V>> {
        private b() {
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            if (!(object instanceof lvf.a)) {
                return false;
            }
            lvf.a aVar = (lvf.a) object;
            Object obj = qfd.this.get(aVar.getRowKey(), aVar.getColumnKey());
            return obj != null && obj.equals(aVar.getValue());
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return false;
        }

        @Override // defpackage.yn7
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public lvf.a<R, C, V> get(int index) {
            return qfd.this.getCell(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return qfd.this.size();
        }

        @Override // defpackage.yn7, defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class c extends qk7<V> {
        private c() {
        }

        @Override // java.util.List
        public V get(int i) {
            return (V) qfd.this.getValue(i);
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return qfd.this.size();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    private static <R, C, V> qfd<R, C, V> forCellsInternal(Iterable<lvf.a<R, C, V>> cells, @tv1 Comparator<? super R> rowComparator, @tv1 Comparator<? super C> columnComparator) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        qk7 qk7VarCopyOf = qk7.copyOf(cells);
        for (lvf.a<R, C, V> aVar : cells) {
            linkedHashSet.add(aVar.getRowKey());
            linkedHashSet2.add(aVar.getColumnKey());
        }
        return n(qk7VarCopyOf, rowComparator == null ? ml7.copyOf((Collection) linkedHashSet) : ml7.copyOf((Collection) qk7.sortedCopyOf(rowComparator, linkedHashSet)), columnComparator == null ? ml7.copyOf((Collection) linkedHashSet2) : ml7.copyOf((Collection) qk7.sortedCopyOf(columnComparator, linkedHashSet2)));
    }

    public static <R, C, V> qfd<R, C, V> l(Iterable<lvf.a<R, C, V>> cells) {
        return forCellsInternal(cells, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$forCells$0(Comparator comparator, Comparator comparator2, lvf.a aVar, lvf.a aVar2) {
        int iCompare = comparator == null ? 0 : comparator.compare(aVar.getRowKey(), aVar2.getRowKey());
        if (iCompare != 0) {
            return iCompare;
        }
        if (comparator2 == null) {
            return 0;
        }
        return comparator2.compare(aVar.getColumnKey(), aVar2.getColumnKey());
    }

    public static <R, C, V> qfd<R, C, V> m(List<lvf.a<R, C, V>> cells, @tv1 final Comparator<? super R> rowComparator, @tv1 final Comparator<? super C> columnComparator) {
        bqc.checkNotNull(cells);
        if (rowComparator != null || columnComparator != null) {
            Collections.sort(cells, new Comparator() { // from class: pfd
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return qfd.lambda$forCells$0(rowComparator, columnComparator, (lvf.a) obj, (lvf.a) obj2);
                }
            });
        }
        return forCellsInternal(cells, rowComparator, columnComparator);
    }

    public static <R, C, V> qfd<R, C, V> n(qk7<lvf.a<R, C, V>> cellList, ml7<R> rowSpace, ml7<C> columnSpace) {
        return ((long) cellList.size()) > (((long) rowSpace.size()) * ((long) columnSpace.size())) / 2 ? new bz3(cellList, rowSpace, columnSpace) : new yaf(cellList, rowSpace, columnSpace);
    }

    public abstract lvf.a<R, C, V> getCell(int iterationIndex);

    public abstract V getValue(int iterationIndex);

    @Override // defpackage.em7, defpackage.k5
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ml7<lvf.a<R, C, V>> b() {
        return isEmpty() ? ml7.of() : new b();
    }

    @Override // defpackage.em7, defpackage.k5
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final gk7<V> c() {
        return isEmpty() ? qk7.of() : new c();
    }

    public final void k(R rowKey, C columnKey, @tv1 V existingValue, V newValue) {
        bqc.checkArgument(existingValue == null, "Duplicate key: (row=%s, column=%s), values: [%s, %s].", rowKey, columnKey, newValue, existingValue);
    }

    @Override // defpackage.em7
    @g17
    @i48
    public abstract Object writeReplace();
}
