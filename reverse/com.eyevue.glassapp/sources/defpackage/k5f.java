package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSmallPersistentVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SmallPersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector\n+ 2 extensions.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/ExtensionsKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,161:1\n41#2:162\n41#2:163\n26#3:164\n*S KotlinDebug\n*F\n+ 1 SmallPersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/SmallPersistentVector\n*L\n48#1:162\n91#1:163\n159#1:164\n*E\n"})
@ddf(parameters = 0)
public final class k5f<E> extends a4<E> implements pk7<E> {

    @dza
    public static final a c = new a(null);
    public static final int d = 8;

    @dza
    public static final k5f e = new k5f(new Object[0]);

    @dza
    public final Object[] b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final k5f getEMPTY() {
            return k5f.e;
        }

        private a() {
        }
    }

    public k5f(@dza Object[] objArr) {
        this.b = objArr;
        ic2.m2282assert(objArr.length <= 32);
    }

    private final Object[] bufferOfSize(int i) {
        return new Object[i];
    }

    @Override // defpackage.l2, java.util.List
    public E get(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        return (E) this.b[i];
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.b.length;
    }

    @Override // defpackage.l2, java.util.List
    public int indexOf(Object obj) {
        return a80.indexOf(this.b, obj);
    }

    @Override // defpackage.l2, java.util.List
    public int lastIndexOf(Object obj) {
        return a80.lastIndexOf(this.b, obj);
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public ListIterator<E> listIterator(int i) {
        gw8.checkPositionIndex$runtime_release(i, size());
        return new oe1(this.b, i, size());
    }

    @Override // defpackage.qac
    @dza
    public qac<E> removeAt(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        if (size() == 1) {
            return e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.b, size() - 1);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        q70.copyInto(this.b, objArrCopyOf, i, i + 1, size());
        return new k5f(objArrCopyOf);
    }

    @Override // defpackage.l2, java.util.List, defpackage.qac
    @dza
    public qac<E> set(int i, E e2) {
        gw8.checkElementIndex$runtime_release(i, size());
        Object[] objArr = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = e2;
        return new k5f(objArrCopyOf);
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c, defpackage.mbc
    @dza
    public qac<E> add(E e2) {
        if (size() >= 32) {
            return new nbc(this.b, m9h.presizedBufferWith(e2), size() + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.b, size() + 1);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size()] = e2;
        return new k5f(objArrCopyOf);
    }

    @Override // defpackage.a4, java.util.Collection, java.util.List, defpackage.p9c
    @dza
    public qac<E> addAll(@dza Collection<? extends E> collection) {
        if (size() + collection.size() > 32) {
            qac.a<E> aVarBuilder = builder();
            aVarBuilder.addAll(collection);
            return aVarBuilder.build();
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.b, size() + collection.size());
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int size = size();
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[size] = it.next();
            size++;
        }
        return new k5f(objArrCopyOf);
    }

    @Override // defpackage.p9c
    @dza
    public qac.a<E> builder() {
        return new obc(this, null, this.b, 0);
    }

    @Override // defpackage.p9c
    @dza
    public qac<E> removeAll(@dza gm6<? super E, Boolean> gm6Var) {
        Object[] objArrCopyOf = this.b;
        int size = size();
        int size2 = size();
        boolean z = false;
        for (int i = 0; i < size2; i++) {
            Object obj = this.b[i];
            if (gm6Var.invoke(obj).booleanValue()) {
                if (!z) {
                    Object[] objArr = this.b;
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
                    z = true;
                    size = i;
                }
            } else if (z) {
                objArrCopyOf[size] = obj;
                size++;
            }
        }
        if (size == size()) {
            return this;
        }
        return size == 0 ? e : new k5f(q70.copyOfRange(objArrCopyOf, 0, size));
    }

    @Override // java.util.List, defpackage.qac
    @dza
    public qac<E> add(int i, E e2) {
        gw8.checkPositionIndex$runtime_release(i, size());
        if (i == size()) {
            return add((Object) e2);
        }
        if (size() < 32) {
            Object[] objArrBufferOfSize = bufferOfSize(size() + 1);
            q70.copyInto$default(this.b, objArrBufferOfSize, 0, 0, i, 6, (Object) null);
            q70.copyInto(this.b, objArrBufferOfSize, i + 1, i, size());
            objArrBufferOfSize[i] = e2;
            return new k5f(objArrBufferOfSize);
        }
        Object[] objArr = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        q70.copyInto(this.b, objArrCopyOf, i + 1, i, size() - 1);
        objArrCopyOf[i] = e2;
        return new nbc(objArrCopyOf, m9h.presizedBufferWith(this.b[31]), size() + 1, 0);
    }

    @Override // defpackage.a4, java.util.List, defpackage.qac
    @dza
    public qac<E> addAll(int i, @dza Collection<? extends E> collection) {
        gw8.checkPositionIndex$runtime_release(i, size());
        if (size() + collection.size() <= 32) {
            Object[] objArrBufferOfSize = bufferOfSize(size() + collection.size());
            q70.copyInto$default(this.b, objArrBufferOfSize, 0, 0, i, 6, (Object) null);
            q70.copyInto(this.b, objArrBufferOfSize, collection.size() + i, i, size());
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                objArrBufferOfSize[i] = it.next();
                i++;
            }
            return new k5f(objArrBufferOfSize);
        }
        qac.a<E> aVarBuilder = builder();
        aVarBuilder.addAll(i, collection);
        return aVarBuilder.build();
    }
}
