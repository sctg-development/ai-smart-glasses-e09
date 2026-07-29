package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Collections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,3686:1\n295#1,2:3687\n528#1,7:3689\n543#1,6:3696\n865#1,2:3703\n796#1:3705\n1872#1,2:3706\n797#1,2:3708\n1874#1:3710\n799#1:3711\n1872#1,3:3712\n817#1,2:3715\n855#1,2:3717\n1261#1,4:3727\n1230#1,4:3731\n1246#1,4:3735\n1293#1,4:3739\n1454#1,5:3743\n1469#1,5:3748\n1510#1,3:3753\n1513#1,3:3763\n1528#1,3:3766\n1531#1,3:3776\n1628#1,3:3793\n1598#1,4:3796\n1587#1:3800\n1872#1,2:3801\n1874#1:3804\n1588#1:3805\n1872#1,3:3806\n1619#1:3809\n1863#1:3810\n1864#1:3812\n1620#1:3813\n1863#1,2:3814\n1872#1,3:3816\n2853#1,3:3819\n2856#1,6:3823\n2878#1,3:3829\n2881#1,7:3833\n865#1,2:3840\n827#1:3842\n855#1,2:3843\n827#1:3845\n855#1,2:3846\n827#1:3848\n855#1,2:3849\n3408#1,8:3855\n3436#1,7:3863\n3467#1,10:3870\n1#2:3702\n1#2:3803\n1#2:3811\n1#2:3822\n1#2:3832\n37#3:3719\n36#3,3:3720\n37#3:3723\n36#3,3:3724\n381#4,7:3756\n381#4,7:3769\n381#4,7:3779\n381#4,7:3786\n32#5,2:3851\n32#5,2:3853\n*S KotlinDebug\n*F\n+ 1 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n174#1:3687,2\n184#1:3689,7\n194#1:3696,6\n774#1:3703,2\n785#1:3705\n785#1:3706,2\n785#1:3708,2\n785#1:3710\n785#1:3711\n796#1:3712,3\n808#1:3715,2\n827#1:3717,2\n1188#1:3727,4\n1203#1:3731,4\n1217#1:3735,4\n1280#1:3739,4\n1368#1:3743,5\n1381#1:3748,5\n1485#1:3753,3\n1485#1:3763,3\n1498#1:3766,3\n1498#1:3776,3\n1557#1:3793,3\n1567#1:3796,4\n1577#1:3800\n1577#1:3801,2\n1577#1:3804\n1577#1:3805\n1587#1:3806,3\n1611#1:3809\n1611#1:3810\n1611#1:3812\n1611#1:3813\n1619#1:3814,2\n2653#1:3816,3\n2953#1:3819,3\n2953#1:3823,6\n2970#1:3829,3\n2970#1:3833,7\n3146#1:3840,2\n3154#1:3842\n3154#1:3843,2\n3164#1:3845\n3164#1:3846,2\n3174#1:3848\n3174#1:3849,2\n3397#1:3855,8\n3425#1:3863,7\n3454#1:3870,10\n1577#1:3803\n1611#1:3811\n2953#1:3822\n2970#1:3832\n1040#1:3719\n1040#1:3720,3\n1083#1:3723\n1083#1:3724,3\n1485#1:3756,7\n1498#1:3769,7\n1512#1:3779,7\n1530#1:3786,7\n3342#1:3851,2\n3384#1:3853,2\n*E\n"})
public class d92 extends a92 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,22:1\n3527#2:23\n*E\n"})
    public static final class a<T> implements yfe<T> {
        public final /* synthetic */ Iterable a;

        public a(Iterable iterable) {
            this.a = iterable;
        }

        @Override // defpackage.yfe
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, K] */
    public static final class b<K, T> implements jz6<T, K> {
        public final /* synthetic */ Iterable<T> a;
        public final /* synthetic */ gm6<T, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Iterable<? extends T> iterable, gm6<? super T, ? extends K> gm6Var) {
            this.a = iterable;
            this.b = gm6Var;
        }

        @Override // defpackage.jz6
        public K keyOf(T t) {
            return this.b.invoke(t);
        }

        @Override // defpackage.jz6
        public Iterator<T> sourceIterator() {
            return this.a.iterator();
        }
    }

    public static final <T> boolean all(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (!gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean any(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? !((Collection) iterable).isEmpty() : iterable.iterator().hasNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> Iterable<T> asIterable(Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable;
    }

    @dza
    public static <T> yfe<T> asSequence(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return new a(iterable);
    }

    @dza
    public static final <T, K, V> Map<K, V> associate(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(iterable, 10)), 16));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(it.next());
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K> Map<K, T> associateBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(iterable, 10)), 16));
        for (T t : iterable) {
            linkedHashMap.put(gm6Var.invoke(t), t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(@dza Iterable<? extends T> iterable, @dza M m, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : iterable) {
            m.put(gm6Var.invoke(t), t);
        }
        return m;
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(@dza Iterable<? extends T> iterable, @dza M m, @dza gm6<? super T, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(it.next());
            m.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m;
    }

    @dza
    @nxe(version = "1.3")
    public static final <K, V> Map<K, V> associateWith(@dza Iterable<? extends K> iterable, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(iterable, 10)), 16));
        for (K k : iterable) {
            linkedHashMap.put(k, gm6Var.invoke(k));
        }
        return linkedHashMap;
    }

    @dza
    @nxe(version = "1.3")
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(@dza Iterable<? extends K> iterable, @dza M m, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (K k : iterable) {
            m.put(k, gm6Var.invoke(k));
        }
        return m;
    }

    @fb8(name = "averageOfByte")
    public static final double averageOfByte(@dza Iterable<Byte> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        double dByteValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dByteValue += (double) it.next().byteValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / ((double) i);
    }

    @fb8(name = "averageOfDouble")
    public static final double averageOfDouble(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / ((double) i);
    }

    @fb8(name = "averageOfFloat")
    public static double averageOfFloat(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dFloatValue += (double) it.next().floatValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / ((double) i);
    }

    @fb8(name = "averageOfInt")
    public static final double averageOfInt(@dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        double dIntValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dIntValue += (double) it.next().intValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / ((double) i);
    }

    @fb8(name = "averageOfLong")
    public static final double averageOfLong(@dza Iterable<Long> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        double dLongValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dLongValue += it.next().longValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / ((double) i);
    }

    @fb8(name = "averageOfShort")
    public static final double averageOfShort(@dza Iterable<Short> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        double dShortValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dShortValue += (double) it.next().shortValue();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / ((double) i);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> List<List<T>> chunked(@dza Iterable<? extends T> iterable, int i) {
        t08.checkNotNullParameter(iterable, "<this>");
        return windowed(iterable, i, i, true);
    }

    @bq7
    private static final <T> T component1(List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(0);
    }

    @bq7
    private static final <T> T component2(List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(1);
    }

    @bq7
    private static final <T> T component3(List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(2);
    }

    @bq7
    private static final <T> T component4(List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(3);
    }

    @bq7
    private static final <T> T component5(List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(4);
    }

    public static <T> boolean contains(@dza Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t);
        }
        return indexOf(iterable, t) >= 0;
    }

    public static final <T> int count(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                t82.throwCountOverflow();
            }
        }
        return i;
    }

    @dza
    public static <T> List<T> distinct(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return toList(toMutableSet(iterable));
    }

    @dza
    public static final <T, K> List<T> distinctBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (hashSet.add(gm6Var.invoke(t))) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> drop(@dza Iterable<? extends T> iterable, int i) {
        ArrayList arrayList;
        t08.checkNotNullParameter(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return toList(iterable);
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size() - i;
            if (size <= 0) {
                return t82.emptyList();
            }
            if (size == 1) {
                return s82.listOf(last(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    List list = (List) iterable;
                    int size2 = list.size();
                    while (i < size2) {
                        arrayList.add(list.get(i));
                        i++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        int i2 = 0;
        for (T t : iterable) {
            if (i2 >= i) {
                arrayList.add(t);
            } else {
                i2++;
            }
        }
        return t82.optimizeReadOnlyList(arrayList);
    }

    @dza
    public static <T> List<T> dropLast(@dza List<? extends T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        if (i >= 0) {
            return take(list, y6d.coerceAtLeast(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    @dza
    public static final <T> List<T> dropLastWhile(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (!gm6Var.invoke(listIterator.previous()).booleanValue()) {
                    return take(list, listIterator.nextIndex() + 1);
                }
            }
        }
        return t82.emptyList();
    }

    @dza
    public static final <T> List<T> dropWhile(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (T t : iterable) {
            if (z) {
                arrayList.add(t);
            } else if (!gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
                z = true;
            }
        }
        return arrayList;
    }

    public static final <T> T elementAt(@dza Iterable<? extends T> iterable, final int i) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof List ? (T) ((List) iterable).get(i) : (T) elementAtOrElse(iterable, i, new gm6() { // from class: c92
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return d92.elementAt$lambda$0$CollectionsKt___CollectionsKt(i, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object elementAt$lambda$0$CollectionsKt___CollectionsKt(int i, int i2) {
        throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + i + jo7.c);
    }

    public static final <T> T elementAtOrElse(@dza Iterable<? extends T> iterable, int i, @dza gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            return (i < 0 || i >= list.size()) ? gm6Var.invoke(Integer.valueOf(i)) : (T) list.get(i);
        }
        if (i < 0) {
            return gm6Var.invoke(Integer.valueOf(i));
        }
        int i2 = 0;
        for (T t : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return gm6Var.invoke(Integer.valueOf(i));
    }

    @k1b
    public static final <T> T elementAtOrNull(@dza Iterable<? extends T> iterable, int i) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) getOrNull((List) iterable, i);
        }
        if (i < 0) {
            return null;
        }
        int i2 = 0;
        for (T t : iterable) {
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return null;
    }

    @dza
    public static final <T> List<T> filter(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> filterIndexed(@dza Iterable<? extends T> iterable, @dza wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (wm6Var.invoke(Integer.valueOf(i), t).booleanValue()) {
                arrayList.add(t);
            }
            i = i2;
        }
        return arrayList;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterIndexedTo(@dza Iterable<? extends T> iterable, @dza C c, @dza wm6<? super Integer, ? super T, Boolean> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (wm6Var.invoke(Integer.valueOf(i), t).booleanValue()) {
                c.add(t);
            }
            i = i2;
        }
        return c;
    }

    public static final /* synthetic */ <R> List<R> filterIsInstance(Iterable<?> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            t08.reifiedOperationMarker(3, "R");
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final /* synthetic */ <R, C extends Collection<? super R>> C filterIsInstanceTo(Iterable<?> iterable, C c) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        for (Object obj : iterable) {
            t08.reifiedOperationMarker(3, "R");
            if (obj != null) {
                c.add(obj);
            }
        }
        return c;
    }

    @dza
    public static final <T> List<T> filterNot(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> filterNotNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return (List) filterNotNullTo(iterable, new ArrayList());
    }

    @dza
    public static final <C extends Collection<? super T>, T> C filterNotNullTo(@dza Iterable<? extends T> iterable, @dza C c) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        for (T t : iterable) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterNotTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : iterable) {
            if (!gm6Var.invoke(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C filterTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                c.add(t);
            }
        }
        return c;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @bq7
    private static final <T> T find(Iterable<? extends T> iterable, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    @bq7
    private static final <T> T findLast(Iterable<? extends T> iterable, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        for (T t2 : iterable) {
            if (gm6Var.invoke(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    public static <T> T first(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) first((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOf(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                if (rInvoke != null) {
                    return rInvoke;
                }
                throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
            }
        }
        rInvoke = null;
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
    }

    @bq7
    @nxe(version = "1.5")
    private static final <T, R> R firstNotNullOfOrNull(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @k1b
    public static <T> T firstOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(0);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    @dza
    public static final <T, R> List<R> flatMap(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <T, R> List<R> flatMapIndexedIterable(Iterable<? extends T> iterable, wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedIterableTo(Iterable<? extends T> iterable, C c, wm6<? super Integer, ? super T, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedSequence")
    @nxe(version = "1.4")
    private static final <T, R> List<R> flatMapIndexedSequence(Iterable<? extends T> iterable, wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedSequenceTo")
    @nxe(version = "1.4")
    private static final <T, R, C extends Collection<? super R>> C flatMapIndexedSequenceTo(Iterable<? extends T> iterable, C c, wm6<? super Integer, ? super T, ? extends yfe<? extends R>> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            y82.addAll(c, wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequence")
    @nxe(version = "1.4")
    public static final <T, R> List<R> flatMapSequence(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequenceTo")
    @nxe(version = "1.4")
    public static final <T, R, C extends Collection<? super R>> C flatMapSequenceTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            y82.addAll(c, gm6Var.invoke(it.next()));
        }
        return c;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C flatMapTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            y82.addAll(c, gm6Var.invoke(it.next()));
        }
        return c;
    }

    public static final <T, R> R fold(@dza Iterable<? extends T> iterable, R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = wm6Var.invoke(r, it.next());
        }
        return r;
    }

    public static final <T, R> R foldIndexed(@dza Iterable<? extends T> iterable, R r, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            r = an6Var.invoke(Integer.valueOf(i), r, t);
            i = i2;
        }
        return r;
    }

    public static final <T, R> R foldRight(@dza List<? extends T> list, R r, @dza wm6<? super T, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r = wm6Var.invoke(listIterator.previous(), r);
            }
        }
        return r;
    }

    public static final <T, R> R foldRightIndexed(@dza List<? extends T> list, R r, @dza an6<? super Integer, ? super T, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (!list.isEmpty()) {
            ListIterator<? extends T> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                r = an6Var.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), r);
            }
        }
        return r;
    }

    @m77
    public static final <T> void forEach(@dza Iterable<? extends T> iterable, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
    }

    public static final <T> void forEachIndexed(@dza Iterable<? extends T> iterable, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            wm6Var.invoke(Integer.valueOf(i), t);
            i = i2;
        }
    }

    @bq7
    private static final <T> T getOrElse(List<? extends T> list, int i, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= list.size()) ? gm6Var.invoke(Integer.valueOf(i)) : list.get(i);
    }

    @k1b
    public static <T> T getOrNull(@dza List<? extends T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    @dza
    public static final <T, K> Map<K, List<T>> groupBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : iterable) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return linkedHashMap;
    }

    @dza
    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(@dza Iterable<? extends T> iterable, @dza M m, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (T t : iterable) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(t);
        }
        return m;
    }

    @dza
    @nxe(version = "1.1")
    public static final <T, K> jz6<T, K> groupingBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        return new b(iterable, gm6Var);
    }

    public static final <T> int indexOf(@dza Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t);
        }
        int i = 0;
        for (T t2 : iterable) {
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            if (t08.areEqual(t, t2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int indexOfFirst(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i = 0;
        for (T t : iterable) {
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (gm6Var.invoke(t).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int indexOfLast(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i = -1;
        int i2 = 0;
        for (T t : iterable) {
            if (i2 < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            if (gm6Var.invoke(t).booleanValue()) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    @dza
    public static <T> Set<T> intersect(@dza Iterable<? extends T> iterable, @dza Iterable<? extends T> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "other");
        Set<T> mutableSet = toMutableSet(iterable);
        y82.retainAll(mutableSet, iterable2);
        return mutableSet;
    }

    @dza
    public static final <T, A extends Appendable> A joinTo(@dza Iterable<? extends T> iterable, @dza A a2, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) throws IOException {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(a2, "buffer");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        a2.append(charSequence2);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                a2.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            jlf.appendElement(a2, t, gm6Var);
        }
        if (i >= 0 && i2 > i) {
            a2.append(charSequence4);
        }
        a2.append(charSequence3);
        return a2;
    }

    @dza
    public static final <T> String joinToString(@dza Iterable<? extends T> iterable, @dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3, int i, @dza CharSequence charSequence4, @k1b gm6<? super T, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(charSequence, "separator");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "postfix");
        t08.checkNotNullParameter(charSequence4, "truncated");
        return ((StringBuilder) joinTo(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, gm6Var)).toString();
    }

    public static /* synthetic */ String joinToString$default(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            gm6Var = null;
        }
        return joinToString(iterable, charSequence, charSequence5, charSequence6, i3, charSequence7, gm6Var);
    }

    public static final <T> T last(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) last((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static final <T> int lastIndexOf(@dza Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).lastIndexOf(t);
        }
        int i = -1;
        int i2 = 0;
        for (T t2 : iterable) {
            if (i2 < 0) {
                t82.throwIndexOverflow();
            }
            if (t08.areEqual(t, t2)) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    @k1b
    public static final <T> T lastOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return (T) list.get(list.size() - 1);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    @dza
    public static final <T, R> List<R> map(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterable, 10));
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @dza
    public static final <T, R> List<R> mapIndexed(@dza Iterable<? extends T> iterable, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterable, 10));
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            arrayList.add(wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return arrayList;
    }

    @dza
    public static final <T, R> List<R> mapIndexedNotNull(@dza Iterable<? extends T> iterable, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            R rInvoke = wm6Var.invoke(Integer.valueOf(i), t);
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i = i2;
        }
        return arrayList;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(@dza Iterable<? extends T> iterable, @dza C c, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            R rInvoke = wm6Var.invoke(Integer.valueOf(i), t);
            if (rInvoke != null) {
                c.add(rInvoke);
            }
            i = i2;
        }
        return c;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(@dza Iterable<? extends T> iterable, @dza C c, @dza wm6<? super Integer, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        for (T t : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            c.add(wm6Var.invoke(Integer.valueOf(i), t));
            i = i2;
        }
        return c;
    }

    @dza
    public static final <T, R> List<R> mapNotNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                c.add(rInvoke);
            }
        }
        return c;
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C mapTo(@dza Iterable<? extends T> iterable, @dza C c, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(gm6Var.invoke(it.next()));
        }
        return c;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T maxByOrNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double maxOf(Iterable<? extends T> iterable, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Double m1270maxOfOrNull(Iterable<? extends T> iterable, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWith(Iterable<? extends T> iterable, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R maxOfWithOrNull(Iterable<? extends T> iterable, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Double m1272maxOrNull(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final double maxOrThrow(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T maxWithOrNull(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T maxWithOrThrow(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @nxe(version = "1.4")
    @k1b
    public static final <T, R extends Comparable<? super R>> T minByOrNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [T] */
    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <T, R extends Comparable<? super R>> T minByOrThrow(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        R rInvoke = gm6Var.invoke(next);
        do {
            T next2 = it.next();
            R rInvoke2 = gm6Var.invoke(next2);
            next = next;
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
                next = next2;
            }
        } while (it.hasNext());
        return (T) next;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T> double minOf(Iterable<? extends T> iterable, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Double m1278minOfOrNull(Iterable<? extends T> iterable, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWith(Iterable<? extends T> iterable, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R> R minOfWithOrNull(Iterable<? extends T> iterable, Comparator<? super R> comparator, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Double m1280minOrNull(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final double minOrThrow(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = it.next().doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, it.next().doubleValue());
        }
        return dDoubleValue;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T minWithOrNull(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final <T> T minWithOrThrow(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @dza
    public static <T> List<T> minus(@dza Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterable, 10));
        boolean z = false;
        for (T t2 : iterable) {
            boolean z2 = true;
            if (!z && t08.areEqual(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(t2);
            }
        }
        return arrayList;
    }

    @bq7
    private static final <T> List<T> minusElement(Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        return minus(iterable, t);
    }

    public static final <T> boolean none(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    @dza
    @nxe(version = "1.1")
    public static final <T, C extends Iterable<? extends T>> C onEach(@dza C c, @dza gm6<? super T, u1h> gm6Var) {
        t08.checkNotNullParameter(c, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        Iterator<T> it = c.iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
        return c;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, C extends Iterable<? extends T>> C onEachIndexed(@dza C c, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        t08.checkNotNullParameter(c, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int i = 0;
        for (T t : c) {
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            wm6Var.invoke(Integer.valueOf(i), t);
            i = i2;
        }
        return c;
    }

    @dza
    public static final <T> zvb<List<T>, List<T>> partition(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                arrayList.add(t);
            } else {
                arrayList2.add(t);
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }

    @dza
    public static final <T> List<T> plus(@dza Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof Collection) {
            return plus((Collection) iterable, (Object) t);
        }
        ArrayList arrayList = new ArrayList();
        y82.addAll(arrayList, iterable);
        arrayList.add(t);
        return arrayList;
    }

    @bq7
    private static final <T> List<T> plusElement(Iterable<? extends T> iterable, T t) {
        t08.checkNotNullParameter(iterable, "<this>");
        return plus(iterable, t);
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> T random(Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return (T) random(collection, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <T> T randomOrNull(Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return (T) randomOrNull(collection, j6d.a);
    }

    public static final <S, T extends S> S reduce(@dza Iterable<? extends T> iterable, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        while (it.hasNext()) {
            next = wm6Var.invoke(next, it.next());
        }
        return next;
    }

    public static final <S, T extends S> S reduceIndexed(@dza Iterable<? extends T> iterable, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            next = an6Var.invoke(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceIndexedOrNull(@dza Iterable<? extends T> iterable, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Index overflow has happened.");
                }
                t82.throwIndexOverflow();
            }
            next = an6Var.invoke(Integer.valueOf(i), next, it.next());
            i = i2;
        }
        return next;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceOrNull(@dza Iterable<? extends T> iterable, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S next = it.next();
        while (it.hasNext()) {
            next = wm6Var.invoke(next, it.next());
        }
        return next;
    }

    public static final <S, T extends S> S reduceRight(@dza List<? extends T> list, @dza wm6<? super T, ? super S, ? extends S> wm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = wm6Var.invoke(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    public static final <S, T extends S> S reduceRightIndexed(@dza List<? extends T> list, @dza an6<? super Integer, ? super T, ? super S, ? extends S> an6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            throw new UnsupportedOperationException("Empty list can't be reduced.");
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = an6Var.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceRightIndexedOrNull(@dza List<? extends T> list, @dza an6<? super Integer, ? super T, ? super S, ? extends S> an6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = an6Var.invoke(Integer.valueOf(listIterator.previousIndex()), listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <S, T extends S> S reduceRightOrNull(@dza List<? extends T> list, @dza wm6<? super T, ? super S, ? extends S> wm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        if (!listIterator.hasPrevious()) {
            return null;
        }
        S sPrevious = listIterator.previous();
        while (listIterator.hasPrevious()) {
            sPrevious = wm6Var.invoke(listIterator.previous(), sPrevious);
        }
        return sPrevious;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> Iterable<T> requireNoNulls(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + iterable + jo7.c);
            }
        }
        return iterable;
    }

    @dza
    public static final <T> List<T> reversed(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return toList(iterable);
        }
        List<T> mutableList = toMutableList(iterable);
        a92.reverse(mutableList);
        return mutableList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> runningFold(@dza Iterable<? extends T> iterable, R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 9);
        if (iCollectionSizeOrDefault == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = wm6Var.invoke(r, it.next());
            arrayList.add(r);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> runningFoldIndexed(@dza Iterable<? extends T> iterable, R r, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 9);
        if (iCollectionSizeOrDefault == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            r = an6Var.invoke(Integer.valueOf(i), r, it.next());
            arrayList.add(r);
            i++;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> List<S> runningReduce(@dza Iterable<? extends T> iterable, @dza wm6<? super S, ? super T, ? extends S> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterable, 10));
        arrayList.add(next);
        while (it.hasNext()) {
            next = wm6Var.invoke(next, it.next());
            arrayList.add(next);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <S, T extends S> List<S> runningReduceIndexed(@dza Iterable<? extends T> iterable, @dza an6<? super Integer, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        S next = it.next();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterable, 10));
        arrayList.add(next);
        int i = 1;
        while (it.hasNext()) {
            next = an6Var.invoke(Integer.valueOf(i), next, it.next());
            arrayList.add(next);
            i++;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> scan(@dza Iterable<? extends T> iterable, R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 9);
        if (iCollectionSizeOrDefault == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            r = wm6Var.invoke(r, it.next());
            arrayList.add(r);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <T, R> List<R> scanIndexed(@dza Iterable<? extends T> iterable, R r, @dza an6<? super Integer, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 9);
        if (iCollectionSizeOrDefault == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault + 1);
        arrayList.add(r);
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            r = an6Var.invoke(Integer.valueOf(i), r, it.next());
            arrayList.add(r);
            i++;
        }
        return arrayList;
    }

    @nxe(version = "1.3")
    public static final <T> void shuffle(@dza List<T> list, @dza j6d j6dVar) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        for (int lastIndex = t82.getLastIndex(list); lastIndex > 0; lastIndex--) {
            int iNextInt = j6dVar.nextInt(lastIndex + 1);
            list.set(iNextInt, list.set(lastIndex, list.get(iNextInt)));
        }
    }

    public static <T> T single(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) single((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    @k1b
    public static final <T> T singleOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return (T) list.get(0);
            }
            return null;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    @dza
    public static <T> List<T> slice(@dza List<? extends T> list, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? t82.emptyList() : toList(list.subList(lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1));
    }

    public static final <T, R extends Comparable<? super R>> void sortBy(@dza List<T> list, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (list.size() > 1) {
            x82.sortWith(list, new wd2.a(gm6Var));
        }
    }

    public static final <T, R extends Comparable<? super R>> void sortByDescending(@dza List<T> list, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (list.size() > 1) {
            x82.sortWith(list, new wd2.c(gm6Var));
        }
    }

    public static final <T extends Comparable<? super T>> void sortDescending(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        x82.sortWith(list, wd2.reverseOrder());
    }

    @dza
    public static <T extends Comparable<? super T>> List<T> sorted(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List<T> mutableList = toMutableList(iterable);
            x82.sort(mutableList);
            return mutableList;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return toList(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        q70.sort(array);
        return q70.asList(array);
    }

    @dza
    public static final <T, R extends Comparable<? super R>> List<T> sortedBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(iterable, new wd2.a(gm6Var));
    }

    @dza
    public static final <T, R extends Comparable<? super R>> List<T> sortedByDescending(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return sortedWith(iterable, new wd2.c(gm6Var));
    }

    @dza
    public static final <T extends Comparable<? super T>> List<T> sortedDescending(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return sortedWith(iterable, wd2.reverseOrder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static <T> List<T> sortedWith(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List<T> mutableList = toMutableList(iterable);
            x82.sortWith(mutableList, comparator);
            return mutableList;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return toList(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        q70.sortWith(array, comparator);
        return q70.asList(array);
    }

    @dza
    public static final <T> Set<T> subtract(@dza Iterable<? extends T> iterable, @dza Iterable<? extends T> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "other");
        Set<T> mutableSet = toMutableSet(iterable);
        y82.removeAll(mutableSet, iterable2);
        return mutableSet;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> int sumBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += gm6Var.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final <T> double sumByDouble(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += gm6Var.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfByte")
    public static final int sumOfByte(@dza Iterable<Byte> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Byte> it = iterable.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += it.next().byteValue();
        }
        return iByteValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final <T> double sumOfDouble(Iterable<? extends T> iterable, gm6<? super T, Double> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += gm6Var.invoke(it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfFloat")
    public static final float sumOfFloat(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += it.next().floatValue();
        }
        return fFloatValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final <T> int sumOfInt(Iterable<? extends T> iterable, gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += gm6Var.invoke(it.next()).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final <T> long sumOfLong(Iterable<? extends T> iterable, gm6<? super T, Long> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += gm6Var.invoke(it.next()).longValue();
        }
        return jLongValue;
    }

    @fb8(name = "sumOfShort")
    public static final int sumOfShort(@dza Iterable<Short> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Short> it = iterable.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += it.next().shortValue();
        }
        return iShortValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final <T> int sumOfUInt(Iterable<? extends T> iterable, gm6<? super T, qxg> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(it.next()).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final <T> long sumOfULong(Iterable<? extends T> iterable, gm6<? super T, iyg> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(it.next()).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static <T> List<T> take(@dza Iterable<? extends T> iterable, int i) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return toList(iterable);
            }
            if (i == 1) {
                return s82.listOf(first(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator<? extends T> it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return t82.optimizeReadOnlyList(arrayList);
    }

    @dza
    public static final <T> List<T> takeLast(@dza List<? extends T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return t82.emptyList();
        }
        int size = list.size();
        if (i >= size) {
            return toList(list);
        }
        if (i == 1) {
            return s82.listOf(last((List) list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator<? extends T> listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> takeLastWhile(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (list.isEmpty()) {
            return t82.emptyList();
        }
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (!gm6Var.invoke(listIterator.previous()).booleanValue()) {
                listIterator.next();
                int size = list.size() - listIterator.nextIndex();
                if (size == 0) {
                    return t82.emptyList();
                }
                ArrayList arrayList = new ArrayList(size);
                while (listIterator.hasNext()) {
                    arrayList.add(listIterator.next());
                }
                return arrayList;
            }
        }
        return toList(list);
    }

    @dza
    public static final <T> List<T> takeWhile(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!gm6Var.invoke(t).booleanValue()) {
                break;
            }
            arrayList.add(t);
        }
        return arrayList;
    }

    @dza
    public static boolean[] toBooleanArray(@dza Collection<Boolean> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator<Boolean> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = it.next().booleanValue();
            i++;
        }
        return zArr;
    }

    @dza
    public static byte[] toByteArray(@dza Collection<Byte> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator<Byte> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            bArr[i] = it.next().byteValue();
            i++;
        }
        return bArr;
    }

    @dza
    public static final char[] toCharArray(@dza Collection<Character> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        char[] cArr = new char[collection.size()];
        Iterator<Character> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            cArr[i] = it.next().charValue();
            i++;
        }
        return cArr;
    }

    @dza
    public static final <T, C extends Collection<? super T>> C toCollection(@dza Iterable<? extends T> iterable, @dza C c) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    @dza
    public static final double[] toDoubleArray(@dza Collection<Double> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        double[] dArr = new double[collection.size()];
        Iterator<Double> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            dArr[i] = it.next().doubleValue();
            i++;
        }
        return dArr;
    }

    @dza
    public static float[] toFloatArray(@dza Collection<Float> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator<Float> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            fArr[i] = it.next().floatValue();
            i++;
        }
        return fArr;
    }

    @dza
    public static <T> HashSet<T> toHashSet(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return (HashSet) toCollection(iterable, new HashSet(og9.mapCapacity(u82.collectionSizeOrDefault(iterable, 12))));
    }

    @dza
    public static int[] toIntArray(@dza Collection<Integer> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    @dza
    public static <T> List<T> toList(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return t82.optimizeReadOnlyList(toMutableList(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return t82.emptyList();
        }
        if (size != 1) {
            return toMutableList(collection);
        }
        return s82.listOf(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    @dza
    public static long[] toLongArray(@dza Collection<Long> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    @dza
    public static final <T> List<T> toMutableList(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? toMutableList((Collection) iterable) : (List) toCollection(iterable, new ArrayList());
    }

    @dza
    public static <T> Set<T> toMutableSet(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) toCollection(iterable, new LinkedHashSet());
    }

    @dza
    public static <T> Set<T> toSet(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return vne.optimizeReadOnlySet((Set) toCollection(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return vne.emptySet();
        }
        if (size != 1) {
            return (Set) toCollection(iterable, new LinkedHashSet(og9.mapCapacity(collection.size())));
        }
        return une.setOf(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    @dza
    public static final short[] toShortArray(@dza Collection<Short> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        short[] sArr = new short[collection.size()];
        Iterator<Short> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            sArr[i] = it.next().shortValue();
            i++;
        }
        return sArr;
    }

    @dza
    public static final <T> Set<T> union(@dza Iterable<? extends T> iterable, @dza Iterable<? extends T> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "other");
        Set<T> mutableSet = toMutableSet(iterable);
        y82.addAll(mutableSet, iterable2);
        return mutableSet;
    }

    @dza
    @nxe(version = "1.2")
    public static <T> List<List<T>> windowed(@dza Iterable<? extends T> iterable, int i, int i2, boolean z) {
        t08.checkNotNullParameter(iterable, "<this>");
        b5f.checkWindowSizeStep(i, i2);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator itWindowedIterator = b5f.windowedIterator(iterable.iterator(), i, i2, z, false);
            while (itWindowedIterator.hasNext()) {
                arrayList.add((List) itWindowedIterator.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
        int i3 = 0;
        while (i3 >= 0 && i3 < size) {
            int iCoerceAtMost = y6d.coerceAtMost(i, size - i3);
            if (iCoerceAtMost < i && !z) {
                break;
            }
            ArrayList arrayList3 = new ArrayList(iCoerceAtMost);
            for (int i4 = 0; i4 < iCoerceAtMost; i4++) {
                arrayList3.add(list.get(i4 + i3));
            }
            arrayList2.add(arrayList3);
            i3 += i2;
        }
        return arrayList2;
    }

    public static /* synthetic */ List windowed$default(Iterable iterable, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowed(iterable, i, i2, z);
    }

    @dza
    public static final <T> Iterable<zn7<T>> withIndex(@dza final Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return new ao7(new dm6() { // from class: b92
            @Override // defpackage.dm6
            public final Object invoke() {
                return iterable.iterator();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, R, V> List<V> zip(@dza Iterable<? extends T> iterable, @dza R[] rArr, @dza wm6<? super T, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = rArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (T t : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(wm6Var.invoke(t, rArr[i]));
            i++;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> List<R> zipWithNext(@dza Iterable<? extends T> iterable, @dza wm6<? super T, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        a06 next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(wm6Var.invoke(next, next2));
            next = next2;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> List<R> chunked(@dza Iterable<? extends T> iterable, int i, @dza gm6<? super List<? extends T>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return windowed(iterable, i, i, true, gm6Var);
    }

    @bq7
    private static final <T> List<T> plusElement(Collection<? extends T> collection, T t) {
        t08.checkNotNullParameter(collection, "<this>");
        return plus((Collection) collection, (Object) t);
    }

    @nxe(version = "1.3")
    public static final <T> T random(@dza Collection<? extends T> collection, @dza j6d j6dVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return (T) elementAt(collection, j6dVar.nextInt(collection.size()));
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T randomOrNull(@dza Collection<? extends T> collection, @dza j6d j6dVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (collection.isEmpty()) {
            return null;
        }
        return (T) elementAt(collection, j6dVar.nextInt(collection.size()));
    }

    public static /* synthetic */ List windowed$default(Iterable iterable, int i, int i2, boolean z, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowed(iterable, i, i2, z, gm6Var);
    }

    public static final <T> boolean any(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza Iterable<? extends T> iterable, @dza M m, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : iterable) {
            m.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return m;
    }

    @bq7
    private static final <T> int count(Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return collection.size();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    @bq7
    private static final <T> T findLast(List<? extends T> list, gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (gm6Var.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    public static final <T> boolean none(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> List<T> requireNoNulls(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("null element found in " + list + jo7.c);
            }
        }
        return list;
    }

    @dza
    public static final <T> List<T> slice(@dza List<? extends T> list, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(list.get(it.next().intValue()));
        }
        return arrayList;
    }

    @fb8(name = "sumOfDouble")
    public static final double sumOfDouble(@dza Iterable<Double> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Double> it = iterable.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += it.next().doubleValue();
        }
        return dDoubleValue;
    }

    @fb8(name = "sumOfInt")
    public static final int sumOfInt(@dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Integer> it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += it.next().intValue();
        }
        return iIntValue;
    }

    @fb8(name = "sumOfLong")
    public static final long sumOfLong(@dza Iterable<Long> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Long> it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        return jLongValue;
    }

    public static final <T> int count(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return 0;
        }
        Iterator<? extends T> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue() && (i = i + 1) < 0) {
                if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                    throw new ArithmeticException("Count overflow has happened.");
                }
                t82.throwCountOverflow();
            }
        }
        return i;
    }

    @bq7
    private static final <T> T elementAt(List<? extends T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        return list.get(i);
    }

    public static final <T> int indexOfFirst(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Iterator<? extends T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int indexOfLast(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (gm6Var.invoke(listIterator.previous()).booleanValue()) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @dza
    public static <T> List<T> toMutableList(@dza Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return new ArrayList(collection);
    }

    @dza
    public static final <T, K, V> Map<K, V> associateBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(iterable, 10)), 16));
        for (T t : iterable) {
            linkedHashMap.put(gm6Var.invoke(t), gm6Var2.invoke(t));
        }
        return linkedHashMap;
    }

    public static final <T> int indexOf(@dza List<? extends T> list, T t) {
        t08.checkNotNullParameter(list, "<this>");
        return list.indexOf(t);
    }

    public static final <T> int lastIndexOf(@dza List<? extends T> list, T t) {
        t08.checkNotNullParameter(list, "<this>");
        return list.lastIndexOf(t);
    }

    @dza
    public static final <T> List<T> minus(@dza Iterable<? extends T> iterable, @dza T[] tArr) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        if (tArr.length == 0) {
            return toList(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!a80.contains(tArr, t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> plus(@dza Collection<? extends T> collection, T t) {
        t08.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    @dza
    public static final <T, R, V> List<V> zip(@dza Iterable<? extends T> iterable, @dza Iterable<? extends R> iterable2, @dza wm6<? super T, ? super R, ? extends V> wm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), u82.collectionSizeOrDefault(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(wm6Var.invoke(it.next(), it2.next()));
        }
        return arrayList;
    }

    @bq7
    private static final <T> T elementAtOrNull(List<? extends T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        return (T) getOrNull(list, i);
    }

    public static <T> T first(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    @k1b
    public static <T> T singleOrNull(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    @k1b
    public static <T> T firstOrNull(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @k1b
    public static <T> T lastOrNull(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    @k1b
    public static final <T> T singleOrNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        boolean z = false;
        T t = null;
        for (T t2 : iterable) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    return null;
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        return null;
    }

    @bq7
    private static final <T> T elementAtOrElse(List<? extends T> list, int i, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= list.size()) ? gm6Var.invoke(Integer.valueOf(i)) : list.get(i);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @k1b
    public static final <T> T firstOrNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza Iterable<? extends T> iterable, @dza M m, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (T t : iterable) {
            K kInvoke = gm6Var.invoke(t);
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(t));
        }
        return m;
    }

    public static <T> T last(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(t82.getLastIndex(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    @k1b
    public static final <T> T lastOrNull(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        for (T t2 : iterable) {
            if (gm6Var.invoke(t2).booleanValue()) {
                t = t2;
            }
        }
        return t;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T> float m1268maxOf(Iterable<? extends T> iterable, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            float fFloatValue = gm6Var.invoke(it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <T> Float m1271maxOfOrNull(Iterable<? extends T> iterable, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, gm6Var.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: maxOrNull, reason: collision with other method in class */
    public static final Float m1273maxOrNull(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final float m1274maxOrThrow(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, it.next().floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T> float m1276minOf(Iterable<? extends T> iterable, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            float fFloatValue = gm6Var.invoke(it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(it.next()).floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <T> Float m1279minOfOrNull(Iterable<? extends T> iterable, gm6<? super T, Float> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, gm6Var.invoke(it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @nxe(version = "1.4")
    @k1b
    /* JADX INFO: renamed from: minOrNull, reason: collision with other method in class */
    public static final Float m1281minOrNull(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = it.next().floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, it.next().floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final float m1282minOrThrow(@dza Iterable<Float> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<Float> it = iterable.iterator();
        if (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, it.next().floatValue());
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <T> List<T> plus(@dza Iterable<? extends T> iterable, @dza T[] tArr) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        if (iterable instanceof Collection) {
            return plus((Collection) iterable, (Object[]) tArr);
        }
        ArrayList arrayList = new ArrayList();
        y82.addAll(arrayList, iterable);
        y82.addAll(arrayList, tArr);
        return arrayList;
    }

    public static <T> T single(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> List<zvb<T, T>> zipWithNext(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            arrayList.add(rtg.to(next, next2));
            next = next2;
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static final <T> T first(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @dza
    public static final <T, K, V> Map<K, List<V>> groupBy(@dza Iterable<? extends T> iterable, @dza gm6<? super T, ? extends K> gm6Var, @dza gm6<? super T, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (T t : iterable) {
            K kInvoke = gm6Var.invoke(t);
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(t));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @k1b
    public static final <T> T lastOrNull(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (gm6Var.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        return null;
    }

    @dza
    public static final <T> List<T> minus(@dza Iterable<? extends T> iterable, @dza Iterable<? extends T> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "elements");
        Collection collectionConvertToListIfNotCollection = y82.convertToListIfNotCollection(iterable2);
        if (collectionConvertToListIfNotCollection.isEmpty()) {
            return toList(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!collectionConvertToListIfNotCollection.contains(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static final <T, R> List<zvb<T, R>> zip(@dza Iterable<? extends T> iterable, @dza R[] rArr) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(rArr, "other");
        int length = rArr.length;
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (T t : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(rtg.to(t, rArr[i]));
            i++;
        }
        return arrayList;
    }

    public static final <T> T last(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : iterable) {
            if (gm6Var.invoke(t2).booleanValue()) {
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @dza
    public static final <T> List<T> plus(@dza Collection<? extends T> collection, @dza T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + tArr.length);
        arrayList.addAll(collection);
        y82.addAll(arrayList, tArr);
        return arrayList;
    }

    public static final <T> T single(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        T t = null;
        boolean z = false;
        for (T t2 : iterable) {
            if (gm6Var.invoke(t2).booleanValue()) {
                if (z) {
                    throw new IllegalArgumentException("Collection contains more than one matching element.");
                }
                z = true;
                t = t2;
            }
        }
        if (z) {
            return t;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @dza
    @nxe(version = "1.2")
    public static final <T, R> List<R> windowed(@dza Iterable<? extends T> iterable, int i, int i2, boolean z, @dza gm6<? super List<? extends T>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        b5f.checkWindowSizeStep(i, i2);
        if ((iterable instanceof RandomAccess) && (iterable instanceof List)) {
            List list = (List) iterable;
            int size = list.size();
            int i3 = 0;
            ArrayList arrayList = new ArrayList((size / i2) + (size % i2 == 0 ? 0 : 1));
            fka fkaVar = new fka(list);
            while (i3 >= 0 && i3 < size) {
                int iCoerceAtMost = y6d.coerceAtMost(i, size - i3);
                if (!z && iCoerceAtMost < i) {
                    break;
                }
                fkaVar.move(i3, iCoerceAtMost + i3);
                arrayList.add(gm6Var.invoke(fkaVar));
                i3 += i2;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator itWindowedIterator = b5f.windowedIterator(iterable.iterator(), i, i2, z, true);
        while (itWindowedIterator.hasNext()) {
            arrayList2.add(gm6Var.invoke((List) itWindowedIterator.next()));
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static final <T> T last(@dza List<? extends T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        ListIterator<? extends T> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            T tPrevious = listIterator.previous();
            if (gm6Var.invoke(tPrevious).booleanValue()) {
                return tPrevious;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m1269maxOf(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            while (it.hasNext()) {
                R rInvoke2 = gm6Var.invoke(it.next());
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R maxOfOrNull(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T extends Comparable<? super T>> T maxOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) < 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "maxOrThrow")
    @dza
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: maxOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m1275maxOrThrow(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (next.compareTo(next2) < 0) {
                    next = next2;
                }
            }
            return next;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <T, R extends Comparable<? super R>> R m1277minOf(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            while (it.hasNext()) {
                R rInvoke2 = gm6Var.invoke(it.next());
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <T, R extends Comparable<? super R>> R minOfOrNull(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke(it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke(it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static <T extends Comparable<? super T>> T minOrNull(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    @fb8(name = "minOrThrow")
    @dza
    @nxe(version = "1.7")
    /* JADX INFO: renamed from: minOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m1283minOrThrow(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                T next2 = it.next();
                if (next.compareTo(next2) > 0) {
                    next = next2;
                }
            }
            return next;
        }
        throw new NoSuchElementException();
    }

    @dza
    public static final <T> List<T> plus(@dza Iterable<? extends T> iterable, @dza Iterable<? extends T> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "elements");
        if (iterable instanceof Collection) {
            return plus((Collection) iterable, (Iterable) iterable2);
        }
        ArrayList arrayList = new ArrayList();
        y82.addAll(arrayList, iterable);
        y82.addAll(arrayList, iterable2);
        return arrayList;
    }

    @dza
    public static <T, R> List<zvb<T, R>> zip(@dza Iterable<? extends T> iterable, @dza Iterable<? extends R> iterable2) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(iterable2, "other");
        Iterator<? extends T> it = iterable.iterator();
        Iterator<? extends R> it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(u82.collectionSizeOrDefault(iterable, 10), u82.collectionSizeOrDefault(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(rtg.to(it.next(), it2.next()));
        }
        return arrayList;
    }

    @dza
    public static final <T> List<T> minus(@dza Iterable<? extends T> iterable, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        List list = xge.toList(yfeVar);
        if (list.isEmpty()) {
            return toList(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            if (!list.contains(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    @dza
    public static <T> List<T> plus(@dza Collection<? extends T> collection, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        y82.addAll(arrayList2, iterable);
        return arrayList2;
    }

    @dza
    public static final <T> List<T> plus(@dza Iterable<? extends T> iterable, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        ArrayList arrayList = new ArrayList();
        y82.addAll(arrayList, iterable);
        y82.addAll(arrayList, yfeVar);
        return arrayList;
    }

    @dza
    public static final <T> List<T> plus(@dza Collection<? extends T> collection, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        ArrayList arrayList = new ArrayList(collection.size() + 10);
        arrayList.addAll(collection);
        y82.addAll(arrayList, yfeVar);
        return arrayList;
    }
}
