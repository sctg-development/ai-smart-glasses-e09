package defpackage;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class tq1<E> extends AbstractList<List<E>> implements RandomAccess {
    public final transient qk7<List<E>> a;
    public final transient int[] b;

    public class a extends qk7<E> {
        public final /* synthetic */ int d;
        public final /* synthetic */ tq1 e;

        public a(final tq1 this$0, final int val$index) {
            this.d = val$index;
            this.e = this$0;
        }

        @Override // java.util.List
        public E get(int i) {
            bqc.checkElementIndex(i, size());
            return (E) ((List) this.e.a.get(i)).get(this.e.getAxisIndexForProductIndex(this.d, i));
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.e.a.size();
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public tq1(qk7<List<E>> axes) {
        this.a = axes;
        int[] iArr = new int[axes.size() + 1];
        iArr[axes.size()] = 1;
        try {
            for (int size = axes.size() - 1; size >= 0; size--) {
                iArr[size] = cu7.checkedMultiply(iArr[size + 1], axes.get(size).size());
            }
            this.b = iArr;
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException("Cartesian product too large; must have size at most Integer.MAX_VALUE");
        }
    }

    public static <E> List<List<E>> c(List<? extends List<? extends E>> lists) {
        qk7.a aVar = new qk7.a(lists.size());
        Iterator<? extends List<? extends E>> it = lists.iterator();
        while (it.hasNext()) {
            qk7 qk7VarCopyOf = qk7.copyOf((Collection) it.next());
            if (qk7VarCopyOf.isEmpty()) {
                return qk7.of();
            }
            aVar.add(qk7VarCopyOf);
        }
        return new tq1(aVar.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getAxisIndexForProductIndex(int index, int axis) {
        return (index / this.b[axis + 1]) % this.a.get(axis).size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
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

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(@tv1 Object o) {
        if (!(o instanceof List)) {
            return -1;
        }
        List list = (List) o;
        if (list.size() != this.a.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iIndexOf = this.a.get(iNextIndex).indexOf(listIterator.next());
            if (iIndexOf == -1) {
                return -1;
            }
            i += iIndexOf * this.b[iNextIndex + 1];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(@tv1 Object o) {
        if (!(o instanceof List)) {
            return -1;
        }
        List list = (List) o;
        if (list.size() != this.a.size()) {
            return -1;
        }
        ListIterator<E> listIterator = list.listIterator();
        int i = 0;
        while (listIterator.hasNext()) {
            int iNextIndex = listIterator.nextIndex();
            int iLastIndexOf = this.a.get(iNextIndex).lastIndexOf(listIterator.next());
            if (iLastIndexOf == -1) {
                return -1;
            }
            i += iLastIndexOf * this.b[iNextIndex + 1];
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.b[0];
    }

    @Override // java.util.AbstractList, java.util.List
    public qk7<E> get(int index) {
        bqc.checkElementIndex(index, size());
        return new a(this, index);
    }
}
