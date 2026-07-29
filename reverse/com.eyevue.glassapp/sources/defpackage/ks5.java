package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public final class ks5 extends e4<Float> implements cx7.g, RandomAccess, qtc {
    public static final ks5 e = new ks5(new float[0], 0, false);
    public float[] c;
    public int d;

    public ks5() {
        this(new float[10], 0, true);
    }

    public static ks5 emptyList() {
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
    public boolean addAll(Collection<? extends Float> collection) {
        a();
        cx7.a(collection);
        if (!(collection instanceof ks5)) {
            return super.addAll(collection);
        }
        ks5 ks5Var = (ks5) collection;
        int i = ks5Var.d;
        if (i == 0) {
            return false;
        }
        int i2 = this.d;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.c;
        if (i3 > fArr.length) {
            this.c = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(ks5Var.c, 0, this.c, this.d, ks5Var.d);
        this.d = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // cx7.g
    public void addFloat(float element) {
        a();
        int i = this.d;
        float[] fArr = this.c;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.c = fArr2;
        }
        float[] fArr3 = this.c;
        int i2 = this.d;
        this.d = i2 + 1;
        fArr3[i2] = element;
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
        if (!(o instanceof ks5)) {
            return super.equals(o);
        }
        ks5 ks5Var = (ks5) o;
        if (this.d != ks5Var.d) {
            return false;
        }
        float[] fArr = ks5Var.c;
        for (int i = 0; i < this.d; i++) {
            if (Float.floatToIntBits(this.c[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // cx7.g
    public float getFloat(int index) {
        ensureIndexInRange(index);
        return this.c[index];
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.d; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.c[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        if (!(element instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) element).floatValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.c[i] == fFloatValue) {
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
        float[] fArr = this.c;
        System.arraycopy(fArr, toIndex, fArr, fromIndex, this.d - toIndex);
        this.d -= toIndex - fromIndex;
        ((AbstractList) this).modCount++;
    }

    @Override // cx7.g
    public float setFloat(int index, float element) {
        a();
        ensureIndexInRange(index);
        float[] fArr = this.c;
        float f = fArr[index];
        fArr[index] = element;
        return f;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.d;
    }

    private ks5(float[] other, int size, boolean isMutable) {
        super(isMutable);
        this.c = other;
        this.d = size;
    }

    @Override // java.util.AbstractList, java.util.List
    public Float get(int index) {
        return Float.valueOf(getFloat(index));
    }

    @Override // cx7.k, cx7.c
    /* JADX INFO: renamed from: mutableCopyWithCapacity */
    public cx7.k<Float> mutableCopyWithCapacity2(int capacity) {
        if (capacity >= this.d) {
            return new ks5(Arrays.copyOf(this.c, capacity), this.d, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Float remove(int index) {
        a();
        ensureIndexInRange(index);
        float[] fArr = this.c;
        float f = fArr[index];
        int i = this.d;
        if (index < i - 1) {
            System.arraycopy(fArr, index + 1, fArr, index, (i - index) - 1);
        }
        this.d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public Float set(int index, Float element) {
        return Float.valueOf(setFloat(index, element.floatValue()));
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Float element) {
        addFloat(element.floatValue());
        return true;
    }

    @Override // defpackage.e4, java.util.AbstractList, java.util.List
    public void add(int index, Float element) {
        addFloat(index, element.floatValue());
    }

    private void addFloat(int index, float element) {
        int i;
        a();
        if (index >= 0 && index <= (i = this.d)) {
            float[] fArr = this.c;
            if (i < fArr.length) {
                System.arraycopy(fArr, index, fArr, index + 1, i - index);
            } else {
                float[] fArr2 = new float[((i * 3) / 2) + 1];
                System.arraycopy(fArr, 0, fArr2, 0, index);
                System.arraycopy(this.c, index, fArr2, index + 1, this.d - index);
                this.c = fArr2;
            }
            this.c[index] = element;
            this.d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(makeOutOfBoundsExceptionMessage(index));
    }
}
