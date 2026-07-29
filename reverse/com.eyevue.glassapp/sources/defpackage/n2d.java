package defpackage;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@up4
public final class n2d {

    public static final class b {
        public final int a;

        public c index(int index) {
            return new c(this.a, index);
        }

        public d indexes(int... indexes) {
            return new d(this.a, (int[]) indexes.clone());
        }

        private b(int scale) {
            bqc.checkArgument(scale > 0, "Quantile scale must be positive");
            this.a = scale;
        }

        public d indexes(Collection<Integer> indexes) {
            return new d(this.a, y08.toArray(indexes));
        }
    }

    public static final class c {
        public final int a;
        public final int b;

        public double compute(Collection<? extends Number> dataset) {
            return computeInPlace(yd4.toArray(dataset));
        }

        public double computeInPlace(double... dataset) {
            bqc.checkArgument(dataset.length > 0, "Cannot calculate quantiles of an empty dataset");
            if (n2d.containsNaN(dataset)) {
                return Double.NaN;
            }
            long length = ((long) this.b) * ((long) (dataset.length - 1));
            int iDivide = (int) e89.divide(length, this.a, RoundingMode.DOWN);
            int i = (int) (length - (((long) iDivide) * ((long) this.a)));
            n2d.selectInPlace(iDivide, dataset, 0, dataset.length - 1);
            if (i == 0) {
                return dataset[iDivide];
            }
            int i2 = iDivide + 1;
            n2d.selectInPlace(i2, dataset, i2, dataset.length - 1);
            return n2d.interpolate(dataset[iDivide], dataset[i2], i, this.a);
        }

        private c(int scale, int index) {
            n2d.checkIndex(index, scale);
            this.a = scale;
            this.b = index;
        }

        public double compute(double... dataset) {
            return computeInPlace((double[]) dataset.clone());
        }

        public double compute(long... dataset) {
            return computeInPlace(n2d.longsToDoubles(dataset));
        }

        public double compute(int... dataset) {
            return computeInPlace(n2d.intsToDoubles(dataset));
        }
    }

    public static final class d {
        public final int a;
        public final int[] b;

        public Map<Integer, Double> compute(Collection<? extends Number> dataset) {
            return computeInPlace(yd4.toArray(dataset));
        }

        public Map<Integer, Double> computeInPlace(double... dataset) {
            int i = 0;
            bqc.checkArgument(dataset.length > 0, "Cannot calculate quantiles of an empty dataset");
            if (n2d.containsNaN(dataset)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int[] iArr = this.b;
                int length = iArr.length;
                while (i < length) {
                    linkedHashMap.put(Integer.valueOf(iArr[i]), Double.valueOf(Double.NaN));
                    i++;
                }
                return Collections.unmodifiableMap(linkedHashMap);
            }
            int[] iArr2 = this.b;
            int[] iArr3 = new int[iArr2.length];
            int[] iArr4 = new int[iArr2.length];
            int[] iArr5 = new int[iArr2.length * 2];
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int[] iArr6 = this.b;
                if (i2 >= iArr6.length) {
                    break;
                }
                long length2 = ((long) iArr6[i2]) * ((long) (dataset.length - 1));
                int iDivide = (int) e89.divide(length2, this.a, RoundingMode.DOWN);
                int i4 = (int) (length2 - (((long) iDivide) * ((long) this.a)));
                iArr3[i2] = iDivide;
                iArr4[i2] = i4;
                iArr5[i3] = iDivide;
                int i5 = i3 + 1;
                if (i4 != 0) {
                    iArr5[i5] = iDivide + 1;
                    i3 += 2;
                } else {
                    i3 = i5;
                }
                i2++;
            }
            Arrays.sort(iArr5, 0, i3);
            n2d.selectAllInPlace(iArr5, 0, i3 - 1, dataset, 0, dataset.length - 1);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            while (true) {
                int[] iArr7 = this.b;
                if (i >= iArr7.length) {
                    return Collections.unmodifiableMap(linkedHashMap2);
                }
                int i6 = iArr3[i];
                int i7 = iArr4[i];
                if (i7 == 0) {
                    linkedHashMap2.put(Integer.valueOf(iArr7[i]), Double.valueOf(dataset[i6]));
                } else {
                    linkedHashMap2.put(Integer.valueOf(iArr7[i]), Double.valueOf(n2d.interpolate(dataset[i6], dataset[i6 + 1], i7, this.a)));
                }
                i++;
            }
        }

        private d(int scale, int[] indexes) {
            for (int i : indexes) {
                n2d.checkIndex(i, scale);
            }
            bqc.checkArgument(indexes.length > 0, "Indexes must be a non empty array");
            this.a = scale;
            this.b = indexes;
        }

        public Map<Integer, Double> compute(double... dataset) {
            return computeInPlace((double[]) dataset.clone());
        }

        public Map<Integer, Double> compute(long... dataset) {
            return computeInPlace(n2d.longsToDoubles(dataset));
        }

        public Map<Integer, Double> compute(int... dataset) {
            return computeInPlace(n2d.intsToDoubles(dataset));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void checkIndex(int index, int scale) {
        if (index < 0 || index > scale) {
            throw new IllegalArgumentException("Quantile indexes must be between 0 and the scale, which is " + scale);
        }
    }

    private static int chooseNextSelection(int[] allRequired, int requiredFrom, int requiredTo, int from, int to) {
        if (requiredFrom == requiredTo) {
            return requiredFrom;
        }
        int i = from + to;
        int i2 = i >>> 1;
        while (requiredTo > requiredFrom + 1) {
            int i3 = (requiredFrom + requiredTo) >>> 1;
            int i4 = allRequired[i3];
            if (i4 > i2) {
                requiredTo = i3;
            } else {
                if (i4 >= i2) {
                    return i3;
                }
                requiredFrom = i3;
            }
        }
        return (i - allRequired[requiredFrom]) - allRequired[requiredTo] > 0 ? requiredTo : requiredFrom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean containsNaN(double... dataset) {
        for (double d2 : dataset) {
            if (Double.isNaN(d2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double interpolate(double lower, double upper, double remainder, double scale) {
        if (lower == Double.NEGATIVE_INFINITY) {
            return upper == Double.POSITIVE_INFINITY ? Double.NaN : Double.NEGATIVE_INFINITY;
        }
        if (upper == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        return lower + (((upper - lower) * remainder) / scale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] intsToDoubles(int[] ints) {
        int length = ints.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = ints[i];
        }
        return dArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double[] longsToDoubles(long[] longs) {
        int length = longs.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = longs[i];
        }
        return dArr;
    }

    public static c median() {
        return scale(2).index(1);
    }

    private static void movePivotToStartOfSlice(double[] array, int from, int to) {
        int i = (from + to) >>> 1;
        double d2 = array[to];
        double d3 = array[i];
        boolean z = d2 < d3;
        double d4 = array[from];
        boolean z2 = d3 < d4;
        boolean z3 = d2 < d4;
        if (z == z2) {
            swap(array, i, from);
        } else if (z != z3) {
            swap(array, from, to);
        }
    }

    private static int partition(double[] array, int from, int to) {
        movePivotToStartOfSlice(array, from, to);
        double d2 = array[from];
        int i = to;
        while (to > from) {
            if (array[to] > d2) {
                swap(array, i, to);
                i--;
            }
            to--;
        }
        swap(array, from, i);
        return i;
    }

    public static b percentiles() {
        return scale(100);
    }

    public static b quartiles() {
        return scale(4);
    }

    public static b scale(int scale) {
        return new b(scale);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void selectAllInPlace(int[] allRequired, int requiredFrom, int requiredTo, double[] array, int from, int to) {
        int iChooseNextSelection = chooseNextSelection(allRequired, requiredFrom, requiredTo, from, to);
        int i = allRequired[iChooseNextSelection];
        selectInPlace(i, array, from, to);
        int i2 = iChooseNextSelection - 1;
        while (i2 >= requiredFrom && allRequired[i2] == i) {
            i2--;
        }
        if (i2 >= requiredFrom) {
            selectAllInPlace(allRequired, requiredFrom, i2, array, from, i - 1);
        }
        int i3 = iChooseNextSelection + 1;
        while (i3 <= requiredTo && allRequired[i3] == i) {
            i3++;
        }
        if (i3 <= requiredTo) {
            selectAllInPlace(allRequired, i3, requiredTo, array, i + 1, to);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void selectInPlace(int required, double[] array, int from, int to) {
        if (required != from) {
            while (to > from) {
                int iPartition = partition(array, from, to);
                if (iPartition >= required) {
                    to = iPartition - 1;
                }
                if (iPartition <= required) {
                    from = iPartition + 1;
                }
            }
            return;
        }
        int i = from;
        for (int i2 = from + 1; i2 <= to; i2++) {
            if (array[i] > array[i2]) {
                i = i2;
            }
        }
        if (i != from) {
            swap(array, i, from);
        }
    }

    private static void swap(double[] array, int i, int j) {
        double d2 = array[i];
        array[i] = array[j];
        array[j] = d2;
    }
}
