package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n+ 4 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n1#1,4582:1\n4184#1,8:4591\n4184#1,8:4606\n4551#1,7:4615\n4551#1,7:4630\n1#2:4583\n2272#3,7:4584\n2280#3:4599\n2262#3,6:4600\n2269#3:4614\n158#4,8:4622\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n4166#1:4591,8\n4221#1:4606,8\n4241#1:4615,7\n4559#1:4630,7\n4157#1:4584,7\n4157#1:4599\n4212#1:4600,6\n4212#1:4614\n4404#1:4622,8\n*E\n"})
public final class qm2 {

    @k1b
    public static go2 a = null;
    public static final int b = 100;
    public static final int c = 125;
    public static final int d = -127;
    public static final int e = 200;
    public static final int g = 201;
    public static final int i = 202;
    public static final int k = 203;
    public static final int m = 204;
    public static final int o = 206;
    public static final int q = 207;
    public static final int r = -2;

    @dza
    public static final Object f = new pob("provider");

    @dza
    public static final Object h = new pob("provider");

    @dza
    public static final Object j = new pob("compositionLocalMap");

    @dza
    public static final Object l = new pob("providerValues");

    @dza
    public static final Object n = new pob("providers");

    @dza
    public static final Object p = new pob("reference");

    @dza
    public static final Comparator<n18> s = new Comparator() { // from class: pm2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return qm2.InvalidationLocationAscending$lambda$15((n18) obj, (n18) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final int InvalidationLocationAscending$lambda$15(n18 n18Var, n18 n18Var2) {
        return t08.compare(n18Var.getLocation(), n18Var2.getLocation());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean asBool(int i2) {
        return i2 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int asInt(boolean z) {
        return z ? 1 : 0;
    }

    @pl2
    public static final <T> T cache(@dza jm2 jm2Var, boolean z, @dza dm6<? extends T> dm6Var) {
        T t = (T) jm2Var.rememberedValue();
        if (!z && t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Object> collectNodesFrom(d5f d5fVar, ao aoVar) {
        ArrayList arrayList = new ArrayList();
        c5f c5fVarOpenReader = d5fVar.openReader();
        try {
            collectNodesFrom$lambda$10$collectFromGroup(c5fVarOpenReader, arrayList, d5fVar.anchorIndex(aoVar));
            u1h u1hVar = u1h.a;
            return arrayList;
        } finally {
            c5fVarOpenReader.close();
        }
    }

    private static final void collectNodesFrom$lambda$10$collectFromGroup(c5f c5fVar, List<Object> list, int i2) {
        if (c5fVar.isNode(i2)) {
            list.add(c5fVar.node(i2));
            return;
        }
        int iGroupSize = i2 + 1;
        int iGroupSize2 = i2 + c5fVar.groupSize(i2);
        while (iGroupSize < iGroupSize2) {
            collectNodesFrom$lambda$10$collectFromGroup(c5fVar, list, iGroupSize);
            iGroupSize += c5fVar.groupSize(iGroupSize);
        }
    }

    public static final void composeImmediateRuntimeError(@dza String str) {
        throw new am2("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    @dza
    public static final Void composeRuntimeError(@dza String str) {
        throw new am2("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void deactivateCurrentGroup(@dza g5f g5fVar, @dza bgd bgdVar) {
        int iAnchorIndex;
        int slotsSize;
        int currentGroup = g5fVar.getCurrentGroup();
        int currentGroupEnd = g5fVar.getCurrentGroupEnd();
        while (currentGroup < currentGroupEnd) {
            Object objNode = g5fVar.node(currentGroup);
            if (objNode instanceof zl2) {
                bgdVar.deactivating((zl2) objNode, g5fVar.getSlotsSize() - g5fVar.slotsStartIndex$runtime_release(currentGroup), -1, -1);
            }
            int iSlotIndex = g5fVar.slotIndex(g5fVar.b, g5fVar.groupIndexToAddress(currentGroup));
            int i2 = currentGroup + 1;
            int iDataIndex = g5fVar.dataIndex(g5fVar.b, g5fVar.groupIndexToAddress(i2));
            for (int i3 = iSlotIndex; i3 < iDataIndex; i3++) {
                int i4 = i3 - iSlotIndex;
                Object obj = g5fVar.c[g5fVar.dataIndexToDataAddress(i3)];
                if (obj instanceof dgd) {
                    dgd dgdVar = (dgd) obj;
                    cgd wrapped = dgdVar.getWrapped();
                    if (!(wrapped instanceof zqd)) {
                        removeData(g5fVar, currentGroup, i4, obj);
                        int slotsSize2 = g5fVar.getSlotsSize() - i4;
                        ao after = dgdVar.getAfter();
                        if (after == null || !after.getValid()) {
                            iAnchorIndex = -1;
                            slotsSize = -1;
                        } else {
                            iAnchorIndex = g5fVar.anchorIndex(after);
                            slotsSize = g5fVar.getSlotsSize() - g5fVar.slotsEndAllIndex$runtime_release(iAnchorIndex);
                        }
                        bgdVar.forgetting(wrapped, slotsSize2, iAnchorIndex, slotsSize);
                    }
                } else if (obj instanceof nad) {
                    removeData(g5fVar, currentGroup, i4, obj);
                    ((nad) obj).release();
                }
            }
            currentGroup = i2;
        }
    }

    private static final int distanceFrom(c5f c5fVar, int i2, int i3) {
        int i4 = 0;
        while (i2 > 0 && i2 != i3) {
            i2 = c5fVar.parent(i2);
            i4++;
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<n18> filterToRange(List<n18> list, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        for (int iFindInsertLocation = findInsertLocation(list, i2); iFindInsertLocation < list.size(); iFindInsertLocation++) {
            n18 n18Var = list.get(iFindInsertLocation);
            if (n18Var.getLocation() >= i3) {
                break;
            }
            arrayList.add(n18Var);
        }
        return arrayList;
    }

    private static final int findInsertLocation(List<n18> list, int i2) {
        int iFindLocation = findLocation(list, i2);
        return iFindLocation < 0 ? -(iFindLocation + 1) : iFindLocation;
    }

    private static final int findLocation(List<n18> list, int i2) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iCompare = t08.compare(list.get(i4).getLocation(), i2);
            if (iCompare < 0) {
                i3 = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n18 firstInRange(List<n18> list, int i2, int i3) {
        int iFindInsertLocation = findInsertLocation(list, i2);
        if (iFindInsertLocation >= list.size()) {
            return null;
        }
        n18 n18Var = list.get(iFindInsertLocation);
        if (n18Var.getLocation() < i3) {
            return n18Var;
        }
        return null;
    }

    @dza
    public static final Object getCompositionLocalMap() {
        return j;
    }

    @o1d
    public static /* synthetic */ void getCompositionLocalMap$annotations() {
    }

    @o1d
    public static /* synthetic */ void getCompositionLocalMapKey$annotations() {
    }

    private static /* synthetic */ void getCompositionTracer$annotations() {
    }

    @dza
    public static final Object getInvocation() {
        return f;
    }

    @o1d
    public static /* synthetic */ void getInvocation$annotations() {
    }

    @o1d
    public static /* synthetic */ void getInvocationKey$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getJoinedKey(ee8 ee8Var) {
        return ee8Var.getObjectKey() != null ? new f78(Integer.valueOf(ee8Var.getKey()), ee8Var.getObjectKey()) : Integer.valueOf(ee8Var.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getKey(Object obj, Object obj2, Object obj3) {
        f78 f78Var = obj instanceof f78 ? (f78) obj : null;
        if (f78Var == null) {
            return null;
        }
        if ((!t08.areEqual(f78Var.getLeft(), obj2) || !t08.areEqual(f78Var.getRight(), obj3)) && (obj = getKey(f78Var.getLeft(), obj2, obj3)) == null) {
            obj = getKey(f78Var.getRight(), obj2, obj3);
        }
        return obj;
    }

    @dza
    public static final Object getProvider() {
        return h;
    }

    @o1d
    public static /* synthetic */ void getProvider$annotations() {
    }

    @o1d
    public static /* synthetic */ void getProviderKey$annotations() {
    }

    @dza
    public static final Object getProviderMaps() {
        return n;
    }

    @o1d
    public static /* synthetic */ void getProviderMaps$annotations() {
    }

    @o1d
    public static /* synthetic */ void getProviderMapsKey$annotations() {
    }

    @dza
    public static final Object getProviderValues() {
        return l;
    }

    @o1d
    public static /* synthetic */ void getProviderValues$annotations() {
    }

    @o1d
    public static /* synthetic */ void getProviderValuesKey$annotations() {
    }

    @dza
    public static final Object getReference() {
        return p;
    }

    @o1d
    public static /* synthetic */ void getReference$annotations() {
    }

    @o1d
    public static /* synthetic */ void getReferenceKey$annotations() {
    }

    @o1d
    public static /* synthetic */ void getReuseKey$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void insertIfMissing(List<n18> list, int i2, nad nadVar, Object obj) {
        int iFindLocation = findLocation(list, i2);
        if (iFindLocation < 0) {
            int i3 = -(iFindLocation + 1);
            if (!(obj instanceof zz3)) {
                obj = null;
            }
            list.add(i3, new n18(nadVar, i2, obj));
            return;
        }
        n18 n18Var = list.get(iFindLocation);
        if (!(obj instanceof zz3)) {
            n18Var.setInstances(null);
            return;
        }
        Object instances = n18Var.getInstances();
        if (instances == null) {
            n18Var.setInstances(obj);
        } else if (instances instanceof eqa) {
            ((eqa) instances).add(obj);
        } else {
            n18Var.setInstances(p5e.mutableScatterSetOf(instances, obj));
        }
    }

    public static final boolean isAfterFirstChild(@dza g5f g5fVar) {
        return g5fVar.getCurrentGroup() > g5fVar.getParent() + 1;
    }

    @pl2
    public static final boolean isTraceInProgress() {
        go2 go2Var = a;
        return go2Var != null && go2Var.isTraceInProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> cqa<K, Object> multiMap(int i2) {
        return dqa.m1469constructorimpl(new cqa(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nearestCommonRootOf(c5f c5fVar, int i2, int i3, int i4) {
        if (i2 == i3) {
            return i2;
        }
        if (i2 == i4 || i3 == i4) {
            return i4;
        }
        if (c5fVar.parent(i2) == i3) {
            return i3;
        }
        if (c5fVar.parent(i3) == i2) {
            return i2;
        }
        if (c5fVar.parent(i2) == c5fVar.parent(i3)) {
            return c5fVar.parent(i2);
        }
        int iDistanceFrom = distanceFrom(c5fVar, i2, i4);
        int iDistanceFrom2 = distanceFrom(c5fVar, i3, i4);
        int i5 = iDistanceFrom - iDistanceFrom2;
        for (int i6 = 0; i6 < i5; i6++) {
            i2 = c5fVar.parent(i2);
        }
        int i7 = iDistanceFrom2 - iDistanceFrom;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = c5fVar.parent(i3);
        }
        while (i2 != i3) {
            i2 = c5fVar.parent(i2);
            i3 = c5fVar.parent(i3);
        }
        return i2;
    }

    public static final void removeCurrentGroup(@dza g5f g5fVar, @dza bgd bgdVar) {
        int slotsSize;
        int iDataIndex = g5fVar.dataIndex(g5fVar.b, g5fVar.groupIndexToAddress(g5fVar.getCurrentGroup() + g5fVar.groupSize(g5fVar.getCurrentGroup())));
        for (int iDataIndex2 = g5fVar.dataIndex(g5fVar.b, g5fVar.groupIndexToAddress(g5fVar.getCurrentGroup())); iDataIndex2 < iDataIndex; iDataIndex2++) {
            Object obj = g5fVar.c[g5fVar.dataIndexToDataAddress(iDataIndex2)];
            int iAnchorIndex = -1;
            if (obj instanceof zl2) {
                bgdVar.releasing((zl2) obj, g5fVar.getSlotsSize() - iDataIndex2, -1, -1);
            }
            if (obj instanceof dgd) {
                int slotsSize2 = g5fVar.getSlotsSize() - iDataIndex2;
                dgd dgdVar = (dgd) obj;
                ao after = dgdVar.getAfter();
                if (after == null || !after.getValid()) {
                    slotsSize = -1;
                } else {
                    iAnchorIndex = g5fVar.anchorIndex(after);
                    slotsSize = g5fVar.getSlotsSize() - g5fVar.slotsEndAllIndex$runtime_release(iAnchorIndex);
                }
                bgdVar.forgetting(dgdVar.getWrapped(), slotsSize2, iAnchorIndex, slotsSize);
            }
            if (obj instanceof nad) {
                ((nad) obj).release();
            }
        }
        g5fVar.removeGroup();
    }

    private static final void removeData(g5f g5fVar, int i2, int i3, Object obj) {
        if (obj == g5fVar.set(i2, i3, jm2.a.getEmpty())) {
            return;
        }
        composeImmediateRuntimeError("Slot table is out of sync");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n18 removeLocation(List<n18> list, int i2) {
        int iFindLocation = findLocation(list, i2);
        if (iFindLocation >= 0) {
            return list.remove(iFindLocation);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void removeRange(List<n18> list, int i2, int i3) {
        int iFindInsertLocation = findInsertLocation(list, i2);
        while (iFindInsertLocation < list.size() && list.get(iFindInsertLocation).getLocation() < i3) {
            list.remove(iFindInsertLocation);
        }
    }

    public static final void runtimeCheck(boolean z, @dza dm6<String> dm6Var) {
        if (z) {
            return;
        }
        composeImmediateRuntimeError(dm6Var.invoke());
    }

    @pl2
    public static final void sourceInformation(@dza jm2 jm2Var, @dza String str) {
        jm2Var.sourceInformation(str);
    }

    @pl2
    public static final void sourceInformationMarkerEnd(@dza jm2 jm2Var) {
        jm2Var.sourceInformationMarkerEnd();
    }

    @pl2
    public static final void sourceInformationMarkerStart(@dza jm2 jm2Var, int i2, @dza String str) {
        jm2Var.sourceInformationMarkerStart(i2, str);
    }

    @pl2
    public static final void traceEventEnd() {
        go2 go2Var = a;
        if (go2Var != null) {
            go2Var.traceEventEnd();
        }
    }

    public static final <R> void withAfterAnchorInfo(@dza g5f g5fVar, @k1b ao aoVar, @dza wm6<? super Integer, ? super Integer, ? extends R> wm6Var) {
        int iAnchorIndex;
        int slotsSize;
        if (aoVar == null || !aoVar.getValid()) {
            iAnchorIndex = -1;
            slotsSize = -1;
        } else {
            iAnchorIndex = g5fVar.anchorIndex(aoVar);
            slotsSize = g5fVar.getSlotsSize() - g5fVar.slotsEndAllIndex$runtime_release(iAnchorIndex);
        }
        wm6Var.invoke(Integer.valueOf(iAnchorIndex), Integer.valueOf(slotsSize));
    }

    public static final boolean isAfterFirstChild(@dza c5f c5fVar) {
        return c5fVar.getCurrentGroup() > c5fVar.getParent() + 1;
    }

    public static final void runtimeCheck(boolean z) {
        if (z) {
            return;
        }
        composeImmediateRuntimeError("Check failed");
    }

    @pl2
    public static final void traceEventStart(int i2, int i3, int i4, @dza String str) {
        go2 go2Var = a;
        if (go2Var != null) {
            go2Var.traceEventStart(i2, i3, i4, str);
        }
    }
}
