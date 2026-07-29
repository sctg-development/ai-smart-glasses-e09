package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistentOrderedMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentOrderedMap.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMap\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n1#1,135:1\n53#2:136\n*S KotlinDebug\n*F\n+ 1 PersistentOrderedMap.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/PersistentOrderedMap\n*L\n119#1:136\n*E\n"})
@ddf(parameters = 0)
public final class sac<K, V> extends t2<K, V> implements rac<K, V> {

    @dza
    public static final sac F;

    @k1b
    public final Object d;

    @k1b
    public final Object e;

    @dza
    public final v9c<K, av8<V>> f;

    @dza
    public static final a m = new a(null);
    public static final int C = 8;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final <K, V> sac<K, V> emptyOf$runtime_release() {
            sac<K, V> sacVar = sac.F;
            t08.checkNotNull(sacVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap.PersistentOrderedMap.Companion.emptyOf>");
            return sacVar;
        }

        private a() {
        }
    }

    static {
        tt4 tt4Var = tt4.a;
        F = new sac(tt4Var, tt4Var, v9c.f.emptyOf$runtime_release());
    }

    public sac(@k1b Object obj, @k1b Object obj2, @dza v9c<K, av8<V>> v9cVar) {
        this.d = obj;
        this.e = obj2;
        this.f = v9cVar;
    }

    private final nl7<Map.Entry<K, V>> createEntries() {
        return new bbc(this);
    }

    @Override // defpackage.rac, defpackage.r9c
    @dza
    public rac.a<K, V> builder() {
        return new tac(this);
    }

    @Override // java.util.Map, defpackage.rac
    @dza
    public rac<K, V> clear() {
        return m.emptyOf$runtime_release();
    }

    @Override // defpackage.t2, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f.containsKey(obj);
    }

    @Override // defpackage.t2, java.util.Map
    public final /* bridge */ nl7<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // defpackage.t2, java.util.Map
    @k1b
    public V get(Object obj) {
        av8<V> av8Var = this.f.get(obj);
        if (av8Var != null) {
            return av8Var.getValue();
        }
        return null;
    }

    @Override // defpackage.t2, defpackage.vk7
    @dza
    public nl7<Map.Entry<K, V>> getEntries() {
        return createEntries();
    }

    @k1b
    public final Object getFirstKey$runtime_release() {
        return this.d;
    }

    @dza
    public final v9c<K, av8<V>> getHashMap$runtime_release() {
        return this.f;
    }

    @k1b
    public final Object getLastKey$runtime_release() {
        return this.e;
    }

    @Override // defpackage.t2
    public int getSize() {
        return this.f.size();
    }

    @Override // defpackage.t2, java.util.Map
    public final /* bridge */ nl7<K> keySet() {
        return getKeys();
    }

    @Override // java.util.Map, defpackage.rac
    @dza
    public rac<K, V> putAll(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNull(this, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate, V of androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt.mutate>");
        rac.a<K, V> aVarBuilder = builder();
        aVarBuilder.putAll(map);
        return aVarBuilder.build();
    }

    @Override // defpackage.t2, java.util.Map
    public final /* bridge */ hk7<V> values() {
        return getValues();
    }

    @Override // defpackage.t2, defpackage.vk7
    @dza
    @o1d
    public final Set<Map.Entry<K, V>> getEntries() {
        return createEntries();
    }

    @Override // defpackage.t2
    @dza
    public nl7<K> getKeys() {
        return new dbc(this);
    }

    @Override // defpackage.t2, defpackage.vk7
    @dza
    public hk7<V> getValues() {
        return new gbc(this);
    }

    @Override // defpackage.t2, java.util.Map, defpackage.rac
    @dza
    public sac<K, V> put(K k, V v) {
        if (isEmpty()) {
            return new sac<>(k, k, this.f.put((Object) k, new av8<>(v)));
        }
        av8<V> av8Var = this.f.get(k);
        if (av8Var != null) {
            if (av8Var.getValue() == v) {
                return this;
            }
            return new sac<>(this.d, this.e, this.f.put((Object) k, av8Var.withValue(v)));
        }
        Object obj = this.e;
        av8<V> av8Var2 = this.f.get((K) obj);
        t08.checkNotNull(av8Var2);
        return new sac<>(this.d, k, this.f.put((Object) obj, av8Var2.withNext(k)).put((Object) k, new av8<>(v, obj)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, v9c] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map, v9c] */
    /* JADX WARN: Type inference failed for: r5v3, types: [v9c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.t2, java.util.Map, defpackage.rac
    @dza
    public sac<K, V> remove(K k) {
        ?? r5;
        av8<V> av8Var = this.f.get(k);
        if (av8Var == null) {
            return this;
        }
        v9c<K, av8<V>> v9cVarRemove = this.f.remove((Object) k);
        if (av8Var.getHasPrevious()) {
            r5 = v9cVarRemove;
            Object obj = v9cVarRemove.get(av8Var.getPrevious());
            t08.checkNotNull(obj);
            r5 = (v9c<K, av8<V>>) v9cVarRemove.put(av8Var.getPrevious(), ((av8) obj).withNext(av8Var.getNext()));
        }
        r5 = v9cVarRemove;
        ?? Put = r5;
        if (av8Var.getHasNext()) {
            Object obj2 = r5.get(av8Var.getNext());
            t08.checkNotNull(obj2);
            Put = r5.put(av8Var.getNext(), ((av8) obj2).withPrevious(av8Var.getPrevious()));
        }
        return new sac<>(!av8Var.getHasPrevious() ? av8Var.getNext() : this.d, !av8Var.getHasNext() ? av8Var.getPrevious() : this.e, Put);
    }

    @Override // java.util.Map, defpackage.rac
    @dza
    public sac<K, V> remove(K k, V v) {
        av8<V> av8Var = this.f.get(k);
        if (av8Var != null && t08.areEqual(av8Var.getValue(), v)) {
            return remove((Object) k);
        }
        return this;
    }
}
