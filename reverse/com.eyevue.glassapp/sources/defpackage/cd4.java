package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class cd4 extends e4<Double> implements cx7.c, RandomAccess, qtc {
    public static final cd4 e = new cd4(new double[0], 0, false);
    public double[] c;
    public int d;

    public cd4() {
        this(new double[10], 0, true);
    }

    public static cd4 emptyList() {
        return e;
    }

    private void ensureIndexInRange(int index) {
        if (index < 0 || index >= this.d) {
            throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
        }
    }

    private String makeOutOfBoundsExceptionMessage(int index) {
        return "Index:" + index + ", Size:" + this.d;
    }

    @Override // defpackage.e4, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        cx7.a(collection);
        if (!(collection instanceof cd4)) {
            return super.addAll(collection);
        }
        cd4 cd4Var = (cd4) collection;
        int i = cd4Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.c;
        if (i3 > dArr.length) {
            this.c = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(cd4Var.c, 0, this.c, this.d, cd4Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // cx7.c
    public void addDouble(double element) {
        a();
        int i = this.d;
        double[] dArr = this.c;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.c = dArr2;
        }
        double[] dArr3 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        dArr3[i2] = element;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof cd4)) {
            return super.equals(o);
        }
        cd4 cd4Var = (cd4) o;
        if (this.d != cd4Var.d) {
            return false;
        }
        double[] dArr = cd4Var.c;
        for (int i = 0; i < this.d; i++) {
            if (Double.doubleToLongBits(this.c[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // cx7.c
    public double getDouble(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashLong = 1;
        for (int i = 0; i < this.d; i++) {
            iHashLong = (iHashLong * 31) + cx7.hashLong(Double.doubleToLongBits(this.c[i]));
        }
        return iHashLong;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) element).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.c[i] == dDoubleValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList
    public void removeRange(int fromIndex, int toIndex) {
        a();
        if (toIndex < fromIndex) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.c;
        System.arraycopy(dArr, toIndex, dArr, fromIndex, this.d - toIndex);
        this.d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // cx7.c
    public double setDouble(int index, double element) {
        a();
        ensureIndexInRange(index);
        double[] dArr = this.c;
        double d = dArr[index];
        dArr[index] = element;
        return d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private cd4(double[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int index) {
        return Double.valueOf(getDouble(index));
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public cx7.k<Double> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new cd4(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Double remove(int index) {
        a();
        ensureIndexInRange(index);
        double[] dArr = this.c;
        double d = dArr[index];
        int i = this.d;
        if (index < i - 1) {
            System.arraycopy(dArr, index + 1, dArr, index, (i - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Double set(int index, Double element) {
        return Double.valueOf(setDouble(index, element.doubleValue()));
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Double element) {
        addDouble(element.doubleValue());
        return true;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public void add(int index, Double element) {
        addDouble(index, element.doubleValue());
    }

    private void addDouble(int index, double element) {
        int i;
        a();
        if (index >= 0 && index <= (i = this.d)) {
            double[] dArr = this.c;
            if (i < dArr.length) {
                System.arraycopy(dArr, index, dArr, index + 1, i - index);
            } else {
                double[] dArr2 = new double[((i * 3) / 2) + 1];
                System.arraycopy(dArr, 0, dArr2, 0, index);
                System.arraycopy(this.c, index, dArr2, index + 1, this.d - index);
                this.c = dArr2;
            }
            this.c[index] = element;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
    }
}
