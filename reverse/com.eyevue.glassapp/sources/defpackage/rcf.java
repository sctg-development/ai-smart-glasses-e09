package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class rcf<E> extends AtomicReferenceArray<E> implements ywe<E> {
    public static final Integer f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    public final int a;
    public final AtomicLong b;
    public long c;
    public final AtomicLong d;
    public final int e;

    public rcf(int capacity) {
        super(coc.roundToPowerOfTwo(capacity));
        this.a = length() - 1;
        this.b = new AtomicLong();
        this.d = new AtomicLong();
        this.e = Math.min(capacity / 4, f.intValue());
    }

    public int a(long index) {
        return ((int) index) & this.a;
    }

    public int b(long index, int mask) {
        return ((int) index) & mask;
    }

    public E c(int offset) {
        return get(offset);
    }

    @Override // defpackage.exe
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public void d(long newIndex) {
        this.d.lazySet(newIndex);
    }

    public void e(int offset, E value) {
        lazySet(offset, value);
    }

    public void f(long newIndex) {
        this.b.lazySet(newIndex);
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return this.b.get() == this.d.get();
    }

    @Override // defpackage.exe
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        int i = this.a;
        long j = this.b.get();
        int iB = b(j, i);
        if (j >= this.c) {
            long j2 = ((long) this.e) + j;
            if (c(b(j2, i)) == null) {
                this.c = j2;
            } else if (c(iB) != null) {
                return false;
            }
        }
        e(iB, e);
        f(j + 1);
        return true;
    }

    @Override // defpackage.ywe, defpackage.exe
    @h1b
    public E poll() {
        long j = this.d.get();
        int iA = a(j);
        E eC = c(iA);
        if (eC == null) {
            return null;
        }
        d(j + 1);
        e(iA, null);
        return eC;
    }

    @Override // defpackage.exe
    public boolean offer(E v1, E v2) {
        return offer(v1) && offer(v2);
    }
}
