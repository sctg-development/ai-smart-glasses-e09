package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public class cb0 implements Serializable {
    private static final long serialVersionUID = 0;
    public transient AtomicLongArray a;

    public cb0(int length) {
        this.a = new AtomicLongArray(length);
    }

    private void readObject(ObjectInputStream s) throws ClassNotFoundException, IOException {
        s.defaultReadObject();
        int i = s.readInt();
        tk7.c cVarBuilder = tk7.builder();
        for (int i2 = 0; i2 < i; i2++) {
            cVarBuilder.add(Double.doubleToRawLongBits(s.readDouble()));
        }
        this.a = new AtomicLongArray(cVarBuilder.build().toArray());
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        int length = length();
        s.writeInt(length);
        for (int i = 0; i < length; i++) {
            s.writeDouble(get(i));
        }
    }

    @vn1
    public double addAndGet(int i, double delta) {
        long j;
        double dLongBitsToDouble;
        do {
            j = this.a.get(i);
            dLongBitsToDouble = Double.longBitsToDouble(j) + delta;
        } while (!this.a.compareAndSet(i, j, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(int i, double expect, double update) {
        return this.a.compareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public final double get(int i) {
        return Double.longBitsToDouble(this.a.get(i));
    }

    @vn1
    public final double getAndAdd(int i, double delta) {
        long j;
        double dLongBitsToDouble;
        do {
            j = this.a.get(i);
            dLongBitsToDouble = Double.longBitsToDouble(j);
        } while (!this.a.compareAndSet(i, j, Double.doubleToRawLongBits(dLongBitsToDouble + delta)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(int i, double newValue) {
        return Double.longBitsToDouble(this.a.getAndSet(i, Double.doubleToRawLongBits(newValue)));
    }

    public final void lazySet(int i, double newValue) {
        this.a.lazySet(i, Double.doubleToRawLongBits(newValue));
    }

    public final int length() {
        return this.a.length();
    }

    public final void set(int i, double newValue) {
        this.a.set(i, Double.doubleToRawLongBits(newValue));
    }

    public String toString() {
        int length = length();
        int i = length - 1;
        if (i == -1) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(length * 19);
        sb.append(g2.k);
        int i2 = 0;
        while (true) {
            sb.append(Double.longBitsToDouble(this.a.get(i2)));
            if (i2 == i) {
                sb.append(g2.l);
                return sb.toString();
            }
            sb.append(g2.g);
            sb.append(' ');
            i2++;
        }
    }

    public final boolean weakCompareAndSet(int i, double expect, double update) {
        return this.a.weakCompareAndSet(i, Double.doubleToRawLongBits(expect), Double.doubleToRawLongBits(update));
    }

    public cb0(double[] array) {
        int length = array.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = Double.doubleToRawLongBits(array[i]);
        }
        this.a = new AtomicLongArray(jArr);
    }
}
