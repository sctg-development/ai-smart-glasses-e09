package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n+ 2 FloatList.kt\nandroidx/collection/FloatList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13614#3,2:972\n1687#3,6:983\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/MutableFloatList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class hoa extends zs5 {
    public hoa() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(hoa hoaVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = hoaVar.b;
        }
        hoaVar.trim(i);
    }

    public final boolean add(float f) {
        ensureCapacity(this.b + 1);
        float[] fArr = this.a;
        int i = this.b;
        fArr[i] = f;
        this.b = i + 1;
        return true;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza float[] fArr) {
        int i2;
        t08.checkNotNullParameter(fArr, "elements");
        if (i < 0 || i > (i2 = this.b)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
        }
        if (fArr.length == 0) {
            return false;
        }
        ensureCapacity(i2 + fArr.length);
        float[] fArr2 = this.a;
        int i3 = this.b;
        if (i != i3) {
            q70.copyInto(fArr2, fArr2, fArr.length + i, i, i3);
        }
        q70.copyInto$default(fArr, fArr2, i, 0, 0, 12, (Object) null);
        this.b += fArr.length;
        return true;
    }

    public final void clear() {
        this.b = 0;
    }

    public final void ensureCapacity(int i) {
        float[] fArr = this.a;
        if (fArr.length < i) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, Math.max(i, (fArr.length * 3) / 2));
            t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.a = fArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.a.length;
    }

    public final void minusAssign(float f) {
        remove(f);
    }

    public final void plusAssign(@dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        addAll(this.b, zs5Var);
    }

    public final boolean remove(float f) {
        int iIndexOf = indexOf(f);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        int i = this.b;
        for (float f : fArr) {
            remove(f);
        }
        return i != this.b;
    }

    public final float removeAt(@nu7(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        float[] fArr = this.a;
        float f = fArr[i];
        if (i != i2 - 1) {
            q70.copyInto(fArr, fArr, i, i + 1, i2);
        }
        this.b--;
        return f;
    }

    public final void removeRange(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.b);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    float[] fArr = this.a;
                    q70.copyInto(fArr, fArr, i, i2, i3);
                }
                this.b -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final boolean retainAll(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        int i = this.b;
        float[] fArr2 = this.a;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            float f = fArr2[i2];
            int length = fArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (fArr[i4] == f) {
                    i3 = i4;
                    break;
                }
            }
            if (i3 < 0) {
                removeAt(i2);
            }
            i2--;
        }
        return i != this.b;
    }

    public final float set(@nu7(from = 0) int i, float f) {
        if (i >= 0 && i < this.b) {
            float[] fArr = this.a;
            float f2 = fArr[i];
            fArr[i] = f;
            return f2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("set index ");
        sb.append(i);
        sb.append(" must be between 0 .. ");
        sb.append(this.b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void sort() {
        q70.sort(this.a, 0, this.b);
    }

    public final void sortDescending() {
        a80.sortDescending(this.a, 0, this.b);
    }

    public final void trim(int i) {
        int iMax = Math.max(i, this.b);
        float[] fArr = this.a;
        if (fArr.length > iMax) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, iMax);
            t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(this, newSize)");
            this.a = fArrCopyOf;
        }
    }

    public /* synthetic */ hoa(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void minusAssign(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        for (float f : fArr) {
            remove(f);
        }
    }

    public final void plusAssign(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        addAll(this.b, fArr);
    }

    public hoa(int i) {
        super(i, null);
    }

    public final void plusAssign(float f) {
        add(f);
    }

    public final void add(@nu7(from = 0) int i, float f) {
        int i2;
        if (i >= 0 && i <= (i2 = this.b)) {
            ensureCapacity(i2 + 1);
            float[] fArr = this.a;
            int i3 = this.b;
            if (i != i3) {
                q70.copyInto(fArr, fArr, i + 1, i, i3);
            }
            fArr[i] = f;
            this.b++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final void minusAssign(@dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        float[] fArr = zs5Var.a;
        int i = zs5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            remove(fArr[i2]);
        }
    }

    public final boolean removeAll(@dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        int i = this.b;
        int i2 = zs5Var.b - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(zs5Var.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.b;
    }

    public final boolean retainAll(@dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        int i = this.b;
        float[] fArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!zs5Var.contains(fArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        if (i >= 0 && i <= this.b) {
            if (zs5Var.isEmpty()) {
                return false;
            }
            ensureCapacity(this.b + zs5Var.b);
            float[] fArr = this.a;
            int i2 = this.b;
            if (i != i2) {
                q70.copyInto(fArr, fArr, zs5Var.b + i, i, i2);
            }
            q70.copyInto(zs5Var.a, fArr, i, 0, zs5Var.b);
            this.b += zs5Var.b;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final boolean addAll(@dza zs5 zs5Var) {
        t08.checkNotNullParameter(zs5Var, "elements");
        return addAll(this.b, zs5Var);
    }

    public final boolean addAll(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "elements");
        return addAll(this.b, fArr);
    }
}
