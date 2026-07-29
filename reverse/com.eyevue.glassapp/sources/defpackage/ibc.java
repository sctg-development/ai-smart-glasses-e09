package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistentOrderedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentOrderedSet.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n1#1,109:1\n31#2:110\n31#2:111\n31#2:112\n31#2:113\n*S KotlinDebug\n*F\n+ 1 PersistentOrderedSet.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedSet/PersistentOrderedSet\n*L\n56#1:110\n81#1:111\n85#1:112\n89#1:113\n*E\n"})
@ddf(parameters = 0)
public final class ibc<E> extends r4<E> implements mbc<E> {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;

    @dza
    public static final ibc m;

    @k1b
    public final Object b;

    @k1b
    public final Object c;

    @dza
    public final v9c<E, dv8> d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final <E> mbc<E> emptyOf$runtime_release() {
            return ibc.m;
        }

        private a() {
        }
    }

    static {
        tt4 tt4Var = tt4.a;
        m = new ibc(tt4Var, tt4Var, v9c.f.emptyOf$runtime_release());
    }

    public ibc(@k1b Object obj, @k1b Object obj2, @dza v9c<E, dv8> v9cVar) {
        this.b = obj;
        this.c = obj2;
        this.d = v9cVar;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.d.containsKey(obj);
    }

    @k1b
    public final Object getFirstElement$runtime_release() {
        return this.b;
    }

    @dza
    public final v9c<E, dv8> getHashMap$runtime_release() {
        return this.d;
    }

    @k1b
    public final Object getLastElement$runtime_release() {
        return this.c;
    }

    @Override // defpackage.s0
    public int getSize() {
        return this.d.size();
    }

    @Override // defpackage.r4, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<E> iterator() {
        return new kbc(this.b, this.d);
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, defpackage.mbc
    @dza
    public mbc<E> add(E e2) {
        if (this.d.containsKey(e2)) {
            return this;
        }
        if (isEmpty()) {
            return new ibc(e2, e2, this.d.put(e2, new dv8()));
        }
        Object obj = this.c;
        dv8 dv8Var = this.d.get((E) obj);
        t08.checkNotNull(dv8Var);
        return new ibc(this.b, e2, this.d.put((E) obj, dv8Var.withNext(e2)).put(e2, new dv8(obj)));
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> addAll(@dza Collection<? extends E> collection) {
        mbc.a<E> aVarBuilder = builder();
        aVarBuilder.addAll(collection);
        return aVarBuilder.build();
    }

    @Override // defpackage.p9c
    @dza
    public mbc.a<E> builder() {
        return new jbc(this);
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> clear() {
        return e.emptyOf$runtime_release();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> remove(E e2) {
        dv8 dv8Var = this.d.get(e2);
        if (dv8Var == null) {
            return this;
        }
        v9c v9cVarRemove = this.d.remove(e2);
        if (dv8Var.getHasPrevious()) {
            V v = v9cVarRemove.get(dv8Var.getPrevious());
            t08.checkNotNull(v);
            v9cVarRemove = v9cVarRemove.put(dv8Var.getPrevious(), ((dv8) v).withNext(dv8Var.getNext()));
        }
        if (dv8Var.getHasNext()) {
            V v2 = v9cVarRemove.get(dv8Var.getNext());
            t08.checkNotNull(v2);
            v9cVarRemove = v9cVarRemove.put(dv8Var.getNext(), ((dv8) v2).withPrevious(dv8Var.getPrevious()));
        }
        return new ibc(!dv8Var.getHasPrevious() ? dv8Var.getNext() : this.b, !dv8Var.getHasNext() ? dv8Var.getPrevious() : this.c, v9cVarRemove);
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> retainAll(@dza Collection<? extends E> collection) {
        mbc.a<E> aVarBuilder = builder();
        aVarBuilder.retainAll(collection);
        return aVarBuilder.build();
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> removeAll(@dza Collection<? extends E> collection) {
        mbc.a<E> aVarBuilder = builder();
        aVarBuilder.removeAll(collection);
        return aVarBuilder.build();
    }

    @Override // defpackage.p9c
    @dza
    public mbc<E> removeAll(@dza gm6<? super E, Boolean> gm6Var) {
        mbc.a<E> aVarBuilder = builder();
        y82.removeAll(aVarBuilder, gm6Var);
        return aVarBuilder.build();
    }
}
