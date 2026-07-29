package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class x9c<K, V> extends j3<K, V> implements rac.a<K, V> {
    public static final int m = 8;

    @dza
    public v9c<K, V> a;

    @dza
    public aoa b = new aoa();

    @dza
    public xrg<K, V> c;

    @k1b
    public V d;
    public int e;
    public int f;

    public x9c(@dza v9c<K, V> v9cVar) {
        this.a = v9cVar;
        this.c = this.a.getNode$runtime_release();
        this.f = this.a.size();
    }

    public final void a(@dza aoa aoaVar) {
        this.b = aoaVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        xrg<K, V> eMPTY$runtime_release = xrg.e.getEMPTY$runtime_release();
        t08.checkNotNull(eMPTY$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.c = eMPTY$runtime_release;
        setSize(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(K k) {
        return this.c.containsKey(k != null ? k.hashCode() : 0, k, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V get(K k) {
        return this.c.get(k != null ? k.hashCode() : 0, k, 0);
    }

    @Override // defpackage.j3
    @dza
    public Set<Map.Entry<K, V>> getEntries() {
        return new z9c(this);
    }

    @Override // defpackage.j3
    @dza
    public Set<K> getKeys() {
        return new bac(this);
    }

    public final int getModCount$runtime_release() {
        return this.e;
    }

    @dza
    public final xrg<K, V> getNode$runtime_release() {
        return this.c;
    }

    @k1b
    public final V getOperationResult$runtime_release() {
        return this.d;
    }

    @dza
    public final aoa getOwnership() {
        return this.b;
    }

    @Override // defpackage.j3
    public int getSize() {
        return this.f;
    }

    @Override // defpackage.j3
    @dza
    public Collection<V> getValues() {
        return new dac(this);
    }

    @Override // defpackage.j3, java.util.AbstractMap, java.util.Map
    @k1b
    public V put(K k, V v) {
        this.d = null;
        this.c = this.c.mutablePut(k != null ? k.hashCode() : 0, k, v, 0, this);
        return this.d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(@dza Map<? extends K, ? extends V> map) {
        v9c<K, V> v9cVarBuild = map instanceof v9c ? (v9c) map : null;
        if (v9cVarBuild == null) {
            x9c x9cVar = map instanceof x9c ? (x9c) map : null;
            v9cVarBuild = x9cVar != null ? x9cVar.build() : null;
        }
        if (v9cVarBuild == null) {
            super.putAll(map);
            return;
        }
        az3 az3Var = new az3(0, 1, null);
        int size = size();
        xrg<K, V> xrgVar = this.c;
        xrg<K, V> node$runtime_release = v9cVarBuild.getNode$runtime_release();
        t08.checkNotNull(node$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.c = xrgVar.mutablePutAll(node$runtime_release, 0, az3Var, this);
        int size2 = (v9cVarBuild.size() + size) - az3Var.getCount();
        if (size != size2) {
            setSize(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @k1b
    public V remove(K k) {
        this.d = null;
        xrg xrgVarMutableRemove = this.c.mutableRemove(k != null ? k.hashCode() : 0, k, 0, this);
        if (xrgVarMutableRemove == null) {
            xrgVarMutableRemove = xrg.e.getEMPTY$runtime_release();
            t08.checkNotNull(xrgVarMutableRemove, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.c = xrgVarMutableRemove;
        return this.d;
    }

    public final void setModCount$runtime_release(int i) {
        this.e = i;
    }

    public final void setNode$runtime_release(@dza xrg<K, V> xrgVar) {
        this.c = xrgVar;
    }

    public final void setOperationResult$runtime_release(@k1b V v) {
        this.d = v;
    }

    public void setSize(int i) {
        this.f = i;
        this.e++;
    }

    @Override // rac.a, r9c.a
    @dza
    public v9c<K, V> build() {
        v9c<K, V> v9cVar;
        if (this.c == this.a.getNode$runtime_release()) {
            v9cVar = this.a;
        } else {
            this.b = new aoa();
            v9cVar = new v9c<>(this.c, size());
        }
        this.a = v9cVar;
        return v9cVar;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        xrg xrgVarMutableRemove = this.c.mutableRemove(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (xrgVarMutableRemove == null) {
            xrgVarMutableRemove = xrg.e.getEMPTY$runtime_release();
            t08.checkNotNull(xrgVarMutableRemove, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.c = xrgVarMutableRemove;
        return size != size();
    }
}
