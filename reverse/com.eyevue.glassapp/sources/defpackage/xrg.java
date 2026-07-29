package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode\n+ 2 ForEachOneBit.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/ForEachOneBitKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,899:1\n10#2,9:900\n10#2,9:916\n10#2,9:925\n61#3,7:909\n84#4:934\n1#5:935\n26#6:936\n*S KotlinDebug\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode\n*L\n630#1:900,9\n648#1:916,9\n652#1:925,9\n640#1:909,7\n700#1:934\n700#1:935\n897#1:936\n*E\n"})
@ddf(parameters = 0)
public final class xrg<K, V> {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;

    @dza
    public static final xrg g = new xrg(0, 0, new Object[0]);
    public int a;
    public int b;

    @k1b
    public final aoa c;

    @dza
    public Object[] d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final xrg getEMPTY$runtime_release() {
            return xrg.g;
        }

        private a() {
        }
    }

    @p9f({"SMAP\nTrieNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrieNode.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,899:1\n1#2:900\n*E\n"})
    @ddf(parameters = 0)
    public static final class b<K, V> {
        public static final int c = 8;

        @dza
        public xrg<K, V> a;
        public final int b;

        public b(@dza xrg<K, V> xrgVar, int i) {
            this.a = xrgVar;
            this.b = i;
        }

        @dza
        public final xrg<K, V> getNode() {
            return this.a;
        }

        public final int getSizeDelta() {
            return this.b;
        }

        @dza
        public final b<K, V> replaceNode(@dza gm6<? super xrg<K, V>, xrg<K, V>> gm6Var) {
            setNode(gm6Var.invoke(getNode()));
            return this;
        }

        public final void setNode(@dza xrg<K, V> xrgVar) {
            this.a = xrgVar;
        }
    }

    public xrg(int i, int i2, @dza Object[] objArr, @k1b aoa aoaVar) {
        this.a = i;
        this.b = i2;
        this.c = aoaVar;
        this.d = objArr;
    }

    private final void accept(hn6<? super xrg<K, V>, ? super Integer, ? super Integer, ? super Integer, ? super Integer, u1h> hn6Var, int i, int i2) {
        hn6Var.invoke(this, Integer.valueOf(i2), Integer.valueOf(i), Integer.valueOf(this.a), Integer.valueOf(this.b));
        int i3 = this.b;
        while (i3 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i3);
            nodeAtIndex$runtime_release(nodeIndex$runtime_release(iLowestOneBit)).accept(hn6Var, (Integer.numberOfTrailingZeros(iLowestOneBit) << i2) + i, i2 + 5);
            i3 -= iLowestOneBit;
        }
    }

    private final b<K, V> asInsertResult() {
        return new b<>(this, 1);
    }

    private final b<K, V> asUpdateResult() {
        return new b<>(this, 0);
    }

    private final Object[] bufferMoveEntryToNode(int i, int i2, int i3, K k, V v, int i4, aoa aoaVar) {
        K kKeyAtIndex = keyAtIndex(i);
        return esg.replaceEntryWithNode(this.d, i, nodeIndex$runtime_release(i2) + 1, makeNode(kKeyAtIndex != null ? kKeyAtIndex.hashCode() : 0, kKeyAtIndex, valueAtKeyIndex(i), i3, k, v, i4 + 5, aoaVar));
    }

    private final int calculateSize() {
        if (this.b == 0) {
            return this.d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.a);
        int length = this.d.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += nodeAtIndex$runtime_release(i).calculateSize();
        }
        return iBitCount;
    }

    private final boolean collisionContainsKey(K k) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!t08.areEqual(k, this.d[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    private final V collisionGet(K k) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (!t08.areEqual(k, keyAtIndex(first))) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return valueAtKeyIndex(first);
    }

    private final b<K, V> collisionPut(K k, V v) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!t08.areEqual(k, keyAtIndex(first))) {
                if (first != last) {
                    first += step;
                }
            }
            if (v == valueAtKeyIndex(first)) {
                return null;
            }
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = v;
            return new xrg(0, 0, objArrCopyOf).asUpdateResult();
        }
        return new xrg(0, 0, esg.insertEntryAtIndex(this.d, 0, k, v)).asInsertResult();
    }

    private final xrg<K, V> collisionRemove(K k) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!t08.areEqual(k, keyAtIndex(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return collisionRemoveEntryAtIndex(first);
        }
        return this;
    }

    private final xrg<K, V> collisionRemoveEntryAtIndex(int i) {
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        return new xrg<>(0, 0, esg.removeEntryAtIndex(objArr, i));
    }

    private final boolean elementsIdentityEquals(xrg<K, V> xrgVar) {
        if (this == xrgVar) {
            return true;
        }
        if (this.b != xrgVar.b || this.a != xrgVar.a) {
            return false;
        }
        int length = this.d.length;
        for (int i = 0; i < length; i++) {
            if (this.d[i] != xrgVar.d[i]) {
                return false;
            }
        }
        return true;
    }

    private final boolean hasNodeAt(int i) {
        return (i & this.b) != 0;
    }

    private final xrg<K, V> insertEntryAt(int i, K k, V v) {
        return new xrg<>(i | this.a, this.b, esg.insertEntryAtIndex(this.d, entryKeyIndex$runtime_release(i), k, v));
    }

    private final K keyAtIndex(int i) {
        return (K) this.d[i];
    }

    private final xrg<K, V> makeNode(int i, K k, V v, int i2, K k2, V v2, int i3, aoa aoaVar) {
        if (i3 > 30) {
            return new xrg<>(0, 0, new Object[]{k, v, k2, v2}, aoaVar);
        }
        int iIndexSegment = esg.indexSegment(i, i3);
        int iIndexSegment2 = esg.indexSegment(i2, i3);
        if (iIndexSegment != iIndexSegment2) {
            return new xrg<>((1 << iIndexSegment) | (1 << iIndexSegment2), 0, iIndexSegment < iIndexSegment2 ? new Object[]{k, v, k2, v2} : new Object[]{k2, v2, k, v}, aoaVar);
        }
        return new xrg<>(0, 1 << iIndexSegment, new Object[]{makeNode(i, k, v, i2, k2, v2, i3 + 5, aoaVar)}, aoaVar);
    }

    private final xrg<K, V> moveEntryToNode(int i, int i2, int i3, K k, V v, int i4) {
        return new xrg<>(this.a ^ i2, i2 | this.b, bufferMoveEntryToNode(i, i2, i3, k, v, i4, null));
    }

    private final xrg<K, V> mutableCollisionPut(K k, V v, x9c<K, V> x9cVar) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!t08.areEqual(k, keyAtIndex(first))) {
                if (first != last) {
                    first += step;
                }
            }
            x9cVar.setOperationResult$runtime_release(valueAtKeyIndex(first));
            if (this.c == x9cVar.getOwnership()) {
                this.d[first + 1] = v;
                return this;
            }
            x9cVar.setModCount$runtime_release(x9cVar.getModCount$runtime_release() + 1);
            Object[] objArr = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = v;
            return new xrg<>(0, 0, objArrCopyOf, x9cVar.getOwnership());
        }
        x9cVar.setSize(x9cVar.size() + 1);
        return new xrg<>(0, 0, esg.insertEntryAtIndex(this.d, 0, k, v), x9cVar.getOwnership());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final xrg<K, V> mutableCollisionPutAll(xrg<K, V> xrgVar, az3 az3Var, aoa aoaVar) {
        ic2.m2282assert(this.b == 0);
        ic2.m2282assert(this.a == 0);
        ic2.m2282assert(xrgVar.b == 0);
        ic2.m2282assert(xrgVar.a == 0);
        Object[] objArr = this.d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + xrgVar.d.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int length = this.d.length;
        ju7 ju7VarStep = y6d.step(y6d.until(0, xrgVar.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (collisionContainsKey(xrgVar.d[first])) {
                    az3Var.setCount(az3Var.getCount() + 1);
                } else {
                    Object[] objArr2 = xrgVar.d;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.d.length) {
            return this;
        }
        if (length == xrgVar.d.length) {
            return xrgVar;
        }
        if (length == objArrCopyOf.length) {
            return new xrg<>(0, 0, objArrCopyOf, aoaVar);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        t08.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        return new xrg<>(0, 0, objArrCopyOf2, aoaVar);
    }

    private final xrg<K, V> mutableCollisionRemove(K k, x9c<K, V> x9cVar) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!t08.areEqual(k, keyAtIndex(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return mutableCollisionRemoveEntryAtIndex(first, x9cVar);
        }
        return this;
    }

    private final xrg<K, V> mutableCollisionRemoveEntryAtIndex(int i, x9c<K, V> x9cVar) {
        x9cVar.setSize(x9cVar.size() - 1);
        x9cVar.setOperationResult$runtime_release(valueAtKeyIndex(i));
        if (this.d.length == 2) {
            return null;
        }
        if (this.c != x9cVar.getOwnership()) {
            return new xrg<>(0, 0, esg.removeEntryAtIndex(this.d, i), x9cVar.getOwnership());
        }
        this.d = esg.removeEntryAtIndex(this.d, i);
        return this;
    }

    private final xrg<K, V> mutableInsertEntryAt(int i, K k, V v, aoa aoaVar) {
        int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(i);
        if (this.c != aoaVar) {
            return new xrg<>(i | this.a, this.b, esg.insertEntryAtIndex(this.d, iEntryKeyIndex$runtime_release, k, v), aoaVar);
        }
        this.d = esg.insertEntryAtIndex(this.d, iEntryKeyIndex$runtime_release, k, v);
        this.a = i | this.a;
        return this;
    }

    private final xrg<K, V> mutableMoveEntryToNode(int i, int i2, int i3, K k, V v, int i4, aoa aoaVar) {
        if (this.c != aoaVar) {
            return new xrg<>(this.a ^ i2, i2 | this.b, bufferMoveEntryToNode(i, i2, i3, k, v, i4, aoaVar), aoaVar);
        }
        this.d = bufferMoveEntryToNode(i, i2, i3, k, v, i4, aoaVar);
        this.a ^= i2;
        this.b |= i2;
        return this;
    }

    private final xrg<K, V> mutablePutAllFromOtherNodeCell(xrg<K, V> xrgVar, int i, int i2, az3 az3Var, x9c<K, V> x9cVar) {
        if (hasNodeAt(i)) {
            xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(i));
            if (xrgVar.hasNodeAt(i)) {
                return xrgVarNodeAtIndex$runtime_release.mutablePutAll(xrgVar.nodeAtIndex$runtime_release(xrgVar.nodeIndex$runtime_release(i)), i2 + 5, az3Var, x9cVar);
            }
            if (!xrgVar.hasEntryAt$runtime_release(i)) {
                return xrgVarNodeAtIndex$runtime_release;
            }
            int iEntryKeyIndex$runtime_release = xrgVar.entryKeyIndex$runtime_release(i);
            K kKeyAtIndex = xrgVar.keyAtIndex(iEntryKeyIndex$runtime_release);
            V vValueAtKeyIndex = xrgVar.valueAtKeyIndex(iEntryKeyIndex$runtime_release);
            int size = x9cVar.size();
            xrg<K, V> xrgVarMutablePut = xrgVarNodeAtIndex$runtime_release.mutablePut(kKeyAtIndex != null ? kKeyAtIndex.hashCode() : 0, kKeyAtIndex, vValueAtKeyIndex, i2 + 5, x9cVar);
            if (x9cVar.size() != size) {
                return xrgVarMutablePut;
            }
            az3Var.setCount(az3Var.getCount() + 1);
            return xrgVarMutablePut;
        }
        if (!xrgVar.hasNodeAt(i)) {
            int iEntryKeyIndex$runtime_release2 = entryKeyIndex$runtime_release(i);
            K kKeyAtIndex2 = keyAtIndex(iEntryKeyIndex$runtime_release2);
            V vValueAtKeyIndex2 = valueAtKeyIndex(iEntryKeyIndex$runtime_release2);
            int iEntryKeyIndex$runtime_release3 = xrgVar.entryKeyIndex$runtime_release(i);
            K kKeyAtIndex3 = xrgVar.keyAtIndex(iEntryKeyIndex$runtime_release3);
            return makeNode(kKeyAtIndex2 != null ? kKeyAtIndex2.hashCode() : 0, kKeyAtIndex2, vValueAtKeyIndex2, kKeyAtIndex3 != null ? kKeyAtIndex3.hashCode() : 0, kKeyAtIndex3, xrgVar.valueAtKeyIndex(iEntryKeyIndex$runtime_release3), i2 + 5, x9cVar.getOwnership());
        }
        xrg<K, V> xrgVarNodeAtIndex$runtime_release2 = xrgVar.nodeAtIndex$runtime_release(xrgVar.nodeIndex$runtime_release(i));
        if (hasEntryAt$runtime_release(i)) {
            int iEntryKeyIndex$runtime_release4 = entryKeyIndex$runtime_release(i);
            K kKeyAtIndex4 = keyAtIndex(iEntryKeyIndex$runtime_release4);
            int i3 = i2 + 5;
            if (!xrgVarNodeAtIndex$runtime_release2.containsKey(kKeyAtIndex4 != null ? kKeyAtIndex4.hashCode() : 0, kKeyAtIndex4, i3)) {
                return xrgVarNodeAtIndex$runtime_release2.mutablePut(kKeyAtIndex4 != null ? kKeyAtIndex4.hashCode() : 0, kKeyAtIndex4, valueAtKeyIndex(iEntryKeyIndex$runtime_release4), i3, x9cVar);
            }
            az3Var.setCount(az3Var.getCount() + 1);
        }
        return xrgVarNodeAtIndex$runtime_release2;
    }

    private final xrg<K, V> mutableRemoveEntryAtIndex(int i, int i2, x9c<K, V> x9cVar) {
        x9cVar.setSize(x9cVar.size() - 1);
        x9cVar.setOperationResult$runtime_release(valueAtKeyIndex(i));
        if (this.d.length == 2) {
            return null;
        }
        if (this.c != x9cVar.getOwnership()) {
            return new xrg<>(i2 ^ this.a, this.b, esg.removeEntryAtIndex(this.d, i), x9cVar.getOwnership());
        }
        this.d = esg.removeEntryAtIndex(this.d, i);
        this.a ^= i2;
        return this;
    }

    private final xrg<K, V> mutableRemoveNodeAtIndex(int i, int i2, aoa aoaVar) {
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.c != aoaVar) {
            return new xrg<>(this.a, i2 ^ this.b, esg.removeNodeAtIndex(objArr, i), aoaVar);
        }
        this.d = esg.removeNodeAtIndex(objArr, i);
        this.b ^= i2;
        return this;
    }

    private final xrg<K, V> mutableReplaceNode(xrg<K, V> xrgVar, xrg<K, V> xrgVar2, int i, int i2, aoa aoaVar) {
        if (xrgVar2 == null) {
            return mutableRemoveNodeAtIndex(i, i2, aoaVar);
        }
        return (this.c == aoaVar || xrgVar != xrgVar2) ? mutableUpdateNodeAtIndex(i, xrgVar2, aoaVar) : this;
    }

    private final xrg<K, V> mutableUpdateNodeAtIndex(int i, xrg<K, V> xrgVar, aoa aoaVar) {
        Object[] objArr = this.d;
        if (objArr.length == 1 && xrgVar.d.length == 2 && xrgVar.b == 0) {
            xrgVar.a = this.b;
            return xrgVar;
        }
        if (this.c == aoaVar) {
            objArr[i] = xrgVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i] = xrgVar;
        return new xrg<>(this.a, this.b, objArrCopyOf, aoaVar);
    }

    private final xrg<K, V> mutableUpdateValueAtIndex(int i, V v, x9c<K, V> x9cVar) {
        if (this.c == x9cVar.getOwnership()) {
            this.d[i + 1] = v;
            return this;
        }
        x9cVar.setModCount$runtime_release(x9cVar.getModCount$runtime_release() + 1);
        Object[] objArr = this.d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i + 1] = v;
        return new xrg<>(this.a, this.b, objArrCopyOf, x9cVar.getOwnership());
    }

    private final xrg<K, V> removeEntryAtIndex(int i, int i2) {
        Object[] objArr = this.d;
        if (objArr.length == 2) {
            return null;
        }
        return new xrg<>(i2 ^ this.a, this.b, esg.removeEntryAtIndex(objArr, i));
    }

    private final xrg<K, V> removeNodeAtIndex(int i, int i2) {
        Object[] objArr = this.d;
        if (objArr.length == 1) {
            return null;
        }
        return new xrg<>(this.a, i2 ^ this.b, esg.removeNodeAtIndex(objArr, i));
    }

    private final xrg<K, V> replaceNode(xrg<K, V> xrgVar, xrg<K, V> xrgVar2, int i, int i2) {
        if (xrgVar2 == null) {
            return removeNodeAtIndex(i, i2);
        }
        return xrgVar != xrgVar2 ? updateNodeAtIndex(i, i2, xrgVar2) : this;
    }

    private final xrg<K, V> updateNodeAtIndex(int i, int i2, xrg<K, V> xrgVar) {
        Object[] objArr = xrgVar.d;
        if (objArr.length != 2 || xrgVar.b != 0) {
            Object[] objArr2 = this.d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i] = xrgVar;
            return new xrg<>(this.a, this.b, objArrCopyOf);
        }
        if (this.d.length == 1) {
            xrgVar.a = this.b;
            return xrgVar;
        }
        return new xrg<>(this.a ^ i2, i2 ^ this.b, esg.replaceNodeWithEntry(this.d, i, entryKeyIndex$runtime_release(i2), objArr[0], objArr[1]));
    }

    private final xrg<K, V> updateValueAtIndex(int i, V v) {
        Object[] objArr = this.d;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i + 1] = v;
        return new xrg<>(this.a, this.b, objArrCopyOf);
    }

    private final V valueAtKeyIndex(int i) {
        return (V) this.d[i + 1];
    }

    public final void accept$runtime_release(@dza hn6<? super xrg<K, V>, ? super Integer, ? super Integer, ? super Integer, ? super Integer, u1h> hn6Var) {
        accept(hn6Var, 0, 0);
    }

    public final boolean containsKey(int i, K k, int i2) {
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            return t08.areEqual(k, keyAtIndex(entryKeyIndex$runtime_release(iIndexSegment)));
        }
        if (!hasNodeAt(iIndexSegment)) {
            return false;
        }
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(iIndexSegment));
        return i2 == 30 ? xrgVarNodeAtIndex$runtime_release.collisionContainsKey(k) : xrgVarNodeAtIndex$runtime_release.containsKey(i, k, i2 + 5);
    }

    public final int entryCount$runtime_release() {
        return Integer.bitCount(this.a);
    }

    public final int entryKeyIndex$runtime_release(int i) {
        return Integer.bitCount((i - 1) & this.a) * 2;
    }

    @k1b
    public final V get(int i, K k, int i2) {
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release))) {
                return valueAtKeyIndex(iEntryKeyIndex$runtime_release);
            }
            return null;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return null;
        }
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(nodeIndex$runtime_release(iIndexSegment));
        return i2 == 30 ? xrgVarNodeAtIndex$runtime_release.collisionGet(k) : xrgVarNodeAtIndex$runtime_release.get(i, k, i2 + 5);
    }

    @dza
    public final Object[] getBuffer$runtime_release() {
        return this.d;
    }

    public final boolean hasEntryAt$runtime_release(int i) {
        return (i & this.a) != 0;
    }

    @dza
    public final xrg<K, V> mutablePut(int i, K k, V v, int i2, @dza x9c<K, V> x9cVar) {
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release))) {
                x9cVar.setOperationResult$runtime_release(valueAtKeyIndex(iEntryKeyIndex$runtime_release));
                return valueAtKeyIndex(iEntryKeyIndex$runtime_release) == v ? this : mutableUpdateValueAtIndex(iEntryKeyIndex$runtime_release, v, x9cVar);
            }
            x9cVar.setSize(x9cVar.size() + 1);
            return mutableMoveEntryToNode(iEntryKeyIndex$runtime_release, iIndexSegment, i, k, v, i2, x9cVar.getOwnership());
        }
        if (!hasNodeAt(iIndexSegment)) {
            x9cVar.setSize(x9cVar.size() + 1);
            return mutableInsertEntryAt(iIndexSegment, k, v, x9cVar.getOwnership());
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        xrg<K, V> xrgVarMutableCollisionPut = i2 == 30 ? xrgVarNodeAtIndex$runtime_release.mutableCollisionPut(k, v, x9cVar) : xrgVarNodeAtIndex$runtime_release.mutablePut(i, k, v, i2 + 5, x9cVar);
        return xrgVarNodeAtIndex$runtime_release == xrgVarMutableCollisionPut ? this : mutableUpdateNodeAtIndex(iNodeIndex$runtime_release, xrgVarMutableCollisionPut, x9cVar.getOwnership());
    }

    @dza
    public final xrg<K, V> mutablePutAll(@dza xrg<K, V> xrgVar, int i, @dza az3 az3Var, @dza x9c<K, V> x9cVar) {
        if (this == xrgVar) {
            az3Var.plusAssign(calculateSize());
            return this;
        }
        if (i > 30) {
            return mutableCollisionPutAll(xrgVar, az3Var, x9cVar.getOwnership());
        }
        int i2 = this.b | xrgVar.b;
        int i3 = this.a;
        int i4 = xrgVar.a;
        int i5 = (i3 ^ i4) & (~i2);
        int i6 = i3 & i4;
        int i7 = i5;
        while (i6 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i6);
            if (t08.areEqual(keyAtIndex(entryKeyIndex$runtime_release(iLowestOneBit)), xrgVar.keyAtIndex(xrgVar.entryKeyIndex$runtime_release(iLowestOneBit)))) {
                i7 |= iLowestOneBit;
            } else {
                i2 |= iLowestOneBit;
            }
            i6 ^= iLowestOneBit;
        }
        int i8 = 0;
        if (!((i2 & i7) == 0)) {
            gqc.throwIllegalStateException("Check failed.");
        }
        xrg<K, V> xrgVar2 = (t08.areEqual(this.c, x9cVar.getOwnership()) && this.a == i7 && this.b == i2) ? this : new xrg<>(i7, i2, new Object[(Integer.bitCount(i7) * 2) + Integer.bitCount(i2)]);
        int i9 = i2;
        int i10 = 0;
        while (i9 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i9);
            Object[] objArr = xrgVar2.d;
            objArr[(objArr.length - 1) - i10] = mutablePutAllFromOtherNodeCell(xrgVar, iLowestOneBit2, i, az3Var, x9cVar);
            i10++;
            i9 ^= iLowestOneBit2;
        }
        while (i7 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i7);
            int i11 = i8 * 2;
            if (xrgVar.hasEntryAt$runtime_release(iLowestOneBit3)) {
                int iEntryKeyIndex$runtime_release = xrgVar.entryKeyIndex$runtime_release(iLowestOneBit3);
                xrgVar2.d[i11] = xrgVar.keyAtIndex(iEntryKeyIndex$runtime_release);
                xrgVar2.d[i11 + 1] = xrgVar.valueAtKeyIndex(iEntryKeyIndex$runtime_release);
                if (hasEntryAt$runtime_release(iLowestOneBit3)) {
                    az3Var.setCount(az3Var.getCount() + 1);
                }
            } else {
                int iEntryKeyIndex$runtime_release2 = entryKeyIndex$runtime_release(iLowestOneBit3);
                xrgVar2.d[i11] = keyAtIndex(iEntryKeyIndex$runtime_release2);
                xrgVar2.d[i11 + 1] = valueAtKeyIndex(iEntryKeyIndex$runtime_release2);
            }
            i8++;
            i7 ^= iLowestOneBit3;
        }
        if (elementsIdentityEquals(xrgVar2)) {
            return this;
        }
        return xrgVar.elementsIdentityEquals(xrgVar2) ? xrgVar : xrgVar2;
    }

    @k1b
    public final xrg<K, V> mutableRemove(int i, K k, int i2, @dza x9c<K, V> x9cVar) {
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            return t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release)) ? mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime_release, iIndexSegment, x9cVar) : this;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        return mutableReplaceNode(xrgVarNodeAtIndex$runtime_release, i2 == 30 ? xrgVarNodeAtIndex$runtime_release.mutableCollisionRemove(k, x9cVar) : xrgVarNodeAtIndex$runtime_release.mutableRemove(i, k, i2 + 5, x9cVar), iNodeIndex$runtime_release, iIndexSegment, x9cVar.getOwnership());
    }

    @dza
    public final xrg<K, V> nodeAtIndex$runtime_release(int i) {
        Object obj = this.d[i];
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (xrg) obj;
    }

    public final int nodeIndex$runtime_release(int i) {
        return (this.d.length - 1) - Integer.bitCount((i - 1) & this.b);
    }

    @k1b
    public final b<K, V> put(int i, K k, V v, int i2) {
        b<K, V> bVarPut;
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            if (!t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release))) {
                return moveEntryToNode(iEntryKeyIndex$runtime_release, iIndexSegment, i, k, v, i2).asInsertResult();
            }
            if (valueAtKeyIndex(iEntryKeyIndex$runtime_release) == v) {
                return null;
            }
            return updateValueAtIndex(iEntryKeyIndex$runtime_release, v).asUpdateResult();
        }
        if (!hasNodeAt(iIndexSegment)) {
            return insertEntryAt(iIndexSegment, k, v).asInsertResult();
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            bVarPut = xrgVarNodeAtIndex$runtime_release.collisionPut(k, v);
            if (bVarPut == null) {
                return null;
            }
        } else {
            bVarPut = xrgVarNodeAtIndex$runtime_release.put(i, k, v, i2 + 5);
            if (bVarPut == null) {
                return null;
            }
        }
        bVarPut.setNode(updateNodeAtIndex(iNodeIndex$runtime_release, iIndexSegment, bVarPut.getNode()));
        return bVarPut;
    }

    @k1b
    public final xrg<K, V> remove(int i, K k, int i2) {
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            return t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release)) ? removeEntryAtIndex(iEntryKeyIndex$runtime_release, iIndexSegment) : this;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        return replaceNode(xrgVarNodeAtIndex$runtime_release, i2 == 30 ? xrgVarNodeAtIndex$runtime_release.collisionRemove(k) : xrgVarNodeAtIndex$runtime_release.remove(i, k, i2 + 5), iNodeIndex$runtime_release, iIndexSegment);
    }

    private final xrg<K, V> collisionRemove(K k, V v) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (t08.areEqual(k, keyAtIndex(first)) && t08.areEqual(v, valueAtKeyIndex(first))) {
                    return collisionRemoveEntryAtIndex(first);
                }
                if (first != last) {
                    first += step;
                }
            }
        }
        return this;
    }

    private final xrg<K, V> mutableCollisionRemove(K k, V v, x9c<K, V> x9cVar) {
        ju7 ju7VarStep = y6d.step(y6d.until(0, this.d.length), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (t08.areEqual(k, keyAtIndex(first)) && t08.areEqual(v, valueAtKeyIndex(first))) {
                    return mutableCollisionRemoveEntryAtIndex(first, x9cVar);
                }
                if (first != last) {
                    first += step;
                }
            }
        }
        return this;
    }

    public xrg(int i, int i2, @dza Object[] objArr) {
        this(i, i2, objArr, null);
    }

    @k1b
    public final xrg<K, V> mutableRemove(int i, K k, V v, int i2, @dza x9c<K, V> x9cVar) {
        xrg<K, V> xrgVarMutableRemove;
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            return (t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release)) && t08.areEqual(v, valueAtKeyIndex(iEntryKeyIndex$runtime_release))) ? mutableRemoveEntryAtIndex(iEntryKeyIndex$runtime_release, iIndexSegment, x9cVar) : this;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            xrgVarMutableRemove = xrgVarNodeAtIndex$runtime_release.mutableCollisionRemove(k, v, x9cVar);
        } else {
            xrgVarMutableRemove = xrgVarNodeAtIndex$runtime_release.mutableRemove(i, k, v, i2 + 5, x9cVar);
        }
        return mutableReplaceNode(xrgVarNodeAtIndex$runtime_release, xrgVarMutableRemove, iNodeIndex$runtime_release, iIndexSegment, x9cVar.getOwnership());
    }

    @k1b
    public final xrg<K, V> remove(int i, K k, V v, int i2) {
        xrg<K, V> xrgVarRemove;
        int iIndexSegment = 1 << esg.indexSegment(i, i2);
        if (hasEntryAt$runtime_release(iIndexSegment)) {
            int iEntryKeyIndex$runtime_release = entryKeyIndex$runtime_release(iIndexSegment);
            return (t08.areEqual(k, keyAtIndex(iEntryKeyIndex$runtime_release)) && t08.areEqual(v, valueAtKeyIndex(iEntryKeyIndex$runtime_release))) ? removeEntryAtIndex(iEntryKeyIndex$runtime_release, iIndexSegment) : this;
        }
        if (!hasNodeAt(iIndexSegment)) {
            return this;
        }
        int iNodeIndex$runtime_release = nodeIndex$runtime_release(iIndexSegment);
        xrg<K, V> xrgVarNodeAtIndex$runtime_release = nodeAtIndex$runtime_release(iNodeIndex$runtime_release);
        if (i2 == 30) {
            xrgVarRemove = xrgVarNodeAtIndex$runtime_release.collisionRemove(k, v);
        } else {
            xrgVarRemove = xrgVarNodeAtIndex$runtime_release.remove(i, k, v, i2 + 5);
        }
        return replaceNode(xrgVarNodeAtIndex$runtime_release, xrgVarRemove, iNodeIndex$runtime_release, iIndexSegment);
    }
}
