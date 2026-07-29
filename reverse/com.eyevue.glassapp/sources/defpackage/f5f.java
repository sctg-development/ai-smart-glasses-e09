package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,4151:1\n82#2,3:4152\n33#2,4:4155\n85#2,2:4159\n38#2:4161\n87#2:4162\n1#3:4163\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n*L\n3941#1:4152,3\n3941#1:4155,4\n3941#1:4159,2\n3941#1:4161\n3941#1:4162\n*E\n"})
public final class f5f {
    public static final int a = -2;
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 1073741824;
    public static final int i = 536870912;
    public static final int j = 29;
    public static final int k = 268435456;
    public static final int l = 28;
    public static final int m = 134217728;
    public static final int n = 67108864;
    public static final int o = 28;
    public static final int p = 67108863;
    public static final int q = 32;
    public static final int r = 32;
    public static final int s = -3;

    public static /* synthetic */ List a(int[] iArr, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iArr.length;
        }
        return dataAnchors(iArr, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void add(soa<toa> soaVar, int i2, int i3) {
        toa toaVar = soaVar.get(i2);
        if (toaVar == null) {
            toaVar = new toa(0, 1, null);
            soaVar.set(i2, toaVar);
        }
        toaVar.add(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAux(int[] iArr, int i2) {
        int i3 = (i2 * 5) + 1;
        iArr[i3] = iArr[i3] | 268435456;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int auxIndex(int[] iArr, int i2) {
        int i3 = i2 * 5;
        if (i3 >= iArr.length) {
            return iArr.length;
        }
        return countOneBits(iArr[i3 + 1] >> 29) + iArr[i3 + 4];
    }

    public static /* synthetic */ List b(int[] iArr, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iArr.length;
        }
        return groupSizes(iArr, i2);
    }

    public static /* synthetic */ List c(int[] iArr, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iArr.length;
        }
        return keys(iArr, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean containsAnyMark(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 201326592) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean containsMark(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int countOneBits(int i2) {
        switch (i2) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static /* synthetic */ List d(int[] iArr, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iArr.length;
        }
        return nodeCounts(iArr, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int dataAnchor(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> dataAnchors(int[] iArr, int i2) {
        return slice(iArr, y6d.step(y6d.until(4, i2), 5));
    }

    public static /* synthetic */ List e(int[] iArr, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = iArr.length;
        }
        return parentAnchors(iArr, i2);
    }

    private static final <T> int fastIndexOf(ArrayList<T> arrayList, gm6<? super T, Boolean> gm6Var) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (gm6Var.invoke(arrayList.get(i2)).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    private static final <T> T fastLastOrNull(ArrayList<T> arrayList, gm6<? super T, Boolean> gm6Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            T t = arrayList.get(size);
            if (gm6Var.invoke(t).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ao find(ArrayList<ao> arrayList, int i2, int i3) {
        int iSearch = search(arrayList, i2, i3);
        if (iSearch >= 0) {
            return arrayList.get(iSearch);
        }
        return null;
    }

    private static final ao getOrAdd(ArrayList<ao> arrayList, int i2, int i3, dm6<ao> dm6Var) {
        int iSearch = search(arrayList, i2, i3);
        if (iSearch >= 0) {
            return arrayList.get(iSearch);
        }
        ao aoVarInvoke = dm6Var.invoke();
        arrayList.add(-(iSearch + 1), aoVarInvoke);
        return aoVarInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int groupInfo(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int groupSize(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> groupSizes(int[] iArr, int i2) {
        return slice(iArr, y6d.step(y6d.until(3, i2), 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasAux(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 268435456) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasMark(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 134217728) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasObjectKey(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 536870912) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initGroup(int[] iArr, int i2, int i3, boolean z, boolean z2, boolean z3, int i4, int i5) {
        int i6 = z ? 1073741824 : 0;
        int i7 = z2 ? 536870912 : 0;
        int i8 = z3 ? 268435456 : 0;
        int i9 = i2 * 5;
        iArr[i9] = i3;
        iArr[i9 + 1] = i6 | i7 | i8;
        iArr[i9 + 2] = i4;
        iArr[i9 + 3] = 0;
        iArr[i9 + 4] = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isNode(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 1073741824) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int key(int[] iArr, int i2) {
        return iArr[i2 * 5];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> keys(int[] iArr, int i2) {
        return slice(iArr, y6d.step(y6d.until(0, i2), 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int locationOf(ArrayList<ao> arrayList, int i2, int i3) {
        int iSearch = search(arrayList, i2, i3);
        return iSearch >= 0 ? iSearch : -(iSearch + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nodeCount(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 1] & p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> nodeCounts(int[] iArr, int i2) {
        List<Integer> listSlice = slice(iArr, y6d.step(y6d.until(1, i2), 5));
        ArrayList arrayList = new ArrayList(listSlice.size());
        int size = listSlice.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(Integer.valueOf(listSlice.get(i3).intValue() & p));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nodeIndex(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int objectKeyIndex(int[] iArr, int i2) {
        int i3 = i2 * 5;
        return iArr[i3 + 4] + countOneBits(iArr[i3 + 1] >> 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int parentAnchor(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> parentAnchors(int[] iArr, int i2) {
        return slice(iArr, y6d.step(y6d.until(2, i2), 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int search(ArrayList<ao> arrayList, int i2, int i3) {
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int location$runtime_release = arrayList.get(i5).getLocation$runtime_release();
            if (location$runtime_release < 0) {
                location$runtime_release += i3;
            }
            int iCompare = t08.compare(location$runtime_release, i2);
            if (iCompare < 0) {
                i4 = i5 + 1;
            } else {
                if (iCompare <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    private static final List<Integer> slice(int[] iArr, Iterable<Integer> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int slotAnchor(int[] iArr, int i2) {
        int i3 = i2 * 5;
        return iArr[i3 + 4] + countOneBits(iArr[i3 + 1] >> 28);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summarize(String str, int i2) {
        String strReplace$default = ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(ulf.replace$default(str, "androidx.", "a.", false, 4, (Object) null), "compose.", "c.", false, 4, (Object) null), "runtime.", "r.", false, 4, (Object) null), "internal.", "ι.", false, 4, (Object) null), "ui.", "u.", false, 4, (Object) null), "Modifier", "μ", false, 4, (Object) null), "material.", "m.", false, 4, (Object) null), "Function", "λ", false, 4, (Object) null), "OpaqueKey", "κ", false, 4, (Object) null), "MutableState", "σ", false, 4, (Object) null);
        String strSubstring = strReplace$default.substring(0, Math.min(i2, strReplace$default.length()));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateContainsMark(int[] iArr, int i2, boolean z) {
        int i3 = (i2 * 5) + 1;
        if (z) {
            iArr[i3] = iArr[i3] | 67108864;
        } else {
            iArr[i3] = iArr[i3] & (-67108865);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateDataAnchor(int[] iArr, int i2, int i3) {
        iArr[(i2 * 5) + 4] = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateGroupKey(int[] iArr, int i2, int i3) {
        iArr[i2 * 5] = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateGroupSize(int[] iArr, int i2, int i3) {
        qm2.runtimeCheck(i3 >= 0);
        iArr[(i2 * 5) + 3] = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMark(int[] iArr, int i2, boolean z) {
        int i3 = (i2 * 5) + 1;
        if (z) {
            iArr[i3] = iArr[i3] | 134217728;
        } else {
            iArr[i3] = iArr[i3] & (-134217729);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateNodeCount(int[] iArr, int i2, int i3) {
        qm2.runtimeCheck(i3 >= 0 && i3 < 67108863);
        int i4 = (i2 * 5) + 1;
        iArr[i4] = i3 | (iArr[i4] & (-67108864));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateParentAnchor(int[] iArr, int i2, int i3) {
        iArr[(i2 * 5) + 2] = i3;
    }
}
