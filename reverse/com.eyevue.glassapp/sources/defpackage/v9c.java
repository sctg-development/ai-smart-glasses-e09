package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistentHashMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentHashMap.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n1#1,85:1\n53#2:86\n*S KotlinDebug\n*F\n+ 1 PersistentHashMap.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap\n*L\n69#1:86\n*E\n"})
@ddf(parameters = 0)
public class v9c<K, V> extends t2<K, V> implements rac<K, V> {

    @dza
    public final xrg<K, V> d;
    public final int e;

    @dza
    public static final a f = new a(null);
    public static final int m = 8;

    @dza
    public static final v9c C = new v9c(xrg.e.getEMPTY$runtime_release(), 0);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final <K, V> v9c<K, V> emptyOf$runtime_release() {
            v9c<K, V> v9cVar = v9c.C;
            t08.checkNotNull(v9cVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return v9cVar;
        }

        private a() {
        }
    }

    public v9c(@dza xrg<K, V> xrgVar, int i) {
        this.d = xrgVar;
        this.e = i;
    }

    private final nl7<Map.Entry<K, V>> createEntries() {
        return new gac(this);
    }

    @Override // java.util.Map, defpackage.rac
    @dza
    public rac<K, V> clear() {
        return f.emptyOf$runtime_release();
    }

    @Override // defpackage.t2, java.util.Map
    public boolean containsKey(K k) {
        return this.d.containsKey(k != null ? k.hashCode() : 0, k, 0);
    }

    @Override // defpackage.t2, java.util.Map
    public final /* bridge */ nl7<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // defpackage.t2, java.util.Map
    @k1b
    public V get(K k) {
        return this.d.get(k != null ? k.hashCode() : 0, k, 0);
    }

    @Override // defpackage.t2, defpackage.vk7
    @dza
    public nl7<Map.Entry<K, V>> getEntries() {
        return createEntries();
    }

    @dza
    public final xrg<K, V> getNode$runtime_release() {
        return this.d;
    }

    @Override // defpackage.t2
    public int getSize() {
        return this.e;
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

    @Override // defpackage.rac, defpackage.r9c
    @dza
    public x9c<K, V> builder() {
        return new x9c<>(this);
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
        return new iac(this);
    }

    @Override // defpackage.t2, defpackage.vk7
    @dza
    public hk7<V> getValues() {
        return new kac(this);
    }

    @Override // defpackage.t2, java.util.Map, defpackage.rac
    @dza
    public v9c<K, V> put(K k, V v) {
        xrg.b<K, V> bVarPut = this.d.put(k != null ? k.hashCode() : 0, k, v, 0);
        return bVarPut == null ? this : new v9c<>(bVarPut.getNode(), size() + bVarPut.getSizeDelta());
    }

    @Override // defpackage.t2, java.util.Map, defpackage.rac
    @dza
    public v9c<K, V> remove(K k) {
        xrg<K, V> xrgVarRemove = this.d.remove(k != null ? k.hashCode() : 0, k, 0);
        if (this.d == xrgVarRemove) {
            return this;
        }
        if (xrgVarRemove == null) {
            return f.emptyOf$runtime_release();
        }
        return new v9c<>(xrgVarRemove, size() - 1);
    }

    @Override // java.util.Map, defpackage.rac
    @dza
    public v9c<K, V> remove(K k, V v) {
        xrg<K, V> xrgVarRemove = this.d.remove(k != null ? k.hashCode() : 0, k, v, 0);
        if (this.d == xrgVarRemove) {
            return this;
        }
        if (xrgVarRemove == null) {
            return f.emptyOf$runtime_release();
        }
        return new v9c<>(xrgVarRemove, size() - 1);
    }
}
