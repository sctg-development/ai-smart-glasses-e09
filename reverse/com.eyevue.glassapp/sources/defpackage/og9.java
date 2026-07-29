package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMapsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public class og9 extends ng9 {
    public static final int a = 1073741824;

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <K, V> Map<K, V> build(@dza Map<K, V> map) {
        t08.checkNotNullParameter(map, "builder");
        return ((ve9) map).build();
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <K, V> Map<K, V> buildMapInternal(gm6<? super Map<K, V>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Map mapCreateMapBuilder = createMapBuilder();
        gm6Var.invoke(mapCreateMapBuilder);
        return build(mapCreateMapBuilder);
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <K, V> Map<K, V> createMapBuilder() {
        return new ve9();
    }

    public static final <K, V> V getOrPut(@dza ConcurrentMap<K, V> concurrentMap, K k, @dza dm6<? extends V> dm6Var) {
        t08.checkNotNullParameter(concurrentMap, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        V v = concurrentMap.get(k);
        if (v != null) {
            return v;
        }
        V vInvoke = dm6Var.invoke();
        V vPutIfAbsent = concurrentMap.putIfAbsent(k, vInvoke);
        return vPutIfAbsent == null ? vInvoke : vPutIfAbsent;
    }

    @o1d
    public static int mapCapacity(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    @dza
    public static <K, V> Map<K, V> mapOf(@dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(zvbVar, "pair");
        Map<K, V> mapSingletonMap = Collections.singletonMap(zvbVar.getFirst(), zvbVar.getSecond());
        t08.checkNotNullExpressionValue(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    @dza
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> sortedMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        TreeMap treeMap = new TreeMap();
        pg9.putAll(treeMap, zvbVarArr);
        return treeMap;
    }

    @bq7
    private static final Properties toProperties(Map<String, String> map) {
        t08.checkNotNullParameter(map, "<this>");
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    @dza
    public static final <K, V> Map<K, V> toSingletonMap(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        Map.Entry<? extends K, ? extends V> next = map.entrySet().iterator().next();
        Map<K, V> mapSingletonMap = Collections.singletonMap(next.getKey(), next.getValue());
        t08.checkNotNullExpressionValue(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    @bq7
    private static final <K, V> Map<K, V> toSingletonMapOrSelf(Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return toSingletonMap(map);
    }

    @dza
    public static final <K extends Comparable<? super K>, V> SortedMap<K, V> toSortedMap(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return new TreeMap(map);
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <K, V> Map<K, V> buildMapInternal(int i, gm6<? super Map<K, V>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Map mapCreateMapBuilder = createMapBuilder(i);
        gm6Var.invoke(mapCreateMapBuilder);
        return build(mapCreateMapBuilder);
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <K, V> Map<K, V> createMapBuilder(int i) {
        return new ve9(i);
    }

    @dza
    @nxe(version = "1.4")
    public static final <K, V> SortedMap<K, V> sortedMapOf(@dza Comparator<? super K> comparator, @dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        TreeMap treeMap = new TreeMap(comparator);
        pg9.putAll(treeMap, zvbVarArr);
        return treeMap;
    }

    @dza
    public static final <K, V> SortedMap<K, V> toSortedMap(@dza Map<? extends K, ? extends V> map, @dza Comparator<? super K> comparator) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        return treeMap;
    }
}
