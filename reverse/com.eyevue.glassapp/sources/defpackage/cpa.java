package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n+ 2 LongList.kt\nandroidx/collection/LongList\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,969:1\n549#1:970\n70#2:971\n253#2,6:974\n70#2:980\n70#2:981\n70#2:982\n70#2:989\n70#2:990\n13607#3,2:972\n1675#3,6:983\n*S KotlinDebug\n*F\n+ 1 LongList.kt\nandroidx/collection/MutableLongList\n*L\n692#1:970\n753#1:971\n772#1:974,6\n783#1:980\n787#1:981\n834#1:982\n850#1:989\n869#1:990\n763#1:972,2\n836#1:983,6\n*E\n"})
public final class cpa extends z79 {
    public cpa() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(cpa cpaVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cpaVar.b;
        }
        cpaVar.trim(i);
    }

    public final boolean add(long j) {
        ensureCapacity(this.b + 1);
        long[] jArr = this.a;
        int i = this.b;
        jArr[i] = j;
        this.b = i + 1;
        return true;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza long[] jArr) {
        int i2;
        t08.checkNotNullParameter(jArr, "elements");
        if (i < 0 || i > (i2 = this.b)) {
            throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
        }
        if (jArr.length == 0) {
            return false;
        }
        ensureCapacity(i2 + jArr.length);
        long[] jArr2 = this.a;
        int i3 = this.b;
        if (i != i3) {
            q70.copyInto(jArr2, jArr2, jArr.length + i, i, i3);
        }
        q70.copyInto$default(jArr, jArr2, i, 0, 0, 12, (Object) null);
        this.b += jArr.length;
        return true;
    }

    public final void clear() {
        this.b = 0;
    }

    public final void ensureCapacity(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i, (jArr.length * 3) / 2));
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.a = jArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.a.length;
    }

    public final void minusAssign(long j) {
        remove(j);
    }

    public final void plusAssign(@dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        addAll(this.b, z79Var);
    }

    public final boolean remove(long j) {
        int iIndexOf = indexOf(j);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        int i = this.b;
        for (long j : jArr) {
            remove(j);
        }
        return i != this.b;
    }

    public final long removeAt(@nu7(from = 0) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Index ");
            sb.append(i);
            sb.append(" must be in 0..");
            sb.append(this.b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        long[] jArr = this.a;
        long j = jArr[i];
        if (i != i2 - 1) {
            q70.copyInto(jArr, jArr, i, i + 1, i2);
        }
        this.b--;
        return j;
    }

    public final void removeRange(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this.b) || i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException("Start (" + i + ") and end (" + i2 + ") must be in 0.." + this.b);
        }
        if (i2 >= i) {
            if (i2 != i) {
                if (i2 < i3) {
                    long[] jArr = this.a;
                    q70.copyInto(jArr, jArr, i, i2, i3);
                }
                this.b -= i2 - i;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
    }

    public final boolean retainAll(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        int i = this.b;
        long[] jArr2 = this.a;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            long j = jArr2[i2];
            int length = jArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (jArr[i4] == j) {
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

    public final long set(@nu7(from = 0) int i, long j) {
        if (i >= 0 && i < this.b) {
            long[] jArr = this.a;
            long j2 = jArr[i];
            jArr[i] = j;
            return j2;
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
        long[] jArr = this.a;
        if (jArr.length > iMax) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.a = jArrCopyOf;
        }
    }

    public /* synthetic */ cpa(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void minusAssign(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        for (long j : jArr) {
            remove(j);
        }
    }

    public final void plusAssign(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        addAll(this.b, jArr);
    }

    public cpa(int i) {
        super(i, null);
    }

    public final void plusAssign(long j) {
        add(j);
    }

    public final void add(@nu7(from = 0) int i, long j) {
        int i2;
        if (i >= 0 && i <= (i2 = this.b)) {
            ensureCapacity(i2 + 1);
            long[] jArr = this.a;
            int i3 = this.b;
            if (i != i3) {
                q70.copyInto(jArr, jArr, i + 1, i, i3);
            }
            jArr[i] = j;
            this.b++;
            return;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final void minusAssign(@dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        long[] jArr = z79Var.a;
        int i = z79Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            remove(jArr[i2]);
        }
    }

    public final boolean removeAll(@dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        int i = this.b;
        int i2 = z79Var.b - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(z79Var.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this.b;
    }

    public final boolean retainAll(@dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        int i = this.b;
        long[] jArr = this.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!z79Var.contains(jArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this.b;
    }

    public final boolean addAll(@nu7(from = 0) int i, @dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        if (i >= 0 && i <= this.b) {
            if (z79Var.isEmpty()) {
                return false;
            }
            ensureCapacity(this.b + z79Var.b);
            long[] jArr = this.a;
            int i2 = this.b;
            if (i != i2) {
                q70.copyInto(jArr, jArr, z79Var.b + i, i, i2);
            }
            q70.copyInto(z79Var.a, jArr, i, 0, z79Var.b);
            this.b += z79Var.b;
            return true;
        }
        throw new IndexOutOfBoundsException("Index " + i + " must be in 0.." + this.b);
    }

    public final boolean addAll(@dza z79 z79Var) {
        t08.checkNotNullParameter(z79Var, "elements");
        return addAll(this.b, z79Var);
    }

    public final boolean addAll(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "elements");
        return addAll(this.b, jArr);
    }
}
