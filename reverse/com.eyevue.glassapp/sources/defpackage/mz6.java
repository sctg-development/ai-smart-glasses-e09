package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nGroupingJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n+ 2 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n143#2:53\n80#2,4:54\n85#2:59\n1#3:58\n1863#4,2:60\n*S KotlinDebug\n*F\n+ 1 GroupingJVM.kt\nkotlin/collections/GroupingKt__GroupingJVMKt\n*L\n22#1:53\n22#1:54,4\n22#1:59\n48#1:60,2\n*E\n"})
public class mz6 {
    @dza
    @nxe(version = "1.1")
    public static final <T, K> Map<K, Integer> eachCount(@dza jz6<T, ? extends K> jz6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            K kKeyOf = jz6Var.keyOf(itSourceIterator.next());
            Object fVar = linkedHashMap.get(kKeyOf);
            if (fVar == null && !linkedHashMap.containsKey(kKeyOf)) {
                fVar = new gdd.f();
            }
            gdd.f fVar2 = (gdd.f) fVar;
            fVar2.a++;
            linkedHashMap.put(kKeyOf, fVar2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            t08.checkNotNull(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            kug.asMutableMapEntry(entry).setValue(Integer.valueOf(((gdd.f) entry.getValue()).a));
        }
        return kug.asMutableMap(linkedHashMap);
    }

    @bq7
    @o1d
    private static final <K, V, R> Map<K, R> mapValuesInPlace(Map<K, V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "f");
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            t08.checkNotNull(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>");
            kug.asMutableMapEntry(entry).setValue(gm6Var.invoke(entry));
        }
        return kug.asMutableMap(map);
    }
}
