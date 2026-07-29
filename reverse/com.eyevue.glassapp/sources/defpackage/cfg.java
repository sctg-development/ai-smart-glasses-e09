package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class cfg<T> {
    public final int a;
    public final Comparator<? super T> b;
    public final T[] c;
    public int d;

    @tv1
    public T e;

    private cfg(Comparator<? super T> comparator, int i) {
        this.b = (Comparator) bqc.checkNotNull(comparator, "comparator");
        this.a = i;
        bqc.checkArgument(i >= 0, "k (%s) must be >= 0", i);
        bqc.checkArgument(i <= 1073741823, "k (%s) must be <= Integer.MAX_VALUE / 2", i);
        this.c = (T[]) new Object[cu7.checkedMultiply(i, 2)];
        this.d = 0;
        this.e = null;
    }

    public static <T extends Comparable<? super T>> cfg<T> greatest(int k) {
        return greatest(k, wqb.natural());
    }

    public static <T extends Comparable<? super T>> cfg<T> least(int k) {
        return least(k, wqb.natural());
    }

    private int partition(int i, int i2, int i3) {
        Object objA = w1b.a(this.c[i3]);
        T[] tArr = this.c;
        tArr[i3] = tArr[i2];
        int i4 = i;
        while (i < i2) {
            if (this.b.compare((Object) w1b.a(this.c[i]), objA) < 0) {
                swap(i4, i);
                i4++;
            }
            i++;
        }
        T[] tArr2 = this.c;
        tArr2[i2] = tArr2[i4];
        tArr2[i4] = objA;
        return i4;
    }

    private void swap(int i, int j) {
        T[] tArr = this.c;
        T t = tArr[i];
        tArr[i] = tArr[j];
        tArr[j] = t;
    }

    private void trim() {
        int i = (this.a * 2) - 1;
        int iLog2 = cu7.log2(i, RoundingMode.CEILING) * 3;
        int iMax = 0;
        int i2 = 0;
        int i3 = 0;
        while (iMax < i) {
            int iPartition = partition(iMax, i, ((iMax + i) + 1) >>> 1);
            int i4 = this.a;
            if (iPartition <= i4) {
                if (iPartition >= i4) {
                    break;
                }
                iMax = Math.max(iPartition, iMax + 1);
                i3 = iPartition;
            } else {
                i = iPartition - 1;
            }
            i2++;
            if (i2 >= iLog2) {
                Arrays.sort(this.c, iMax, i + 1, this.b);
                break;
            }
        }
        this.d = this.a;
        this.e = (T) w1b.a(this.c[i3]);
        while (true) {
            i3++;
            if (i3 >= this.a) {
                return;
            }
            if (this.b.compare((Object) w1b.a(this.c[i3]), (Object) w1b.a(this.e)) > 0) {
                this.e = this.c[i3];
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cfg<T> a(cfg<T> other) {
        for (int i = 0; i < other.d; i++) {
            offer(w1b.a(other.c[i]));
        }
        return this;
    }

    public void offer(@kzb T t) {
        int i = this.a;
        if (i == 0) {
            return;
        }
        int i2 = this.d;
        if (i2 == 0) {
            this.c[0] = t;
            this.e = t;
            this.d = 1;
            return;
        }
        if (i2 < i) {
            T[] tArr = this.c;
            this.d = i2 + 1;
            tArr[i2] = t;
            if (this.b.compare(t, (Object) w1b.a(this.e)) > 0) {
                this.e = t;
                return;
            }
            return;
        }
        if (this.b.compare(t, (Object) w1b.a(this.e)) < 0) {
            T[] tArr2 = this.c;
            int i3 = this.d;
            int i4 = i3 + 1;
            this.d = i4;
            tArr2[i3] = t;
            if (i4 == this.a * 2) {
                trim();
            }
        }
    }

    public void offerAll(Iterable<? extends T> elements) {
        offerAll(elements.iterator());
    }

    public List<T> topK() {
        T[] tArr = this.c;
        Arrays.sort(tArr, 0, this.d, this.b);
        int i = this.d;
        int i2 = this.a;
        if (i > i2) {
            T[] tArr2 = this.c;
            Arrays.fill(tArr2, i2, tArr2.length, (Object) null);
            int i3 = this.a;
            this.d = i3;
            this.e = this.c[i3 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(tArr, this.d)));
    }

    public static <T> cfg<T> greatest(int k, Comparator<? super T> comparator) {
        return new cfg<>(wqb.from(comparator).reverse(), k);
    }

    public static <T> cfg<T> least(int k, Comparator<? super T> comparator) {
        return new cfg<>(comparator, k);
    }

    public void offerAll(Iterator<? extends T> elements) {
        while (elements.hasNext()) {
            offer(elements.next());
        }
    }
}
