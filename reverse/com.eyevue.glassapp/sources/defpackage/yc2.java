package defpackage;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@np4
public class yc2<K, V> extends vc2<K, V> {
    public static final int Z = -2;

    @tv1
    @nkh
    public transient long[] N;
    public transient int Q;
    public transient int X;
    public final boolean Y;

    public yc2() {
        this(3);
    }

    public static <K, V> yc2<K, V> create() {
        return new yc2<>();
    }

    public static <K, V> yc2<K, V> createWithExpectedSize(int expectedSize) {
        return new yc2<>(expectedSize);
    }

    private int getPredecessor(int entry) {
        return ((int) (link(entry) >>> 32)) - 1;
    }

    private long link(int i) {
        return requireLinks()[i];
    }

    private long[] requireLinks() {
        long[] jArr = this.N;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    private void setLink(int i, long value) {
        requireLinks()[i] = value;
    }

    private void setPredecessor(int entry, int pred) {
        setLink(entry, (link(entry) & 4294967295L) | (((long) (pred + 1)) << 32));
    }

    private void setSucceeds(int pred, int succ) {
        if (pred == -2) {
            this.Q = succ;
        } else {
            setSuccessor(pred, succ);
        }
        if (succ == -2) {
            this.X = pred;
        } else {
            setPredecessor(succ, pred);
        }
    }

    private void setSuccessor(int entry, int succ) {
        setLink(entry, (link(entry) & w2b.l) | (((long) (succ + 1)) & 4294967295L));
    }

    @Override // defpackage.vc2
    public void A(int expectedSize) {
        super.A(expectedSize);
        this.Q = -2;
        this.X = -2;
    }

    @Override // defpackage.vc2
    public void B(int entryIndex, @kzb K key, @kzb V value, int hash, int mask) {
        super.B(entryIndex, key, value, hash, mask);
        setSucceeds(this.X, entryIndex);
        setSucceeds(entryIndex, -2);
    }

    @Override // defpackage.vc2
    public void D(int dstIndex, int mask) {
        int size = size() - 1;
        super.D(dstIndex, mask);
        setSucceeds(getPredecessor(dstIndex), y(dstIndex));
        if (dstIndex < size) {
            setSucceeds(getPredecessor(size), dstIndex);
            setSucceeds(dstIndex, y(size));
        }
        setLink(size, 0L);
    }

    @Override // defpackage.vc2
    public void F(int newCapacity) {
        super.F(newCapacity);
        this.N = Arrays.copyOf(requireLinks(), newCapacity);
    }

    @Override // defpackage.vc2, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (E()) {
            return;
        }
        this.Q = -2;
        this.X = -2;
        long[] jArr = this.N;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // defpackage.vc2
    public void n(int index) {
        if (this.Y) {
            setSucceeds(getPredecessor(index), y(index));
            setSucceeds(this.X, index);
            setSucceeds(index, -2);
            z();
        }
    }

    @Override // defpackage.vc2
    public int o(int indexBeforeRemove, int indexRemoved) {
        return indexBeforeRemove >= size() ? indexRemoved : indexBeforeRemove;
    }

    @Override // defpackage.vc2
    public int p() {
        int iP = super.p();
        this.N = new long[iP];
        return iP;
    }

    @Override // defpackage.vc2
    @vn1
    public Map<K, V> q() {
        Map<K, V> mapQ = super.q();
        this.N = null;
        return mapQ;
    }

    @Override // defpackage.vc2
    public Map<K, V> s(int tableSize) {
        return new LinkedHashMap(tableSize, 1.0f, this.Y);
    }

    @Override // defpackage.vc2
    public int x() {
        return this.Q;
    }

    @Override // defpackage.vc2
    public int y(int entry) {
        return ((int) link(entry)) - 1;
    }

    public yc2(int expectedSize) {
        this(expectedSize, false);
    }

    public yc2(int expectedSize, boolean accessOrder) {
        super(expectedSize);
        this.Y = accessOrder;
    }
}
