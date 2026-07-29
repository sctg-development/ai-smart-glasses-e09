package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPersistentVectorBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,992:1\n33#2,7:993\n33#2,7:1000\n33#2,7:1008\n33#2,7:1016\n33#2,7:1023\n1#3:1007\n26#4:1015\n*S KotlinDebug\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n*L\n242#1:993,7\n243#1:1000,7\n480#1:1008,7\n746#1:1016,7\n769#1:1023,7\n623#1:1015\n*E\n"})
public final class obc<E> extends i3<E> implements qac.a<E> {
    public static final int F = 8;
    public int C;

    @dza
    public qac<? extends E> a;

    @k1b
    public Object[] b;

    @dza
    public Object[] c;
    public int d;

    @dza
    public aoa e = new aoa();

    @k1b
    public Object[] f;

    @dza
    public Object[] m;

    public static final class a extends ah8 implements gm6<E, Boolean> {
        public final /* synthetic */ Collection<E> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Collection<? extends E> collection) {
            super(1);
            this.a = collection;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(E e) {
            return Boolean.valueOf(this.a.contains(e));
        }
    }

    public obc(@dza qac<? extends E> qacVar, @k1b Object[] objArr, @dza Object[] objArr2, int i) {
        this.a = qacVar;
        this.b = objArr;
        this.c = objArr2;
        this.d = i;
        this.f = this.b;
        this.m = this.c;
        this.C = this.a.size();
    }

    private final Object[] bufferFor(int i) {
        if (rootSize() <= i) {
            return this.m;
        }
        Object[] objArr = this.f;
        t08.checkNotNull(objArr);
        for (int i2 = this.d; i2 > 0; i2 -= 5) {
            Object[] objArr2 = objArr[m9h.indexSegment(i, i2)];
            t08.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] copyToBuffer(Object[] objArr, int i, Iterator<? extends Object> it) {
        while (i < 32 && it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    private final Object[] insertIntoRoot(Object[] objArr, int i, int i2, Object obj, n3b n3bVar) {
        Object obj2;
        int iIndexSegment = m9h.indexSegment(i2, i);
        if (i == 0) {
            n3bVar.setValue(objArr[31]);
            Object[] objArrCopyInto = q70.copyInto(objArr, makeMutable(objArr), iIndexSegment + 1, iIndexSegment, 31);
            objArrCopyInto[iIndexSegment] = obj;
            return objArrCopyInto;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        int i3 = i - 5;
        Object obj3 = objArrMakeMutable[iIndexSegment];
        t08.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrMakeMutable[iIndexSegment] = insertIntoRoot((Object[]) obj3, i3, i2, obj, n3bVar);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || (obj2 = objArrMakeMutable[iIndexSegment]) == null) {
                break;
            }
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrMakeMutable[iIndexSegment] = insertIntoRoot((Object[]) obj2, i3, 0, n3bVar.getValue(), n3bVar);
        }
        return objArrMakeMutable;
    }

    private final void insertIntoTail(Object[] objArr, int i, E e) {
        int iTailSize = tailSize();
        Object[] objArrMakeMutable = makeMutable(this.m);
        if (iTailSize < 32) {
            q70.copyInto(this.m, objArrMakeMutable, i + 1, i, iTailSize);
            objArrMakeMutable[i] = e;
            this.f = objArr;
            this.m = objArrMakeMutable;
            this.C = size() + 1;
            return;
        }
        Object[] objArr2 = this.m;
        Object obj = objArr2[31];
        q70.copyInto(objArr2, objArrMakeMutable, i + 1, i, 31);
        objArrMakeMutable[i] = e;
        pushFilledTail(objArr, objArrMakeMutable, mutableBufferWith(obj));
    }

    private final boolean isMutable(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.e;
    }

    private final ListIterator<Object[]> leafBufferIterator(int i) {
        Object[] objArr = this.f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iRootSize = rootSize() >> 5;
        gw8.checkPositionIndex$runtime_release(i, iRootSize);
        int i2 = this.d;
        return i2 == 0 ? new lze(objArr, i) : new wrg(objArr, i, iRootSize, i2 / 5);
    }

    private final Object[] makeMutable(Object[] objArr) {
        if (objArr == null) {
            return mutableBuffer();
        }
        return isMutable(objArr) ? objArr : q70.copyInto$default(objArr, mutableBuffer(), 0, 0, y6d.coerceAtMost(objArr.length, 32), 6, (Object) null);
    }

    private final Object[] makeMutableShiftingRight(Object[] objArr, int i) {
        return isMutable(objArr) ? q70.copyInto(objArr, objArr, i, 0, 32 - i) : q70.copyInto(objArr, mutableBuffer(), i, 0, 32 - i);
    }

    private final Object[] mutableBuffer() {
        Object[] objArr = new Object[33];
        objArr[32] = this.e;
        return objArr;
    }

    private final Object[] mutableBufferWith(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.e;
        return objArr;
    }

    private final Object[] nullifyAfter(Object[] objArr, int i, int i2) {
        if (!(i2 >= 0)) {
            gqc.throwIllegalArgumentException("shift should be positive");
        }
        if (i2 == 0) {
            return objArr;
        }
        int iIndexSegment = m9h.indexSegment(i, i2);
        Object obj = objArr[iIndexSegment];
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objNullifyAfter = nullifyAfter((Object[]) obj, i, i2 - 5);
        if (iIndexSegment < 31) {
            int i3 = iIndexSegment + 1;
            if (objArr[i3] != null) {
                if (isMutable(objArr)) {
                    q70.fill(objArr, (Object) null, i3, 32);
                }
                objArr = q70.copyInto(objArr, mutableBuffer(), 0, 0, i3);
            }
        }
        if (objNullifyAfter == objArr[iIndexSegment]) {
            return objArr;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[iIndexSegment] = objNullifyAfter;
        return objArrMakeMutable;
    }

    private final Object[] pullLastBuffer(Object[] objArr, int i, int i2, n3b n3bVar) {
        Object[] objArrPullLastBuffer;
        int iIndexSegment = m9h.indexSegment(i2 - 1, i);
        if (i == 5) {
            n3bVar.setValue(objArr[iIndexSegment]);
            objArrPullLastBuffer = null;
        } else {
            Object obj = objArr[iIndexSegment];
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrPullLastBuffer = pullLastBuffer((Object[]) obj, i - 5, i2, n3bVar);
        }
        if (objArrPullLastBuffer == null && iIndexSegment == 0) {
            return null;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[iIndexSegment] = objArrPullLastBuffer;
        return objArrMakeMutable;
    }

    private final void pullLastBufferFromRoot(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            this.f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.m = objArr;
            this.C = i;
            this.d = i2;
            return;
        }
        n3b n3bVar = new n3b(null);
        t08.checkNotNull(objArr);
        Object[] objArrPullLastBuffer = pullLastBuffer(objArr, i2, i, n3bVar);
        t08.checkNotNull(objArrPullLastBuffer);
        Object value = n3bVar.getValue();
        t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.m = (Object[]) value;
        this.C = i;
        if (objArrPullLastBuffer[1] == null) {
            this.f = (Object[]) objArrPullLastBuffer[0];
            this.d = i2 - 5;
        } else {
            this.f = objArrPullLastBuffer;
            this.d = i2;
        }
    }

    private final Object[] pushBuffers(Object[] objArr, int i, int i2, Iterator<Object[]> it) {
        if (!it.hasNext()) {
            gqc.throwIllegalArgumentException("invalid buffersIterator");
        }
        if (!(i2 >= 0)) {
            gqc.throwIllegalArgumentException("negative shift");
        }
        if (i2 == 0) {
            return it.next();
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        int iIndexSegment = m9h.indexSegment(i, i2);
        int i3 = i2 - 5;
        objArrMakeMutable[iIndexSegment] = pushBuffers((Object[]) objArrMakeMutable[iIndexSegment], i, i3, it);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || !it.hasNext()) {
                break;
            }
            objArrMakeMutable[iIndexSegment] = pushBuffers((Object[]) objArrMakeMutable[iIndexSegment], 0, i3, it);
        }
        return objArrMakeMutable;
    }

    private final Object[] pushBuffersIncreasingHeightIfNeeded(Object[] objArr, int i, Object[][] objArr2) {
        Iterator<Object[]> it = h60.iterator(objArr2);
        int i2 = i >> 5;
        int i3 = this.d;
        Object[] objArrPushBuffers = i2 < (1 << i3) ? pushBuffers(objArr, i, i3, it) : makeMutable(objArr);
        while (it.hasNext()) {
            this.d += 5;
            objArrPushBuffers = mutableBufferWith(objArrPushBuffers);
            int i4 = this.d;
            pushBuffers(objArrPushBuffers, 1 << i4, i4, it);
        }
        return objArrPushBuffers;
    }

    private final void pushFilledTail(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.d;
        if (size > (1 << i)) {
            this.f = pushTail(mutableBufferWith(objArr), objArr2, this.d + 5);
            this.m = objArr3;
            this.d += 5;
            this.C = size() + 1;
            return;
        }
        if (objArr == null) {
            this.f = objArr2;
            this.m = objArr3;
            this.C = size() + 1;
        } else {
            this.f = pushTail(objArr, objArr2, i);
            this.m = objArr3;
            this.C = size() + 1;
        }
    }

    private final Object[] pushTail(Object[] objArr, Object[] objArr2, int i) {
        int iIndexSegment = m9h.indexSegment(size() - 1, i);
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i == 5) {
            objArrMakeMutable[iIndexSegment] = objArr2;
        } else {
            objArrMakeMutable[iIndexSegment] = pushTail((Object[]) objArrMakeMutable[iIndexSegment], objArr2, i - 5);
        }
        return objArrMakeMutable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int recyclableRemoveAll(gm6<? super E, Boolean> gm6Var, Object[] objArr, int i, int i2, n3b n3bVar, List<Object[]> list, List<Object[]> list2) {
        if (isMutable(objArr)) {
            list.add(objArr);
        }
        Object value = n3bVar.getValue();
        t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) value;
        Object[] objArrRemove = objArr2;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (!gm6Var.invoke(obj).booleanValue()) {
                if (i2 == 32) {
                    objArrRemove = !list.isEmpty() ? list.remove(list.size() - 1) : mutableBuffer();
                    i2 = 0;
                }
                objArrRemove[i2] = obj;
                i2++;
            }
        }
        n3bVar.setValue(objArrRemove);
        if (objArr2 != n3bVar.getValue()) {
            list2.add(objArr2);
        }
        return i2;
    }

    private final int removeAllFromTail(gm6<? super E, Boolean> gm6Var, int i, n3b n3bVar) {
        int iRemoveAll = removeAll(gm6Var, this.m, i, n3bVar);
        if (iRemoveAll == i) {
            ic2.m2282assert(n3bVar.getValue() == this.m);
            return i;
        }
        Object value = n3bVar.getValue();
        t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        q70.fill(objArr, (Object) null, iRemoveAll, i);
        this.m = objArr;
        this.C = size() - (i - iRemoveAll);
        return iRemoveAll;
    }

    private final Object[] removeFromRootAt(Object[] objArr, int i, int i2, n3b n3bVar) {
        int iIndexSegment = m9h.indexSegment(i2, i);
        if (i == 0) {
            Object obj = objArr[iIndexSegment];
            Object[] objArrCopyInto = q70.copyInto(objArr, makeMutable(objArr), iIndexSegment, iIndexSegment + 1, 32);
            objArrCopyInto[31] = n3bVar.getValue();
            n3bVar.setValue(obj);
            return objArrCopyInto;
        }
        int iIndexSegment2 = objArr[31] == null ? m9h.indexSegment(rootSize() - 1, i) : 31;
        Object[] objArrMakeMutable = makeMutable(objArr);
        int i3 = i - 5;
        int i4 = iIndexSegment + 1;
        if (i4 <= iIndexSegment2) {
            while (true) {
                Object obj2 = objArrMakeMutable[iIndexSegment2];
                t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrMakeMutable[iIndexSegment2] = removeFromRootAt((Object[]) obj2, i3, 0, n3bVar);
                if (iIndexSegment2 == i4) {
                    break;
                }
                iIndexSegment2--;
            }
        }
        Object obj3 = objArrMakeMutable[iIndexSegment];
        t08.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrMakeMutable[iIndexSegment] = removeFromRootAt((Object[]) obj3, i3, i2, n3bVar);
        return objArrMakeMutable;
    }

    private final Object removeFromTailAt(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        ic2.m2282assert(i3 < size);
        if (size == 1) {
            Object obj = this.m[0];
            pullLastBufferFromRoot(objArr, i, i2);
            return obj;
        }
        Object[] objArr2 = this.m;
        Object obj2 = objArr2[i3];
        Object[] objArrCopyInto = q70.copyInto(objArr2, makeMutable(objArr2), i3, i3 + 1, size);
        objArrCopyInto[size - 1] = null;
        this.f = objArr;
        this.m = objArrCopyInto;
        this.C = (i + size) - 1;
        this.d = i2;
        return obj2;
    }

    private final Object[] retainFirst(Object[] objArr, int i) {
        if (!((i & 31) == 0)) {
            gqc.throwIllegalArgumentException("invalid size");
        }
        if (i == 0) {
            this.d = 0;
            return null;
        }
        int i2 = i - 1;
        while (true) {
            int i3 = this.d;
            if ((i2 >> i3) != 0) {
                return nullifyAfter(objArr, i2, i3);
            }
            this.d = i3 - 5;
            Object[] objArr2 = objArr[0];
            t08.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    private final int rootSize() {
        if (size() <= 32) {
            return 0;
        }
        return m9h.rootSize(size());
    }

    private final Object[] setInRoot(Object[] objArr, int i, int i2, E e, n3b n3bVar) {
        int iIndexSegment = m9h.indexSegment(i2, i);
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i != 0) {
            Object obj = objArrMakeMutable[iIndexSegment];
            t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrMakeMutable[iIndexSegment] = setInRoot((Object[]) obj, i - 5, i2, e, n3bVar);
            return objArrMakeMutable;
        }
        if (objArrMakeMutable != objArr) {
            ((AbstractList) this).modCount++;
        }
        n3bVar.setValue(objArrMakeMutable[iIndexSegment]);
        objArrMakeMutable[iIndexSegment] = e;
        return objArrMakeMutable;
    }

    private final Object[] shiftLeafBuffers(int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator<Object[]> listIteratorLeafBufferIterator = leafBufferIterator(rootSize() >> 5);
        while (listIteratorLeafBufferIterator.previousIndex() != i) {
            Object[] objArrPrevious = listIteratorLeafBufferIterator.previous();
            q70.copyInto(objArrPrevious, objArr2, 0, 32 - i2, 32);
            objArr2 = makeMutableShiftingRight(objArrPrevious, i2);
            i3--;
            objArr[i3] = objArr2;
        }
        return listIteratorLeafBufferIterator.previous();
    }

    private final void splitToBuffers(Collection<? extends E> collection, int i, Object[] objArr, int i2, Object[][] objArr2, int i3, Object[] objArr3) {
        Object[] objArrMutableBuffer;
        if (!(i3 >= 1)) {
            gqc.throwIllegalArgumentException("requires at least one nullBuffer");
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArr2[0] = objArrMakeMutable;
        int i4 = i & 31;
        int size = ((i + collection.size()) - 1) & 31;
        int i5 = (i2 - i4) + size;
        if (i5 < 32) {
            q70.copyInto(objArrMakeMutable, objArr3, size + 1, i4, i2);
        } else {
            int i6 = i5 - 31;
            if (i3 == 1) {
                objArrMutableBuffer = objArrMakeMutable;
            } else {
                objArrMutableBuffer = mutableBuffer();
                i3--;
                objArr2[i3] = objArrMutableBuffer;
            }
            int i7 = i2 - i6;
            q70.copyInto(objArrMakeMutable, objArr3, 0, i7, i2);
            q70.copyInto(objArrMakeMutable, objArrMutableBuffer, size + 1, i4, i7);
            objArr3 = objArrMutableBuffer;
        }
        Iterator<? extends E> it = collection.iterator();
        copyToBuffer(objArrMakeMutable, i4, it);
        for (int i8 = 1; i8 < i3; i8++) {
            objArr2[i8] = copyToBuffer(mutableBuffer(), 0, it);
        }
        copyToBuffer(objArr3, 0, it);
    }

    private final int tailSize(int i) {
        return i <= 32 ? i : i - m9h.rootSize(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        if (iTailSize < 32) {
            Object[] objArrMakeMutable = makeMutable(this.m);
            objArrMakeMutable[iTailSize] = e;
            this.m = objArrMakeMutable;
            this.C = size() + 1;
        } else {
            pushFilledTail(this.f, this.m, mutableBufferWith(e));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(@dza Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iTailSize >= collection.size()) {
            this.m = copyToBuffer(makeMutable(this.m), iTailSize, it);
            this.C = size() + collection.size();
        } else {
            int size = ((collection.size() + iTailSize) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = copyToBuffer(makeMutable(this.m), iTailSize, it);
            for (int i = 1; i < size; i++) {
                objArr[i] = copyToBuffer(mutableBuffer(), 0, it);
            }
            this.f = pushBuffersIncreasingHeightIfNeeded(this.f, rootSize(), objArr);
            this.m = copyToBuffer(mutableBuffer(), 0, it);
            this.C = size() + collection.size();
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        return (E) bufferFor(i)[i & 31];
    }

    public final int getModCount$runtime_release() {
        return ((AbstractList) this).modCount;
    }

    @k1b
    public final Object[] getRoot$runtime_release() {
        return this.f;
    }

    public final int getRootShift$runtime_release() {
        return this.d;
    }

    @Override // defpackage.i3
    public int getSize() {
        return this.C;
    }

    @dza
    public final Object[] getTail$runtime_release() {
        return this.m;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        return removeAllWithPredicate(new a(collection));
    }

    public final boolean removeAllWithPredicate(@dza gm6<? super E, Boolean> gm6Var) {
        boolean zRemoveAll = removeAll(gm6Var);
        if (zRemoveAll) {
            ((AbstractList) this).modCount++;
        }
        return zRemoveAll;
    }

    @Override // defpackage.i3
    public E removeAt(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            return (E) removeFromTailAt(this.f, iRootSize, this.d, i - iRootSize);
        }
        n3b n3bVar = new n3b(this.m[0]);
        Object[] objArr = this.f;
        t08.checkNotNull(objArr);
        removeFromTailAt(removeFromRootAt(objArr, this.d, i, n3bVar), iRootSize, this.d, 0);
        return (E) n3bVar.getValue();
    }

    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        gw8.checkElementIndex$runtime_release(i, size());
        if (rootSize() > i) {
            n3b n3bVar = new n3b(null);
            Object[] objArr = this.f;
            t08.checkNotNull(objArr);
            this.f = setInRoot(objArr, this.d, i, e, n3bVar);
            return (E) n3bVar.getValue();
        }
        Object[] objArrMakeMutable = makeMutable(this.m);
        if (objArrMakeMutable != this.m) {
            ((AbstractList) this).modCount++;
        }
        int i2 = i & 31;
        E e2 = (E) objArrMakeMutable[i2];
        objArrMakeMutable[i2] = e;
        this.m = objArrMakeMutable;
        return e2;
    }

    public final void setRootShift$runtime_release(int i) {
        this.d = i;
    }

    private final boolean removeAll(gm6<? super E, Boolean> gm6Var) {
        Object[] objArrPushBuffers;
        int iTailSize = tailSize();
        n3b n3bVar = new n3b(null);
        if (this.f == null) {
            return removeAllFromTail(gm6Var, iTailSize, n3bVar) != iTailSize;
        }
        ListIterator<Object[]> listIteratorLeafBufferIterator = leafBufferIterator(0);
        int iRemoveAll = 32;
        while (iRemoveAll == 32 && listIteratorLeafBufferIterator.hasNext()) {
            iRemoveAll = removeAll(gm6Var, listIteratorLeafBufferIterator.next(), 32, n3bVar);
        }
        if (iRemoveAll == 32) {
            ic2.m2282assert(!listIteratorLeafBufferIterator.hasNext());
            int iRemoveAllFromTail = removeAllFromTail(gm6Var, iTailSize, n3bVar);
            if (iRemoveAllFromTail == 0) {
                pullLastBufferFromRoot(this.f, size(), this.d);
            }
            return iRemoveAllFromTail != iTailSize;
        }
        int iPreviousIndex = listIteratorLeafBufferIterator.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iRecyclableRemoveAll = iRemoveAll;
        while (listIteratorLeafBufferIterator.hasNext()) {
            iRecyclableRemoveAll = recyclableRemoveAll(gm6Var, listIteratorLeafBufferIterator.next(), 32, iRecyclableRemoveAll, n3bVar, arrayList2, arrayList);
            iPreviousIndex = iPreviousIndex;
        }
        int i = iPreviousIndex;
        int iRecyclableRemoveAll2 = recyclableRemoveAll(gm6Var, this.m, iTailSize, iRecyclableRemoveAll, n3bVar, arrayList2, arrayList);
        Object value = n3bVar.getValue();
        t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        q70.fill(objArr, (Object) null, iRecyclableRemoveAll2, 32);
        if (arrayList.isEmpty()) {
            objArrPushBuffers = this.f;
            t08.checkNotNull(objArrPushBuffers);
        } else {
            objArrPushBuffers = pushBuffers(this.f, i, this.d, arrayList.iterator());
        }
        int size = i + (arrayList.size() << 5);
        this.f = retainFirst(objArrPushBuffers, size);
        this.m = objArr;
        this.C = size + iRecyclableRemoveAll2;
        return true;
    }

    private final int tailSize() {
        return tailSize(size());
    }

    @Override // p9c.a
    @dza
    public qac<E> build() {
        nbc nbcVar;
        if (this.f == this.b && this.m == this.c) {
            nbcVar = this.a;
        } else {
            this.e = new aoa();
            Object[] objArr = this.f;
            this.b = objArr;
            Object[] objArr2 = this.m;
            this.c = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.f;
                t08.checkNotNull(objArr3);
                nbcVar = new nbc(objArr3, this.m, size(), this.d);
            } else if (objArr2.length == 0) {
                nbcVar = m9h.persistentVectorOf();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.m, size());
                t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                nbcVar = new k5f(objArrCopyOf);
            }
        }
        this.a = nbcVar;
        return (qac<E>) nbcVar;
    }

    @Override // java.util.AbstractList, java.util.List
    @dza
    public ListIterator<E> listIterator(int i) {
        gw8.checkPositionIndex$runtime_release(i, size());
        return new qbc(this, i);
    }

    private final void insertIntoRoot(Collection<? extends E> collection, int i, int i2, Object[][] objArr, int i3, Object[] objArr2) {
        if (this.f != null) {
            int i4 = i >> 5;
            Object[] objArrShiftLeafBuffers = shiftLeafBuffers(i4, i2, objArr, i3, objArr2);
            int iRootSize = i3 - (((rootSize() >> 5) - 1) - i4);
            if (iRootSize < i3) {
                objArr2 = objArr[iRootSize];
                t08.checkNotNull(objArr2);
            }
            splitToBuffers(collection, i, objArrShiftLeafBuffers, 32, objArr, iRootSize, objArr2);
            return;
        }
        throw new IllegalStateException("root is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i3, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        gw8.checkPositionIndex$runtime_release(i, size());
        if (i == size()) {
            add(e);
            return;
        }
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            insertIntoTail(this.f, i - iRootSize, e);
            return;
        }
        n3b n3bVar = new n3b(null);
        Object[] objArr = this.f;
        t08.checkNotNull(objArr);
        insertIntoTail(insertIntoRoot(objArr, this.d, i, e, n3bVar), 0, n3bVar.getValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i, @dza Collection<? extends E> collection) {
        Object[] objArrCopyInto;
        gw8.checkPositionIndex$runtime_release(i, size());
        if (i == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i2 = (i >> 5) << 5;
        int size = (((size() - i2) + collection.size()) - 1) / 32;
        if (size == 0) {
            ic2.m2282assert(i >= rootSize());
            int i3 = i & 31;
            int size2 = ((i + collection.size()) - 1) & 31;
            Object[] objArr = this.m;
            Object[] objArrCopyInto2 = q70.copyInto(objArr, makeMutable(objArr), size2 + 1, i3, tailSize());
            copyToBuffer(objArrCopyInto2, i3, collection.iterator());
            this.m = objArrCopyInto2;
            this.C = size() + collection.size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iTailSize = tailSize();
        int iTailSize2 = tailSize(size() + collection.size());
        if (i >= rootSize()) {
            objArrCopyInto = mutableBuffer();
            splitToBuffers(collection, i, this.m, iTailSize, objArr2, size, objArrCopyInto);
        } else if (iTailSize2 > iTailSize) {
            int i4 = iTailSize2 - iTailSize;
            objArrCopyInto = makeMutableShiftingRight(this.m, i4);
            insertIntoRoot(collection, i, i4, objArr2, size, objArrCopyInto);
        } else {
            int i5 = iTailSize - iTailSize2;
            objArrCopyInto = q70.copyInto(this.m, mutableBuffer(), 0, i5, iTailSize);
            int i6 = 32 - i5;
            Object[] objArrMakeMutableShiftingRight = makeMutableShiftingRight(this.m, i6);
            int i7 = size - 1;
            objArr2[i7] = objArrMakeMutableShiftingRight;
            insertIntoRoot(collection, i, i6, objArr2, i7, objArrMakeMutableShiftingRight);
        }
        this.f = pushBuffersIncreasingHeightIfNeeded(this.f, i2, objArr2);
        this.m = objArrCopyInto;
        this.C = size() + collection.size();
        return true;
    }

    private final int removeAll(gm6<? super E, Boolean> gm6Var, Object[] objArr, int i, n3b n3bVar) {
        Object[] objArrMakeMutable = objArr;
        int i2 = i;
        boolean z = false;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (gm6Var.invoke(obj).booleanValue()) {
                if (!z) {
                    objArrMakeMutable = makeMutable(objArr);
                    z = true;
                    i2 = i3;
                }
            } else if (z) {
                objArrMakeMutable[i2] = obj;
                i2++;
            }
        }
        n3bVar.setValue(objArrMakeMutable);
        return i2;
    }
}
