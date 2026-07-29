package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class rk3 implements gn {
    public static final int h = 100;
    public final boolean a;
    public final int b;

    @l1b
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public fn[] g;

    public rk3(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // defpackage.gn
    public synchronized fn allocate() {
        fn fnVar;
        try {
            this.e++;
            int i = this.f;
            if (i > 0) {
                fn[] fnVarArr = this.g;
                int i2 = i - 1;
                this.f = i2;
                fnVar = (fn) r80.checkNotNull(fnVarArr[i2]);
                this.g[this.f] = null;
            } else {
                fnVar = new fn(new byte[this.b], 0);
                int i3 = this.e;
                fn[] fnVarArr2 = this.g;
                if (i3 > fnVarArr2.length) {
                    this.g = (fn[]) Arrays.copyOf(fnVarArr2, fnVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return fnVar;
    }

    @Override // defpackage.gn
    public int getIndividualAllocationLength() {
        return this.b;
    }

    @Override // defpackage.gn
    public synchronized int getTotalBytesAllocated() {
        return this.e * this.b;
    }

    @Override // defpackage.gn
    public synchronized void release(fn fnVar) {
        fn[] fnVarArr = this.g;
        int i = this.f;
        this.f = i + 1;
        fnVarArr[i] = fnVar;
        this.e--;
        notifyAll();
    }

    public synchronized void reset() {
        if (this.a) {
            setTargetBufferSize(0);
        }
    }

    public synchronized void setTargetBufferSize(int i) {
        boolean z = i < this.d;
        this.d = i;
        if (z) {
            trim();
        }
    }

    @Override // defpackage.gn
    public synchronized void trim() {
        try {
            int i = 0;
            int iMax = Math.max(0, x8h.ceilDivide(this.d, this.b) - this.e);
            int i2 = this.f;
            if (iMax >= i2) {
                return;
            }
            if (this.c != null) {
                int i3 = i2 - 1;
                while (i <= i3) {
                    fn fnVar = (fn) r80.checkNotNull(this.g[i]);
                    if (fnVar.a == this.c) {
                        i++;
                    } else {
                        fn fnVar2 = (fn) r80.checkNotNull(this.g[i3]);
                        if (fnVar2.a != this.c) {
                            i3--;
                        } else {
                            fn[] fnVarArr = this.g;
                            fnVarArr[i] = fnVar2;
                            fnVarArr[i3] = fnVar;
                            i3--;
                            i++;
                        }
                    }
                }
                iMax = Math.max(iMax, i);
                if (iMax >= this.f) {
                    return;
                }
            }
            Arrays.fill(this.g, iMax, this.f, (Object) null);
            this.f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    public rk3(boolean z, int i, int i2) {
        r80.checkArgument(i > 0);
        r80.checkArgument(i2 >= 0);
        this.a = z;
        this.b = i;
        this.f = i2;
        this.g = new fn[i2 + 100];
        if (i2 <= 0) {
            this.c = null;
            return;
        }
        this.c = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.g[i3] = new fn(this.c, i3 * i);
        }
    }

    @Override // defpackage.gn
    public synchronized void release(@l1b gn.a aVar) {
        while (aVar != null) {
            try {
                fn[] fnVarArr = this.g;
                int i = this.f;
                this.f = i + 1;
                fnVarArr[i] = aVar.getAllocation();
                this.e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }
}
