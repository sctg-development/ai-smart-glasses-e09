package defpackage;

import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,104:1\n350#2,6:105\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapsKt__MapWithDefaultKt\n*L\n24#1:105,6\n*E\n"})
public class ng9 {
    @fb8(name = "getOrImplicitDefaultNullable")
    @o1d
    public static final <K, V> V getOrImplicitDefaultNullable(@dza Map<K, ? extends V> map, K k) {
        t08.checkNotNullParameter(map, "<this>");
        if (map instanceof hg9) {
            return (V) ((hg9) map).getOrImplicitDefault(k);
        }
        V v = map.get(k);
        if (v != null || map.containsKey(k)) {
            return v;
        }
        throw new NoSuchElementException("Key " + k + " is missing in the map.");
    }

    @dza
    public static final <K, V> Map<K, V> withDefault(@dza Map<K, ? extends V> map, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return map instanceof hg9 ? withDefault(((hg9) map).getMap(), gm6Var) : new ig9(map, gm6Var);
    }

    @fb8(name = "withDefaultMutable")
    @dza
    public static final <K, V> Map<K, V> withDefaultMutable(@dza Map<K, V> map, @dza gm6<? super K, ? extends V> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return map instanceof kpa ? withDefaultMutable(((kpa) map).getMap(), gm6Var) : new lpa(map, gm6Var);
    }
}
