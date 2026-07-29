package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nac<E> extends k3<E> implements mbc.a<E> {
    public static final int f = 8;

    @dza
    public mac<E> a;

    @dza
    public aoa b = new aoa();

    @dza
    public yrg<E> c;
    public int d;
    public int e;

    public nac(@dza mac<E> macVar) {
        this.a = macVar;
        this.c = this.a.getNode$runtime_release();
        this.e = this.a.size();
    }

    @Override // defpackage.k3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e) {
        int size = size();
        this.c = this.c.mutableAdd(e != null ? e.hashCode() : 0, e, 0, this);
        return size != size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@dza Collection<? extends E> collection) {
        mac<E> macVarBuild = collection instanceof mac ? (mac) collection : null;
        if (macVarBuild == null) {
            nac nacVar = collection instanceof nac ? (nac) collection : null;
            macVarBuild = nacVar != null ? nacVar.build() : null;
        }
        if (macVarBuild == null) {
            return super.addAll(collection);
        }
        az3 az3Var = new az3(0, 1, null);
        int size = size();
        yrg<E> yrgVarMutableAddAll = this.c.mutableAddAll(macVarBuild.getNode$runtime_release(), 0, az3Var, this);
        int size2 = (collection.size() + size) - az3Var.getCount();
        if (size != size2) {
            this.c = yrgVarMutableAddAll;
            setSize(size2);
        }
        return size != size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        yrg<E> eMPTY$runtime_release = yrg.d.getEMPTY$runtime_release();
        t08.checkNotNull(eMPTY$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
        this.c = eMPTY$runtime_release;
        setSize(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.c.contains(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        if (collection instanceof mac) {
            return this.c.containsAll(((mac) collection).getNode$runtime_release(), 0);
        }
        return collection instanceof nac ? this.c.containsAll(((nac) collection).c, 0) : super.containsAll(collection);
    }

    public final int getModCount$runtime_release() {
        return this.d;
    }

    @dza
    public final yrg<E> getNode$runtime_release() {
        return this.c;
    }

    @dza
    public final aoa getOwnership$runtime_release() {
        return this.b;
    }

    @Override // defpackage.k3
    public int getSize() {
        return this.e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @dza
    public Iterator<E> iterator() {
        return new pac(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int size = size();
        this.c = this.c.mutableRemove(obj != null ? obj.hashCode() : 0, obj, 0, this);
        return size != size();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        mac<E> macVarBuild = collection instanceof mac ? (mac) collection : null;
        if (macVarBuild == null) {
            nac nacVar = collection instanceof nac ? (nac) collection : null;
            macVarBuild = nacVar != null ? nacVar.build() : null;
        }
        if (macVarBuild == null) {
            return super.removeAll(collection);
        }
        az3 az3Var = new az3(0, 1, null);
        int size = size();
        Object objMutableRemoveAll = this.c.mutableRemoveAll(macVarBuild.getNode$runtime_release(), 0, az3Var, this);
        int count = size - az3Var.getCount();
        if (count == 0) {
            clear();
        } else if (count != size) {
            t08.checkNotNull(objMutableRemoveAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
            this.c = (yrg) objMutableRemoveAll;
            setSize(count);
        }
        return size != size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        mac<E> macVarBuild = collection instanceof mac ? (mac) collection : null;
        if (macVarBuild == null) {
            nac nacVar = collection instanceof nac ? (nac) collection : null;
            macVarBuild = nacVar != null ? nacVar.build() : null;
        }
        if (macVarBuild == null) {
            return super.retainAll(collection);
        }
        az3 az3Var = new az3(0, 1, null);
        int size = size();
        Object objMutableRetainAll = this.c.mutableRetainAll(macVarBuild.getNode$runtime_release(), 0, az3Var, this);
        int count = az3Var.getCount();
        if (count == 0) {
            clear();
        } else if (count != size) {
            t08.checkNotNull(objMutableRetainAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
            this.c = (yrg) objMutableRetainAll;
            setSize(count);
        }
        return size != size();
    }

    public void setSize(int i) {
        this.e = i;
        this.d++;
    }

    @Override // p9c.a
    @dza
    public mac<E> build() {
        mac<E> macVar;
        if (this.c == this.a.getNode$runtime_release()) {
            macVar = this.a;
        } else {
            this.b = new aoa();
            macVar = new mac<>(this.c, size());
        }
        this.a = macVar;
        return macVar;
    }
}
