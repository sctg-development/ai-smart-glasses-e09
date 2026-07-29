package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public final class fyg implements Iterator<qxg>, cc8 {
    public final int a;
    public boolean b;
    public final int c;
    public int d;

    public /* synthetic */ fyg(int i, int i2, int i3, oo3 oo3Var) {
        this(i, i2, i3);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ qxg next() {
        return qxg.m4023boximpl(m1912nextpVg5ArA());
    }

    /* JADX INFO: renamed from: next-pVg5ArA, reason: not valid java name */
    public int m1912nextpVg5ArA() {
        int i = this.d;
        if (i != this.a) {
            this.d = qxg.m4029constructorimpl(this.c + i);
        } else {
            if (!this.b) {
                throw new NoSuchElementException();
            }
            this.b = false;
        }
        return i;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private fyg(int i, int i2, int i3) {
        this.a = i2;
        boolean z = false;
        int iCompareUnsigned = Integer.compareUnsigned(i, i2);
        if (i3 <= 0 ? iCompareUnsigned >= 0 : iCompareUnsigned <= 0) {
            z = true;
        }
        this.b = z;
        this.c = qxg.m4029constructorimpl(i3);
        this.d = this.b ? i : i2;
    }
}
