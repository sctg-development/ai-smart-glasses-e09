package defpackage;

import java.util.Arrays;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPersistentVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,328:1\n33#2,7:329\n1#3:336\n*S KotlinDebug\n*F\n+ 1 PersistentVector.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVector\n*L\n30#1:329,7\n*E\n"})
public final class nbc<E> extends a4<E> implements qac<E> {
    public static final int f = 8;

    @dza
    public final Object[] b;

    @dza
    public final Object[] c;
    public final int d;
    public final int e;

    public nbc(@dza Object[] objArr, @dza Object[] objArr2, int i, int i2) {
        this.b = objArr;
        this.c = objArr2;
        this.d = i;
        this.e = i2;
        if (!(size() > 32)) {
            gqc.throwIllegalArgumentException("Trie-based persistent vector should have at least 33 elements, got " + size());
        }
        ic2.m2282assert(size() - m9h.rootSize(size()) <= y6d.coerceAtMost(objArr2.length, 32));
    }

    private final Object[] bufferFor(int i) {
        if (rootSize() <= i) {
            return this.c;
        }
        Object[] objArr = this.b;
        for (int i2 = this.e; i2 > 0; i2 -= 5) {
            Object[] objArr2 = objArr[m9h.indexSegment(i, i2)];
            t08.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] insertIntoRoot(Object[] objArr, int i, int i2, Object obj, n3b n3bVar) {
        Object[] objArrCopyOf;
        int iIndexSegment = m9h.indexSegment(i2, i);
        if (i == 0) {
            if (iIndexSegment == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            q70.copyInto(objArr, objArrCopyOf, iIndexSegment + 1, iIndexSegment, 31);
            n3bVar.setValue(objArr[31]);
            objArrCopyOf[iIndexSegment] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = i - 5;
        Object obj2 = objArr[iIndexSegment];
        String str = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>";
        t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iIndexSegment] = insertIntoRoot((Object[]) obj2, i3, i2, obj, n3bVar);
        int i4 = iIndexSegment + 1;
        while (i4 < 32 && objArrCopyOf2[i4] != null) {
            Object obj3 = objArr[i4];
            t08.checkNotNull(obj3, str);
            Object[] objArr2 = objArrCopyOf2;
            objArr2[i4] = insertIntoRoot((Object[]) obj3, i3, 0, n3bVar.getValue(), n3bVar);
            i4++;
            objArrCopyOf2 = objArr2;
            str = str;
        }
        return objArrCopyOf2;
    }

    private final nbc<E> insertIntoTail(Object[] objArr, int i, Object obj) {
        int size = size() - rootSize();
        Object[] objArrCopyOf = Arrays.copyOf(this.c, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (size < 32) {
            q70.copyInto(this.c, objArrCopyOf, i + 1, i, size);
            objArrCopyOf[i] = obj;
            return new nbc<>(objArr, objArrCopyOf, size() + 1, this.e);
        }
        Object[] objArr2 = this.c;
        Object obj2 = objArr2[31];
        q70.copyInto(objArr2, objArrCopyOf, i + 1, i, size - 1);
        objArrCopyOf[i] = obj;
        return pushFilledTail(objArr, objArrCopyOf, m9h.presizedBufferWith(obj2));
    }

    private final Object[] pullLastBuffer(Object[] objArr, int i, int i2, n3b n3bVar) {
        Object[] objArrPullLastBuffer;
        int iIndexSegment = m9h.indexSegment(i2, i);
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
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iIndexSegment] = objArrPullLastBuffer;
        return objArrCopyOf;
    }

    private final qac<E> pullLastBufferFromRoot(Object[] objArr, int i, int i2) {
        if (i2 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                t08.checkNotNullExpressionValue(objArr, "copyOf(this, newSize)");
            }
            return new k5f(objArr);
        }
        n3b n3bVar = new n3b(null);
        Object[] objArrPullLastBuffer = pullLastBuffer(objArr, i2, i - 1, n3bVar);
        t08.checkNotNull(objArrPullLastBuffer);
        Object value = n3bVar.getValue();
        t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) value;
        if (objArrPullLastBuffer[1] != null) {
            return new nbc(objArrPullLastBuffer, objArr2, i, i2);
        }
        Object obj = objArrPullLastBuffer[0];
        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new nbc((Object[]) obj, objArr2, i, i2 - 5);
    }

    private final nbc<E> pushFilledTail(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i = this.e;
        if (size <= (1 << i)) {
            return new nbc<>(pushTail(objArr, i, objArr2), objArr3, size() + 1, this.e);
        }
        Object[] objArrPresizedBufferWith = m9h.presizedBufferWith(objArr);
        int i2 = this.e + 5;
        return new nbc<>(pushTail(objArrPresizedBufferWith, i2, objArr2), objArr3, size() + 1, i2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    private final Object[] pushTail(Object[] objArr, int i, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iIndexSegment = m9h.indexSegment(size() - 1, i);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            if (objArrCopyOf == null) {
                objArrCopyOf = new Object[32];
            }
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i == 5) {
            objArrCopyOf[iIndexSegment] = objArr2;
        } else {
            objArrCopyOf[iIndexSegment] = pushTail((Object[]) objArrCopyOf[iIndexSegment], i - 5, objArr2);
        }
        return objArrCopyOf;
    }

    private final Object[] removeFromRootAt(Object[] objArr, int i, int i2, n3b n3bVar) {
        Object[] objArrCopyOf;
        int iIndexSegment = m9h.indexSegment(i2, i);
        if (i == 0) {
            if (iIndexSegment == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            }
            q70.copyInto(objArr, objArrCopyOf, iIndexSegment, iIndexSegment + 1, 32);
            objArrCopyOf[31] = n3bVar.getValue();
            n3bVar.setValue(objArr[iIndexSegment]);
            return objArrCopyOf;
        }
        int iIndexSegment2 = objArr[31] == null ? m9h.indexSegment(rootSize() - 1, i) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        int i3 = i - 5;
        int i4 = iIndexSegment + 1;
        if (i4 <= iIndexSegment2) {
            while (true) {
                Object obj = objArrCopyOf2[iIndexSegment2];
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iIndexSegment2] = removeFromRootAt((Object[]) obj, i3, 0, n3bVar);
                if (iIndexSegment2 == i4) {
                    break;
                }
                iIndexSegment2--;
            }
        }
        Object obj2 = objArrCopyOf2[iIndexSegment];
        t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iIndexSegment] = removeFromRootAt((Object[]) obj2, i3, i2, n3bVar);
        return objArrCopyOf2;
    }

    private final qac<E> removeFromTailAt(Object[] objArr, int i, int i2, int i3) {
        int size = size() - i;
        ic2.m2282assert(i3 < size);
        if (size == 1) {
            return pullLastBufferFromRoot(objArr, i, i2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.c, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int i4 = size - 1;
        if (i3 < i4) {
            q70.copyInto(this.c, objArrCopyOf, i3, i3 + 1, size);
        }
        objArrCopyOf[i4] = null;
        return new nbc(objArr, objArrCopyOf, (i + size) - 1, i2);
    }

    private final int rootSize() {
        return m9h.rootSize(size());
    }

    private final Object[] setInRoot(Object[] objArr, int i, int i2, Object obj) {
        int iIndexSegment = m9h.indexSegment(i2, i);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        if (i == 0) {
            objArrCopyOf[iIndexSegment] = obj;
        } else {
            Object obj2 = objArrCopyOf[iIndexSegment];
            t08.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iIndexSegment] = setInRoot((Object[]) obj2, i - 5, i2, obj);
        }
        return objArrCopyOf;
    }

    @Override // defpackage.l2, java.util.List
    public E get(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        return (E) bufferFor(i)[i & 31];
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.d;
    }

    @Override // defpackage.l2, java.util.List
    @dza
    public ListIterator<E> listIterator(int i) {
        gw8.checkPositionIndex$runtime_release(i, size());
        return new pbc(this.b, this.c, i, size(), (this.e / 5) + 1);
    }

    @Override // defpackage.qac
    @dza
    public qac<E> removeAt(int i) {
        gw8.checkElementIndex$runtime_release(i, size());
        int iRootSize = rootSize();
        return i >= iRootSize ? removeFromTailAt(this.b, iRootSize, this.e, i - iRootSize) : removeFromTailAt(removeFromRootAt(this.b, this.e, i, new n3b(this.c[0])), iRootSize, this.e, 0);
    }

    @Override // defpackage.l2, java.util.List, defpackage.qac
    @dza
    public qac<E> set(int i, E e) {
        gw8.checkElementIndex$runtime_release(i, size());
        if (rootSize() > i) {
            return new nbc(setInRoot(this.b, this.e, i, e), this.c, size(), this.e);
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.c, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i & 31] = e;
        return new nbc(this.b, objArrCopyOf, size(), this.e);
    }

    @Override // java.util.Collection, java.util.List, defpackage.p9c, defpackage.mbc
    @dza
    public qac<E> add(E e) {
        int size = size() - rootSize();
        if (size >= 32) {
            return pushFilledTail(this.b, this.c, m9h.presizedBufferWith(e));
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.c, 32);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[size] = e;
        return new nbc(this.b, objArrCopyOf, size() + 1, this.e);
    }

    @Override // defpackage.p9c
    @dza
    public qac<E> removeAll(@dza gm6<? super E, Boolean> gm6Var) {
        obc<E> obcVarBuilder = builder();
        obcVarBuilder.removeAllWithPredicate(gm6Var);
        return obcVarBuilder.build();
    }

    @Override // defpackage.qac, defpackage.p9c
    @dza
    public obc<E> builder() {
        return new obc<>(this, this.b, this.c, this.e);
    }

    @Override // java.util.List, defpackage.qac
    @dza
    public qac<E> add(int i, E e) {
        gw8.checkPositionIndex$runtime_release(i, size());
        if (i == size()) {
            return add((Object) e);
        }
        int iRootSize = rootSize();
        if (i >= iRootSize) {
            return insertIntoTail(this.b, i - iRootSize, e);
        }
        n3b n3bVar = new n3b(null);
        return insertIntoTail(insertIntoRoot(this.b, this.e, i, e, n3bVar), 0, n3bVar.getValue());
    }
}
