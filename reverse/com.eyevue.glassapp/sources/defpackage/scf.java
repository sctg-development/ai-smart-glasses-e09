package defpackage;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class scf<E> extends AtomicReferenceArray<E> implements zwe<E> {
    public static final Integer f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);
    private static final long serialVersionUID = -1296597691183856449L;
    public final int a;
    public final AtomicLong b;
    public long c;
    public final AtomicLong d;
    public final int e;

    public scf(int i) {
        super(doc.roundToPowerOfTwo(i));
        this.a = length() - 1;
        this.b = new AtomicLong();
        this.d = new AtomicLong();
        this.e = Math.min(i / 4, f.intValue());
    }

    public int a(long j) {
        return ((int) j) & this.a;
    }

    public int b(long j, int i) {
        return ((int) j) & i;
    }

    public E c(int i) {
        return get(i);
    }

    @Override // defpackage.fxe
    public void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public void d(long j) {
        this.d.lazySet(j);
    }

    public void e(int i, E e) {
        lazySet(i, e);
    }

    public void f(long j) {
        this.b.lazySet(j);
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return this.b.get() == this.d.get();
    }

    @Override // defpackage.fxe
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

    @Override // defpackage.zwe, defpackage.fxe
    @g1b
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

    @Override // defpackage.fxe
    public boolean offer(E e, E e2) {
        return offer(e) && offer(e2);
    }
}
