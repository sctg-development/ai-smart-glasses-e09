package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@d17(emulated = true)
@mp4
public final class f79 extends qmf implements Serializable, b79 {
    private static final long serialVersionUID = 7249069246863182397L;

    private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
        s.defaultReadObject();
        this.c = 0;
        this.a = null;
        this.b = s.readLong();
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeLong(sum());
    }

    @Override // defpackage.b79
    public void add(long x) {
        int length;
        qmf.b bVar;
        qmf.b[] bVarArr = this.a;
        if (bVarArr == null) {
            long j = this.b;
            if (b(j, j + x)) {
                return;
            }
        }
        int[] iArr = qmf.d.get();
        boolean zA = true;
        if (iArr != null && bVarArr != null && (length = bVarArr.length) >= 1 && (bVar = bVarArr[(length - 1) & iArr[0]]) != null) {
            long j2 = bVar.h;
            zA = bVar.a(j2, j2 + x);
            if (zA) {
                return;
            }
        }
        f(x, iArr, zA);
    }

    @Override // defpackage.qmf
    public final long d(long v, long x) {
        return v + x;
    }

    public void decrement() {
        add(-1L);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return sum();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return sum();
    }

    @Override // defpackage.b79
    public void increment() {
        add(1L);
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) sum();
    }

    @Override // java.lang.Number
    public long longValue() {
        return sum();
    }

    public void reset() {
        e(0L);
    }

    @Override // defpackage.b79
    public long sum() {
        long j = this.b;
        qmf.b[] bVarArr = this.a;
        if (bVarArr != null) {
            for (qmf.b bVar : bVarArr) {
                if (bVar != null) {
                    j += bVar.h;
                }
            }
        }
        return j;
    }

    public long sumThenReset() {
        long j = this.b;
        qmf.b[] bVarArr = this.a;
        this.b = 0L;
        if (bVarArr != null) {
            for (qmf.b bVar : bVarArr) {
                if (bVar != null) {
                    j += bVar.h;
                    bVar.h = 0L;
                }
            }
        }
        return j;
    }

    public String toString() {
        return Long.toString(sum());
    }
}
