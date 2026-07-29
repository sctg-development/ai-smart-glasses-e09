package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode\n+ 2 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeKt\n+ 3 ForEachOneBit.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/ForEachOneBitKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeKt$filterTo$1\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,851:1\n54#2,13:852\n50#2,17:865\n50#2,17:882\n50#2,10:918\n60#2,7:929\n50#2,10:945\n60#2,7:956\n10#3,5:899\n15#3,4:905\n10#3,9:909\n10#3,9:936\n10#3,9:965\n1#4:904\n53#5:928\n53#5:955\n12541#6,2:963\n26#7:974\n*S KotlinDebug\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode\n*L\n297#1:852,13\n324#1:865,17\n347#1:882,17\n594#1:918,10\n594#1:929,7\n701#1:945,10\n701#1:956,7\n423#1:899,5\n423#1:905,4\n525#1:909,9\n621#1:936,9\n717#1:965,9\n594#1:928\n701#1:955\n710#1:963,2\n849#1:974\n*E\n"})
@ddf(parameters = 0)
public final class yrg<E> {

    @dza
    public static final a d = new a(null);
    public static final int e = 8;

    @dza
    public static final yrg f = new yrg(0, new Object[0]);
    public int a;

    @dza
    public Object[] b;

    @k1b
    public aoa c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final yrg getEMPTY$runtime_release() {
            return yrg.f;
        }

        private a() {
        }
    }

    public yrg(int i, @dza Object[] objArr, @k1b aoa aoaVar) {
        this.a = i;
        this.b = objArr;
        this.c = aoaVar;
    }

    private final yrg<E> addElementAt(int i, E e2) {
        return new yrg<>(i | this.a, dsg.addElementAtIndex(this.b, indexOfCellAt$runtime_release(i), e2));
    }

    private final int calculateSize() {
        if (this.a == 0) {
            return this.b.length;
        }
        int iCalculateSize = 0;
        for (Object obj : this.b) {
            iCalculateSize += obj instanceof yrg ? ((yrg) obj).calculateSize() : 1;
        }
        return iCalculateSize;
    }

    private final yrg<E> collisionAdd(E e2) {
        return collisionContainsElement(e2) ? this : new yrg<>(0, dsg.addElementAtIndex(this.b, 0, e2));
    }

    private final boolean collisionContainsElement(E e2) {
        return a80.contains((E[]) this.b, e2);
    }

    private final yrg<E> collisionRemove(E e2) {
        int iIndexOf = a80.indexOf((E[]) this.b, e2);
        return iIndexOf != -1 ? collisionRemoveElementAtIndex(iIndexOf) : this;
    }

    private final yrg<E> collisionRemoveElementAtIndex(int i) {
        return new yrg<>(0, dsg.removeCellAtIndex(this.b, i));
    }

    private final E elementAtIndex(int i) {
        return (E) this.b[i];
    }

    private final boolean elementsIdentityEquals(yrg<E> yrgVar) {
        if (this == yrgVar) {
            return true;
        }
        if (this.a != yrgVar.a) {
            return false;
        }
        int length = this.b.length;
        for (int i = 0; i < length; i++) {
            if (this.b[i] != yrgVar.b[i]) {
                return false;
            }
        }
        return true;
    }

    private final boolean hasNoCellAt(int i) {
        return (i & this.a) == 0;
    }

    private final yrg<E> makeNode(int i, E e2, int i2, E e3, int i3, aoa aoaVar) {
        if (i3 > 30) {
            return new yrg<>(0, new Object[]{e2, e3}, aoaVar);
        }
        int iIndexSegment = dsg.indexSegment(i, i3);
        int iIndexSegment2 = dsg.indexSegment(i2, i3);
        if (iIndexSegment != iIndexSegment2) {
            return new yrg<>((1 << iIndexSegment) | (1 << iIndexSegment2), iIndexSegment < iIndexSegment2 ? new Object[]{e2, e3} : new Object[]{e3, e2}, aoaVar);
        }
        return new yrg<>(1 << iIndexSegment, new Object[]{makeNode(i, e2, i2, e3, i3 + 5, aoaVar)}, aoaVar);
    }

    private final yrg<E> makeNodeAtIndex(int i, int i2, E e2, int i3, aoa aoaVar) {
        E eElementAtIndex = elementAtIndex(i);
        return makeNode(eElementAtIndex != null ? eElementAtIndex.hashCode() : 0, eElementAtIndex, i2, e2, i3 + 5, aoaVar);
    }

    private final yrg<E> moveElementToNode(int i, int i2, E e2, int i3) {
        Object[] objArr = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = makeNodeAtIndex(i, i2, e2, i3, null);
        return new yrg<>(this.a, objArrCopyOf);
    }

    private final yrg<E> mutableAddElementAt(int i, E e2, aoa aoaVar) {
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(i);
        if (this.c != aoaVar) {
            return new yrg<>(i | this.a, dsg.addElementAtIndex(this.b, iIndexOfCellAt$runtime_release, e2), aoaVar);
        }
        this.b = dsg.addElementAtIndex(this.b, iIndexOfCellAt$runtime_release, e2);
        this.a = i | this.a;
        return this;
    }

    private final yrg<E> mutableCollisionAdd(E e2, nac<?> nacVar) {
        if (collisionContainsElement(e2)) {
            return this;
        }
        nacVar.setSize(nacVar.size() + 1);
        if (this.c != nacVar.getOwnership$runtime_release()) {
            return new yrg<>(0, dsg.addElementAtIndex(this.b, 0, e2), nacVar.getOwnership$runtime_release());
        }
        this.b = dsg.addElementAtIndex(this.b, 0, e2);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final yrg<E> mutableCollisionAddAll(yrg<E> yrgVar, az3 az3Var, aoa aoaVar) {
        if (this == yrgVar) {
            az3Var.plusAssign(this.b.length);
            return this;
        }
        Object[] objArr = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + yrgVar.b.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        Object[] objArr2 = yrgVar.b;
        int length = this.b.length;
        int i = 0;
        int i2 = 0;
        while (i < objArr2.length) {
            ic2.m2282assert(i2 <= i);
            if (!collisionContainsElement(objArr2[i])) {
                objArrCopyOf[length + i2] = objArr2[i];
                i2++;
                ic2.m2282assert(length + i2 <= objArrCopyOf.length);
            }
            i++;
        }
        int length2 = i2 + this.b.length;
        az3Var.plusAssign(objArrCopyOf.length - length2);
        if (length2 == this.b.length) {
            return this;
        }
        if (length2 == yrgVar.b.length) {
            return yrgVar;
        }
        if (length2 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length2);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        }
        if (!t08.areEqual(this.c, aoaVar)) {
            return new yrg<>(0, objArrCopyOf, aoaVar);
        }
        this.b = objArrCopyOf;
        return this;
    }

    private final yrg<E> mutableCollisionRemove(E e2, nac<?> nacVar) {
        int iIndexOf = a80.indexOf((E[]) this.b, e2);
        if (iIndexOf == -1) {
            return this;
        }
        nacVar.setSize(nacVar.size() - 1);
        return mutableCollisionRemoveElementAtIndex(iIndexOf, nacVar.getOwnership$runtime_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object mutableCollisionRemoveAll(yrg<E> yrgVar, az3 az3Var, aoa aoaVar) {
        if (this == yrgVar) {
            az3Var.plusAssign(this.b.length);
            return f;
        }
        Object[] objArr = t08.areEqual(aoaVar, this.c) ? this.b : new Object[this.b.length];
        Object[] objArr2 = this.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= objArr2.length) {
                break;
            }
            ic2.m2282assert(i2 <= i);
            if (!yrgVar.collisionContainsElement(objArr2[i])) {
                objArr[i2] = objArr2[i];
                i2++;
                ic2.m2282assert(i2 <= objArr.length);
            }
            i++;
        }
        az3Var.plusAssign(this.b.length - i2);
        if (i2 == 0) {
            return f;
        }
        if (i2 == 1) {
            return objArr[0];
        }
        if (i2 == this.b.length) {
            return this;
        }
        if (i2 == objArr.length) {
            return new yrg(0, objArr, aoaVar);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        return new yrg(0, objArrCopyOf, aoaVar);
    }

    private final yrg<E> mutableCollisionRemoveElementAtIndex(int i, aoa aoaVar) {
        if (this.c != aoaVar) {
            return new yrg<>(0, dsg.removeCellAtIndex(this.b, i), aoaVar);
        }
        this.b = dsg.removeCellAtIndex(this.b, i);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object mutableCollisionRetainAll(yrg<E> yrgVar, az3 az3Var, aoa aoaVar) {
        if (this == yrgVar) {
            az3Var.plusAssign(this.b.length);
            return this;
        }
        Object[] objArr = t08.areEqual(aoaVar, this.c) ? this.b : new Object[Math.min(this.b.length, yrgVar.b.length)];
        Object[] objArr2 = this.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= objArr2.length) {
                break;
            }
            ic2.m2282assert(i2 <= i);
            if (yrgVar.collisionContainsElement(objArr2[i])) {
                objArr[i2] = objArr2[i];
                i2++;
                ic2.m2282assert(i2 <= objArr.length);
            }
            i++;
        }
        az3Var.plusAssign(i2);
        if (i2 == 0) {
            return f;
        }
        if (i2 == 1) {
            return objArr[0];
        }
        if (i2 == this.b.length) {
            return this;
        }
        if (i2 == yrgVar.b.length) {
            return yrgVar;
        }
        if (i2 == objArr.length) {
            return new yrg(0, objArr, aoaVar);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        return new yrg(0, objArrCopyOf, aoaVar);
    }

    private final yrg<E> mutableMoveElementToNode(int i, int i2, E e2, int i3, aoa aoaVar) {
        if (this.c == aoaVar) {
            this.b[i] = makeNodeAtIndex(i, i2, e2, i3, aoaVar);
            return this;
        }
        Object[] objArr = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = makeNodeAtIndex(i, i2, e2, i3, aoaVar);
        return new yrg<>(this.a, objArrCopyOf, aoaVar);
    }

    private final yrg<E> mutableRemoveCellAtIndex(int i, int i2, aoa aoaVar) {
        if (this.c != aoaVar) {
            return new yrg<>(i2 ^ this.a, dsg.removeCellAtIndex(this.b, i), aoaVar);
        }
        this.b = dsg.removeCellAtIndex(this.b, i);
        this.a ^= i2;
        return this;
    }

    private final yrg<E> mutableUpdateNodeAtIndex(int i, yrg<E> yrgVar, aoa aoaVar) {
        Object[] objArr = yrgVar.b;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof yrg)) {
                if (this.b.length == 1) {
                    yrgVar.a = this.a;
                    return yrgVar;
                }
                yrgVar = (yrg<E>) obj;
            }
        }
        if (this.c == aoaVar) {
            this.b[i] = yrgVar;
            return this;
        }
        Object[] objArr2 = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = yrgVar;
        return new yrg<>(this.a, objArrCopyOf, aoaVar);
    }

    private final yrg<E> nodeAtIndex(int i) {
        Object obj = this.b[i];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode>");
        return (yrg) obj;
    }

    private final yrg<E> removeCellAtIndex(int i, int i2) {
        return new yrg<>(i2 ^ this.a, dsg.removeCellAtIndex(this.b, i));
    }

    private final yrg<E> updateNodeAtIndex(int i, yrg<E> yrgVar) {
        Object[] objArr = yrgVar.b;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof yrg)) {
                if (this.b.length == 1) {
                    yrgVar.a = this.a;
                    return yrgVar;
                }
                yrgVar = (yrg<E>) obj;
            }
        }
        Object[] objArr2 = this.b;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = yrgVar;
        return new yrg<>(this.a, objArrCopyOf);
    }

    @dza
    public final yrg<E> add(int i, E e2, int i2) {
        int iIndexSegment = 1 << dsg.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return addElementAt(iIndexSegment, e2);
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj = this.b[iIndexOfCellAt$runtime_release];
        if (!(obj instanceof yrg)) {
            return t08.areEqual(e2, obj) ? this : moveElementToNode(iIndexOfCellAt$runtime_release, i, e2, i2);
        }
        yrg<E> yrgVarNodeAtIndex = nodeAtIndex(iIndexOfCellAt$runtime_release);
        yrg<E> yrgVarCollisionAdd = i2 == 30 ? yrgVarNodeAtIndex.collisionAdd(e2) : yrgVarNodeAtIndex.add(i, e2, i2 + 5);
        return yrgVarNodeAtIndex == yrgVarCollisionAdd ? this : updateNodeAtIndex(iIndexOfCellAt$runtime_release, yrgVarCollisionAdd);
    }

    public final boolean contains(int i, E e2, int i2) {
        int iIndexSegment = 1 << dsg.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return false;
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj = this.b[iIndexOfCellAt$runtime_release];
        if (!(obj instanceof yrg)) {
            return t08.areEqual(e2, obj);
        }
        yrg<E> yrgVarNodeAtIndex = nodeAtIndex(iIndexOfCellAt$runtime_release);
        return i2 == 30 ? yrgVarNodeAtIndex.collisionContainsElement(e2) : yrgVarNodeAtIndex.contains(i, e2, i2 + 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean containsAll(@dza yrg<E> yrgVar, int i) {
        if (this == yrgVar) {
            return true;
        }
        if (i > 30) {
            for (Object obj : yrgVar.b) {
                if (!a80.contains(this.b, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i2 = this.a;
        int i3 = yrgVar.a;
        int i4 = i2 & i3;
        if (i4 != i3) {
            return false;
        }
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = yrgVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object obj2 = this.b[iIndexOfCellAt$runtime_release];
            Object obj3 = yrgVar.b[iIndexOfCellAt$runtime_release2];
            boolean z = obj2 instanceof yrg;
            boolean z2 = obj3 instanceof yrg;
            if (z && z2) {
                t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                t08.checkNotNull(obj3, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((yrg) obj2).containsAll((yrg) obj3, i + 5)) {
                    return false;
                }
            } else if (z) {
                t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.containsAll$lambda$13>");
                if (!((yrg) obj2).contains(obj3 != null ? obj3.hashCode() : 0, obj3, i + 5)) {
                    return false;
                }
            } else if (z2 || !t08.areEqual(obj2, obj3)) {
                return false;
            }
            i4 ^= iLowestOneBit;
        }
        return true;
    }

    public final int getBitmap() {
        return this.a;
    }

    @dza
    public final Object[] getBuffer() {
        return this.b;
    }

    @k1b
    public final aoa getOwnedBy() {
        return this.c;
    }

    public final int indexOfCellAt$runtime_release(int i) {
        return Integer.bitCount((i - 1) & this.a);
    }

    @dza
    public final yrg<E> mutableAdd(int i, E e2, int i2, @dza nac<?> nacVar) {
        int iIndexSegment = 1 << dsg.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            nacVar.setSize(nacVar.size() + 1);
            return mutableAddElementAt(iIndexSegment, e2, nacVar.getOwnership$runtime_release());
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj = this.b[iIndexOfCellAt$runtime_release];
        if (obj instanceof yrg) {
            yrg<E> yrgVarNodeAtIndex = nodeAtIndex(iIndexOfCellAt$runtime_release);
            yrg<E> yrgVarMutableCollisionAdd = i2 == 30 ? yrgVarNodeAtIndex.mutableCollisionAdd(e2, nacVar) : yrgVarNodeAtIndex.mutableAdd(i, e2, i2 + 5, nacVar);
            return yrgVarNodeAtIndex == yrgVarMutableCollisionAdd ? this : mutableUpdateNodeAtIndex(iIndexOfCellAt$runtime_release, yrgVarMutableCollisionAdd, nacVar.getOwnership$runtime_release());
        }
        if (t08.areEqual(e2, obj)) {
            return this;
        }
        nacVar.setSize(nacVar.size() + 1);
        return mutableMoveElementToNode(iIndexOfCellAt$runtime_release, i, e2, i2, nacVar.getOwnership$runtime_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final yrg<E> mutableAddAll(@dza yrg<E> yrgVar, int i, @dza az3 az3Var, @dza nac<?> nacVar) {
        Object objMakeNode;
        yrg yrgVarMutableAdd;
        if (this == yrgVar) {
            az3Var.setCount(az3Var.getCount() + calculateSize());
            return this;
        }
        if (i > 30) {
            return mutableCollisionAddAll(yrgVar, az3Var, nacVar.getOwnership$runtime_release());
        }
        int i2 = this.a;
        int i3 = yrgVar.a | i2;
        yrg<E> yrgVar2 = (i3 == i2 && t08.areEqual(this.c, nacVar.getOwnership$runtime_release())) ? this : new yrg<>(i3, new Object[Integer.bitCount(i3)], nacVar.getOwnership$runtime_release());
        int i4 = i3;
        int i5 = 0;
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = yrgVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object[] objArr = yrgVar2.b;
            if (hasNoCellAt(iLowestOneBit)) {
                objMakeNode = yrgVar.b[iIndexOfCellAt$runtime_release2];
            } else if (yrgVar.hasNoCellAt(iLowestOneBit)) {
                objMakeNode = this.b[iIndexOfCellAt$runtime_release];
            } else {
                Object obj = this.b[iIndexOfCellAt$runtime_release];
                Object obj2 = yrgVar.b[iIndexOfCellAt$runtime_release2];
                boolean z = obj instanceof yrg;
                boolean z2 = obj2 instanceof yrg;
                if (z && z2) {
                    t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                    objMakeNode = ((yrg) obj).mutableAddAll((yrg) obj2, i + 5, az3Var, nacVar);
                } else {
                    if (z) {
                        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                        yrg yrgVar3 = (yrg) obj;
                        int size = nacVar.size();
                        yrgVarMutableAdd = yrgVar3.mutableAdd(obj2 != null ? obj2.hashCode() : 0, obj2, i + 5, nacVar);
                        if (nacVar.size() == size) {
                            az3Var.setCount(az3Var.getCount() + 1);
                        }
                        u1h u1hVar = u1h.a;
                    } else {
                        if (z2) {
                            t08.checkNotNull(obj2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableAddAll$lambda$6>");
                            yrg yrgVar4 = (yrg) obj2;
                            int size2 = nacVar.size();
                            yrgVarMutableAdd = yrgVar4.mutableAdd(obj != null ? obj.hashCode() : 0, obj, i + 5, nacVar);
                            if (nacVar.size() == size2) {
                                az3Var.setCount(az3Var.getCount() + 1);
                            }
                            u1h u1hVar2 = u1h.a;
                        } else if (t08.areEqual(obj, obj2)) {
                            az3Var.setCount(az3Var.getCount() + 1);
                            u1h u1hVar3 = u1h.a;
                            objMakeNode = obj;
                        } else {
                            objMakeNode = makeNode(obj != null ? obj.hashCode() : 0, obj, obj2 != null ? obj2.hashCode() : 0, obj2, i + 5, nacVar.getOwnership$runtime_release());
                        }
                        objArr[i5] = objMakeNode;
                        i5++;
                        i4 ^= iLowestOneBit;
                    }
                    objMakeNode = yrgVarMutableAdd;
                }
            }
            objArr[i5] = objMakeNode;
            i5++;
            i4 ^= iLowestOneBit;
        }
        if (elementsIdentityEquals(yrgVar2)) {
            return this;
        }
        return yrgVar.elementsIdentityEquals(yrgVar2) ? yrgVar : yrgVar2;
    }

    @dza
    public final yrg<E> mutableRemove(int i, E e2, int i2, @dza nac<?> nacVar) {
        int iIndexSegment = 1 << dsg.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return this;
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj = this.b[iIndexOfCellAt$runtime_release];
        if (obj instanceof yrg) {
            yrg<E> yrgVarNodeAtIndex = nodeAtIndex(iIndexOfCellAt$runtime_release);
            yrg<E> yrgVarMutableCollisionRemove = i2 == 30 ? yrgVarNodeAtIndex.mutableCollisionRemove(e2, nacVar) : yrgVarNodeAtIndex.mutableRemove(i, e2, i2 + 5, nacVar);
            return (this.c == nacVar.getOwnership$runtime_release() || yrgVarNodeAtIndex != yrgVarMutableCollisionRemove) ? mutableUpdateNodeAtIndex(iIndexOfCellAt$runtime_release, yrgVarMutableCollisionRemove, nacVar.getOwnership$runtime_release()) : this;
        }
        if (!t08.areEqual(e2, obj)) {
            return this;
        }
        nacVar.setSize(nacVar.size() - 1);
        return mutableRemoveCellAtIndex(iIndexOfCellAt$runtime_release, iIndexSegment, nacVar.getOwnership$runtime_release());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final Object mutableRemoveAll(@dza yrg<E> yrgVar, int i, @dza az3 az3Var, @dza nac<?> nacVar) {
        yrg<E> yrgVar2;
        if (this == yrgVar) {
            az3Var.plusAssign(calculateSize());
            return f;
        }
        if (i > 30) {
            return mutableCollisionRemoveAll(yrgVar, az3Var, nacVar.getOwnership$runtime_release());
        }
        int i2 = this.a & yrgVar.a;
        if (i2 == 0) {
            return this;
        }
        if (t08.areEqual(this.c, nacVar.getOwnership$runtime_release())) {
            yrgVar2 = this;
        } else {
            int i3 = this.a;
            Object[] objArr = this.b;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            yrgVar2 = new yrg<>(i3, objArrCopyOf, nacVar.getOwnership$runtime_release());
        }
        int i4 = this.a;
        while (i2 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i2);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = yrgVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object objMutableRemoveAll = this.b[iIndexOfCellAt$runtime_release];
            Object obj = yrgVar.b[iIndexOfCellAt$runtime_release2];
            boolean z = objMutableRemoveAll instanceof yrg;
            boolean z2 = obj instanceof yrg;
            if (z && z2) {
                t08.checkNotNull(objMutableRemoveAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                objMutableRemoveAll = ((yrg) objMutableRemoveAll).mutableRemoveAll((yrg) obj, i + 5, az3Var, nacVar);
            } else if (z) {
                t08.checkNotNull(objMutableRemoveAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                yrg yrgVar3 = (yrg) objMutableRemoveAll;
                int size = nacVar.size();
                yrg yrgVarMutableRemove = yrgVar3.mutableRemove(obj != null ? obj.hashCode() : 0, obj, i + 5, nacVar);
                if (size != nacVar.size()) {
                    az3Var.plusAssign(1);
                    Object[] objArr2 = yrgVarMutableRemove.b;
                    if (objArr2.length == 1) {
                        objMutableRemoveAll = objArr2[0];
                        if (objMutableRemoveAll instanceof yrg) {
                            objMutableRemoveAll = yrgVarMutableRemove;
                        }
                    } else {
                        objMutableRemoveAll = yrgVarMutableRemove;
                    }
                }
            } else if (z2) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRemoveAll$lambda$11$lambda$10>");
                if (((yrg) obj).contains(objMutableRemoveAll != null ? objMutableRemoveAll.hashCode() : 0, objMutableRemoveAll, i + 5)) {
                    az3Var.plusAssign(1);
                    objMutableRemoveAll = f;
                }
            } else if (t08.areEqual(objMutableRemoveAll, obj)) {
                az3Var.plusAssign(1);
                objMutableRemoveAll = f;
            }
            if (objMutableRemoveAll == f) {
                i4 ^= iLowestOneBit;
            }
            yrgVar2.b[iIndexOfCellAt$runtime_release] = objMutableRemoveAll;
            i2 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i4);
        if (i4 == 0) {
            return f;
        }
        if (i4 == this.a) {
            return yrgVar2.elementsIdentityEquals(this) ? this : yrgVar2;
        }
        if (iBitCount == 1 && i != 0) {
            Object obj2 = yrgVar2.b[yrgVar2.indexOfCellAt$runtime_release(i4)];
            return obj2 instanceof yrg ? new yrg(i4, new Object[]{obj2}, nacVar.getOwnership$runtime_release()) : obj2;
        }
        Object[] objArr3 = new Object[iBitCount];
        Object[] objArr4 = yrgVar2.b;
        int i5 = 0;
        int i6 = 0;
        while (i5 < objArr4.length) {
            ic2.m2282assert(i6 <= i5);
            if (objArr4[i5] != d.getEMPTY$runtime_release()) {
                objArr3[i6] = objArr4[i5];
                i6++;
                ic2.m2282assert(i6 <= iBitCount);
            }
            i5++;
        }
        return new yrg(i4, objArr3, nacVar.getOwnership$runtime_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final Object mutableRetainAll(@dza yrg<E> yrgVar, int i, @dza az3 az3Var, @dza nac<?> nacVar) {
        yrg yrgVar2;
        if (this == yrgVar) {
            az3Var.plusAssign(calculateSize());
            return this;
        }
        if (i > 30) {
            return mutableCollisionRetainAll(yrgVar, az3Var, nacVar.getOwnership$runtime_release());
        }
        int i2 = this.a & yrgVar.a;
        if (i2 == 0) {
            return f;
        }
        yrg<E> yrgVar3 = (t08.areEqual(this.c, nacVar.getOwnership$runtime_release()) && i2 == this.a) ? this : new yrg<>(i2, new Object[Integer.bitCount(i2)], nacVar.getOwnership$runtime_release());
        int i3 = i2;
        int i4 = 0;
        int i5 = 0;
        while (i3 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i3);
            int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iLowestOneBit);
            int iIndexOfCellAt$runtime_release2 = yrgVar.indexOfCellAt$runtime_release(iLowestOneBit);
            Object objMutableRetainAll = this.b[iIndexOfCellAt$runtime_release];
            Object obj = yrgVar.b[iIndexOfCellAt$runtime_release2];
            boolean z = objMutableRetainAll instanceof yrg;
            boolean z2 = obj instanceof yrg;
            if (z && z2) {
                t08.checkNotNull(objMutableRetainAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                objMutableRetainAll = ((yrg) objMutableRetainAll).mutableRetainAll((yrg) obj, i + 5, az3Var, nacVar);
            } else if (z) {
                t08.checkNotNull(objMutableRetainAll, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((yrg) objMutableRetainAll).contains(obj != null ? obj.hashCode() : 0, obj, i + 5)) {
                    az3Var.plusAssign(1);
                    objMutableRetainAll = obj;
                } else {
                    objMutableRetainAll = f;
                }
            } else if (z2) {
                t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.mutableRetainAll$lambda$9$lambda$8>");
                if (((yrg) obj).contains(objMutableRetainAll != null ? objMutableRetainAll.hashCode() : 0, objMutableRetainAll, i + 5)) {
                    az3Var.plusAssign(1);
                } else {
                    objMutableRetainAll = f;
                }
            } else if (t08.areEqual(objMutableRetainAll, obj)) {
                az3Var.plusAssign(1);
            } else {
                objMutableRetainAll = f;
            }
            if (objMutableRetainAll != f) {
                i4 |= iLowestOneBit;
            }
            yrgVar3.b[i5] = objMutableRetainAll;
            i5++;
            i3 ^= iLowestOneBit;
        }
        int iBitCount = Integer.bitCount(i4);
        if (i4 == 0) {
            return f;
        }
        if (i4 == i2) {
            if (yrgVar3.elementsIdentityEquals(this)) {
                return this;
            }
            return yrgVar3.elementsIdentityEquals(yrgVar) ? yrgVar : yrgVar3;
        }
        if (iBitCount != 1 || i == 0) {
            Object[] objArr = new Object[iBitCount];
            Object[] objArr2 = yrgVar3.b;
            int i6 = 0;
            int i7 = 0;
            while (i6 < objArr2.length) {
                ic2.m2282assert(i7 <= i6);
                if (objArr2[i6] != d.getEMPTY$runtime_release()) {
                    objArr[i7] = objArr2[i6];
                    i7++;
                    ic2.m2282assert(i7 <= iBitCount);
                }
                i6++;
            }
            yrgVar2 = new yrg(i4, objArr, nacVar.getOwnership$runtime_release());
        } else {
            Object obj2 = yrgVar3.b[yrgVar3.indexOfCellAt$runtime_release(i4)];
            if (!(obj2 instanceof yrg)) {
                return obj2;
            }
            yrgVar2 = new yrg(i4, new Object[]{obj2}, nacVar.getOwnership$runtime_release());
        }
        return yrgVar2;
    }

    @dza
    public final yrg<E> remove(int i, E e2, int i2) {
        int iIndexSegment = 1 << dsg.indexSegment(i, i2);
        if (hasNoCellAt(iIndexSegment)) {
            return this;
        }
        int iIndexOfCellAt$runtime_release = indexOfCellAt$runtime_release(iIndexSegment);
        Object obj = this.b[iIndexOfCellAt$runtime_release];
        if (!(obj instanceof yrg)) {
            return t08.areEqual(e2, obj) ? removeCellAtIndex(iIndexOfCellAt$runtime_release, iIndexSegment) : this;
        }
        yrg<E> yrgVarNodeAtIndex = nodeAtIndex(iIndexOfCellAt$runtime_release);
        yrg<E> yrgVarCollisionRemove = i2 == 30 ? yrgVarNodeAtIndex.collisionRemove(e2) : yrgVarNodeAtIndex.remove(i, e2, i2 + 5);
        return yrgVarNodeAtIndex == yrgVarCollisionRemove ? this : updateNodeAtIndex(iIndexOfCellAt$runtime_release, yrgVarCollisionRemove);
    }

    public final void setBitmap(int i) {
        this.a = i;
    }

    public final void setBuffer(@dza Object[] objArr) {
        this.b = objArr;
    }

    public final void setOwnedBy(@k1b aoa aoaVar) {
        this.c = aoaVar;
    }

    public yrg(int i, @dza Object[] objArr) {
        this(i, objArr, null);
    }
}
