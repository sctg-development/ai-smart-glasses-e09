package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class x2b<K> extends w2b<K> {
    public static final int r = -2;

    @nkh
    public transient long[] o;
    public transient int p;
    public transient int q;

    public x2b() {
        this(3);
    }

    private int getPredecessor(int entry) {
        return (int) (this.o[entry] >>> 32);
    }

    private int getSuccessor(int entry) {
        return (int) this.o[entry];
    }

    public static <K> x2b<K> r() {
        return new x2b<>();
    }

    public static <K> x2b<K> s(int expectedSize) {
        return new x2b<>(expectedSize);
    }

    private void setPredecessor(int entry, int pred) {
        long[] jArr = this.o;
        jArr[entry] = (jArr[entry] & 4294967295L) | (((long) pred) << 32);
    }

    private void setSucceeds(int pred, int succ) {
        if (pred == -2) {
            this.p = succ;
        } else {
            setSuccessor(pred, succ);
        }
        if (succ == -2) {
            this.q = pred;
        } else {
            setPredecessor(succ, pred);
        }
    }

    private void setSuccessor(int entry, int succ) {
        long[] jArr = this.o;
        jArr[entry] = (jArr[entry] & w2b.l) | (((long) succ) & 4294967295L);
    }

    @Override // defpackage.w2b
    public void clear() {
        super.clear();
        this.p = -2;
        this.q = -2;
    }

    @Override // defpackage.w2b
    public int d() {
        int i = this.p;
        if (i == -2) {
            return -1;
        }
        return i;
    }

    @Override // defpackage.w2b
    public void i(int expectedSize, float loadFactor) {
        super.i(expectedSize, loadFactor);
        this.p = -2;
        this.q = -2;
        long[] jArr = new long[expectedSize];
        this.o = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // defpackage.w2b
    public void j(int entryIndex, @kzb K key, int value, int hash) {
        super.j(entryIndex, key, value, hash);
        setSucceeds(this.q, entryIndex);
        setSucceeds(entryIndex, -2);
    }

    @Override // defpackage.w2b
    public void k(int dstIndex) {
        int iQ = q() - 1;
        setSucceeds(getPredecessor(dstIndex), getSuccessor(dstIndex));
        if (dstIndex < iQ) {
            setSucceeds(getPredecessor(iQ), dstIndex);
            setSucceeds(dstIndex, getSuccessor(iQ));
        }
        super.k(dstIndex);
    }

    @Override // defpackage.w2b
    public int l(int index) {
        int successor = getSuccessor(index);
        if (successor == -2) {
            return -1;
        }
        return successor;
    }

    @Override // defpackage.w2b
    public int m(int oldNextIndex, int removedIndex) {
        return oldNextIndex == q() ? removedIndex : oldNextIndex;
    }

    @Override // defpackage.w2b
    public void o(int newCapacity) {
        super.o(newCapacity);
        long[] jArr = this.o;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, newCapacity);
        this.o = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, newCapacity, -1L);
    }

    public x2b(int expectedSize) {
        this(expectedSize, 1.0f);
    }

    public x2b(int expectedSize, float loadFactor) {
        super(expectedSize, loadFactor);
    }

    public x2b(w2b<K> map) {
        i(map.q(), 1.0f);
        int iD = map.d();
        while (iD != -1) {
            put(map.f(iD), map.g(iD));
            iD = map.l(iD);
        }
    }
}
