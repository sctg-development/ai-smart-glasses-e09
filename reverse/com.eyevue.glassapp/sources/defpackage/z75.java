package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nextensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,741:1\n41#1:743\n41#1:744\n41#1:745\n41#1:746\n41#1:747\n41#1:748\n31#1:749\n31#1:750\n31#1:751\n31#1:752\n31#1:753\n31#1:754\n31#1:755\n53#1:756\n53#1:757\n53#1:758\n53#1:759\n53#1:760\n53#1:761\n53#1:762\n53#1:763\n41#1:764\n31#1:765\n31#1:766\n1#2:742\n*S KotlinDebug\n*F\n+ 1 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n158#1:743\n169#1:744\n180#1:745\n192#1:746\n203#1:747\n214#1:748\n241#1:749\n250#1:750\n259#1:751\n271#1:752\n282#1:753\n293#1:754\n304#1:755\n385#1:756\n394#1:757\n403#1:758\n423#1:759\n432#1:760\n441#1:761\n489#1:762\n505#1:763\n616#1:764\n672#1:765\n701#1:766\n*E\n"})
public final class z75 {
    @qz3(message = "Use persistentHashMapOf instead.", replaceWith = @bkd(expression = "persistentHashMapOf(*pairs)", imports = {}))
    @dza
    public static final <K, V> rac<K, V> immutableHashMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        return persistentHashMapOf((zvb[]) Arrays.copyOf(zvbVarArr, zvbVarArr.length));
    }

    @qz3(message = "Use persistentHashSetOf instead.", replaceWith = @bkd(expression = "persistentHashSetOf(*elements)", imports = {}))
    @dza
    public static final <E> mbc<E> immutableHashSetOf(@dza E... eArr) {
        return persistentHashSetOf(Arrays.copyOf(eArr, eArr.length));
    }

    @qz3(message = "Use persistentListOf instead.", replaceWith = @bkd(expression = "persistentListOf(*elements)", imports = {}))
    @dza
    public static final <E> qac<E> immutableListOf(@dza E... eArr) {
        return persistentListOf(Arrays.copyOf(eArr, eArr.length));
    }

    @qz3(message = "Use persistentMapOf instead.", replaceWith = @bkd(expression = "persistentMapOf(*pairs)", imports = {}))
    @dza
    public static final <K, V> rac<K, V> immutableMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        return persistentMapOf((zvb[]) Arrays.copyOf(zvbVarArr, zvbVarArr.length));
    }

    @qz3(message = "Use persistentSetOf instead.", replaceWith = @bkd(expression = "persistentSetOf(*elements)", imports = {}))
    @dza
    public static final <E> mbc<E> immutableSetOf(@dza E... eArr) {
        return persistentSetOf(Arrays.copyOf(eArr, eArr.length));
    }

    @dza
    public static final <E> mbc<E> intersect(@dza mbc<? extends E> mbcVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return mbcVar.retainAll((Collection<? extends Object>) iterable);
        }
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.retainAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> p9c<E> minus(@dza p9c<? extends E> p9cVar, E e) {
        return p9cVar.remove((Object) e);
    }

    @dza
    public static final <T> mbc<T> mutate(@dza mbc<? extends T> mbcVar, @dza gm6<? super Set<T>, u1h> gm6Var) {
        mbc.a<? extends T> aVarBuilder = mbcVar.builder();
        gm6Var.invoke(aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> persistentHashMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        v9c<K, V> v9cVarEmptyOf$runtime_release = v9c.f.emptyOf$runtime_release();
        t08.checkNotNull(v9cVarEmptyOf$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<K, V> aVarBuilder = v9cVarEmptyOf$runtime_release.builder();
        pg9.putAll(aVarBuilder, zvbVarArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> persistentHashSetOf(@dza E... eArr) {
        return mac.d.emptyOf$runtime_release().addAll((Collection) q70.asList(eArr));
    }

    @dza
    public static final <E> qac<E> persistentListOf(@dza E... eArr) {
        return m9h.persistentVectorOf().addAll((Collection) q70.asList(eArr));
    }

    @dza
    public static final <K, V> rac<K, V> persistentMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        sac<K, V> sacVarEmptyOf$runtime_release = sac.m.emptyOf$runtime_release();
        t08.checkNotNull(sacVarEmptyOf$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<K, V> aVarBuilder = sacVarEmptyOf$runtime_release.builder();
        pg9.putAll(aVarBuilder, zvbVarArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> persistentSetOf(@dza E... eArr) {
        return ibc.e.emptyOf$runtime_release().addAll((Collection) q70.asList(eArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> p9c<E> plus(@dza p9c<? extends E> p9cVar, E e) {
        return p9cVar.add((Object) e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V> rac<K, V> putAll(@dza rac<? extends K, ? extends V> racVar, @dza Map<? extends K, ? extends V> map) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.putAll, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.putAll>");
        return racVar.putAll((Map<? extends Object, ? extends Object>) map);
    }

    @dza
    public static final <T> pk7<T> toImmutableList(@dza Iterable<? extends T> iterable) {
        pk7<T> pk7Var = iterable instanceof pk7 ? (pk7) iterable : null;
        return pk7Var == null ? toPersistentList(iterable) : pk7Var;
    }

    @dza
    public static final <K, V> vk7<K, V> toImmutableMap(@dza Map<K, ? extends V> map) {
        vk7<K, V> vk7Var = map instanceof vk7 ? (vk7) map : null;
        if (vk7Var != null) {
            return vk7Var;
        }
        rac.a aVar = map instanceof rac.a ? (rac.a) map : null;
        rac<K, V> racVarBuild = aVar != null ? aVar.build() : null;
        return racVarBuild != null ? racVarBuild : persistentMapOf().putAll((Map) map);
    }

    @dza
    public static final <T> nl7<T> toImmutableSet(@dza Iterable<? extends T> iterable) {
        nl7<T> nl7Var = iterable instanceof nl7 ? (nl7) iterable : null;
        if (nl7Var != null) {
            return nl7Var;
        }
        mbc.a aVar = iterable instanceof mbc.a ? (mbc.a) iterable : null;
        mbc mbcVarBuild = aVar != null ? aVar.build() : null;
        return mbcVarBuild != null ? mbcVarBuild : plus(persistentSetOf(), (Iterable) iterable);
    }

    @dza
    public static final <K, V> rac<K, V> toPersistentHashMap(@dza Map<K, ? extends V> map) {
        v9c v9cVar = map instanceof v9c ? (v9c) map : null;
        if (v9cVar != null) {
            return v9cVar;
        }
        x9c x9cVar = map instanceof x9c ? (x9c) map : null;
        v9c<K, V> v9cVarBuild = x9cVar != null ? x9cVar.build() : null;
        return v9cVarBuild != null ? v9cVarBuild : v9c.f.emptyOf$runtime_release().putAll((Map) map);
    }

    @dza
    public static final <T> mbc<T> toPersistentHashSet(@dza Iterable<? extends T> iterable) {
        mac macVar = iterable instanceof mac ? (mac) iterable : null;
        if (macVar != null) {
            return macVar;
        }
        nac nacVar = iterable instanceof nac ? (nac) iterable : null;
        mac macVarBuild = nacVar != null ? nacVar.build() : null;
        return macVarBuild != null ? macVarBuild : plus(mac.d.emptyOf$runtime_release(), (Iterable) iterable);
    }

    @dza
    public static final <T> qac<T> toPersistentList(@dza Iterable<? extends T> iterable) {
        qac<T> qacVar = iterable instanceof qac ? (qac) iterable : null;
        if (qacVar != null) {
            return qacVar;
        }
        qac.a aVar = iterable instanceof qac.a ? (qac.a) iterable : null;
        qac<T> qacVarBuild = aVar != null ? aVar.build() : null;
        return qacVarBuild == null ? plus(persistentListOf(), (Iterable) iterable) : qacVarBuild;
    }

    @dza
    public static final <K, V> rac<K, V> toPersistentMap(@dza Map<K, ? extends V> map) {
        sac sacVar = map instanceof sac ? (sac) map : null;
        if (sacVar != null) {
            return sacVar;
        }
        tac tacVar = map instanceof tac ? (tac) map : null;
        rac<K, V> racVarBuild = tacVar != null ? tacVar.build() : null;
        return racVarBuild == null ? sac.m.emptyOf$runtime_release().putAll((Map) map) : racVarBuild;
    }

    @dza
    public static final <T> mbc<T> toPersistentSet(@dza Iterable<? extends T> iterable) {
        ibc ibcVar = iterable instanceof ibc ? (ibc) iterable : null;
        if (ibcVar != null) {
            return ibcVar;
        }
        jbc jbcVar = iterable instanceof jbc ? (jbc) iterable : null;
        mbc<T> mbcVarBuild = jbcVar != null ? jbcVar.build() : null;
        return mbcVarBuild == null ? plus(ibc.e.emptyOf$runtime_release(), (Iterable) iterable) : mbcVarBuild;
    }

    @qz3(message = "Use persistentListOf instead.", replaceWith = @bkd(expression = "persistentListOf()", imports = {}))
    @dza
    public static final <E> qac<E> immutableListOf() {
        return persistentListOf();
    }

    @qz3(message = "Use persistentSetOf instead.", replaceWith = @bkd(expression = "persistentSetOf()", imports = {}))
    @dza
    public static final <E> mbc<E> immutableSetOf() {
        return persistentSetOf();
    }

    @dza
    public static final <E> p9c<E> minus(@dza p9c<? extends E> p9cVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return p9cVar.removeAll((Collection<? extends Object>) iterable);
        }
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.removeAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <T> qac<T> mutate(@dza qac<? extends T> qacVar, @dza gm6<? super List<T>, u1h> gm6Var) {
        qac.a<? extends T> aVarBuilder = qacVar.builder();
        gm6Var.invoke(aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> persistentHashSetOf() {
        return mac.d.emptyOf$runtime_release();
    }

    @dza
    public static final <E> qac<E> persistentListOf() {
        return m9h.persistentVectorOf();
    }

    @dza
    public static final <E> mbc<E> persistentSetOf() {
        return ibc.e.emptyOf$runtime_release();
    }

    @dza
    public static final <E> p9c<E> plus(@dza p9c<? extends E> p9cVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return p9cVar.addAll((Collection<? extends Object>) iterable);
        }
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.addAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> putAll(@dza rac<? extends K, ? extends V> racVar, @dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        pg9.putAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> p9c<E> minus(@dza p9c<? extends E> p9cVar, @dza E[] eArr) {
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.removeAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> mutate(@dza rac<? extends K, ? extends V> racVar, @dza gm6<? super Map<K, V>, u1h> gm6Var) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        gm6Var.invoke(aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> p9c<E> plus(@dza p9c<? extends E> p9cVar, @dza E[] eArr) {
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.addAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <T> pk7<T> toImmutableList(@dza yfe<? extends T> yfeVar) {
        return toPersistentList(yfeVar);
    }

    @dza
    public static final <E> p9c<E> minus(@dza p9c<? extends E> p9cVar, @dza yfe<? extends E> yfeVar) {
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.removeAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> p9c<E> plus(@dza p9c<? extends E> p9cVar, @dza yfe<? extends E> yfeVar) {
        p9c.a<? extends E> aVarBuilder = p9cVar.builder();
        y82.addAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final pk7<Character> toImmutableList(@dza CharSequence charSequence) {
        return toPersistentList(charSequence);
    }

    @dza
    public static final <T> nl7<T> toImmutableSet(@dza yfe<? extends T> yfeVar) {
        return toPersistentSet(yfeVar);
    }

    @dza
    public static final <T> mbc<T> toPersistentHashSet(@dza yfe<? extends T> yfeVar) {
        return plus(persistentHashSetOf(), (yfe) yfeVar);
    }

    @dza
    public static final <T> qac<T> toPersistentList(@dza yfe<? extends T> yfeVar) {
        return plus(persistentListOf(), (yfe) yfeVar);
    }

    @dza
    public static final <T> mbc<T> toPersistentSet(@dza yfe<? extends T> yfeVar) {
        return plus(persistentSetOf(), (yfe) yfeVar);
    }

    @dza
    public static final <E> mbc<E> intersect(@dza p9c<? extends E> p9cVar, @dza Iterable<? extends E> iterable) {
        return intersect(toPersistentSet(p9cVar), (Iterable) iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> qac<E> minus(@dza qac<? extends E> qacVar, E e) {
        return qacVar.remove((Object) e);
    }

    @dza
    public static final <K, V> rac<K, V> persistentHashMapOf() {
        return v9c.f.emptyOf$runtime_release();
    }

    @dza
    public static final <K, V> rac<K, V> persistentMapOf() {
        return sac.m.emptyOf$runtime_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> qac<E> plus(@dza qac<? extends E> qacVar, E e) {
        return qacVar.add((Object) e);
    }

    @dza
    public static final <K, V> rac<K, V> putAll(@dza rac<? extends K, ? extends V> racVar, @dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        pg9.putAll(aVarBuilder, zvbVarArr);
        return aVarBuilder.build();
    }

    @dza
    public static final mbc<Character> toImmutableSet(@dza CharSequence charSequence) {
        return toPersistentSet(charSequence);
    }

    @dza
    public static final mbc<Character> toPersistentHashSet(@dza CharSequence charSequence) {
        mbc.a aVarBuilder = persistentHashSetOf().builder();
        gmf.toCollection(charSequence, aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final qac<Character> toPersistentList(@dza CharSequence charSequence) {
        qac.a aVarBuilder = persistentListOf().builder();
        gmf.toCollection(charSequence, aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final mbc<Character> toPersistentSet(@dza CharSequence charSequence) {
        mbc.a aVarBuilder = persistentSetOf().builder();
        gmf.toCollection(charSequence, aVarBuilder);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> qac<E> minus(@dza qac<? extends E> qacVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return qacVar.removeAll((Collection<? extends Object>) iterable);
        }
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.removeAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> qac<E> plus(@dza qac<? extends E> qacVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return qacVar.addAll((Collection<? extends Object>) iterable);
        }
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.addAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> putAll(@dza rac<? extends K, ? extends V> racVar, @dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        pg9.putAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> mbc<E> minus(@dza mbc<? extends E> mbcVar, E e) {
        return mbcVar.remove((Object) e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <E> mbc<E> plus(@dza mbc<? extends E> mbcVar, E e) {
        return mbcVar.add((Object) e);
    }

    @dza
    public static final <E> mbc<E> minus(@dza mbc<? extends E> mbcVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return mbcVar.removeAll((Collection<? extends Object>) iterable);
        }
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.removeAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> plus(@dza mbc<? extends E> mbcVar, @dza Iterable<? extends E> iterable) {
        if (iterable instanceof Collection) {
            return mbcVar.addAll((Collection<? extends Object>) iterable);
        }
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.addAll(aVarBuilder, iterable);
        return aVarBuilder.build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V> rac<K, V> minus(@dza rac<? extends K, ? extends V> racVar, K k) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.minus, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.minus>");
        return racVar.remove((Object) k);
    }

    @dza
    public static final <K, V> rac<K, V> plus(@dza rac<? extends K, ? extends V> racVar, @dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.plus, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.plus>");
        return racVar.put((Object) zvbVar.getFirst(), (Object) zvbVar.getSecond());
    }

    @dza
    public static final <E> qac<E> minus(@dza qac<? extends E> qacVar, @dza E[] eArr) {
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.removeAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> plus(@dza rac<? extends K, ? extends V> racVar, @dza Iterable<? extends zvb<? extends K, ? extends V>> iterable) {
        return putAll(racVar, iterable);
    }

    @dza
    public static final <K, V> rac<K, V> plus(@dza rac<? extends K, ? extends V> racVar, @dza zvb<? extends K, ? extends V>[] zvbVarArr) {
        return putAll(racVar, zvbVarArr);
    }

    @dza
    public static final <K, V> rac<K, V> plus(@dza rac<? extends K, ? extends V> racVar, @dza yfe<? extends zvb<? extends K, ? extends V>> yfeVar) {
        return putAll(racVar, yfeVar);
    }

    @dza
    public static final <E> qac<E> minus(@dza qac<? extends E> qacVar, @dza yfe<? extends E> yfeVar) {
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.removeAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> plus(@dza rac<? extends K, ? extends V> racVar, @dza Map<? extends K, ? extends V> map) {
        return putAll(racVar, map);
    }

    @dza
    public static final <E> qac<E> plus(@dza qac<? extends E> qacVar, @dza E[] eArr) {
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.addAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> minus(@dza mbc<? extends E> mbcVar, @dza E[] eArr) {
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.removeAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> qac<E> plus(@dza qac<? extends E> qacVar, @dza yfe<? extends E> yfeVar) {
        qac.a<? extends E> aVarBuilder = qacVar.builder();
        y82.addAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> minus(@dza mbc<? extends E> mbcVar, @dza yfe<? extends E> yfeVar) {
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.removeAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> plus(@dza mbc<? extends E> mbcVar, @dza E[] eArr) {
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.addAll(aVarBuilder, eArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> minus(@dza rac<? extends K, ? extends V> racVar, @dza Iterable<? extends K> iterable) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        y82.removeAll(aVarBuilder.keySet(), iterable);
        return aVarBuilder.build();
    }

    @dza
    public static final <E> mbc<E> plus(@dza mbc<? extends E> mbcVar, @dza yfe<? extends E> yfeVar) {
        mbc.a<? extends E> aVarBuilder = mbcVar.builder();
        y82.addAll(aVarBuilder, yfeVar);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> minus(@dza rac<? extends K, ? extends V> racVar, @dza K[] kArr) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        y82.removeAll(aVarBuilder.keySet(), kArr);
        return aVarBuilder.build();
    }

    @dza
    public static final <K, V> rac<K, V> minus(@dza rac<? extends K, ? extends V> racVar, @dza yfe<? extends K> yfeVar) {
        t08.checkNotNull(racVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<? extends K, ? extends V> aVarBuilder = racVar.builder();
        y82.removeAll(aVarBuilder.keySet(), yfeVar);
        return aVarBuilder.build();
    }
}
