package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class tcf<T> implements ywe<T> {
    public static final int F = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object H = new Object();
    public int b;
    public long c;
    public final int d;
    public AtomicReferenceArray<Object> e;
    public final int f;
    public AtomicReferenceArray<Object> m;
    public final AtomicLong a = new AtomicLong();
    public final AtomicLong C = new AtomicLong();

    public tcf(final int bufferSize) {
        int iRoundToPowerOfTwo = coc.roundToPowerOfTwo(Math.max(8, bufferSize));
        int i = iRoundToPowerOfTwo - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(iRoundToPowerOfTwo + 1);
        this.e = atomicReferenceArray;
        this.d = i;
        adjustLookAheadStep(iRoundToPowerOfTwo);
        this.m = atomicReferenceArray;
        this.f = i;
        this.c = iRoundToPowerOfTwo - 2;
        soProducerIndex(0L);
    }

    private void adjustLookAheadStep(int capacity) {
        this.b = Math.min(capacity / 4, F);
    }

    private static int calcDirectOffset(int index) {
        return index;
    }

    private static int calcWrappedOffset(long index, int mask) {
        return calcDirectOffset(((int) index) & mask);
    }

    private long lpConsumerIndex() {
        return this.C.get();
    }

    private long lpProducerIndex() {
        return this.a.get();
    }

    private long lvConsumerIndex() {
        return this.C.get();
    }

    private static Object lvElement(AtomicReferenceArray<Object> buffer, int offset) {
        return buffer.get(offset);
    }

    private AtomicReferenceArray<Object> lvNextBufferAndUnlink(AtomicReferenceArray<Object> curr, int nextIndex) {
        int iCalcDirectOffset = calcDirectOffset(nextIndex);
        AtomicReferenceArray<Object> atomicReferenceArray = (AtomicReferenceArray) lvElement(curr, iCalcDirectOffset);
        soElement(curr, iCalcDirectOffset, null);
        return atomicReferenceArray;
    }

    private long lvProducerIndex() {
        return this.a.get();
    }

    private T newBufferPeek(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.m = atomicReferenceArray;
        return (T) lvElement(atomicReferenceArray, calcWrappedOffset(j, i));
    }

    private T newBufferPoll(AtomicReferenceArray<Object> atomicReferenceArray, long j, int i) {
        this.m = atomicReferenceArray;
        int iCalcWrappedOffset = calcWrappedOffset(j, i);
        T t = (T) lvElement(atomicReferenceArray, iCalcWrappedOffset);
        if (t != null) {
            soElement(atomicReferenceArray, iCalcWrappedOffset, null);
            soConsumerIndex(j + 1);
        }
        return t;
    }

    private void resize(final AtomicReferenceArray<Object> oldBuffer, final long currIndex, final int offset, final T e, final long mask) {
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(oldBuffer.length());
        this.e = atomicReferenceArray;
        this.c = (mask + currIndex) - 1;
        soElement(atomicReferenceArray, offset, e);
        soNext(oldBuffer, atomicReferenceArray);
        soElement(oldBuffer, offset, H);
        soProducerIndex(currIndex + 1);
    }

    private void soConsumerIndex(long v) {
        this.C.lazySet(v);
    }

    private static void soElement(AtomicReferenceArray<Object> buffer, int offset, Object e) {
        buffer.lazySet(offset, e);
    }

    private void soNext(AtomicReferenceArray<Object> curr, AtomicReferenceArray<Object> next) {
        soElement(curr, calcDirectOffset(curr.length() - 1), next);
    }

    private void soProducerIndex(long v) {
        this.a.lazySet(v);
    }

    private boolean writeToQueue(final AtomicReferenceArray<Object> buffer, final T e, final long index, final int offset) {
        soElement(buffer, offset, e);
        soProducerIndex(index + 1);
        return true;
    }

    @Override // defpackage.exe
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return lvProducerIndex() == lvConsumerIndex();
    }

    @Override // defpackage.exe
    public boolean offer(final T e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jLpProducerIndex = lpProducerIndex();
        int i = this.d;
        int iCalcWrappedOffset = calcWrappedOffset(jLpProducerIndex, i);
        if (jLpProducerIndex < this.c) {
            return writeToQueue(atomicReferenceArray, e, jLpProducerIndex, iCalcWrappedOffset);
        }
        long j = ((long) this.b) + jLpProducerIndex;
        if (lvElement(atomicReferenceArray, calcWrappedOffset(j, i)) == null) {
            this.c = j - 1;
            return writeToQueue(atomicReferenceArray, e, jLpProducerIndex, iCalcWrappedOffset);
        }
        if (lvElement(atomicReferenceArray, calcWrappedOffset(1 + jLpProducerIndex, i)) == null) {
            return writeToQueue(atomicReferenceArray, e, jLpProducerIndex, iCalcWrappedOffset);
        }
        resize(atomicReferenceArray, jLpProducerIndex, iCalcWrappedOffset, e, i);
        return true;
    }

    @h1b
    public T peek() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.m;
        long jLpConsumerIndex = lpConsumerIndex();
        int i = this.f;
        T t = (T) lvElement(atomicReferenceArray, calcWrappedOffset(jLpConsumerIndex, i));
        return t == H ? newBufferPeek(lvNextBufferAndUnlink(atomicReferenceArray, i + 1), jLpConsumerIndex, i) : t;
    }

    @Override // defpackage.ywe, defpackage.exe
    @h1b
    public T poll() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.m;
        long jLpConsumerIndex = lpConsumerIndex();
        int i = this.f;
        int iCalcWrappedOffset = calcWrappedOffset(jLpConsumerIndex, i);
        T t = (T) lvElement(atomicReferenceArray, iCalcWrappedOffset);
        boolean z = t == H;
        if (t == null || z) {
            if (z) {
                return newBufferPoll(lvNextBufferAndUnlink(atomicReferenceArray, i + 1), jLpConsumerIndex, i);
            }
            return null;
        }
        soElement(atomicReferenceArray, iCalcWrappedOffset, null);
        soConsumerIndex(jLpConsumerIndex + 1);
        return t;
    }

    public int size() {
        long jLvConsumerIndex = lvConsumerIndex();
        while (true) {
            long jLvProducerIndex = lvProducerIndex();
            long jLvConsumerIndex2 = lvConsumerIndex();
            if (jLvConsumerIndex == jLvConsumerIndex2) {
                return (int) (jLvProducerIndex - jLvConsumerIndex2);
            }
            jLvConsumerIndex = jLvConsumerIndex2;
        }
    }

    @Override // defpackage.exe
    public boolean offer(T first, T second) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.e;
        long jLvProducerIndex = lvProducerIndex();
        int i = this.d;
        long j = 2 + jLvProducerIndex;
        if (lvElement(atomicReferenceArray, calcWrappedOffset(j, i)) == null) {
            int iCalcWrappedOffset = calcWrappedOffset(jLvProducerIndex, i);
            soElement(atomicReferenceArray, iCalcWrappedOffset + 1, second);
            soElement(atomicReferenceArray, iCalcWrappedOffset, first);
            soProducerIndex(j);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.e = atomicReferenceArray2;
        int iCalcWrappedOffset2 = calcWrappedOffset(jLvProducerIndex, i);
        soElement(atomicReferenceArray2, iCalcWrappedOffset2 + 1, second);
        soElement(atomicReferenceArray2, iCalcWrappedOffset2, first);
        soNext(atomicReferenceArray, atomicReferenceArray2);
        soElement(atomicReferenceArray, iCalcWrappedOffset2, H);
        soProducerIndex(j);
        return true;
    }
}
