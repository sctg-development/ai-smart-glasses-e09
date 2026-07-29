package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class jbc<E> extends k3<E> implements mbc.a<E> {
    public static final int e = 8;

    @dza
    public ibc<E> a;

    @k1b
    public Object b;

    @k1b
    public Object c;

    @dza
    public final x9c<E, dv8> d;

    public jbc(@dza ibc<E> ibcVar) {
        this.a = ibcVar;
        this.b = ibcVar.getFirstElement$runtime_release();
        this.c = this.a.getLastElement$runtime_release();
        this.d = this.a.getHashMap$runtime_release().builder();
    }

    @Override // defpackage.k3, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e2) {
        if (this.d.containsKey(e2)) {
            return false;
        }
        if (isEmpty()) {
            this.b = e2;
            this.c = e2;
            this.d.put(e2, new dv8());
            return true;
        }
        dv8 dv8Var = this.d.get(this.c);
        t08.checkNotNull(dv8Var);
        this.d.put((E) this.c, dv8Var.withNext(e2));
        this.d.put(e2, new dv8(this.c));
        this.c = e2;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.d.clear();
        tt4 tt4Var = tt4.a;
        this.b = tt4Var;
        this.c = tt4Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.d.containsKey(obj);
    }

    @k1b
    public final Object getFirstElement$runtime_release() {
        return this.b;
    }

    @dza
    public final x9c<E, dv8> getHashMapBuilder$runtime_release() {
        return this.d;
    }

    @Override // defpackage.k3
    public int getSize() {
        return this.d.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @dza
    public Iterator<E> iterator() {
        return new lbc(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        dv8 dv8VarRemove = this.d.remove(obj);
        if (dv8VarRemove == null) {
            return false;
        }
        if (dv8VarRemove.getHasPrevious()) {
            dv8 dv8Var = this.d.get(dv8VarRemove.getPrevious());
            t08.checkNotNull(dv8Var);
            this.d.put((E) dv8VarRemove.getPrevious(), dv8Var.withNext(dv8VarRemove.getNext()));
        } else {
            this.b = dv8VarRemove.getNext();
        }
        if (!dv8VarRemove.getHasNext()) {
            this.c = dv8VarRemove.getPrevious();
            return true;
        }
        dv8 dv8Var2 = this.d.get(dv8VarRemove.getNext());
        t08.checkNotNull(dv8Var2);
        this.d.put((E) dv8VarRemove.getNext(), dv8Var2.withPrevious(dv8VarRemove.getPrevious()));
        return true;
    }

    public final void setFirstElement$runtime_release(@k1b Object obj) {
        this.b = obj;
    }

    @Override // p9c.a
    @dza
    public mbc<E> build() {
        ibc<E> ibcVar;
        v9c<E, dv8> v9cVarBuild = this.d.build();
        if (v9cVarBuild == this.a.getHashMap$runtime_release()) {
            ic2.m2282assert(this.b == this.a.getFirstElement$runtime_release());
            ic2.m2282assert(this.c == this.a.getLastElement$runtime_release());
            ibcVar = this.a;
        } else {
            ibcVar = new ibc<>(this.b, this.c, v9cVarBuild);
        }
        this.a = ibcVar;
        return ibcVar;
    }
}
