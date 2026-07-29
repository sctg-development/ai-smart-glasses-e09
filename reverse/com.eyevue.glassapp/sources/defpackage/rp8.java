package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 4 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1334:1\n55#1,9:1336\n77#1,4:1345\n1013#1:1362\n1014#1,3:1367\n77#1,4:1370\n77#1,4:1374\n77#1,4:1378\n1013#1:1389\n1014#1,3:1394\n77#1,4:1405\n77#1,4:1409\n1013#1:1430\n1014#1,3:1435\n77#1,4:1440\n77#1,4:1446\n77#1,4:1450\n1013#1:1471\n1014#1,3:1476\n77#1,4:1479\n77#1,4:1483\n1073#1,4:1489\n77#1,4:1493\n77#1,4:1497\n982#1,3:1501\n1000#1:1504\n985#1:1509\n986#1,9:1512\n1001#1:1528\n996#1:1529\n982#1,3:1530\n1000#1:1533\n985#1:1538\n986#1,9:1541\n1001#1:1557\n996#1:1558\n77#1,4:1559\n65#1:1573\n1046#1,11:1577\n1013#1:1588\n1014#1,3:1593\n1000#1:1596\n1001#1:1609\n1013#1:1638\n1014#1,3:1643\n26#2:1335\n26#2:1487\n26#2:1488\n246#3:1349\n243#3:1350\n243#3:1356\n246#3:1382\n243#3:1383\n243#3:1399\n246#3:1417\n243#3:1418\n243#3:1424\n246#3:1458\n243#3:1459\n243#3:1465\n1009#4:1351\n1008#4:1352\n1007#4:1354\n1009#4:1357\n1008#4:1358\n1007#4:1360\n1007#4:1363\n1008#4:1365\n1009#4:1384\n1008#4:1385\n1007#4:1387\n1007#4:1390\n1008#4:1392\n1007#4:1397\n1009#4:1400\n1008#4:1401\n1007#4:1403\n1009#4:1419\n1008#4:1420\n1007#4:1422\n1009#4:1425\n1008#4:1426\n1007#4:1428\n1007#4:1431\n1008#4:1433\n1007#4:1438\n1009#4:1460\n1008#4:1461\n1007#4:1463\n1009#4:1466\n1008#4:1467\n1007#4:1469\n1007#4:1472\n1008#4:1474\n1007#4:1589\n1008#4:1591\n1007#4:1634\n1008#4:1636\n1007#4:1639\n1008#4:1641\n114#5:1353\n107#5:1355\n114#5:1359\n107#5:1361\n107#5:1364\n114#5:1366\n114#5:1386\n107#5:1388\n107#5:1391\n114#5:1393\n107#5:1398\n114#5:1402\n107#5:1404\n114#5:1421\n107#5:1423\n114#5:1427\n107#5:1429\n107#5:1432\n114#5:1434\n107#5:1439\n114#5:1462\n107#5:1464\n114#5:1468\n107#5:1470\n107#5:1473\n114#5:1475\n107#5:1590\n114#5:1592\n107#5:1635\n114#5:1637\n107#5:1640\n114#5:1642\n12774#6,2:1413\n12541#6,2:1415\n12774#6,2:1444\n12583#6,2:1454\n12774#6,2:1456\n12583#6,2:1510\n12583#6,2:1539\n12774#6,2:1569\n12583#6,2:1571\n12744#6,2:1575\n51#7,4:1505\n56#7:1521\n33#7,6:1522\n51#7,4:1534\n56#7:1550\n33#7,6:1551\n33#7,6:1563\n51#7,6:1597\n33#7,6:1603\n51#7,6:1610\n33#7,6:1616\n51#7,6:1622\n33#7,6:1628\n1#8:1574\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n*L\n256#1:1336,9\n346#1:1345,4\n391#1:1362\n391#1:1367,3\n403#1:1370,4\n445#1:1374,4\n484#1:1378,4\n512#1:1389\n512#1:1394,3\n536#1:1405,4\n539#1:1409,4\n572#1:1430\n572#1:1435,3\n593#1:1440,4\n616#1:1446,4\n619#1:1450,4\n691#1:1471\n691#1:1476,3\n729#1:1479,4\n732#1:1483,4\n749#1:1489,4\n753#1:1493,4\n776#1:1497,4\n806#1:1501,3\n806#1:1504\n806#1:1509\n806#1:1512,9\n806#1:1528\n806#1:1529\n836#1:1530,3\n836#1:1533\n836#1:1538\n836#1:1541,9\n836#1:1557\n836#1:1558\n867#1:1559,4\n256#1:1573\n950#1:1577,11\n969#1:1588\n969#1:1593,3\n984#1:1596\n984#1:1609\n1026#1:1638\n1026#1:1643,3\n173#1:1335\n741#1:1487\n742#1:1488\n383#1:1349\n383#1:1350\n390#1:1356\n510#1:1382\n510#1:1383\n529#1:1399\n563#1:1417\n563#1:1418\n567#1:1424\n683#1:1458\n683#1:1459\n690#1:1465\n383#1:1351\n383#1:1352\n383#1:1354\n390#1:1357\n390#1:1358\n390#1:1360\n391#1:1363\n391#1:1365\n510#1:1384\n510#1:1385\n510#1:1387\n512#1:1390\n512#1:1392\n520#1:1397\n529#1:1400\n529#1:1401\n529#1:1403\n563#1:1419\n563#1:1420\n563#1:1422\n567#1:1425\n567#1:1426\n567#1:1428\n572#1:1431\n572#1:1433\n584#1:1438\n683#1:1460\n683#1:1461\n683#1:1463\n690#1:1466\n690#1:1467\n690#1:1469\n691#1:1472\n691#1:1474\n969#1:1589\n969#1:1591\n1013#1:1634\n1013#1:1636\n1026#1:1639\n1026#1:1641\n383#1:1353\n383#1:1355\n390#1:1359\n390#1:1361\n391#1:1364\n391#1:1366\n510#1:1386\n510#1:1388\n512#1:1391\n512#1:1393\n520#1:1398\n529#1:1402\n529#1:1404\n563#1:1421\n563#1:1423\n567#1:1427\n567#1:1429\n572#1:1432\n572#1:1434\n584#1:1439\n683#1:1462\n683#1:1464\n690#1:1468\n690#1:1470\n691#1:1473\n691#1:1475\n969#1:1590\n969#1:1592\n1013#1:1635\n1013#1:1637\n1026#1:1640\n1026#1:1642\n548#1:1413,2\n551#1:1415,2\n612#1:1444,2\n626#1:1454,2\n634#1:1456,2\n819#1:1510,2\n852#1:1539,2\n906#1:1569,2\n907#1:1571,2\n948#1:1575,2\n806#1:1505,4\n806#1:1521\n806#1:1522,6\n836#1:1534,4\n836#1:1550\n836#1:1551,6\n897#1:1563,6\n984#1:1597,6\n984#1:1603,6\n1000#1:1610,6\n1000#1:1616,6\n1000#1:1622,6\n1000#1:1628,6\n*E\n"})
public final class rp8 {
    public static final boolean a = false;
    public static final int b = Integer.MIN_VALUE;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
        }
    }

    @p9f({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt$measure$1$30\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1334:1\n33#2,6:1335\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt$measure$1$30\n*L\n914#1:1335,6\n*E\n"})
    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<wp8> a;
        public final /* synthetic */ qp8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<wp8> list, qp8 qp8Var) {
            super(1);
            this.a = list;
            this.b = qp8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List<wp8> list = this.a;
            qp8 qp8Var = this.b;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).place(aVar, qp8Var);
            }
            hdb.m2157attachToScopeimpl(this.b.getState().m1849getPlacementScopeInvalidatorzYiylxw$foundation_release());
        }
    }

    public static /* synthetic */ void a(List list, boolean z, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (!z) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                gm6Var.invoke(list.get(i2));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i3 = size2 - 1;
            gm6Var.invoke(list.get(size2));
            if (i3 < 0) {
                return;
            } else {
                size2 = i3;
            }
        }
    }

    @u55
    private static final List<wp8> calculateExtraItems(qp8 qp8Var, gm6<? super wp8, u1h> gm6Var, gm6<? super Integer, Boolean> gm6Var2, boolean z) {
        List<Integer> pinnedItems = qp8Var.getPinnedItems();
        ArrayList arrayList = null;
        if (z) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (gm6Var2.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        long jM3999getSpanRangelOCCd4c = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        wp8 wp8VarM4509getAndMeasurejy6DScQ = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iIntValue, jM3999getSpanRangelOCCd4c);
                        gm6Var.invoke(wp8VarM4509getAndMeasurejy6DScQ);
                        arrayList.add(wp8VarM4509getAndMeasurejy6DScQ);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iIntValue2 = pinnedItems.get(i2).intValue();
                if (gm6Var2.invoke(Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jM3999getSpanRangelOCCd4c2 = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    wp8 wp8VarM4509getAndMeasurejy6DScQ2 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iIntValue2, jM3999getSpanRangelOCCd4c2);
                    gm6Var.invoke(wp8VarM4509getAndMeasurejy6DScQ2);
                    arrayList.add(wp8VarM4509getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    private static final List<wp8> calculateVisibleItems(qp8 qp8Var, a60<wp8>[] a60VarArr, int[] iArr, int i) {
        int size = 0;
        for (a60<wp8> a60Var : a60VarArr) {
            size += a60Var.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (a60<wp8> a60Var2 : a60VarArr) {
                if (!a60Var2.isEmpty()) {
                    int length = a60VarArr.length;
                    int i2 = -1;
                    int i3 = Integer.MAX_VALUE;
                    for (int i4 = 0; i4 < length; i4++) {
                        wp8 wp8VarFirstOrNull = a60VarArr[i4].firstOrNull();
                        int index = wp8VarFirstOrNull != null ? wp8VarFirstOrNull.getIndex() : Integer.MAX_VALUE;
                        if (i3 > index) {
                            i2 = i4;
                            i3 = index;
                        }
                    }
                    wp8 wp8VarRemoveFirst = a60VarArr[i2].removeFirst();
                    if (wp8VarRemoveFirst.getLane() == i2) {
                        long jM1285constructorimpl = daf.m1285constructorimpl(wp8VarRemoveFirst.getLane(), wp8VarRemoveFirst.getSpan());
                        int iM4190maxInRangejy6DScQ = m4190maxInRangejy6DScQ(iArr, jM1285constructorimpl);
                        wp8VarRemoveFirst.position(iM4190maxInRangejy6DScQ, qp8Var.getResolvedSlots().getPositions()[i2], i);
                        arrayList.add(wp8VarRemoveFirst);
                        int i5 = (int) (jM1285constructorimpl & 4294967295L);
                        for (int i6 = (int) (jM1285constructorimpl >> 32); i6 < i5; i6++) {
                            iArr[i6] = wp8VarRemoveFirst.getMainAxisSizeWithSpacings() + iM4190maxInRangejy6DScQ;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    private static final String debugRender(a60<wp8>[] a60VarArr) {
        return "";
    }

    private static final void ensureIndicesInRange(qp8 qp8Var, int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            while (true) {
                if (iArr[length] < i && qp8Var.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(qp8Var, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !qp8Var.isFullSpan(qp8Var.getItemProvider(), iArr[length])) {
                qp8Var.getLaneInfo().setLane(iArr[length], length);
            }
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean z, gm6<? super T, u1h> gm6Var) {
        if (!z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                gm6Var.invoke(list.get(i));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            gm6Var.invoke(list.get(size2));
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    private static final int findPreviousItemIndex(qp8 qp8Var, int i, int i2) {
        return qp8Var.getLaneInfo().findPreviousItemIndex(i, i2);
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m4189forEachnIS5qE8(long j, gm6<? super Integer, u1h> gm6Var) {
        int i = (int) (j & 4294967295L);
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            gm6Var.invoke(Integer.valueOf(i2));
        }
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final <T> int indexOfMinBy(T[] tArr, gm6<? super T, Integer> gm6Var) {
        int length = tArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int iIntValue = gm6Var.invoke(tArr[i3]).intValue();
            if (i2 > iIntValue) {
                i = i3;
                i2 = iIntValue;
            }
        }
        return i;
    }

    public static final int indexOfMinValue(@dza int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i + 1;
            int i6 = iArr[i4];
            if (i5 <= i6 && i6 < i3) {
                i2 = i4;
                i3 = i6;
            }
        }
        return i2;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m4190maxInRangejy6DScQ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:342:0x073f  */
    @u55
    private static final up8 measure(qp8 qp8Var, int i, int[] iArr, int[] iArr2, boolean z) {
        int iIndexOf;
        int i2;
        int i3;
        int i4;
        int[] iArr3;
        qp8 qp8Var2;
        int i5;
        int i6;
        List listEmptyList;
        int i7;
        int i8;
        boolean z2;
        boolean z3;
        boolean z4;
        int[] iArr4;
        List<Integer> list;
        int i9;
        boolean z5;
        boolean z6;
        int i10;
        int[] gaps;
        int i11;
        qp8Var = qp8Var;
        int i12 = i;
        en8 measureScope = qp8Var.getMeasureScope();
        int itemCount = qp8Var.getItemProvider().getItemCount();
        if (itemCount <= 0 || qp8Var.getLaneCount() == 0) {
            int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(qp8Var.m3996getConstraintsmsEJaDk());
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(qp8Var.m3996getConstraintsmsEJaDk());
            qp8Var.getState().getItemAnimator$foundation_release().onMeasured(0, iM2964getMinWidthimpl, iM2963getMinHeightimpl, new ArrayList(), qp8Var.getMeasuredItemProvider().getKeyIndexMap(), qp8Var.getMeasuredItemProvider(), qp8Var.isVertical(), false, qp8Var.getLaneCount(), false, 0, 0, qp8Var.getCoroutineScope(), qp8Var.getGraphicsContext());
            long jM432getMinSizeToFitDisappearingItemsYbymL2g = qp8Var.getState().getItemAnimator$foundation_release().m432getMinSizeToFitDisappearingItemsYbymL2g();
            if (!xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g, xu7.b.m5253getZeroYbymL2g())) {
                iM2964getMinWidthimpl = nu2.m3483constrainWidthK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
                iM2963getMinHeightimpl = nu2.m3482constrainHeightK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
            }
            return new up8(iArr, iArr2, 0.0f, n.layout$default(measureScope, iM2964getMinWidthimpl, iM2963getMinHeightimpl, null, a.a, 4, null), false, qp8Var.isVertical(), false, qp8Var.getResolvedSlots(), qp8Var.getItemProvider().getSpanProvider(), measureScope, itemCount, t82.emptyList(), yu7.IntSize(ku2.m2964getMinWidthimpl(qp8Var.m3996getConstraintsmsEJaDk()), ku2.m2963getMinHeightimpl(qp8Var.m3996getConstraintsmsEJaDk())), -qp8Var.getBeforeContentPadding(), qp8Var.getMainAxisAvailableSize() + qp8Var.getAfterContentPadding(), qp8Var.getBeforeContentPadding(), qp8Var.getAfterContentPadding(), qp8Var.getMainAxisSpacing(), qp8Var.getCoroutineScope(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str = "copyOf(this, size)";
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, size)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        t08.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(this, size)");
        ensureIndicesInRange(qp8Var, iArrCopyOf, itemCount);
        offsetBy(iArrCopyOf2, -i12);
        int laneCount = qp8Var.getLaneCount();
        a60[] a60VarArr = new a60[laneCount];
        for (int i13 = 0; i13 < laneCount; i13++) {
            a60VarArr[i13] = new a60(16);
        }
        offsetBy(iArrCopyOf2, -qp8Var.getBeforeContentPadding());
        boolean z7 = false;
        while (true) {
            if (!measure$lambda$38$hasSpaceBeforeFirst(iArrCopyOf, iArrCopyOf2, qp8Var)) {
                iIndexOf = -1;
                break;
            }
            iIndexOf = indexOfMaxValue(iArrCopyOf);
            int i14 = iArrCopyOf[iIndexOf];
            int length = iArrCopyOf2.length;
            for (int i15 = 0; i15 < length; i15++) {
                if (iArrCopyOf[i15] != iArrCopyOf[iIndexOf]) {
                    int i16 = iArrCopyOf2[i15];
                    int i17 = iArrCopyOf2[iIndexOf];
                    if (i16 < i17) {
                        iArrCopyOf2[i15] = i17;
                    }
                }
            }
            int iFindPreviousItemIndex = findPreviousItemIndex(qp8Var, i14, iIndexOf);
            if (iFindPreviousItemIndex < 0) {
                break;
            }
            long jM3999getSpanRangelOCCd4c = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iFindPreviousItemIndex, iIndexOf);
            int i18 = (int) (4294967295L & jM3999getSpanRangelOCCd4c);
            en8 en8Var = measureScope;
            int i19 = itemCount;
            int i20 = (int) (jM3999getSpanRangelOCCd4c >> 32);
            int i21 = i18 - i20;
            qp8Var.getLaneInfo().setLane(iFindPreviousItemIndex, i21 != 1 ? -2 : i20);
            wp8 wp8VarM4509getAndMeasurejy6DScQ = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iFindPreviousItemIndex, jM3999getSpanRangelOCCd4c);
            int iM4190maxInRangejy6DScQ = m4190maxInRangejy6DScQ(iArrCopyOf2, jM3999getSpanRangelOCCd4c);
            int[] gaps2 = i21 != 1 ? qp8Var.getLaneInfo().getGaps(iFindPreviousItemIndex) : null;
            while (i20 < i18) {
                iArrCopyOf[i20] = iFindPreviousItemIndex;
                int mainAxisSizeWithSpacings = wp8VarM4509getAndMeasurejy6DScQ.getMainAxisSizeWithSpacings() + iM4190maxInRangejy6DScQ + (gaps2 == null ? 0 : gaps2[i20]);
                iArrCopyOf2[i20] = mainAxisSizeWithSpacings;
                if (qp8Var.getMainAxisAvailableSize() + mainAxisSizeWithSpacings <= 0) {
                    z7 = true;
                }
                i20++;
            }
            measureScope = en8Var;
            itemCount = i19;
        }
        int i22 = -qp8Var.getBeforeContentPadding();
        int i23 = iArrCopyOf2[0];
        if (i23 < i22) {
            i12 += i23;
            offsetBy(iArrCopyOf2, i22 - i23);
        }
        offsetBy(iArrCopyOf2, qp8Var.getBeforeContentPadding());
        int i24 = -1;
        if (iIndexOf == -1) {
            iIndexOf = a80.indexOf(iArrCopyOf, 0);
        }
        if (iIndexOf != -1 && measure$lambda$38$misalignedStart(iArrCopyOf, qp8Var, iArrCopyOf2, iIndexOf) && z) {
            qp8Var.getLaneInfo().reset();
            int length2 = iArrCopyOf.length;
            int[] iArr5 = new int[length2];
            int i25 = 0;
            while (i25 < length2) {
                iArr5[i25] = i24;
                i25++;
                i24 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr6 = new int[length3];
            for (int i26 = 0; i26 < length3; i26++) {
                iArr6[i26] = iArrCopyOf2[iIndexOf];
            }
            return measure(qp8Var, i12, iArr5, iArr6, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        t08.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(this, size)");
        int length4 = iArrCopyOf2.length;
        int[] iArr7 = new int[length4];
        for (int i27 = 0; i27 < length4; i27++) {
            iArr7[i27] = -iArrCopyOf2[i27];
        }
        int mainAxisSpacing = i22 + qp8Var.getMainAxisSpacing();
        int iCoerceAtLeast = y6d.coerceAtLeast(qp8Var.getMainAxisAvailableSize() + qp8Var.getAfterContentPadding(), 0);
        boolean z8 = z7;
        int iIndexOfMinValue$default = indexOfMinValue$default(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        int i28 = -1;
        boolean z9 = z8;
        while (iIndexOfMinValue$default != i28 && laneCount2 < qp8Var.getLaneCount()) {
            int i29 = iArrCopyOf3[iIndexOfMinValue$default];
            iIndexOfMinValue$default = indexOfMinValue(iArrCopyOf3, i29);
            laneCount2++;
            if (i29 >= 0) {
                long jM3999getSpanRangelOCCd4c2 = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), i29, iIndexOfMinValue$default);
                int i30 = i22;
                wp8 wp8VarM4509getAndMeasurejy6DScQ2 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(i29, jM3999getSpanRangelOCCd4c2);
                String str2 = str;
                int i31 = i12;
                int i32 = (int) (jM3999getSpanRangelOCCd4c2 & 4294967295L);
                int[] iArr8 = iArrCopyOf;
                int i33 = length4;
                int i34 = (int) (jM3999getSpanRangelOCCd4c2 >> 32);
                int i35 = i32 - i34;
                qp8Var.getLaneInfo().setLane(i29, i35 != 1 ? -2 : i34);
                int iM4190maxInRangejy6DScQ2 = m4190maxInRangejy6DScQ(iArr7, jM3999getSpanRangelOCCd4c2);
                for (int i36 = i34; i36 < i32; i36++) {
                    iArr7[i36] = wp8VarM4509getAndMeasurejy6DScQ2.getMainAxisSizeWithSpacings() + iM4190maxInRangejy6DScQ2;
                    iArrCopyOf3[i36] = i29;
                    a60VarArr[i36].addLast(wp8VarM4509getAndMeasurejy6DScQ2);
                }
                if (iM4190maxInRangejy6DScQ2 >= mainAxisSpacing || iArr7[i34] > mainAxisSpacing) {
                    i11 = 1;
                } else {
                    wp8VarM4509getAndMeasurejy6DScQ2.setVisible(false);
                    i11 = 1;
                    z9 = true;
                }
                laneCount2 = i35 != i11 ? qp8Var.getLaneCount() : laneCount2;
                i22 = i30;
                str = str2;
                i12 = i31;
                iArrCopyOf = iArr8;
                length4 = i33;
                i28 = -1;
            } else {
                i28 = -1;
                qp8Var = qp8Var;
            }
        }
        int i37 = i12;
        String str3 = str;
        int[] iArr9 = iArrCopyOf;
        int i38 = length4;
        int i39 = i22;
        loop9: while (true) {
            i2 = i38;
            int i40 = 0;
            while (true) {
                if (i40 >= i2) {
                    for (int i41 = 0; i41 < laneCount; i41++) {
                        if (!a60VarArr[i41].isEmpty()) {
                            i3 = itemCount;
                            i4 = 1;
                            break loop9;
                        }
                    }
                    break;
                }
                int i42 = iArr7[i40];
                if (i42 < iCoerceAtLeast || i42 <= 0) {
                    break;
                }
                i40++;
            }
            i4 = 1;
            int iIndexOfMinValue$default2 = indexOfMinValue$default(iArr7, 0, 1, null);
            int iMaxOrThrow = a80.maxOrThrow(iArrCopyOf3) + 1;
            i3 = itemCount;
            if (iMaxOrThrow >= i3) {
                break;
            }
            itemCount = i3;
            int i43 = iCoerceAtLeast;
            String str4 = str3;
            int i44 = i37;
            int i45 = i39;
            int[] iArr10 = iArr9;
            long jM3999getSpanRangelOCCd4c3 = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iMaxOrThrow, iIndexOfMinValue$default2);
            int i46 = (int) (jM3999getSpanRangelOCCd4c3 & 4294967295L);
            i38 = i2;
            int[] iArr11 = iArrCopyOf2;
            int i47 = (int) (jM3999getSpanRangelOCCd4c3 >> 32);
            int i48 = i46 - i47;
            qp8Var.getLaneInfo().setLane(iMaxOrThrow, i48 != 1 ? -2 : i47);
            wp8 wp8VarM4509getAndMeasurejy6DScQ3 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iMaxOrThrow, jM3999getSpanRangelOCCd4c3);
            int iM4190maxInRangejy6DScQ3 = m4190maxInRangejy6DScQ(iArr7, jM3999getSpanRangelOCCd4c3);
            if (i48 != 1) {
                gaps = qp8Var.getLaneInfo().getGaps(iMaxOrThrow);
                if (gaps == null) {
                    gaps = new int[qp8Var.getLaneCount()];
                }
            } else {
                gaps = null;
            }
            for (int i49 = i47; i49 < i46; i49++) {
                if (gaps != null) {
                    gaps[i49] = iM4190maxInRangejy6DScQ3 - iArr7[i49];
                }
                iArrCopyOf3[i49] = iMaxOrThrow;
                iArr7[i49] = iM4190maxInRangejy6DScQ3 + wp8VarM4509getAndMeasurejy6DScQ3.getMainAxisSizeWithSpacings();
                a60VarArr[i49].addLast(wp8VarM4509getAndMeasurejy6DScQ3);
            }
            qp8Var.getLaneInfo().setGaps(iMaxOrThrow, gaps);
            if (iM4190maxInRangejy6DScQ3 < mainAxisSpacing && iArr7[i47] <= mainAxisSpacing) {
                wp8VarM4509getAndMeasurejy6DScQ3.setVisible(false);
            }
            iArr9 = iArr10;
            str3 = str4;
            iArrCopyOf2 = iArr11;
            i39 = i45;
            i37 = i44;
            iCoerceAtLeast = i43;
        }
        int i50 = 0;
        while (i50 < laneCount) {
            a60 a60Var = a60VarArr[i50];
            while (a60Var.size() > i4 && !((wp8) a60Var.first()).isVisible()) {
                wp8 wp8Var = (wp8) a60Var.removeFirst();
                int[] gaps3 = wp8Var.getSpan() != i4 ? qp8Var.getLaneInfo().getGaps(wp8Var.getIndex()) : null;
                iArrCopyOf2[i50] = iArrCopyOf2[i50] - (wp8Var.getMainAxisSizeWithSpacings() + (gaps3 == null ? 0 : gaps3[i50]));
                i4 = 1;
            }
            wp8 wp8Var2 = (wp8) a60Var.firstOrNull();
            iArr9[i50] = wp8Var2 != null ? wp8Var2.getIndex() : -1;
            i50++;
            i4 = 1;
        }
        for (int i51 : iArrCopyOf3) {
            if (i51 == i3 - 1) {
                offsetBy(iArr7, -qp8Var.getMainAxisSpacing());
                break;
            }
        }
        int i52 = 0;
        while (true) {
            if (i52 >= i2) {
                int mainAxisAvailableSize = qp8Var.getMainAxisAvailableSize() - iArr7[indexOfMaxValue(iArr7)];
                offsetBy(iArrCopyOf2, -mainAxisAvailableSize);
                offsetBy(iArr7, mainAxisAvailableSize);
                boolean z10 = false;
                loop26: while (true) {
                    int length5 = iArrCopyOf2.length;
                    int i53 = 0;
                    while (true) {
                        if (i53 >= length5) {
                            iArr3 = iArr9;
                            break loop26;
                        }
                        if (iArrCopyOf2[i53] < qp8Var.getBeforeContentPadding()) {
                            break;
                        }
                        i53++;
                    }
                    int iIndexOfMinValue$default3 = indexOfMinValue$default(iArrCopyOf2, 0, 1, null);
                    int iIndexOfMaxValue = indexOfMaxValue(iArr9);
                    if (iIndexOfMinValue$default3 != iIndexOfMaxValue) {
                        if (iArrCopyOf2[iIndexOfMinValue$default3] == iArrCopyOf2[iIndexOfMaxValue]) {
                            iIndexOfMinValue$default3 = iIndexOfMaxValue;
                        } else {
                            z10 = true;
                        }
                    }
                    int i54 = iArr9[iIndexOfMinValue$default3];
                    if (i54 == -1) {
                        i54 = i3;
                    }
                    int iFindPreviousItemIndex2 = findPreviousItemIndex(qp8Var, i54, iIndexOfMinValue$default3);
                    if (iFindPreviousItemIndex2 < 0) {
                        iArr3 = iArr9;
                        if ((!z10 && !measure$lambda$38$misalignedStart(iArr3, qp8Var, iArrCopyOf2, iIndexOfMinValue$default3)) || !z) {
                            break;
                        }
                        qp8Var.getLaneInfo().reset();
                        int length6 = iArr3.length;
                        int[] iArr12 = new int[length6];
                        for (int i55 = 0; i55 < length6; i55++) {
                            iArr12[i55] = -1;
                        }
                        int length7 = iArrCopyOf2.length;
                        int[] iArr13 = new int[length7];
                        for (int i56 = 0; i56 < length7; i56++) {
                            iArr13[i56] = iArrCopyOf2[iIndexOfMinValue$default3];
                        }
                        return measure(qp8Var, i37, iArr12, iArr13, false);
                    }
                    int i57 = i37;
                    int[] iArr14 = iArr9;
                    int i58 = iCoerceAtLeast;
                    long jM3999getSpanRangelOCCd4c4 = qp8Var.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iFindPreviousItemIndex2, iIndexOfMinValue$default3);
                    boolean z11 = z10;
                    int i59 = i2;
                    int i60 = (int) (jM3999getSpanRangelOCCd4c4 & 4294967295L);
                    int[] iArr15 = iArrCopyOf3;
                    int i61 = (int) (jM3999getSpanRangelOCCd4c4 >> 32);
                    int i62 = i60 - i61;
                    qp8Var.getLaneInfo().setLane(iFindPreviousItemIndex2, i62 != 1 ? -2 : i61);
                    wp8 wp8VarM4509getAndMeasurejy6DScQ4 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iFindPreviousItemIndex2, jM3999getSpanRangelOCCd4c4);
                    int iM4190maxInRangejy6DScQ4 = m4190maxInRangejy6DScQ(iArrCopyOf2, jM3999getSpanRangelOCCd4c4);
                    int[] gaps4 = i62 != 1 ? qp8Var.getLaneInfo().getGaps(iFindPreviousItemIndex2) : null;
                    boolean z12 = z11;
                    for (int i63 = i61; i63 < i60; i63++) {
                        if (iArrCopyOf2[i63] != iM4190maxInRangejy6DScQ4) {
                            z12 = true;
                        }
                        a60VarArr[i63].addFirst(wp8VarM4509getAndMeasurejy6DScQ4);
                        iArr14[i63] = iFindPreviousItemIndex2;
                        iArrCopyOf2[i63] = iM4190maxInRangejy6DScQ4 + wp8VarM4509getAndMeasurejy6DScQ4.getMainAxisSizeWithSpacings() + (gaps4 == null ? 0 : gaps4[i63]);
                    }
                    iCoerceAtLeast = i58;
                    z10 = z12;
                    i37 = i57;
                    iArr9 = iArr14;
                    iArrCopyOf3 = iArr15;
                    i2 = i59;
                }
                if (!z10 || !z) {
                    qp8Var2 = qp8Var;
                    i5 = i37 + mainAxisAvailableSize;
                    int i64 = iArrCopyOf2[indexOfMinValue$default(iArrCopyOf2, 0, 1, null)];
                    if (i64 >= 0) {
                        break;
                    }
                    i5 += i64;
                    offsetBy(iArr7, i64);
                    offsetBy(iArrCopyOf2, -i64);
                    break;
                }
                qp8Var.getLaneInfo().reset();
                return measure(qp8Var, i37, iArr3, iArrCopyOf2, false);
            }
            if (iArr7[i52] >= qp8Var.getMainAxisAvailableSize()) {
                qp8Var2 = qp8Var;
                i2 = i2;
                iArrCopyOf3 = iArrCopyOf3;
                iCoerceAtLeast = iCoerceAtLeast;
                i5 = i37;
                iArr3 = iArr9;
                break;
            }
            i52++;
        }
        float scrollToBeConsumed$foundation_release = (fq9.getSign(Math.round(qp8Var.getState().getScrollToBeConsumed$foundation_release())) != fq9.getSign(i5) || Math.abs(Math.round(qp8Var.getState().getScrollToBeConsumed$foundation_release())) < Math.abs(i5)) ? qp8Var.getState().getScrollToBeConsumed$foundation_release() : i5;
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        t08.checkNotNullExpressionValue(iArrCopyOf4, str3);
        int length8 = iArrCopyOf4.length;
        for (int i65 = 0; i65 < length8; i65++) {
            iArrCopyOf4[i65] = -iArrCopyOf4[i65];
        }
        if (qp8Var.getBeforeContentPadding() > qp8Var.getMainAxisSpacing()) {
            for (int i66 = 0; i66 < laneCount; i66++) {
                a60 a60Var2 = a60VarArr[i66];
                int size = a60Var2.size();
                int i67 = 0;
                while (i67 < size) {
                    wp8 wp8Var3 = (wp8) a60Var2.get(i67);
                    int[] gaps5 = qp8Var.getLaneInfo().getGaps(wp8Var3.getIndex());
                    int mainAxisSizeWithSpacings2 = wp8Var3.getMainAxisSizeWithSpacings() + (gaps5 == null ? 0 : gaps5[i66]);
                    if (i67 == t82.getLastIndex(a60Var2) || (i10 = iArrCopyOf2[i66]) == 0 || i10 < mainAxisSizeWithSpacings2) {
                        break;
                    }
                    iArrCopyOf2[i66] = i10 - mainAxisSizeWithSpacings2;
                    i67++;
                    iArr3[i66] = ((wp8) a60Var2.get(i67)).getIndex();
                }
            }
        }
        int beforeContentPadding = qp8Var.getBeforeContentPadding() + qp8Var.getAfterContentPadding();
        int iM2962getMaxWidthimpl = qp8Var.isVertical() ? ku2.m2962getMaxWidthimpl(qp8Var.m3996getConstraintsmsEJaDk()) : nu2.m3483constrainWidthK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), a80.maxOrThrow(iArr7) + beforeContentPadding);
        int iM3482constrainHeightK40F9xA = qp8Var.isVertical() ? nu2.m3482constrainHeightK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), a80.maxOrThrow(iArr7) + beforeContentPadding) : ku2.m2961getMaxHeightimpl(qp8Var.m3996getConstraintsmsEJaDk());
        int iMin = (Math.min(qp8Var.isVertical() ? iM3482constrainHeightK40F9xA : iM2962getMaxWidthimpl, qp8Var.getMainAxisAvailableSize()) - qp8Var.getBeforeContentPadding()) + qp8Var.getAfterContentPadding();
        int i68 = iArrCopyOf4[0];
        List<Integer> pinnedItems = qp8Var.getPinnedItems();
        int size2 = pinnedItems.size() - 1;
        if (size2 >= 0) {
            int i69 = size2;
            int mainAxisSizeWithSpacings3 = i68;
            ArrayList arrayList = null;
            while (true) {
                int i70 = i69 - 1;
                int iIntValue = pinnedItems.get(i69).intValue();
                List<Integer> list2 = pinnedItems;
                int lane = qp8Var.getLaneInfo().getLane(iIntValue);
                i6 = iM3482constrainHeightK40F9xA;
                if (lane == -2 || lane == -1) {
                    int length9 = iArr3.length;
                    int i71 = 0;
                    while (true) {
                        if (i71 < length9) {
                            int i72 = length9;
                            if (iArr3[i71] > iIntValue) {
                                i71++;
                                length9 = i72;
                            }
                        }
                    }
                } else {
                    z6 = iArr3[lane] > iIntValue;
                }
                if (z6) {
                    long jM3999getSpanRangelOCCd4c5 = qp8Var2.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iIntValue, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    wp8 wp8VarM4509getAndMeasurejy6DScQ5 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iIntValue, jM3999getSpanRangelOCCd4c5);
                    mainAxisSizeWithSpacings3 -= wp8VarM4509getAndMeasurejy6DScQ5.getMainAxisSizeWithSpacings();
                    wp8VarM4509getAndMeasurejy6DScQ5.position(mainAxisSizeWithSpacings3, 0, iMin);
                    arrayList.add(wp8VarM4509getAndMeasurejy6DScQ5);
                }
                if (i70 < 0) {
                    break;
                }
                pinnedItems = list2;
                iM3482constrainHeightK40F9xA = i6;
                i69 = i70;
                iM2962getMaxWidthimpl = iM2962getMaxWidthimpl;
            }
            listEmptyList = arrayList;
        } else {
            iM2962getMaxWidthimpl = iM2962getMaxWidthimpl;
            i6 = iM3482constrainHeightK40F9xA;
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = t82.emptyList();
        }
        List<wp8> listCalculateVisibleItems = calculateVisibleItems(qp8Var2, a60VarArr, iArrCopyOf4, iMin);
        int mainAxisSizeWithSpacings4 = iArrCopyOf4[0];
        List<Integer> pinnedItems2 = qp8Var.getPinnedItems();
        int size3 = pinnedItems2.size();
        int i73 = 0;
        List listEmptyList2 = null;
        while (i73 < size3) {
            int iIntValue2 = pinnedItems2.get(i73).intValue();
            if (iIntValue2 < i3) {
                int lane2 = qp8Var.getLaneInfo().getLane(iIntValue2);
                if (lane2 == -2 || lane2 == -1) {
                    iArr4 = iArrCopyOf3;
                    int length10 = iArr4.length;
                    list = pinnedItems2;
                    int i74 = 0;
                    while (true) {
                        if (i74 < length10) {
                            i9 = size3;
                            if (iArr4[i74] < iIntValue2) {
                                i74++;
                                size3 = i9;
                            } else {
                                z5 = false;
                            }
                        } else {
                            i9 = size3;
                        }
                    }
                } else {
                    if (iArrCopyOf3[lane2] < iIntValue2) {
                        list = pinnedItems2;
                        i9 = size3;
                        iArr4 = iArrCopyOf3;
                    }
                    list = pinnedItems2;
                    i9 = size3;
                    iArr4 = iArrCopyOf3;
                    z5 = false;
                }
                z5 = true;
            } else {
                list = pinnedItems2;
                i9 = size3;
                iArr4 = iArrCopyOf3;
                z5 = false;
            }
            if (z5) {
                long jM3999getSpanRangelOCCd4c6 = qp8Var2.m3999getSpanRangelOCCd4c(qp8Var.getItemProvider(), iIntValue2, 0);
                if (listEmptyList2 == null) {
                    listEmptyList2 = new ArrayList();
                }
                List list3 = listEmptyList2;
                wp8 wp8VarM4509getAndMeasurejy6DScQ6 = qp8Var.getMeasuredItemProvider().m4509getAndMeasurejy6DScQ(iIntValue2, jM3999getSpanRangelOCCd4c6);
                wp8VarM4509getAndMeasurejy6DScQ6.position(mainAxisSizeWithSpacings4, 0, iMin);
                mainAxisSizeWithSpacings4 += wp8VarM4509getAndMeasurejy6DScQ6.getMainAxisSizeWithSpacings();
                list3.add(wp8VarM4509getAndMeasurejy6DScQ6);
                listEmptyList2 = list3;
            }
            i73++;
            pinnedItems2 = list;
            size3 = i9;
            i3 = i3;
            iArr3 = iArr3;
            iArrCopyOf3 = iArr4;
        }
        int[] iArr16 = iArr3;
        int[] iArr17 = iArrCopyOf3;
        int i75 = i3;
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(listEmptyList);
        arrayList2.addAll(listCalculateVisibleItems);
        arrayList2.addAll(listEmptyList2);
        qp8Var.getState().getItemAnimator$foundation_release().onMeasured((int) scrollToBeConsumed$foundation_release, iM2962getMaxWidthimpl, i6, arrayList2, qp8Var.getMeasuredItemProvider().getKeyIndexMap(), qp8Var.getMeasuredItemProvider(), qp8Var.isVertical(), false, qp8Var.getLaneCount(), false, a80.minOrThrow(iArrCopyOf2), a80.maxOrThrow(iArr7) + beforeContentPadding, qp8Var.getCoroutineScope(), qp8Var.getGraphicsContext());
        long jM432getMinSizeToFitDisappearingItemsYbymL2g2 = qp8Var.getState().getItemAnimator$foundation_release().m432getMinSizeToFitDisappearingItemsYbymL2g();
        if (xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g2, xu7.b.m5253getZeroYbymL2g())) {
            i7 = iM2962getMaxWidthimpl;
            i8 = i6;
        } else {
            int i76 = qp8Var.isVertical() ? i6 : iM2962getMaxWidthimpl;
            int iM3483constrainWidthK40F9xA = nu2.m3483constrainWidthK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), Math.max(iM2962getMaxWidthimpl, xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
            int iM3482constrainHeightK40F9xA2 = nu2.m3482constrainHeightK40F9xA(qp8Var.m3996getConstraintsmsEJaDk(), Math.max(i6, xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
            int i77 = qp8Var.isVertical() ? iM3482constrainHeightK40F9xA2 : iM3483constrainWidthK40F9xA;
            if (i77 != i76) {
                int size4 = arrayList2.size();
                for (int i78 = 0; i78 < size4; i78++) {
                    ((wp8) arrayList2.get(i78)).updateMainAxisLayoutSize(i77);
                }
            }
            i8 = iM3482constrainHeightK40F9xA2;
            i7 = iM3483constrainWidthK40F9xA;
        }
        int i79 = i2;
        int i80 = 0;
        while (true) {
            if (i80 >= i79) {
                z2 = false;
                break;
            }
            if (iArr7[i80] > qp8Var.getMainAxisAvailableSize()) {
                z2 = true;
                break;
            }
            i80++;
        }
        if (z2) {
            z3 = true;
        } else {
            int length11 = iArr17.length;
            int i81 = 0;
            while (true) {
                if (i81 >= length11) {
                    z4 = true;
                    break;
                }
                if (!(iArr17[i81] < i75 + (-1))) {
                    z4 = false;
                    break;
                }
                i81++;
            }
            if (z4) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return new up8(iArr16, iArrCopyOf2, scrollToBeConsumed$foundation_release, n.layout$default(measureScope, i7, i8, null, new b(arrayList2, qp8Var2), 4, null), z3, qp8Var.isVertical(), z9, qp8Var.getResolvedSlots(), qp8Var.getItemProvider().getSpanProvider(), measureScope, i75, listCalculateVisibleItems, yu7.IntSize(i7, i8), i39, iCoerceAtLeast, qp8Var.getBeforeContentPadding(), qp8Var.getAfterContentPadding(), qp8Var.getMainAxisSpacing(), qp8Var.getCoroutineScope(), null);
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, qp8 qp8Var) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (iArr2[i] < Math.max(-qp8Var.getMainAxisSpacing(), 0) && i2 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] iArr, qp8 qp8Var, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (findPreviousItemIndex(qp8Var, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (findPreviousItemIndex(qp8Var, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int lane = qp8Var.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    @dza
    @u55
    /* JADX INFO: renamed from: measureStaggeredGrid-XtK8cYQ, reason: not valid java name */
    public static final up8 m4191measureStaggeredGridXtK8cYQ(@dza en8 en8Var, @dza fq8 fq8Var, @dza List<Integer> list, @dza ip8 ip8Var, @dza dq8 dq8Var, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, @dza r13 r13Var, @dza ex6 ex6Var) {
        int i5;
        int iM4190maxInRangejy6DScQ;
        qp8 qp8Var = new qp8(fq8Var, list, ip8Var, dq8Var, j, z, en8Var, i, j2, i3, i4, z2, i2, r13Var, ex6Var, null);
        int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = fq8Var.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(ip8Var, fq8Var.getScrollPosition$foundation_release().getIndices());
        int[] scrollOffsets = fq8Var.getScrollPosition$foundation_release().getScrollOffsets();
        if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length != qp8Var.getLaneCount()) {
            qp8Var.getLaneInfo().reset();
            int laneCount = qp8Var.getLaneCount();
            int[] iArr = new int[laneCount];
            int i6 = 0;
            while (i6 < laneCount) {
                if (i6 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length || (iM4190maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release[i6]) == -1) {
                    iM4190maxInRangejy6DScQ = i6 == 0 ? 0 : m4190maxInRangejy6DScQ(iArr, daf.m1285constructorimpl(0, i6)) + 1;
                }
                iArr[i6] = iM4190maxInRangejy6DScQ;
                qp8Var.getLaneInfo().setLane(iArr[i6], i6);
                i6++;
            }
            iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = iArr;
        }
        if (scrollOffsets.length != qp8Var.getLaneCount()) {
            int laneCount2 = qp8Var.getLaneCount();
            int[] iArr2 = new int[laneCount2];
            int i7 = 0;
            while (i7 < laneCount2) {
                if (i7 < scrollOffsets.length) {
                    i5 = scrollOffsets[i7];
                } else {
                    i5 = i7 == 0 ? 0 : iArr2[i7 - 1];
                }
                iArr2[i7] = i5;
                i7++;
            }
            scrollOffsets = iArr2;
        }
        return measure(qp8Var, Math.round(fq8Var.getScrollToBeConsumed$foundation_release()), iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, scrollOffsets, true);
    }

    private static final void offsetBy(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    private static final int[] transform(int[] iArr, gm6<? super Integer, Integer> gm6Var) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = gm6Var.invoke(Integer.valueOf(iArr[i])).intValue();
        }
        return iArr;
    }

    @u55
    private static final <T> T withDebugLogging(en8 en8Var, gm6<? super en8, ? extends T> gm6Var) {
        return gm6Var.invoke(en8Var);
    }
}
