package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n412#1:823\n423#1:828\n520#1,6:833\n545#1,6:839\n1#2:814\n1246#3,4:815\n1246#3,4:819\n1246#3,4:824\n1246#3,4:829\n*S KotlinDebug\n*F\n+ 1 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n462#1:823\n477#1:828\n535#1:833,6\n560#1:839,6\n412#1:815,4\n423#1:819,4\n462#1:824,4\n477#1:829,4\n*E\n"})
public class pg9 extends og9 {
    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <K, V> Map<K, V> buildMap(@lf1 gm6<? super Map<K, V>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Map mapCreateMapBuilder = og9.createMapBuilder();
        gm6Var.invoke(mapCreateMapBuilder);
        return og9.build(mapCreateMapBuilder);
    }

    @bq7
    private static final <K, V> K component1(Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "<this>");
        return entry.getKey();
    }

    @bq7
    private static final <K, V> V component2(Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "<this>");
        return entry.getValue();
    }

    @bq7
    private static final <K, V> boolean contains(Map<? extends K, ? extends V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        return map.containsKey(k);
    }

    @bq7
    private static final <K> boolean containsKey(Map<? extends K, ?> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        return map.containsKey(k);
    }

    @bq7
    private static final <K, V> boolean containsValue(Map<K, ? extends V> map, V v) {
        t08.checkNotNullParameter(map, "<this>");
        return map.containsValue(v);
    }

    @dza
    public static <K, V> Map<K, V> emptyMap() {
        bs4 bs4Var = bs4.a;
        t08.checkNotNull(bs4Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return bs4Var;
    }

    @dza
    public static final <K, V> Map<K, V> filter(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (gm6Var.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V> Map<K, V> filterKeys(@dza Map<? extends K, ? extends V> map, @dza gm6<? super K, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (gm6Var.invoke(entry.getKey()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V> Map<K, V> filterNot(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!gm6Var.invoke(entry).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M filterNotTo(@dza Map<? extends K, ? extends V> map, @dza M m, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (!gm6Var.invoke(entry).booleanValue()) {
                m.put(entry.getKey(), entry.getValue());
            }
        }
        return m;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M filterTo(@dza Map<? extends K, ? extends V> map, @dza M m, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (gm6Var.invoke(entry).booleanValue()) {
                m.put(entry.getKey(), entry.getValue());
            }
        }
        return m;
    }

    @dza
    public static final <K, V> Map<K, V> filterValues(@dza Map<? extends K, ? extends V> map, @dza gm6<? super V, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            if (gm6Var.invoke(entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @bq7
    private static final <K, V> V get(Map<? extends K, ? extends V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        return map.get(k);
    }

    @bq7
    private static final <K, V> V getOrElse(Map<K, ? extends V> map, K k, dm6<? extends V> dm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        V v = map.get(k);
        return v == null ? dm6Var.invoke() : v;
    }

    public static final <K, V> V getOrElseNullable(@dza Map<K, ? extends V> map, K k, @dza dm6<? extends V> dm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        V v = map.get(k);
        return (v != null || map.containsKey(k)) ? v : dm6Var.invoke();
    }

    public static final <K, V> V getOrPut(@dza Map<K, V> map, K k, @dza dm6<? extends V> dm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        V v = map.get(k);
        if (v != null) {
            return v;
        }
        V vInvoke = dm6Var.invoke();
        map.put(k, vInvoke);
        return vInvoke;
    }

    @nxe(version = "1.1")
    public static <K, V> V getValue(@dza Map<K, ? extends V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        return (V) ng9.getOrImplicitDefaultNullable(map, k);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> HashMap<K, V> hashMapOf() {
        return new HashMap<>();
    }

    /* JADX WARN: Incorrect types in method signature: <M::Ljava/util/Map<**>;:TR;R:Ljava/lang/Object;>(TM;Ldm6<+TR;>;)TR; */
    @bq7
    @nxe(version = "1.3")
    private static final Object ifEmpty(Map map, dm6 dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return map.isEmpty() ? dm6Var.invoke() : map;
    }

    @bq7
    private static final <K, V> boolean isNotEmpty(Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return !map.isEmpty();
    }

    @bq7
    @nxe(version = "1.3")
    private static final <K, V> boolean isNullOrEmpty(Map<? extends K, ? extends V> map) {
        return map == null || map.isEmpty();
    }

    @bq7
    private static final <K, V> Iterator<Map.Entry<K, V>> iterator(Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> LinkedHashMap<K, V> linkedMapOf() {
        return new LinkedHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, R> Map<R, V> mapKeys(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(og9.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(gm6Var.invoke(entry), entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, R, M extends Map<? super R, ? super V>> M mapKeysTo(@dza Map<? extends K, ? extends V> map, @dza M m, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            m.put(gm6Var.invoke(entry), entry.getValue());
        }
        return m;
    }

    @dza
    public static <K, V> Map<K, V> mapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        return zvbVarArr.length > 0 ? toMap(zvbVarArr, new LinkedHashMap(og9.mapCapacity(zvbVarArr.length))) : emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, R> Map<K, R> mapValues(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(og9.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            linkedHashMap.put(entry.getKey(), gm6Var.invoke(entry));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, R, M extends Map<? super K, ? super R>> M mapValuesTo(@dza Map<? extends K, ? extends V> map, @dza M m, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Object) it.next();
            m.put(entry.getKey(), gm6Var.invoke(entry));
        }
        return m;
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V> Map<K, V> minus(@dza Map<? extends K, ? extends V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        Map mutableMap = toMutableMap(map);
        mutableMap.remove(k);
        return optimizeReadOnlyMap(mutableMap);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> void minusAssign(Map<K, V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        map.remove(k);
    }

    @fb8(name = "mutableIterator")
    @bq7
    private static final <K, V> Iterator<Map.Entry<K, V>> mutableIterator(Map<K, V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.entrySet().iterator();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> Map<K, V> mutableMapOf() {
        return new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V> Map<K, V> optimizeReadOnlyMap(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : og9.toSingletonMap(map);
        }
        return emptyMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <K, V> Map<K, V> orEmpty(Map<K, ? extends V> map) {
        return map == 0 ? emptyMap() : map;
    }

    @dza
    public static final <K, V> Map<K, V> plus(@dza Map<? extends K, ? extends V> map, @dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(zvbVar, "pair");
        if (map.isEmpty()) {
            return og9.mapOf(zvbVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
        return linkedHashMap;
    }

    @bq7
    private static final <K, V> void plusAssign(Map<? super K, ? super V> map, zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(zvbVar, "pair");
        map.put(zvbVar.getFirst(), zvbVar.getSecond());
    }

    public static <K, V> void putAll(@dza Map<? super K, ? super V> map, @dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : zvbVarArr) {
            map.put(zvbVar.component1(), zvbVar.component2());
        }
    }

    @bq7
    private static final <K, V> V remove(Map<? extends K, V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        return (V) kug.asMutableMap(map).remove(k);
    }

    @bq7
    private static final <K, V> void set(Map<K, V> map, K k, V v) {
        t08.checkNotNullParameter(map, "<this>");
        map.put(k, v);
    }

    @dza
    public static <K, V> Map<K, V> toMap(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return optimizeReadOnlyMap(toMap(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return emptyMap();
        }
        if (size != 1) {
            return toMap(iterable, new LinkedHashMap(og9.mapCapacity(collection.size())));
        }
        return og9.mapOf((zvb) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    @dza
    @nxe(version = "1.1")
    public static <K, V> Map<K, V> toMutableMap(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return new LinkedHashMap(map);
    }

    @bq7
    private static final <K, V> zvb<K, V> toPair(Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "<this>");
        return new zvb<>(entry.getKey(), entry.getValue());
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <K, V> Map<K, V> buildMap(int i, @lf1 gm6<? super Map<K, V>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Map mapCreateMapBuilder = og9.createMapBuilder(i);
        gm6Var.invoke(mapCreateMapBuilder);
        return og9.build(mapCreateMapBuilder);
    }

    @dza
    public static <K, V> HashMap<K, V> hashMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        HashMap<K, V> map = new HashMap<>(og9.mapCapacity(zvbVarArr.length));
        putAll(map, zvbVarArr);
        return map;
    }

    @dza
    public static <K, V> LinkedHashMap<K, V> linkedMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        return (LinkedHashMap) toMap(zvbVarArr, new LinkedHashMap(og9.mapCapacity(zvbVarArr.length)));
    }

    @bq7
    private static final <K, V> Map<K, V> mapOf() {
        return emptyMap();
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V> Map<K, V> minus(@dza Map<? extends K, ? extends V> map, @dza Iterable<? extends K> iterable) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(iterable, "keys");
        Map mutableMap = toMutableMap(map);
        y82.removeAll(mutableMap.keySet(), iterable);
        return optimizeReadOnlyMap(mutableMap);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> void minusAssign(Map<K, V> map, Iterable<? extends K> iterable) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(iterable, "keys");
        y82.removeAll(map.keySet(), iterable);
    }

    @dza
    public static <K, V> Map<K, V> mutableMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(og9.mapCapacity(zvbVarArr.length));
        putAll(linkedHashMap, zvbVarArr);
        return linkedHashMap;
    }

    @dza
    public static final <K, V> Map<K, V> plus(@dza Map<? extends K, ? extends V> map, @dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(iterable, "pairs");
        if (map.isEmpty()) {
            return toMap(iterable);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        putAll(linkedHashMap, iterable);
        return linkedHashMap;
    }

    @bq7
    private static final <K, V> void plusAssign(Map<? super K, ? super V> map, Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(iterable, "pairs");
        putAll(map, iterable);
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V> Map<K, V> minus(@dza Map<? extends K, ? extends V> map, @dza K[] kArr) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(kArr, "keys");
        Map mutableMap = toMutableMap(map);
        y82.removeAll(mutableMap.keySet(), kArr);
        return optimizeReadOnlyMap(mutableMap);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> void minusAssign(Map<K, V> map, K[] kArr) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(kArr, "keys");
        y82.removeAll(map.keySet(), kArr);
    }

    @dza
    public static final <K, V> Map<K, V> plus(@dza Map<? extends K, ? extends V> map, @dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        if (map.isEmpty()) {
            return toMap(zvbVarArr);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        putAll(linkedHashMap, zvbVarArr);
        return linkedHashMap;
    }

    @bq7
    private static final <K, V> void plusAssign(Map<? super K, ? super V> map, zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        putAll(map, zvbVarArr);
    }

    public static <K, V> void putAll(@dza Map<? super K, ? super V> map, @dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(iterable, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : iterable) {
            map.put(zvbVar.component1(), zvbVar.component2());
        }
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V> Map<K, V> minus(@dza Map<? extends K, ? extends V> map, @dza yfe<? extends K> yfeVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(yfeVar, "keys");
        Map mutableMap = toMutableMap(map);
        y82.removeAll(mutableMap.keySet(), yfeVar);
        return optimizeReadOnlyMap(mutableMap);
    }

    @bq7
    @nxe(version = "1.1")
    private static final <K, V> void minusAssign(Map<K, V> map, yfe<? extends K> yfeVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(yfeVar, "keys");
        y82.removeAll(map.keySet(), yfeVar);
    }

    @dza
    public static final <K, V> Map<K, V> plus(@dza Map<? extends K, ? extends V> map, @dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(yfeVar, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        putAll(linkedHashMap, yfeVar);
        return optimizeReadOnlyMap(linkedHashMap);
    }

    @bq7
    private static final <K, V> void plusAssign(Map<? super K, ? super V> map, yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(yfeVar, "pairs");
        putAll(map, yfeVar);
    }

    @dza
    public static <K, V> Map<K, V> plus(@dza Map<? extends K, ? extends V> map, @dza Map<? extends K, ? extends V> map2) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <K, V> void plusAssign(Map<? super K, ? super V> map, Map<K, ? extends V> map2) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(map2, "map");
        map.putAll(map2);
    }

    public static <K, V> void putAll(@dza Map<? super K, ? super V> map, @dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(yfeVar, "pairs");
        for (zvb<? extends K, ? extends V> zvbVar : yfeVar) {
            map.put(zvbVar.component1(), zvbVar.component2());
        }
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@dza Iterable<? extends zvb<? extends K, ? extends V>> iterable, @dza M m) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        putAll(m, iterable);
        return m;
    }

    @dza
    public static <K, V> Map<K, V> toMap(@dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "<this>");
        int length = zvbVarArr.length;
        if (length == 0) {
            return emptyMap();
        }
        if (length != 1) {
            return toMap(zvbVarArr, new LinkedHashMap(og9.mapCapacity(zvbVarArr.length)));
        }
        return og9.mapOf(zvbVarArr[0]);
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@dza zvb<? extends K, ? extends V>[] zvbVarArr, @dza M m) {
        t08.checkNotNullParameter(zvbVarArr, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        putAll(m, zvbVarArr);
        return m;
    }

    @dza
    public static final <K, V> Map<K, V> toMap(@dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return optimizeReadOnlyMap(toMap(yfeVar, new LinkedHashMap()));
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar, @dza M m) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        putAll(m, yfeVar);
        return m;
    }

    @dza
    @nxe(version = "1.1")
    public static <K, V> Map<K, V> toMap(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return emptyMap();
        }
        if (size != 1) {
            return toMutableMap(map);
        }
        return og9.toSingletonMap(map);
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V, M extends Map<? super K, ? super V>> M toMap(@dza Map<? extends K, ? extends V> map, @dza M m) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        m.putAll(map);
        return m;
    }
}
