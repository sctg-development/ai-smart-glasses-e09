package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3105:1\n13989#2,14:3106\n14012#2,14:3120\n14035#2,14:3134\n14058#2,14:3148\n14081#2,14:3162\n14104#2,14:3176\n14127#2,14:3190\n14150#2,14:3204\n14173#2,14:3218\n16575#2,14:3232\n16598#2,14:3246\n16621#2,14:3260\n16644#2,14:3274\n16667#2,14:3288\n16690#2,14:3302\n16713#2,14:3316\n16736#2,14:3330\n16759#2,14:3344\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt\n*L\n2497#1:3106,14\n2504#1:3120,14\n2511#1:3134,14\n2518#1:3148,14\n2525#1:3162,14\n2532#1:3176,14\n2539#1:3190,14\n2546#1:3204,14\n2553#1:3218,14\n2695#1:3232,14\n2702#1:3246,14\n2709#1:3260,14\n2716#1:3274,14\n2723#1:3288,14\n2730#1:3302,14\n2737#1:3316,14\n2744#1:3330,14\n2751#1:3344,14\n*E\n"})
public class q70 extends p70 {

    public static final class a extends l2<Byte> implements RandomAccess {
        public final /* synthetic */ byte[] a;

        public a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return contains(((Number) obj).byteValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return indexOf(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return lastIndexOf(((Number) obj).byteValue());
            }
            return -1;
        }

        public boolean contains(byte b) {
            return a80.contains(this.a, b);
        }

        @Override // defpackage.l2, java.util.List
        public Byte get(int i) {
            return Byte.valueOf(this.a[i]);
        }

        public int indexOf(byte b) {
            return a80.indexOf(this.a, b);
        }

        public int lastIndexOf(byte b) {
            return a80.lastIndexOf(this.a, b);
        }
    }

    public static final class b extends l2<Short> implements RandomAccess {
        public final /* synthetic */ short[] a;

        public b(short[] sArr) {
            this.a = sArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Short) {
                return contains(((Number) obj).shortValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Short) {
                return indexOf(((Number) obj).shortValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Short) {
                return lastIndexOf(((Number) obj).shortValue());
            }
            return -1;
        }

        public boolean contains(short s) {
            return a80.contains(this.a, s);
        }

        @Override // defpackage.l2, java.util.List
        public Short get(int i) {
            return Short.valueOf(this.a[i]);
        }

        public int indexOf(short s) {
            return a80.indexOf(this.a, s);
        }

        public int lastIndexOf(short s) {
            return a80.lastIndexOf(this.a, s);
        }
    }

    public static final class c extends l2<Integer> implements RandomAccess {
        public final /* synthetic */ int[] a;

        public c(int[] iArr) {
            this.a = iArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return contains(((Number) obj).intValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return indexOf(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return lastIndexOf(((Number) obj).intValue());
            }
            return -1;
        }

        public boolean contains(int i) {
            return a80.contains(this.a, i);
        }

        @Override // defpackage.l2, java.util.List
        public Integer get(int i) {
            return Integer.valueOf(this.a[i]);
        }

        public int indexOf(int i) {
            return a80.indexOf(this.a, i);
        }

        public int lastIndexOf(int i) {
            return a80.lastIndexOf(this.a, i);
        }
    }

    public static final class d extends l2<Long> implements RandomAccess {
        public final /* synthetic */ long[] a;

        public d(long[] jArr) {
            this.a = jArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Long) {
                return contains(((Number) obj).longValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Long) {
                return indexOf(((Number) obj).longValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return lastIndexOf(((Number) obj).longValue());
            }
            return -1;
        }

        public boolean contains(long j) {
            return a80.contains(this.a, j);
        }

        @Override // defpackage.l2, java.util.List
        public Long get(int i) {
            return Long.valueOf(this.a[i]);
        }

        public int indexOf(long j) {
            return a80.indexOf(this.a, j);
        }

        public int lastIndexOf(long j) {
            return a80.lastIndexOf(this.a, j);
        }
    }

    @p9f({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3105:1\n12617#2,2:3106\n1742#2,6:3108\n1850#2,6:3114\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$5\n*L\n199#1:3106,2\n201#1:3108,6\n202#1:3114,6\n*E\n"})
    public static final class e extends l2<Float> implements RandomAccess {
        public final /* synthetic */ float[] a;

        public e(float[] fArr) {
            this.a = fArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Float) {
                return contains(((Number) obj).floatValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Float) {
                return indexOf(((Number) obj).floatValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Float) {
                return lastIndexOf(((Number) obj).floatValue());
            }
            return -1;
        }

        public boolean contains(float f) {
            for (float f2 : this.a) {
                if (Float.floatToIntBits(f2) == Float.floatToIntBits(f)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.l2, java.util.List
        public Float get(int i) {
            return Float.valueOf(this.a[i]);
        }

        public int indexOf(float f) {
            float[] fArr = this.a;
            int length = fArr.length;
            for (int i = 0; i < length; i++) {
                if (Float.floatToIntBits(fArr[i]) == Float.floatToIntBits(f)) {
                    return i;
                }
            }
            return -1;
        }

        public int lastIndexOf(float f) {
            float[] fArr = this.a;
            int length = fArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (Float.floatToIntBits(fArr[length]) == Float.floatToIntBits(f)) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        }
    }

    @p9f({"SMAP\n_ArraysJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,3105:1\n12627#2,2:3106\n1754#2,6:3108\n1862#2,6:3114\n*S KotlinDebug\n*F\n+ 1 _ArraysJvm.kt\nkotlin/collections/ArraysKt___ArraysJvmKt$asList$6\n*L\n213#1:3106,2\n215#1:3108,6\n216#1:3114,6\n*E\n"})
    public static final class f extends l2<Double> implements RandomAccess {
        public final /* synthetic */ double[] a;

        public f(double[] dArr) {
            this.a = dArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Double) {
                return contains(((Number) obj).doubleValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Double) {
                return indexOf(((Number) obj).doubleValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return lastIndexOf(((Number) obj).doubleValue());
            }
            return -1;
        }

        public boolean contains(double d) {
            for (double d2 : this.a) {
                if (Double.doubleToLongBits(d2) == Double.doubleToLongBits(d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.l2, java.util.List
        public Double get(int i) {
            return Double.valueOf(this.a[i]);
        }

        public int indexOf(double d) {
            double[] dArr = this.a;
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                if (Double.doubleToLongBits(dArr[i]) == Double.doubleToLongBits(d)) {
                    return i;
                }
            }
            return -1;
        }

        public int lastIndexOf(double d) {
            double[] dArr = this.a;
            int length = dArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i = length - 1;
                if (Double.doubleToLongBits(dArr[length]) == Double.doubleToLongBits(d)) {
                    return length;
                }
                if (i < 0) {
                    return -1;
                }
                length = i;
            }
        }
    }

    public static final class g extends l2<Boolean> implements RandomAccess {
        public final /* synthetic */ boolean[] a;

        public g(boolean[] zArr) {
            this.a = zArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Boolean) {
                return contains(((Boolean) obj).booleanValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Boolean) {
                return indexOf(((Boolean) obj).booleanValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Boolean) {
                return lastIndexOf(((Boolean) obj).booleanValue());
            }
            return -1;
        }

        public boolean contains(boolean z) {
            return a80.contains(this.a, z);
        }

        @Override // defpackage.l2, java.util.List
        public Boolean get(int i) {
            return Boolean.valueOf(this.a[i]);
        }

        public int indexOf(boolean z) {
            return a80.indexOf(this.a, z);
        }

        public int lastIndexOf(boolean z) {
            return a80.lastIndexOf(this.a, z);
        }
    }

    public static final class h extends l2<Character> implements RandomAccess {
        public final /* synthetic */ char[] a;

        public h(char[] cArr) {
            this.a = cArr;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Character) {
                return contains(((Character) obj).charValue());
            }
            return false;
        }

        @Override // defpackage.l2, defpackage.s0
        public int getSize() {
            return this.a.length;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Character) {
                return indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // defpackage.s0, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // defpackage.l2, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        public boolean contains(char c) {
            return a80.contains(this.a, c);
        }

        @Override // defpackage.l2, java.util.List
        public Character get(int i) {
            return Character.valueOf(this.a[i]);
        }

        public int indexOf(char c) {
            return a80.indexOf(this.a, c);
        }

        public int lastIndexOf(char c) {
            return a80.lastIndexOf(this.a, c);
        }
    }

    @dza
    public static <T> List<T> asList(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        List<T> listA = b80.a(tArr);
        t08.checkNotNullExpressionValue(listA, "asList(...)");
        return listA;
    }

    public static final <T> int binarySearch(@dza T[] tArr, T t, @dza Comparator<? super T> comparator, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return Arrays.binarySearch(tArr, i, i2, t, comparator);
    }

    public static /* synthetic */ int binarySearch$default(Object[] objArr, Object obj, Comparator comparator, int i, int i2, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = objArr.length;
        }
        return binarySearch(objArr, obj, comparator, i, i2);
    }

    @zb9
    @bq7
    @fb8(name = "contentDeepEqualsInline")
    @nxe(version = "1.1")
    private static final <T> boolean contentDeepEqualsInline(T[] tArr, T[] tArr2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(tArr2, "other");
        return bgc.apiVersionIsAtLeast(1, 3, 0) ? p70.contentDeepEquals(tArr, tArr2) : Arrays.deepEquals(tArr, tArr2);
    }

    @fb8(name = "contentDeepEqualsNullable")
    @bq7
    @nxe(version = "1.4")
    private static final <T> boolean contentDeepEqualsNullable(T[] tArr, T[] tArr2) {
        return bgc.apiVersionIsAtLeast(1, 3, 0) ? p70.contentDeepEquals(tArr, tArr2) : Arrays.deepEquals(tArr, tArr2);
    }

    @zb9
    @bq7
    @fb8(name = "contentDeepHashCodeInline")
    @nxe(version = "1.1")
    private static final <T> int contentDeepHashCodeInline(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return bgc.apiVersionIsAtLeast(1, 3, 0) ? o70.contentDeepHashCode(tArr) : Arrays.deepHashCode(tArr);
    }

    @fb8(name = "contentDeepHashCodeNullable")
    @bq7
    @nxe(version = "1.4")
    private static final <T> int contentDeepHashCodeNullable(T[] tArr) {
        return bgc.apiVersionIsAtLeast(1, 3, 0) ? o70.contentDeepHashCode(tArr) : Arrays.deepHashCode(tArr);
    }

    @zb9
    @bq7
    @fb8(name = "contentDeepToStringInline")
    @nxe(version = "1.1")
    private static final <T> String contentDeepToStringInline(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return p70.contentDeepToString(tArr);
        }
        String strDeepToString = Arrays.deepToString(tArr);
        t08.checkNotNullExpressionValue(strDeepToString, "deepToString(...)");
        return strDeepToString;
    }

    @fb8(name = "contentDeepToStringNullable")
    @bq7
    @nxe(version = "1.4")
    private static final <T> String contentDeepToStringNullable(T[] tArr) {
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return p70.contentDeepToString(tArr);
        }
        String strDeepToString = Arrays.deepToString(tArr);
        t08.checkNotNullExpressionValue(strDeepToString, "deepToString(...)");
        return strDeepToString;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> boolean contentEquals(T[] tArr, T[] tArr2) {
        return Arrays.equals(tArr, tArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> int contentHashCode(T[] tArr) {
        return Arrays.hashCode(tArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> String contentToString(T[] tArr) {
        String string = Arrays.toString(tArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static <T> T[] copyInto(@dza T[] tArr, @dza T[] tArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(tArr2, FirebaseAnalytics.d.z);
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ Object[] copyInto$default(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return copyInto(objArr, objArr2, i, i2, i3);
    }

    @bq7
    private static final <T> T[] copyOf(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        t08.checkNotNullExpressionValue(tArr2, "copyOf(...)");
        return tArr2;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static <T> T[] copyOfRange(@dza T[] tArr, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        t08.checkNotNullExpressionValue(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final <T> T[] copyOfRangeInline(T[] tArr, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return (T[]) copyOfRange(tArr, i, i2);
        }
        if (i2 <= tArr.length) {
            T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
            t08.checkNotNull(tArr2);
            return tArr2;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + tArr.length);
    }

    @bq7
    private static final <T> T elementAt(T[] tArr, int i) {
        t08.checkNotNullParameter(tArr, "<this>");
        return tArr[i];
    }

    public static <T> void fill(@dza T[] tArr, T t, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        Arrays.fill(tArr, i, i2, t);
    }

    public static /* synthetic */ void fill$default(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        fill(objArr, obj, i, i2);
    }

    @dza
    public static final <R> List<R> filterIsInstance(@dza Object[] objArr, @dza Class<R> cls) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.checkNotNullParameter(cls, "klass");
        return (List) filterIsInstanceTo(objArr, new ArrayList(), cls);
    }

    @dza
    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(@dza Object[] objArr, @dza C c2, @dza Class<R> cls) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(cls, "klass");
        for (Object obj : objArr) {
            if (cls.isInstance(obj)) {
                c2.add(obj);
            }
        }
        return c2;
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double max(Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return a80.maxOrNull(dArr);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T maxBy(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = a80.getLastIndex(tArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(t);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    R rInvoke2 = gm6Var.invoke(t2);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        t = t2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return t;
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Object maxWith(Object[] objArr, Comparator comparator) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(objArr, comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double min(Double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return a80.minOrNull(dArr);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T minBy(T[] tArr, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (tArr.length == 0) {
            return null;
        }
        T t = tArr[0];
        int lastIndex = a80.getLastIndex(tArr);
        if (lastIndex != 0) {
            R rInvoke = gm6Var.invoke(t);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    T t2 = tArr[i];
                    R rInvoke2 = gm6Var.invoke(t2);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        t = t2;
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
        }
        return t;
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Object minWith(Object[] objArr, Comparator comparator) {
        t08.checkNotNullParameter(objArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(objArr, comparator);
    }

    @dza
    public static <T> T[] plus(@dza T[] tArr, T t) {
        t08.checkNotNullParameter(tArr, "<this>");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t;
        t08.checkNotNull(tArr2);
        return tArr2;
    }

    @bq7
    private static final <T> T[] plusElement(T[] tArr, T t) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (T[]) plus(tArr, t);
    }

    public static final void sort(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static /* synthetic */ void sort$default(Comparable[] comparableArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = comparableArr.length;
        }
        sort(comparableArr, i, i2);
    }

    public static final <T> void sortWith(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static /* synthetic */ void sortWith$default(Object[] objArr, Comparator comparator, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        sortWith(objArr, comparator, i, i2);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final <T> BigDecimal sumOfBigDecimal(T[] tArr, gm6<? super T, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (T t : tArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(t));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final <T> BigInteger sumOfBigInteger(T[] tArr, gm6<? super T, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (T t : tArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(t));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return (SortedSet) a80.toCollection(tArr, new TreeSet());
    }

    @dza
    public static final Byte[] toTypedArray(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        Byte[] bArr2 = new Byte[bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    @dza
    public static final List<Byte> asList(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new a(bArr);
    }

    public static final <T> int binarySearch(@dza T[] tArr, T t, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        return Arrays.binarySearch(tArr, i, i2, t);
    }

    public static /* synthetic */ int binarySearch$default(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        return binarySearch(objArr, obj, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(byte[] bArr) {
        String string = Arrays.toString(bArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static byte[] copyInto(@dza byte[] bArr, @dza byte[] bArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(bArr2, FirebaseAnalytics.d.z);
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    @bq7
    private static final byte[] copyOf(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @bq7
    private static final byte elementAt(byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr[i];
    }

    public static void fill(@dza byte[] bArr, byte b2, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        Arrays.fill(bArr, i, i2, b2);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float max(Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return a80.maxOrNull(fArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Byte maxWith(byte[] bArr, Comparator comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(bArr, (Comparator<? super Byte>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float min(Float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return a80.minOrNull(fArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Byte minWith(byte[] bArr, Comparator comparator) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(bArr, (Comparator<? super Byte>) comparator);
    }

    public static final void sort(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (jArr.length > 1) {
            Arrays.sort(jArr);
        }
    }

    public static <T> void sortWith(@dza T[] tArr, @dza Comparator<? super T> comparator, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Arrays.sort(tArr, i, i2, comparator);
    }

    @dza
    public static final SortedSet<Byte> toSortedSet(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return (SortedSet) a80.toCollection(bArr, new TreeSet());
    }

    @dza
    public static final List<Short> asList(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return new b(sArr);
    }

    public static final int binarySearch(@dza byte[] bArr, byte b2, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        return Arrays.binarySearch(bArr, i, i2, b2);
    }

    public static /* synthetic */ int binarySearch$default(byte[] bArr, byte b2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return binarySearch(bArr, b2, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(short[] sArr) {
        String string = Arrays.toString(sArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static short[] copyInto(@dza short[] sArr, @dza short[] sArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(sArr2, FirebaseAnalytics.d.z);
        System.arraycopy(sArr, i2, sArr2, i, i3 - i2);
        return sArr2;
    }

    public static /* synthetic */ byte[] copyInto$default(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = bArr.length;
        }
        return copyInto(bArr, bArr2, i, i2, i3);
    }

    @bq7
    private static final short[] copyOf(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, sArr.length);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static byte[] copyOfRange(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        t08.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    @bq7
    private static final short elementAt(short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr[i];
    }

    public static void fill(@dza short[] sArr, short s, int i, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        Arrays.fill(sArr, i, i2, s);
    }

    public static /* synthetic */ void fill$default(byte[] bArr, byte b2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        fill(bArr, b2, i, i2);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable max(Comparable[] comparableArr) {
        t08.checkNotNullParameter(comparableArr, "<this>");
        return a80.maxOrNull(comparableArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Short maxWith(short[] sArr, Comparator comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(sArr, (Comparator<? super Short>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable min(Comparable[] comparableArr) {
        t08.checkNotNullParameter(comparableArr, "<this>");
        return a80.minOrNull(comparableArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Short minWith(short[] sArr, Comparator comparator) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(sArr, (Comparator<? super Short>) comparator);
    }

    public static final void sort(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bArr.length > 1) {
            Arrays.sort(bArr);
        }
    }

    public static /* synthetic */ void sort$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        sort(bArr, i, i2);
    }

    @dza
    public static final SortedSet<Short> toSortedSet(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return (SortedSet) a80.toCollection(sArr, new TreeSet());
    }

    @dza
    public static List<Integer> asList(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return new c(iArr);
    }

    public static final int binarySearch(@dza short[] sArr, short s, int i, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        return Arrays.binarySearch(sArr, i, i2, s);
    }

    public static /* synthetic */ int binarySearch$default(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length;
        }
        return binarySearch(sArr, s, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(int[] iArr) {
        String string = Arrays.toString(iArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static int[] copyInto(@dza int[] iArr, @dza int[] iArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iArr2, FirebaseAnalytics.d.z);
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    @bq7
    private static final int[] copyOf(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @bq7
    private static final int elementAt(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr[i];
    }

    public static void fill(@dza int[] iArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Byte max(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return a80.maxOrNull(bArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Integer maxWith(int[] iArr, Comparator comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(iArr, (Comparator<? super Integer>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Byte min(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return a80.minOrNull(bArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Integer minWith(int[] iArr, Comparator comparator) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(iArr, (Comparator<? super Integer>) comparator);
    }

    public static final void sort(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (sArr.length > 1) {
            Arrays.sort(sArr);
        }
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(byte[] bArr, gm6<? super Byte, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (byte b2 : bArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Byte.valueOf(b2)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(byte[] bArr, gm6<? super Byte, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (byte b2 : bArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Byte.valueOf(b2)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final SortedSet<Integer> toSortedSet(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return (SortedSet) a80.toCollection(iArr, new TreeSet());
    }

    @dza
    public static final Short[] toTypedArray(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        Short[] shArr = new Short[sArr.length];
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            shArr[i] = Short.valueOf(sArr[i]);
        }
        return shArr;
    }

    @dza
    public static List<Long> asList(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return new d(jArr);
    }

    public static final int binarySearch(@dza int[] iArr, int i, int i2, int i3) {
        t08.checkNotNullParameter(iArr, "<this>");
        return Arrays.binarySearch(iArr, i2, i3, i);
    }

    public static /* synthetic */ int binarySearch$default(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = iArr.length;
        }
        return binarySearch(iArr, i, i2, i3);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(long[] jArr, long[] jArr2) {
        return Arrays.equals(jArr, jArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(long[] jArr) {
        String string = Arrays.toString(jArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static long[] copyInto(@dza long[] jArr, @dza long[] jArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(jArr2, FirebaseAnalytics.d.z);
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    public static /* synthetic */ short[] copyInto$default(short[] sArr, short[] sArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = sArr.length;
        }
        return copyInto(sArr, sArr2, i, i2, i3);
    }

    @bq7
    private static final long[] copyOf(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static short[] copyOfRange(@dza short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, sArr.length);
        short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
        t08.checkNotNullExpressionValue(sArrCopyOfRange, "copyOfRange(...)");
        return sArrCopyOfRange;
    }

    @bq7
    private static final long elementAt(long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr[i];
    }

    public static void fill(@dza long[] jArr, long j, int i, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        Arrays.fill(jArr, i, i2, j);
    }

    public static /* synthetic */ void fill$default(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length;
        }
        fill(sArr, s, i, i2);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Short max(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return a80.maxOrNull(sArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Long maxWith(long[] jArr, Comparator comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(jArr, (Comparator<? super Long>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Short min(short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return a80.minOrNull(sArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Long minWith(long[] jArr, Comparator comparator) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(jArr, (Comparator<? super Long>) comparator);
    }

    @dza
    public static byte[] plus(@dza byte[] bArr, byte b2) {
        t08.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b2;
        t08.checkNotNull(bArrCopyOf);
        return bArrCopyOf;
    }

    public static final void sort(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (dArr.length > 1) {
            Arrays.sort(dArr);
        }
    }

    public static /* synthetic */ void sort$default(short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = sArr.length;
        }
        sort(sArr, i, i2);
    }

    @dza
    public static final SortedSet<Long> toSortedSet(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return (SortedSet) a80.toCollection(jArr, new TreeSet());
    }

    @dza
    public static final List<Float> asList(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return new e(fArr);
    }

    public static final int binarySearch(@dza long[] jArr, long j, int i, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        return Arrays.binarySearch(jArr, i, i2, j);
    }

    public static /* synthetic */ int binarySearch$default(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        return binarySearch(jArr, j, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(float[] fArr, float[] fArr2) {
        return Arrays.equals(fArr, fArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(float[] fArr) {
        String string = Arrays.toString(fArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static float[] copyInto(@dza float[] fArr, @dza float[] fArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(fArr2, FirebaseAnalytics.d.z);
        System.arraycopy(fArr, i2, fArr2, i, i3 - i2);
        return fArr2;
    }

    @bq7
    private static final float[] copyOf(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @bq7
    private static final float elementAt(float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr[i];
    }

    public static final void fill(@dza float[] fArr, float f2, int i, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        Arrays.fill(fArr, i, i2, f2);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Integer max(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return a80.maxOrNull(iArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float maxWith(float[] fArr, Comparator comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(fArr, (Comparator<? super Float>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Integer min(int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return a80.minOrNull(iArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float minWith(float[] fArr, Comparator comparator) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(fArr, (Comparator<? super Float>) comparator);
    }

    public static final void sort(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (fArr.length > 1) {
            Arrays.sort(fArr);
        }
    }

    @dza
    public static final SortedSet<Float> toSortedSet(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return (SortedSet) a80.toCollection(fArr, new TreeSet());
    }

    @dza
    public static List<Double> asList(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return new f(dArr);
    }

    public static final int binarySearch(@dza float[] fArr, float f2, int i, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        return Arrays.binarySearch(fArr, i, i2, f2);
    }

    public static /* synthetic */ int binarySearch$default(float[] fArr, float f2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length;
        }
        return binarySearch(fArr, f2, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(double[] dArr, double[] dArr2) {
        return Arrays.equals(dArr, dArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(double[] dArr) {
        return Arrays.hashCode(dArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(double[] dArr) {
        String string = Arrays.toString(dArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static final double[] copyInto(@dza double[] dArr, @dza double[] dArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(dArr2, FirebaseAnalytics.d.z);
        System.arraycopy(dArr, i2, dArr2, i, i3 - i2);
        return dArr2;
    }

    public static /* synthetic */ int[] copyInto$default(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        return copyInto(iArr, iArr2, i, i2, i3);
    }

    @bq7
    private static final double[] copyOf(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, dArr.length);
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static int[] copyOfRange(@dza int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, iArr.length);
        int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
        t08.checkNotNullExpressionValue(iArrCopyOfRange, "copyOfRange(...)");
        return iArrCopyOfRange;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final byte[] copyOfRangeInline(byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(bArr, i, i2);
        }
        if (i2 <= bArr.length) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
            t08.checkNotNull(bArrCopyOfRange);
            return bArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + bArr.length);
    }

    @bq7
    private static final double elementAt(double[] dArr, int i) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr[i];
    }

    public static final void fill(@dza double[] dArr, double d2, int i, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        Arrays.fill(dArr, i, i2, d2);
    }

    public static /* synthetic */ void fill$default(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = iArr.length;
        }
        fill(iArr, i, i2, i3);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Long max(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return a80.maxOrNull(jArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double maxWith(double[] dArr, Comparator comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(dArr, (Comparator<? super Double>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Long min(long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return a80.minOrNull(jArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double minWith(double[] dArr, Comparator comparator) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(dArr, (Comparator<? super Double>) comparator);
    }

    public static final void sort(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (cArr.length > 1) {
            Arrays.sort(cArr);
        }
    }

    public static /* synthetic */ void sort$default(int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = iArr.length;
        }
        sort(iArr, i, i2);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(short[] sArr, gm6<? super Short, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (short s : sArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Short.valueOf(s)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(short[] sArr, gm6<? super Short, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (short s : sArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Short.valueOf(s)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final SortedSet<Double> toSortedSet(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return (SortedSet) a80.toCollection(dArr, new TreeSet());
    }

    @dza
    public static final Integer[] toTypedArray(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    @dza
    public static final List<Boolean> asList(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return new g(zArr);
    }

    public static final int binarySearch(@dza double[] dArr, double d2, int i, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        return Arrays.binarySearch(dArr, i, i2, d2);
    }

    public static /* synthetic */ int binarySearch$default(double[] dArr, double d2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length;
        }
        return binarySearch(dArr, d2, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(boolean[] zArr, boolean[] zArr2) {
        return Arrays.equals(zArr, zArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(boolean[] zArr) {
        return Arrays.hashCode(zArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(boolean[] zArr) {
        String string = Arrays.toString(zArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static final boolean[] copyInto(@dza boolean[] zArr, @dza boolean[] zArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(zArr2, FirebaseAnalytics.d.z);
        System.arraycopy(zArr, i2, zArr2, i, i3 - i2);
        return zArr2;
    }

    @bq7
    private static final boolean[] copyOf(boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, zArr.length);
        t08.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @bq7
    private static final boolean elementAt(boolean[] zArr, int i) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr[i];
    }

    public static final void fill(@dza boolean[] zArr, boolean z, int i, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        Arrays.fill(zArr, i, i2, z);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float max(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return a80.maxOrNull(fArr);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte maxBy(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b2);
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i];
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    b2 = b3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b2);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Boolean maxWith(boolean[] zArr, Comparator comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(zArr, (Comparator<? super Boolean>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Float min(float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return a80.minOrNull(fArr);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Byte minBy(byte[] bArr, gm6<? super Byte, ? extends R> gm6Var) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (bArr.length == 0) {
            return null;
        }
        byte b2 = bArr[0];
        int lastIndex = a80.getLastIndex(bArr);
        if (lastIndex == 0) {
            return Byte.valueOf(b2);
        }
        R rInvoke = gm6Var.invoke(Byte.valueOf(b2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b3 = bArr[i];
                R rInvoke2 = gm6Var.invoke(Byte.valueOf(b3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    b2 = b3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Byte.valueOf(b2);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Boolean minWith(boolean[] zArr, Comparator comparator) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(zArr, (Comparator<? super Boolean>) comparator);
    }

    @bq7
    private static final <T extends Comparable<? super T>> void sort(T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        sort((Object[]) tArr);
    }

    @dza
    public static final SortedSet<Boolean> toSortedSet(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return (SortedSet) a80.toCollection(zArr, new TreeSet());
    }

    @dza
    public static final List<Character> asList(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return new h(cArr);
    }

    public static final int binarySearch(@dza char[] cArr, char c2, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        return Arrays.binarySearch(cArr, i, i2, c2);
    }

    public static /* synthetic */ int binarySearch$default(char[] cArr, char c2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return binarySearch(cArr, c2, i, i2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final boolean contentEquals(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    @bq7
    @nxe(version = "1.4")
    private static final int contentHashCode(char[] cArr) {
        return Arrays.hashCode(cArr);
    }

    @bq7
    @nxe(version = "1.4")
    private static final String contentToString(char[] cArr) {
        String string = Arrays.toString(cArr);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    @nxe(version = "1.3")
    public static char[] copyInto(@dza char[] cArr, @dza char[] cArr2, int i, int i2, int i3) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(cArr2, FirebaseAnalytics.d.z);
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
        return cArr2;
    }

    public static /* synthetic */ long[] copyInto$default(long[] jArr, long[] jArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = jArr.length;
        }
        return copyInto(jArr, jArr2, i, i2, i3);
    }

    @bq7
    private static final char[] copyOf(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length);
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static long[] copyOfRange(@dza long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, jArr.length);
        long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
        t08.checkNotNullExpressionValue(jArrCopyOfRange, "copyOfRange(...)");
        return jArrCopyOfRange;
    }

    @bq7
    private static final char elementAt(char[] cArr, int i) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr[i];
    }

    public static void fill(@dza char[] cArr, char c2, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        Arrays.fill(cArr, i, i2, c2);
    }

    public static /* synthetic */ void fill$default(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length;
        }
        fill(jArr, j, i, i2);
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double max(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return a80.maxOrNull(dArr);
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character maxWith(char[] cArr, Comparator comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.maxWithOrNull(cArr, (Comparator<? super Character>) comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Double min(double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return a80.minOrNull(dArr);
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character minWith(char[] cArr, Comparator comparator) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return a80.minWithOrNull(cArr, (Comparator<? super Character>) comparator);
    }

    @dza
    public static short[] plus(@dza short[] sArr, short s) {
        t08.checkNotNullParameter(sArr, "<this>");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + 1);
        sArrCopyOf[length] = s;
        t08.checkNotNull(sArrCopyOf);
        return sArrCopyOf;
    }

    public static <T> void sort(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static /* synthetic */ void sort$default(long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = jArr.length;
        }
        sort(jArr, i, i2);
    }

    @dza
    public static final SortedSet<Character> toSortedSet(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return (SortedSet) a80.toCollection(cArr, new TreeSet());
    }

    @bq7
    private static final byte[] copyOf(byte[] bArr, int i) {
        t08.checkNotNullParameter(bArr, "<this>");
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character max(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return a80.maxOrNull(cArr);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Character min(char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return a80.minOrNull(cArr);
    }

    @nxe(version = "1.4")
    public static final <T extends Comparable<? super T>> void sort(@dza T[] tArr, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        Arrays.sort(tArr, i, i2);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(int[] iArr, gm6<? super Integer, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (int i : iArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Integer.valueOf(i)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(int[] iArr, gm6<? super Integer, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (int i : iArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Integer.valueOf(i)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final <T> SortedSet<T> toSortedSet(@dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (SortedSet) a80.toCollection(tArr, new TreeSet(comparator));
    }

    @dza
    public static final Long[] toTypedArray(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    public static /* synthetic */ float[] copyInto$default(float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = fArr.length;
        }
        return copyInto(fArr, fArr2, i, i2, i3);
    }

    @bq7
    private static final short[] copyOf(short[] sArr, int i) {
        t08.checkNotNullParameter(sArr, "<this>");
        short[] sArrCopyOf = Arrays.copyOf(sArr, i);
        t08.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static final float[] copyOfRange(@dza float[] fArr, int i, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, fArr.length);
        float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i, i2);
        t08.checkNotNullExpressionValue(fArrCopyOfRange, "copyOfRange(...)");
        return fArrCopyOfRange;
    }

    public static /* synthetic */ void fill$default(float[] fArr, float f2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length;
        }
        fill(fArr, f2, i, i2);
    }

    public static final void sort(@dza byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        Arrays.sort(bArr, i, i2);
    }

    public static /* synthetic */ void sort$default(float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = fArr.length;
        }
        sort(fArr, i, i2);
    }

    @bq7
    private static final int[] copyOf(int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "<this>");
        int[] iArrCopyOf = Arrays.copyOf(iArr, i);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    public static final void sort(@dza short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        Arrays.sort(sArr, i, i2);
    }

    public static /* synthetic */ double[] copyInto$default(double[] dArr, double[] dArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = dArr.length;
        }
        return copyInto(dArr, dArr2, i, i2, i3);
    }

    @bq7
    private static final long[] copyOf(long[] jArr, int i) {
        t08.checkNotNullParameter(jArr, "<this>");
        long[] jArrCopyOf = Arrays.copyOf(jArr, i);
        t08.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static final double[] copyOfRange(@dza double[] dArr, int i, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, dArr.length);
        double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i, i2);
        t08.checkNotNullExpressionValue(dArrCopyOfRange, "copyOfRange(...)");
        return dArrCopyOfRange;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final short[] copyOfRangeInline(short[] sArr, int i, int i2) {
        t08.checkNotNullParameter(sArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(sArr, i, i2);
        }
        if (i2 <= sArr.length) {
            short[] sArrCopyOfRange = Arrays.copyOfRange(sArr, i, i2);
            t08.checkNotNull(sArrCopyOfRange);
            return sArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + sArr.length);
    }

    public static /* synthetic */ void fill$default(double[] dArr, double d2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length;
        }
        fill(dArr, d2, i, i2);
    }

    @dza
    public static int[] plus(@dza int[] iArr, int i) {
        t08.checkNotNullParameter(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i;
        t08.checkNotNull(iArrCopyOf);
        return iArrCopyOf;
    }

    public static void sort(@dza int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        Arrays.sort(iArr, i, i2);
    }

    public static /* synthetic */ void sort$default(double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = dArr.length;
        }
        sort(dArr, i, i2);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(long[] jArr, gm6<? super Long, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (long j : jArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Long.valueOf(j)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(long[] jArr, gm6<? super Long, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (long j : jArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Long.valueOf(j)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final Float[] toTypedArray(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    @bq7
    private static final float[] copyOf(float[] fArr, int i) {
        t08.checkNotNullParameter(fArr, "<this>");
        float[] fArrCopyOf = Arrays.copyOf(fArr, i);
        t08.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    public static void sort(@dza long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        Arrays.sort(jArr, i, i2);
    }

    public static /* synthetic */ boolean[] copyInto$default(boolean[] zArr, boolean[] zArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = zArr.length;
        }
        return copyInto(zArr, zArr2, i, i2, i3);
    }

    @bq7
    private static final double[] copyOf(double[] dArr, int i) {
        t08.checkNotNullParameter(dArr, "<this>");
        double[] dArrCopyOf = Arrays.copyOf(dArr, i);
        t08.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static final boolean[] copyOfRange(@dza boolean[] zArr, int i, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, zArr.length);
        boolean[] zArrCopyOfRange = Arrays.copyOfRange(zArr, i, i2);
        t08.checkNotNullExpressionValue(zArrCopyOfRange, "copyOfRange(...)");
        return zArrCopyOfRange;
    }

    public static /* synthetic */ void fill$default(boolean[] zArr, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = zArr.length;
        }
        fill(zArr, z, i, i2);
    }

    public static void sort(@dza float[] fArr, int i, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        Arrays.sort(fArr, i, i2);
    }

    public static /* synthetic */ void sort$default(char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = cArr.length;
        }
        sort(cArr, i, i2);
    }

    @bq7
    private static final boolean[] copyOf(boolean[] zArr, int i) {
        t08.checkNotNullParameter(zArr, "<this>");
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, i);
        t08.checkNotNullExpressionValue(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    public static final void sort(@dza double[] dArr, int i, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        Arrays.sort(dArr, i, i2);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(float[] fArr, gm6<? super Float, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (float f2 : fArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Float.valueOf(f2)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(float[] fArr, gm6<? super Float, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (float f2 : fArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Float.valueOf(f2)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final Double[] toTypedArray(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    public static /* synthetic */ char[] copyInto$default(char[] cArr, char[] cArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = cArr.length;
        }
        return copyInto(cArr, cArr2, i, i2, i3);
    }

    @bq7
    private static final char[] copyOf(char[] cArr, int i) {
        t08.checkNotNullParameter(cArr, "<this>");
        char[] cArrCopyOf = Arrays.copyOf(cArr, i);
        t08.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @dza
    @fb8(name = "copyOfRange")
    @nxe(version = "1.3")
    @o1d
    public static final char[] copyOfRange(@dza char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        o70.copyOfRangeToIndexCheck(i2, cArr.length);
        char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i, i2);
        t08.checkNotNullExpressionValue(cArrCopyOfRange, "copyOfRange(...)");
        return cArrCopyOfRange;
    }

    public static /* synthetic */ void fill$default(char[] cArr, char c2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        fill(cArr, c2, i, i2);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Short maxBy(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s);
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(s));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                R rInvoke2 = gm6Var.invoke(Short.valueOf(s2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    s = s2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Short minBy(short[] sArr, gm6<? super Short, ? extends R> gm6Var) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (sArr.length == 0) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = a80.getLastIndex(sArr);
        if (lastIndex == 0) {
            return Short.valueOf(s);
        }
        R rInvoke = gm6Var.invoke(Short.valueOf(s));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                R rInvoke2 = gm6Var.invoke(Short.valueOf(s2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    s = s2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Short.valueOf(s);
    }

    @dza
    public static long[] plus(@dza long[] jArr, long j) {
        t08.checkNotNullParameter(jArr, "<this>");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        jArrCopyOf[length] = j;
        t08.checkNotNull(jArrCopyOf);
        return jArrCopyOf;
    }

    public static final void sort(@dza char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        Arrays.sort(cArr, i, i2);
    }

    public static /* synthetic */ void sort$default(Object[] objArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = objArr.length;
        }
        sort(objArr, i, i2);
    }

    @bq7
    private static final <T> T[] copyOf(T[] tArr, int i) {
        t08.checkNotNullParameter(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        t08.checkNotNullExpressionValue(tArr2, "copyOf(...)");
        return tArr2;
    }

    public static final <T> void sort(@dza T[] tArr, int i, int i2) {
        t08.checkNotNullParameter(tArr, "<this>");
        Arrays.sort(tArr, i, i2);
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final int[] copyOfRangeInline(int[] iArr, int i, int i2) {
        t08.checkNotNullParameter(iArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(iArr, i, i2);
        }
        if (i2 <= iArr.length) {
            int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, i, i2);
            t08.checkNotNull(iArrCopyOfRange);
            return iArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + iArr.length);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(double[] dArr, gm6<? super Double, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (double d2 : dArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Double.valueOf(d2)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(double[] dArr, gm6<? super Double, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (double d2 : dArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Double.valueOf(d2)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final Boolean[] toTypedArray(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    @dza
    public static final float[] plus(@dza float[] fArr, float f2) {
        t08.checkNotNullParameter(fArr, "<this>");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        fArrCopyOf[length] = f2;
        t08.checkNotNull(fArrCopyOf);
        return fArrCopyOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(boolean[] zArr, gm6<? super Boolean, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (boolean z : zArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Boolean.valueOf(z)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(boolean[] zArr, gm6<? super Boolean, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (boolean z : zArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Boolean.valueOf(z)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final Character[] toTypedArray(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        Character[] chArr = new Character[cArr.length];
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            chArr[i] = Character.valueOf(cArr[i]);
        }
        return chArr;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final long[] copyOfRangeInline(long[] jArr, int i, int i2) {
        t08.checkNotNullParameter(jArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(jArr, i, i2);
        }
        if (i2 <= jArr.length) {
            long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, i, i2);
            t08.checkNotNull(jArrCopyOfRange);
            return jArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + jArr.length);
    }

    @dza
    public static final double[] plus(@dza double[] dArr, double d2) {
        t08.checkNotNullParameter(dArr, "<this>");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
        dArrCopyOf[length] = d2;
        t08.checkNotNull(dArrCopyOf);
        return dArrCopyOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final BigDecimal sumOfBigDecimal(char[] cArr, gm6<? super Character, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        for (char c2 : cArr) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(Character.valueOf(c2)));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final BigInteger sumOfBigInteger(char[] cArr, gm6<? super Character, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        for (char c2 : cArr) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(Character.valueOf(c2)));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer maxBy(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i);
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(i));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(i3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    i = i3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Integer minBy(int[] iArr, gm6<? super Integer, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (iArr.length == 0) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = a80.getLastIndex(iArr);
        if (lastIndex == 0) {
            return Integer.valueOf(i);
        }
        R rInvoke = gm6Var.invoke(Integer.valueOf(i));
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                R rInvoke2 = gm6Var.invoke(Integer.valueOf(i3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    i = i3;
                    rInvoke = rInvoke2;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return Integer.valueOf(i);
    }

    @dza
    public static final boolean[] plus(@dza boolean[] zArr, boolean z) {
        t08.checkNotNullParameter(zArr, "<this>");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        zArrCopyOf[length] = z;
        t08.checkNotNull(zArrCopyOf);
        return zArrCopyOf;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final float[] copyOfRangeInline(float[] fArr, int i, int i2) {
        t08.checkNotNullParameter(fArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(fArr, i, i2);
        }
        if (i2 <= fArr.length) {
            float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, i, i2);
            t08.checkNotNull(fArrCopyOfRange);
            return fArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + fArr.length);
    }

    @dza
    public static final char[] plus(@dza char[] cArr, char c2) {
        t08.checkNotNullParameter(cArr, "<this>");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + 1);
        cArrCopyOf[length] = c2;
        t08.checkNotNull(cArrCopyOf);
        return cArrCopyOf;
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Long maxBy(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j);
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(j));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                R rInvoke2 = gm6Var.invoke(Long.valueOf(j2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    j = j2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Long minBy(long[] jArr, gm6<? super Long, ? extends R> gm6Var) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (jArr.length == 0) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = a80.getLastIndex(jArr);
        if (lastIndex == 0) {
            return Long.valueOf(j);
        }
        R rInvoke = gm6Var.invoke(Long.valueOf(j));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                R rInvoke2 = gm6Var.invoke(Long.valueOf(j2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    j = j2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Long.valueOf(j);
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final double[] copyOfRangeInline(double[] dArr, int i, int i2) {
        t08.checkNotNullParameter(dArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(dArr, i, i2);
        }
        if (i2 <= dArr.length) {
            double[] dArrCopyOfRange = Arrays.copyOfRange(dArr, i, i2);
            t08.checkNotNull(dArrCopyOfRange);
            return dArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + dArr.length);
    }

    @dza
    public static final <T> T[] plus(@dza T[] tArr, @dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, collection.size() + length);
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            tArr2[length] = it.next();
            length++;
        }
        t08.checkNotNull(tArr2);
        return tArr2;
    }

    @dza
    public static final byte[] plus(@dza byte[] bArr, @dza Collection<Byte> collection) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, collection.size() + length);
        Iterator<Byte> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[length] = it.next().byteValue();
            length++;
        }
        t08.checkNotNull(bArrCopyOf);
        return bArrCopyOf;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final boolean[] copyOfRangeInline(boolean[] zArr, int i, int i2) {
        t08.checkNotNullParameter(zArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(zArr, i, i2);
        }
        if (i2 <= zArr.length) {
            boolean[] zArrCopyOfRange = Arrays.copyOfRange(zArr, i, i2);
            t08.checkNotNull(zArrCopyOfRange);
            return zArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + zArr.length);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Float maxBy(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = a80.getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f2);
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(f2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i];
                R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    f2 = f3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f2);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Float minBy(float[] fArr, gm6<? super Float, ? extends R> gm6Var) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (fArr.length == 0) {
            return null;
        }
        float f2 = fArr[0];
        int lastIndex = a80.getLastIndex(fArr);
        if (lastIndex == 0) {
            return Float.valueOf(f2);
        }
        R rInvoke = gm6Var.invoke(Float.valueOf(f2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                float f3 = fArr[i];
                R rInvoke2 = gm6Var.invoke(Float.valueOf(f3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    f2 = f3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(f2);
    }

    @dza
    public static final short[] plus(@dza short[] sArr, @dza Collection<Short> collection) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, collection.size() + length);
        Iterator<Short> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[length] = it.next().shortValue();
            length++;
        }
        t08.checkNotNull(sArrCopyOf);
        return sArrCopyOf;
    }

    @fb8(name = "copyOfRangeInline")
    @bq7
    private static final char[] copyOfRangeInline(char[] cArr, int i, int i2) {
        t08.checkNotNullParameter(cArr, "<this>");
        if (bgc.apiVersionIsAtLeast(1, 3, 0)) {
            return copyOfRange(cArr, i, i2);
        }
        if (i2 <= cArr.length) {
            char[] cArrCopyOfRange = Arrays.copyOfRange(cArr, i, i2);
            t08.checkNotNull(cArrCopyOfRange);
            return cArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex: " + i2 + ", size: " + cArr.length);
    }

    @dza
    public static final int[] plus(@dza int[] iArr, @dza Collection<Integer> collection) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, collection.size() + length);
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[length] = it.next().intValue();
            length++;
        }
        t08.checkNotNull(iArrCopyOf);
        return iArrCopyOf;
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Double maxBy(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = a80.getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d2);
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(d2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i];
                R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    d2 = d3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d2);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Double minBy(double[] dArr, gm6<? super Double, ? extends R> gm6Var) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (dArr.length == 0) {
            return null;
        }
        double d2 = dArr[0];
        int lastIndex = a80.getLastIndex(dArr);
        if (lastIndex == 0) {
            return Double.valueOf(d2);
        }
        R rInvoke = gm6Var.invoke(Double.valueOf(d2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                double d3 = dArr[i];
                R rInvoke2 = gm6Var.invoke(Double.valueOf(d3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    d2 = d3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(d2);
    }

    @dza
    public static final long[] plus(@dza long[] jArr, @dza Collection<Long> collection) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, collection.size() + length);
        Iterator<Long> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[length] = it.next().longValue();
            length++;
        }
        t08.checkNotNull(jArrCopyOf);
        return jArrCopyOf;
    }

    @dza
    public static final float[] plus(@dza float[] fArr, @dza Collection<Float> collection) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, collection.size() + length);
        Iterator<Float> it = collection.iterator();
        while (it.hasNext()) {
            fArrCopyOf[length] = it.next().floatValue();
            length++;
        }
        t08.checkNotNull(fArrCopyOf);
        return fArrCopyOf;
    }

    @dza
    public static final double[] plus(@dza double[] dArr, @dza Collection<Double> collection) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, collection.size() + length);
        Iterator<Double> it = collection.iterator();
        while (it.hasNext()) {
            dArrCopyOf[length] = it.next().doubleValue();
            length++;
        }
        t08.checkNotNull(dArrCopyOf);
        return dArrCopyOf;
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean maxBy(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = a80.getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    z = z2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Boolean minBy(boolean[] zArr, gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (zArr.length == 0) {
            return null;
        }
        boolean z = zArr[0];
        int lastIndex = a80.getLastIndex(zArr);
        if (lastIndex == 0) {
            return Boolean.valueOf(z);
        }
        R rInvoke = gm6Var.invoke(Boolean.valueOf(z));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                boolean z2 = zArr[i];
                R rInvoke2 = gm6Var.invoke(Boolean.valueOf(z2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    z = z2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Boolean.valueOf(z);
    }

    @dza
    public static final boolean[] plus(@dza boolean[] zArr, @dza Collection<Boolean> collection) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, collection.size() + length);
        Iterator<Boolean> it = collection.iterator();
        while (it.hasNext()) {
            zArrCopyOf[length] = it.next().booleanValue();
            length++;
        }
        t08.checkNotNull(zArrCopyOf);
        return zArrCopyOf;
    }

    @dza
    public static final char[] plus(@dza char[] cArr, @dza Collection<Character> collection) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(collection, "elements");
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, collection.size() + length);
        Iterator<Character> it = collection.iterator();
        while (it.hasNext()) {
            cArrCopyOf[length] = it.next().charValue();
            length++;
        }
        t08.checkNotNull(cArrCopyOf);
        return cArrCopyOf;
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character maxBy(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = a80.getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c2);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(c2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i];
                R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    c2 = c3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c2);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <R extends Comparable<? super R>> Character minBy(char[] cArr, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (cArr.length == 0) {
            return null;
        }
        char c2 = cArr[0];
        int lastIndex = a80.getLastIndex(cArr);
        if (lastIndex == 0) {
            return Character.valueOf(c2);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(c2));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char c3 = cArr[i];
                R rInvoke2 = gm6Var.invoke(Character.valueOf(c3));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    c2 = c3;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(c2);
    }

    @dza
    public static final <T> T[] plus(@dza T[] tArr, @dza T[] tArr2) {
        t08.checkNotNullParameter(tArr, "<this>");
        t08.checkNotNullParameter(tArr2, "elements");
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, tArr3, length, length2);
        t08.checkNotNull(tArr3);
        return tArr3;
    }

    @dza
    public static byte[] plus(@dza byte[] bArr, @dza byte[] bArr2) {
        t08.checkNotNullParameter(bArr, "<this>");
        t08.checkNotNullParameter(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        t08.checkNotNull(bArrCopyOf);
        return bArrCopyOf;
    }

    @dza
    public static short[] plus(@dza short[] sArr, @dza short[] sArr2) {
        t08.checkNotNullParameter(sArr, "<this>");
        t08.checkNotNullParameter(sArr2, "elements");
        int length = sArr.length;
        int length2 = sArr2.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
        System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
        t08.checkNotNull(sArrCopyOf);
        return sArrCopyOf;
    }

    @dza
    public static int[] plus(@dza int[] iArr, @dza int[] iArr2) {
        t08.checkNotNullParameter(iArr, "<this>");
        t08.checkNotNullParameter(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        t08.checkNotNull(iArrCopyOf);
        return iArrCopyOf;
    }

    @dza
    public static long[] plus(@dza long[] jArr, @dza long[] jArr2) {
        t08.checkNotNullParameter(jArr, "<this>");
        t08.checkNotNullParameter(jArr2, "elements");
        int length = jArr.length;
        int length2 = jArr2.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
        t08.checkNotNull(jArrCopyOf);
        return jArrCopyOf;
    }

    @dza
    public static final float[] plus(@dza float[] fArr, @dza float[] fArr2) {
        t08.checkNotNullParameter(fArr, "<this>");
        t08.checkNotNullParameter(fArr2, "elements");
        int length = fArr.length;
        int length2 = fArr2.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
        t08.checkNotNull(fArrCopyOf);
        return fArrCopyOf;
    }

    @dza
    public static final double[] plus(@dza double[] dArr, @dza double[] dArr2) {
        t08.checkNotNullParameter(dArr, "<this>");
        t08.checkNotNullParameter(dArr2, "elements");
        int length = dArr.length;
        int length2 = dArr2.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
        t08.checkNotNull(dArrCopyOf);
        return dArrCopyOf;
    }

    @dza
    public static final boolean[] plus(@dza boolean[] zArr, @dza boolean[] zArr2) {
        t08.checkNotNullParameter(zArr, "<this>");
        t08.checkNotNullParameter(zArr2, "elements");
        int length = zArr.length;
        int length2 = zArr2.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
        t08.checkNotNull(zArrCopyOf);
        return zArrCopyOf;
    }

    @dza
    public static final char[] plus(@dza char[] cArr, @dza char[] cArr2) {
        t08.checkNotNullParameter(cArr, "<this>");
        t08.checkNotNullParameter(cArr2, "elements");
        int length = cArr.length;
        int length2 = cArr2.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
        System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
        t08.checkNotNull(cArrCopyOf);
        return cArrCopyOf;
    }
}
