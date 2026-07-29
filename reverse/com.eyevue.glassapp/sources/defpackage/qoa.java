package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13600#3,2:972\n1663#3,6:983\n*S KotlinDebug\n*F\n+ 1 IntList.kt\nandroidx/collection/MutableIntList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class qoa extends wt7 {
    public qoa() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(qoa qoaVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qoaVar.b;
        }
        qoaVar.trim(i);
    }

    public final boolean add(int i) {
        ensureCapacity(this.b + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        iArr[i2] = i;
        this.b = i2 + 1;
        return true;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza int[] iArr) {
        int i2;
        t08.checkNotNullParameter(iArr, "elements");
        if (i < 0 || i > (i2 = this.b)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
        }
        if (iArr.length == 0) {
            return false;
        }
        ensureCapacity(i2 + iArr.length);
        int[] iArr2 = this.a;
        int i3 = this.b;
        if (i != i3) {
            q70.copyInto(iArr2, iArr2, iArr.length + i, i, i3);
        }
        q70.copyInto$default(iArr, iArr2, i, 0, 0, 12, (Object) null);
        this.b += iArr.length;
        return true;
    }

    public final void clear() {
        this.b = 0;
    }

    public final void ensureCapacity(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.a.length;
    }

    public final void minusAssign(int i) {
        remove(i);
    }

    public final void plusAssign(@dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        addAll(this.b, wt7Var);
    }

    public final boolean remove(int i) {
        int iIndexOf = indexOf(i);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        int i = this.b;
        for (int i2 : iArr) {
            remove(i2);
        }
        return i != this.b;
    }

    public final int removeAt(@nu7(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            q70.copyInto(iArr, iArr, i, i + 1, i2);
        }
        this.b--;
        return i3;
    }

    public final void removeRange(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.b);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    int[] iArr = this.a;
                    q70.copyInto(iArr, iArr, i, i2, i3);
                }
                this.b -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final boolean retainAll(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        int i = this.b;
        int[] iArr2 = this.a;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            int i4 = iArr2[i2];
            int length = iArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (iArr[i5] == i4) {
                    i3 = i5;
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

    public final int set(@nu7(from = 0) int i, int i2) {
        if (i >= 0 && i < this.b) {
            int[] iArr = this.a;
            int i3 = iArr[i];
            iArr[i] = i2;
            return i3;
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
        int[] iArr = this.a;
        if (iArr.length > iMax) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.a = iArrCopyOf;
        }
    }

    public /* synthetic */ qoa(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void minusAssign(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        for (int i : iArr) {
            remove(i);
        }
    }

    public final void plusAssign(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        addAll(this.b, iArr);
    }

    public qoa(int i) {
        super(i, null);
    }

    public final void plusAssign(int i) {
        add(i);
    }

    public final void add(@nu7(from = 0) int i, int i2) {
        int i3;
        if (i >= 0 && i <= (i3 = this.b)) {
            ensureCapacity(i3 + 1);
            int[] iArr = this.a;
            int i4 = this.b;
            if (i != i4) {
                q70.copyInto(iArr, iArr, i + 1, i, i4);
            }
            iArr[i] = i2;
            this.b++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final void minusAssign(@dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        int[] iArr = wt7Var.a;
        int i = wt7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            remove(iArr[i2]);
        }
    }

    public final boolean removeAll(@dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        int i = this.b;
        int i2 = wt7Var.b - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(wt7Var.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.b;
    }

    public final boolean retainAll(@dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        int i = this.b;
        int[] iArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!wt7Var.contains(iArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        if (i >= 0 && i <= this.b) {
            if (wt7Var.isEmpty()) {
                return false;
            }
            ensureCapacity(this.b + wt7Var.b);
            int[] iArr = this.a;
            int i2 = this.b;
            if (i != i2) {
                q70.copyInto(iArr, iArr, wt7Var.b + i, i, i2);
            }
            q70.copyInto(wt7Var.a, iArr, i, 0, wt7Var.b);
            this.b += wt7Var.b;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final boolean addAll(@dza wt7 wt7Var) {
        t08.checkNotNullParameter(wt7Var, "elements");
        return addAll(this.b, wt7Var);
    }

    public final boolean addAll(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "elements");
        return addAll(this.b, iArr);
    }
}
