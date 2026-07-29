package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPersistentHashSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentHashSet.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n*L\n1#1,72:1\n31#2:73\n31#2:74\n31#2:75\n31#2:76\n*S KotlinDebug\n*F\n+ 1 PersistentHashSet.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSet\n*L\n24#1:73\n34#1:74\n38#1:75\n42#1:76\n*E\n"})
@ddf(parameters = 0)
public final class mac<E> extends r4<E> implements mbc<E> {

    @dza
    public static final a d = new a(null);
    public static final int e = 8;

    @dza
    public static final mac f = new mac(yrg.d.getEMPTY$runtime_release(), 0);

    @dza
    public final yrg<E> b;
    public final int c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final <E> mbc<E> emptyOf$runtime_release() {
            return mac.f;
        }

        private a() {
        }
    }

    public mac(@dza yrg<E> yrgVar, int i) {
        this.b = yrgVar;
        this.c = i;
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.b.contains(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // defpackage.s0, java.util.Collection, java.util.List
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        if (collection instanceof mac) {
            return this.b.containsAll(((mac) collection).b, 0);
        }
        return collection instanceof nac ? this.b.containsAll(((nac) collection).getNode$runtime_release(), 0) : super.containsAll(collection);
    }

    @dza
    public final yrg<E> getNode$runtime_release() {
        return this.b;
    }

    @Override // defpackage.s0
    public int getSize() {
        return this.c;
    }

    @Override // defpackage.r4, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<E> iterator() {
        return new oac(this.b);
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, defpackage.mbc
    @dza
    public mbc<E> add(E e2) {
        yrg<E> yrgVarAdd = this.b.add(e2 != null ? e2.hashCode() : 0, e2, 0);
        return this.b == yrgVarAdd ? this : new mac(yrgVarAdd, size() + 1);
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
        return new nac(this);
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> clear() {
        return d.emptyOf$runtime_release();
    }

    @Override // java.util.Collection, java.util.Set, defpackage.p9c, java.util.List
    @dza
    public mbc<E> remove(E e2) {
        yrg<E> yrgVarRemove = this.b.remove(e2 != null ? e2.hashCode() : 0, e2, 0);
        return this.b == yrgVarRemove ? this : new mac(yrgVarRemove, size() - 1);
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
