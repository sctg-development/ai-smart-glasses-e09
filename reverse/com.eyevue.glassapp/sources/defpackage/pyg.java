package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public final class pyg implements Iterator<iyg>, cc8 {
    public final long a;
    public boolean b;
    public final long c;
    public long d;

    public /* synthetic */ pyg(long j, long j2, long j3, oo3 oo3Var) {
        this(j, j2, j3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ iyg next() {
        return iyg.m2341boximpl(m3901nextsVKNKU());
    }

    /* JADX INFO: renamed from: next-s-VKNKU, reason: not valid java name */
    public long m3901nextsVKNKU() {
        long j = this.d;
        if (j != this.a) {
            this.d = iyg.m2347constructorimpl(this.c + j);
        } else {
            if (!this.b) {
                throw new NoSuchElementException();
            }
            this.b = false;
        }
        return j;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private pyg(long j, long j2, long j3) {
        this.a = j2;
        boolean z = false;
        if (j3 <= 0 ? Long.compareUnsigned(j, j2) >= 0 : Long.compareUnsigned(j, j2) <= 0) {
            z = true;
        }
        this.b = z;
        this.c = iyg.m2347constructorimpl(j3);
        this.d = this.b ? j : j2;
    }
}
