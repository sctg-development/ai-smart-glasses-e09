package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public class zc2<E> extends wc2<E> {
    public static final int M = -2;

    @tv1
    public transient int[] C;

    @tv1
    public transient int[] F;
    public transient int H;
    public transient int L;

    public zc2() {
    }

    public static <E> zc2<E> create() {
        return new zc2<>();
    }

    public static <E> zc2<E> createWithExpectedSize(int expectedSize) {
        return new zc2<>(expectedSize);
    }

    private int getPredecessor(int entry) {
        return requirePredecessors()[entry] - 1;
    }

    private int[] requirePredecessors() {
        int[] iArr = this.C;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private int[] requireSuccessors() {
        int[] iArr = this.F;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private void setPredecessor(int entry, int pred) {
        requirePredecessors()[entry] = pred + 1;
    }

    private void setSucceeds(int pred, int succ) {
        if (pred == -2) {
            this.H = succ;
        } else {
            setSuccessor(pred, succ);
        }
        if (succ == -2) {
            this.L = pred;
        } else {
            setPredecessor(succ, pred);
        }
    }

    private void setSuccessor(int entry, int succ) {
        requireSuccessors()[entry] = succ + 1;
    }

    @Override // defpackage.wc2
    public int c(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // defpackage.wc2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        if (n()) {
            return;
        }
        this.H = -2;
        this.L = -2;
        int[] iArr = this.C;
        if (iArr != null && this.F != null) {
            Arrays.fill(iArr, 0, size(), 0);
            Arrays.fill(this.F, 0, size(), 0);
        }
        super.clear();
    }

    @Override // defpackage.wc2
    public int d() {
        int iD = super.d();
        this.C = new int[iD];
        this.F = new int[iD];
        return iD;
    }

    @Override // defpackage.wc2
    @vn1
    public Set<E> e() {
        Set<E> setE = super.e();
        this.C = null;
        this.F = null;
        return setE;
    }

    @Override // defpackage.wc2
    public int g() {
        return this.H;
    }

    @Override // defpackage.wc2
    public int h(int entry) {
        return requireSuccessors()[entry] - 1;
    }

    @Override // defpackage.wc2
    public void j(int expectedSize) {
        super.j(expectedSize);
        this.H = -2;
        this.L = -2;
    }

    @Override // defpackage.wc2
    public void k(int entryIndex, @kzb E object, int hash, int mask) {
        super.k(entryIndex, object, hash, mask);
        setSucceeds(this.L, entryIndex);
        setSucceeds(entryIndex, -2);
    }

    @Override // defpackage.wc2
    public void m(int dstIndex, int mask) {
        int size = size() - 1;
        super.m(dstIndex, mask);
        setSucceeds(getPredecessor(dstIndex), h(dstIndex));
        if (dstIndex < size) {
            setSucceeds(getPredecessor(size), dstIndex);
            setSucceeds(dstIndex, h(size));
        }
        requirePredecessors()[size] = 0;
        requireSuccessors()[size] = 0;
    }

    @Override // defpackage.wc2
    public void o(int newCapacity) {
        super.o(newCapacity);
        this.C = Arrays.copyOf(requirePredecessors(), newCapacity);
        this.F = Arrays.copyOf(requireSuccessors(), newCapacity);
    }

    @Override // defpackage.wc2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return v2b.f(this);
    }

    public zc2(int expectedSize) {
        super(expectedSize);
    }

    public static <E> zc2<E> create(Collection<? extends E> collection) {
        zc2<E> zc2VarCreateWithExpectedSize = createWithExpectedSize(collection.size());
        zc2VarCreateWithExpectedSize.addAll(collection);
        return zc2VarCreateWithExpectedSize;
    }

    @Override // defpackage.wc2, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) v2b.g(this, tArr);
    }

    @SafeVarargs
    public static <E> zc2<E> create(E... elements) {
        zc2<E> zc2VarCreateWithExpectedSize = createWithExpectedSize(elements.length);
        Collections.addAll(zc2VarCreateWithExpectedSize, elements);
        return zc2VarCreateWithExpectedSize;
    }
}
