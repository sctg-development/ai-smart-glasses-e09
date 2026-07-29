package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public class wc2<E> extends AbstractSet<E> implements Serializable {

    @nkh
    public static final double f = 0.001d;
    public static final int m = 9;

    @tv1
    public transient Object a;

    @tv1
    public transient int[] b;

    @tv1
    @nkh
    public transient Object[] c;
    public transient int d;
    public transient int e;

    public class a implements Iterator<E> {
        public int a;
        public int b;
        public int c = -1;

        public a() {
            this.a = wc2.this.d;
            this.b = wc2.this.g();
        }

        private void checkForConcurrentModification() {
            if (wc2.this.d != this.a) {
                throw new ConcurrentModificationException();
            }
        }

        public void a() {
            this.a += 32;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b >= 0;
        }

        @Override // java.util.Iterator
        @kzb
        public E next() {
            checkForConcurrentModification();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i = this.b;
            this.c = i;
            E e = (E) wc2.this.element(i);
            this.b = wc2.this.h(this.b);
            return e;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            a82.e(this.c >= 0);
            a();
            wc2 wc2Var = wc2.this;
            wc2Var.remove(wc2Var.element(this.c));
            this.b = wc2.this.c(this.b, this.c);
            this.c = -1;
        }
    }

    public wc2() {
        j(3);
    }

    public static <E> wc2<E> create() {
        return new wc2<>();
    }

    private Set<E> createHashFloodingResistantDelegate(int tableSize) {
        return new LinkedHashSet(tableSize, 1.0f);
    }

    public static <E> wc2<E> createWithExpectedSize(int expectedSize) {
        return new wc2<>(expectedSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public E element(int i) {
        return (E) requireElements()[i];
    }

    private int entry(int i) {
        return requireEntries()[i];
    }

    private int hashTableMask() {
        return (1 << (this.d & 31)) - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        int i = stream.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Invalid size: " + i);
        }
        j(i);
        for (int i2 = 0; i2 < i; i2++) {
            add(stream.readObject());
        }
    }

    private Object[] requireElements() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private int[] requireEntries() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object requireTable() {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    private void resizeMeMaybe(int newSize) {
        int iMin;
        int length = requireEntries().length;
        if (newSize <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        o(iMin);
    }

    @vn1
    private int resizeTable(int oldMask, int newCapacity, int targetHash, int targetEntryIndex) {
        Object objA = xc2.a(newCapacity);
        int i = newCapacity - 1;
        if (targetEntryIndex != 0) {
            xc2.i(objA, targetHash & i, targetEntryIndex + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i2 = 0; i2 <= oldMask; i2++) {
            int iH = xc2.h(objRequireTable, i2);
            while (iH != 0) {
                int i3 = iH - 1;
                int i4 = iArrRequireEntries[i3];
                int iB = xc2.b(i4, oldMask) | i2;
                int i5 = iB & i;
                int iH2 = xc2.h(objA, i5);
                xc2.i(objA, i5, iH);
                iArrRequireEntries[i3] = xc2.d(iB, iH2, i);
                iH = xc2.c(i4, oldMask);
            }
        }
        this.a = objA;
        setHashTableMask(i);
        return i;
    }

    private void setElement(int i, E value) {
        requireElements()[i] = value;
    }

    private void setEntry(int i, int value) {
        requireEntries()[i] = value;
    }

    private void setHashTableMask(int mask) {
        this.d = xc2.d(this.d, 32 - Integer.numberOfLeadingZeros(mask), 31);
    }

    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @vn1
    public boolean add(@kzb E object) {
        if (n()) {
            d();
        }
        Set<E> setF = f();
        if (setF != null) {
            return setF.add(object);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int i = this.e;
        int i2 = i + 1;
        int iD = q57.d(object);
        int iHashTableMask = hashTableMask();
        int i3 = iD & iHashTableMask;
        int iH = xc2.h(requireTable(), i3);
        if (iH != 0) {
            int iB = xc2.b(iD, iHashTableMask);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrRequireEntries[i5];
                if (xc2.b(i6, iHashTableMask) == iB && v3b.equal(object, objArrRequireElements[i5])) {
                    return false;
                }
                int iC = xc2.c(i6, iHashTableMask);
                i4++;
                if (iC != 0) {
                    iH = iC;
                } else {
                    if (i4 >= 9) {
                        return e().add(object);
                    }
                    if (i2 > iHashTableMask) {
                        iHashTableMask = resizeTable(iHashTableMask, xc2.e(iHashTableMask), iD, i);
                    } else {
                        iArrRequireEntries[i5] = xc2.d(i6, i2, iHashTableMask);
                    }
                }
            }
        } else if (i2 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, xc2.e(iHashTableMask), iD, i);
        } else {
            xc2.i(requireTable(), i3, i2);
        }
        resizeMeMaybe(i2);
        k(i, object, iD, iHashTableMask);
        this.e = i2;
        i();
        return true;
    }

    public int c(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove - 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (n()) {
            return;
        }
        i();
        Set<E> setF = f();
        if (setF != null) {
            this.d = y08.constrainToRange(size(), 3, 1073741823);
            setF.clear();
            this.a = null;
            this.e = 0;
            return;
        }
        Arrays.fill(requireElements(), 0, this.e, (Object) null);
        xc2.g(requireTable());
        Arrays.fill(requireEntries(), 0, this.e, 0);
        this.e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@tv1 Object object) {
        if (n()) {
            return false;
        }
        Set<E> setF = f();
        if (setF != null) {
            return setF.contains(object);
        }
        int iD = q57.d(object);
        int iHashTableMask = hashTableMask();
        int iH = xc2.h(requireTable(), iD & iHashTableMask);
        if (iH == 0) {
            return false;
        }
        int iB = xc2.b(iD, iHashTableMask);
        do {
            int i = iH - 1;
            int iEntry = entry(i);
            if (xc2.b(iEntry, iHashTableMask) == iB && v3b.equal(object, element(i))) {
                return true;
            }
            iH = xc2.c(iEntry, iHashTableMask);
        } while (iH != 0);
        return false;
    }

    @vn1
    public int d() {
        bqc.checkState(n(), "Arrays already allocated");
        int i = this.d;
        int iJ = xc2.j(i);
        this.a = xc2.a(iJ);
        setHashTableMask(iJ - 1);
        this.b = new int[i];
        this.c = new Object[i];
        return i;
    }

    @vn1
    public Set<E> e() {
        Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iG = g();
        while (iG >= 0) {
            setCreateHashFloodingResistantDelegate.add(element(iG));
            iG = h(iG);
        }
        this.a = setCreateHashFloodingResistantDelegate;
        this.b = null;
        this.c = null;
        i();
        return setCreateHashFloodingResistantDelegate;
    }

    @tv1
    @nkh
    public Set<E> f() {
        Object obj = this.a;
        if (obj instanceof Set) {
            return (Set) obj;
        }
        return null;
    }

    public int g() {
        return isEmpty() ? -1 : 0;
    }

    public int h(int entryIndex) {
        int i = entryIndex + 1;
        if (i < this.e) {
            return i;
        }
        return -1;
    }

    public void i() {
        this.d += 32;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        Set<E> setF = f();
        return setF != null ? setF.iterator() : new a();
    }

    public void j(int expectedSize) {
        bqc.checkArgument(expectedSize >= 0, "Expected size must be >= 0");
        this.d = y08.constrainToRange(expectedSize, 1, 1073741823);
    }

    public void k(int entryIndex, @kzb E object, int hash, int mask) {
        setEntry(entryIndex, xc2.d(hash, 0, mask));
        setElement(entryIndex, object);
    }

    @nkh
    public boolean l() {
        return f() != null;
    }

    public void m(int dstIndex, int mask) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireElements = requireElements();
        int size = size();
        int i = size - 1;
        if (dstIndex >= i) {
            objArrRequireElements[dstIndex] = null;
            iArrRequireEntries[dstIndex] = 0;
            return;
        }
        Object obj = objArrRequireElements[i];
        objArrRequireElements[dstIndex] = obj;
        objArrRequireElements[i] = null;
        iArrRequireEntries[dstIndex] = iArrRequireEntries[i];
        iArrRequireEntries[i] = 0;
        int iD = q57.d(obj) & mask;
        int iH = xc2.h(objRequireTable, iD);
        if (iH == size) {
            xc2.i(objRequireTable, iD, dstIndex + 1);
            return;
        }
        while (true) {
            int i2 = iH - 1;
            int i3 = iArrRequireEntries[i2];
            int iC = xc2.c(i3, mask);
            if (iC == size) {
                iArrRequireEntries[i2] = xc2.d(i3, dstIndex + 1, mask);
                return;
            }
            iH = iC;
        }
    }

    public boolean n() {
        return this.a == null;
    }

    public void o(int newCapacity) {
        this.b = Arrays.copyOf(requireEntries(), newCapacity);
        this.c = Arrays.copyOf(requireElements(), newCapacity);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @vn1
    public boolean remove(@tv1 Object object) {
        if (n()) {
            return false;
        }
        Set<E> setF = f();
        if (setF != null) {
            return setF.remove(object);
        }
        int iHashTableMask = hashTableMask();
        int iF = xc2.f(object, null, iHashTableMask, requireTable(), requireEntries(), requireElements(), null);
        if (iF == -1) {
            return false;
        }
        m(iF, iHashTableMask);
        this.e--;
        i();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        Set<E> setF = f();
        return setF != null ? setF.size() : this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        if (n()) {
            return new Object[0];
        }
        Set<E> setF = f();
        return setF != null ? setF.toArray() : Arrays.copyOf(requireElements(), this.e);
    }

    public void trimToSize() {
        if (n()) {
            return;
        }
        Set<E> setF = f();
        if (setF != null) {
            Set<E> setCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            setCreateHashFloodingResistantDelegate.addAll(setF);
            this.a = setCreateHashFloodingResistantDelegate;
            return;
        }
        int i = this.e;
        if (i < requireEntries().length) {
            o(i);
        }
        int iJ = xc2.j(i);
        int iHashTableMask = hashTableMask();
        if (iJ < iHashTableMask) {
            resizeTable(iHashTableMask, iJ, 0, 0);
        }
    }

    public static <E> wc2<E> create(Collection<? extends E> collection) {
        wc2<E> wc2VarCreateWithExpectedSize = createWithExpectedSize(collection.size());
        wc2VarCreateWithExpectedSize.addAll(collection);
        return wc2VarCreateWithExpectedSize;
    }

    public wc2(int expectedSize) {
        j(expectedSize);
    }

    @SafeVarargs
    public static <E> wc2<E> create(E... elements) {
        wc2<E> wc2VarCreateWithExpectedSize = createWithExpectedSize(elements.length);
        Collections.addAll(wc2VarCreateWithExpectedSize, elements);
        return wc2VarCreateWithExpectedSize;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    @vn1
    public <T> T[] toArray(T[] tArr) {
        if (n()) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        Set<E> setF = f();
        if (setF != null) {
            return (T[]) setF.toArray(tArr);
        }
        return (T[]) v2b.h(requireElements(), 0, this.e, tArr);
    }
}
