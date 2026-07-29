package defpackage;

import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,509:1\n393#1,3:514\n396#1,15:521\n412#1:537\n393#1,3:538\n396#1,15:545\n412#1:561\n1#2:510\n26#3:511\n26#3:512\n26#3:513\n33#4,4:517\n38#4:536\n33#4,4:541\n38#4:560\n33#4,6:562\n235#4,3:568\n33#4,4:571\n238#4,2:575\n38#4:577\n240#4:578\n33#4,6:579\n132#4,3:585\n33#4,4:588\n135#4,2:592\n38#4:594\n137#4:595\n51#4,6:596\n33#4,6:602\n33#4,6:608\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n*L\n263#1:514,3\n263#1:521,15\n263#1:537\n270#1:538,3\n270#1:545,15\n270#1:561\n126#1:511\n248#1:512\n249#1:513\n263#1:517,4\n263#1:536\n270#1:541,4\n270#1:560\n346#1:562,6\n368#1:568,3\n368#1:571,4\n368#1:575,2\n368#1:577\n368#1:578\n395#1:579,6\n439#1:585,3\n439#1:588,4\n439#1:592,2\n439#1:594\n439#1:595\n482#1:596,6\n489#1:602,6\n494#1:608,6\n*E\n"})
public final class ll8 {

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

    @p9f({"SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt$measureLazyGrid$6\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,509:1\n33#2,6:510\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt$measureLazyGrid$6\n*L\n359#1:510,6\n*E\n"})
    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<nl8> a;
        public final /* synthetic */ jqa<u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<nl8> list, jqa<u1h> jqaVar) {
            super(1);
            this.a = list;
            this.b = jqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List<nl8> list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).place(aVar);
            }
            hdb.m2157attachToScopeimpl(this.b);
        }
    }

    private static final <T> void addAllFromArray(List<T> list, T[] tArr) {
        for (T t : tArr) {
            list.add(t);
        }
    }

    @u55
    private static final List<nl8> calculateExtraItems(List<Integer> list, pl8 pl8Var, rl8 rl8Var, gm6<? super Integer, Boolean> gm6Var) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            int iIntValue = list.get(i).intValue();
            if (gm6Var.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                int iSpanOf = rl8Var.spanOf(iIntValue);
                nl8 nl8VarMo2217getAndMeasurehBUhpc = pl8Var.mo2217getAndMeasurehBUhpc(iIntValue, 0, iSpanOf, rl8Var.m4172childConstraintsJhjzzOo$foundation_release(0, iSpanOf));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(nl8VarMo2217getAndMeasurehBUhpc);
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    private static final List<nl8> calculateItemsOffsets(List<ql8> list, List<nl8> list2, List<nl8> list3, int i, int i2, int i3, int i4, int i5, boolean z, c.m mVar, c.e eVar, boolean z2, cz3 cz3Var) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset");
        }
        int size = list.size();
        int length = 0;
        for (int i7 = 0; i7 < size; i7++) {
            length += list.get(i7).getItems().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (!z3) {
            int size2 = list2.size() - 1;
            if (size2 >= 0) {
                int mainAxisSizeWithSpacings = i5;
                while (true) {
                    int i8 = size2 - 1;
                    nl8 nl8Var = list2.get(size2);
                    mainAxisSizeWithSpacings -= nl8Var.getMainAxisSizeWithSpacings();
                    nl8Var.position(mainAxisSizeWithSpacings, 0, i, i2);
                    arrayList.add(nl8Var);
                    if (i8 < 0) {
                        break;
                    }
                    size2 = i8;
                }
            }
            int size3 = list.size();
            int mainAxisSizeWithSpacings2 = i5;
            for (int i9 = 0; i9 < size3; i9++) {
                ql8 ql8Var = list.get(i9);
                addAllFromArray(arrayList, ql8Var.position(mainAxisSizeWithSpacings2, i, i2));
                mainAxisSizeWithSpacings2 += ql8Var.getMainAxisSizeWithSpacings();
            }
            int size4 = list3.size();
            for (int i10 = 0; i10 < size4; i10++) {
                nl8 nl8Var2 = list3.get(i10);
                nl8Var2.position(mainAxisSizeWithSpacings2, 0, i, i2);
                arrayList.add(nl8Var2);
                mainAxisSizeWithSpacings2 += nl8Var2.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no items");
            }
            int size5 = list.size();
            int[] iArr = new int[size5];
            for (int i11 = 0; i11 < size5; i11++) {
                iArr[i11] = list.get(calculateItemsOffsets$reverseAware(i11, z2, size5)).getMainAxisSize();
            }
            int[] iArr2 = new int[size5];
            for (int i12 = 0; i12 < size5; i12++) {
                iArr2[i12] = 0;
            }
            if (z) {
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement");
                }
                mVar.arrange(cz3Var, i6, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement");
                }
                eVar.arrange(cz3Var, i6, iArr, ti8.Ltr, iArr2);
            }
            ju7 indices = a80.getIndices(iArr2);
            if (z2) {
                indices = y6d.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    ql8 ql8Var2 = list.get(calculateItemsOffsets$reverseAware(first, z2, size5));
                    if (z2) {
                        mainAxisSize = (i6 - mainAxisSize) - ql8Var2.getMainAxisSize();
                    }
                    addAllFromArray(arrayList, ql8Var2.position(mainAxisSize, i, i2));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    @dza
    /* JADX INFO: renamed from: measureLazyGrid-OZKpZRA, reason: not valid java name */
    public static final ml8 m3106measureLazyGridOZKpZRA(int i, @dza rl8 rl8Var, @dza pl8 pl8Var, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, @k1b c.m mVar, @k1b c.e eVar, boolean z2, @dza cz3 cz3Var, @dza LazyLayoutItemAnimator<nl8> lazyLayoutItemAnimator, int i8, @dza List<Integer> list, @dza r13 r13Var, @dza jqa<u1h> jqaVar, @dza ex6 ex6Var, @dza gm6<? super Integer, ? extends List<zvb<Integer, ku2>>> gm6Var, @dza an6<? super Integer, ? super Integer, ? super gm6<? super t.a, u1h>, ? extends jy9> an6Var) {
        boolean z3;
        int i9;
        int mainAxisSizeWithSpacings;
        ql8 ql8Var;
        int i10;
        int iM3483constrainWidthK40F9xA;
        int iM3482constrainHeightK40F9xA;
        List<nl8> list2;
        nl8[] items;
        nl8 nl8Var;
        int i11;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        if (i <= 0) {
            int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
            lazyLayoutItemAnimator.onMeasured(0, iM2964getMinWidthimpl, iM2963getMinHeightimpl, new ArrayList(), pl8Var.getKeyIndexMap(), pl8Var, z, false, i8, false, 0, 0, r13Var, ex6Var);
            long jM432getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m432getMinSizeToFitDisappearingItemsYbymL2g();
            if (!xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g, xu7.b.m5253getZeroYbymL2g())) {
                iM2964getMinWidthimpl = nu2.m3483constrainWidthK40F9xA(j, xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
                iM2963getMinHeightimpl = nu2.m3482constrainHeightK40F9xA(j, xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
            }
            return new ml8(null, 0, false, 0.0f, an6Var.invoke(Integer.valueOf(iM2964getMinWidthimpl), Integer.valueOf(iM2963getMinHeightimpl), a.a), false, r13Var, cz3Var, i8, gm6Var, t82.emptyList(), -i3, i2 + i4, 0, z2, z ? xqb.Vertical : xqb.Horizontal, i4, i5);
        }
        int iRound = Math.round(f);
        int i12 = i7 - iRound;
        if (i6 == 0 && i12 < 0) {
            iRound += i12;
            i12 = 0;
        }
        a60 a60Var = new a60();
        int i13 = -i3;
        int i14 = (i5 < 0 ? i5 : 0) + i13;
        int mainAxisSizeWithSpacings2 = i12 + i14;
        int i15 = i6;
        while (mainAxisSizeWithSpacings2 < 0 && i15 > 0) {
            i15--;
            ql8 andMeasure = rl8Var.getAndMeasure(i15);
            a60Var.add(0, andMeasure);
            mainAxisSizeWithSpacings2 += andMeasure.getMainAxisSizeWithSpacings();
        }
        if (mainAxisSizeWithSpacings2 < i14) {
            iRound += mainAxisSizeWithSpacings2;
            mainAxisSizeWithSpacings2 = i14;
        }
        int i16 = mainAxisSizeWithSpacings2 - i14;
        int i17 = i2 + i4;
        int i18 = i15;
        int iCoerceAtLeast = y6d.coerceAtLeast(i17, 0);
        int i19 = i18;
        int mainAxisSizeWithSpacings3 = i16;
        int mainAxisSizeWithSpacings4 = -i16;
        int i20 = 0;
        boolean z4 = false;
        while (true) {
            z3 = true;
            if (i20 >= a60Var.size()) {
                break;
            }
            if (mainAxisSizeWithSpacings4 >= iCoerceAtLeast) {
                a60Var.remove(i20);
                z4 = true;
            } else {
                i19++;
                mainAxisSizeWithSpacings4 += ((ql8) a60Var.get(i20)).getMainAxisSizeWithSpacings();
                i20++;
            }
        }
        int mainAxisSizeWithSpacings5 = mainAxisSizeWithSpacings4;
        boolean z5 = z4;
        int i21 = i19;
        int i22 = i18;
        while (i21 < i && (mainAxisSizeWithSpacings5 < iCoerceAtLeast || mainAxisSizeWithSpacings5 <= 0 || a60Var.isEmpty())) {
            int i23 = iCoerceAtLeast;
            ql8 andMeasure2 = rl8Var.getAndMeasure(i21);
            if (andMeasure2.isEmpty()) {
                break;
            }
            mainAxisSizeWithSpacings5 += andMeasure2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings5 <= i14) {
                i11 = i14;
                if (((nl8) a80.last(andMeasure2.getItems())).getIndex() != i - 1) {
                    mainAxisSizeWithSpacings3 -= andMeasure2.getMainAxisSizeWithSpacings();
                    i22 = i21 + 1;
                    z5 = true;
                }
                i21++;
                iCoerceAtLeast = i23;
                i14 = i11;
            } else {
                i11 = i14;
            }
            a60Var.add(andMeasure2);
            i22 = i22;
            i21++;
            iCoerceAtLeast = i23;
            i14 = i11;
        }
        int i24 = i22;
        if (mainAxisSizeWithSpacings5 < i2) {
            int i25 = i2 - mainAxisSizeWithSpacings5;
            int i26 = mainAxisSizeWithSpacings5 + i25;
            int i27 = i24;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings3 - i25;
            while (mainAxisSizeWithSpacings < i3 && i27 > 0) {
                int i28 = i27 - 1;
                ql8 andMeasure3 = rl8Var.getAndMeasure(i28);
                a60Var.add(0, andMeasure3);
                mainAxisSizeWithSpacings += andMeasure3.getMainAxisSizeWithSpacings();
                i27 = i28;
            }
            iRound += i25;
            if (mainAxisSizeWithSpacings < 0) {
                iRound += mainAxisSizeWithSpacings;
                i9 = i26 + mainAxisSizeWithSpacings;
                mainAxisSizeWithSpacings = 0;
            } else {
                i9 = i26;
            }
        } else {
            i9 = mainAxisSizeWithSpacings5;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings3;
        }
        float f2 = (fq9.getSign(Math.round(f)) != fq9.getSign(iRound) || Math.abs(Math.round(f)) < Math.abs(iRound)) ? f : iRound;
        if (mainAxisSizeWithSpacings < 0) {
            throw new IllegalArgumentException("negative initial offset");
        }
        int i29 = -mainAxisSizeWithSpacings;
        ql8 ql8Var2 = (ql8) a60Var.first();
        nl8 nl8Var2 = (nl8) a80.firstOrNull(ql8Var2.getItems());
        int index = nl8Var2 != null ? nl8Var2.getIndex() : 0;
        ql8 ql8Var3 = (ql8) a60Var.lastOrNull();
        int index2 = (ql8Var3 == null || (items = ql8Var3.getItems()) == null || (nl8Var = (nl8) a80.lastOrNull(items)) == null) ? 0 : nl8Var.getIndex();
        int size = list.size();
        List listEmptyList = null;
        int i30 = mainAxisSizeWithSpacings;
        List listEmptyList2 = null;
        int i31 = 0;
        while (i31 < size) {
            int i32 = size;
            int iIntValue = list.get(i31).intValue();
            if (iIntValue >= 0 && iIntValue < index) {
                int iSpanOf = rl8Var.spanOf(iIntValue);
                nl8 nl8VarMo2217getAndMeasurehBUhpc = pl8Var.mo2217getAndMeasurehBUhpc(iIntValue, 0, iSpanOf, rl8Var.m4172childConstraintsJhjzzOo$foundation_release(0, iSpanOf));
                if (listEmptyList2 == null) {
                    listEmptyList2 = new ArrayList();
                }
                List list3 = listEmptyList2;
                list3.add(nl8VarMo2217getAndMeasurehBUhpc);
                listEmptyList2 = list3;
            }
            i31++;
            size = i32;
            index = index;
            f2 = f2;
        }
        int i33 = index;
        float f3 = f2;
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        List list4 = listEmptyList2;
        int size2 = list.size();
        int i34 = 0;
        while (i34 < size2) {
            int iIntValue2 = list.get(i34).intValue();
            if (index2 + 1 <= iIntValue2 && iIntValue2 < i) {
                int iSpanOf2 = rl8Var.spanOf(iIntValue2);
                nl8 nl8VarMo2217getAndMeasurehBUhpc2 = pl8Var.mo2217getAndMeasurehBUhpc(iIntValue2, 0, iSpanOf2, rl8Var.m4172childConstraintsJhjzzOo$foundation_release(0, iSpanOf2));
                if (listEmptyList == null) {
                    listEmptyList = new ArrayList();
                }
                List list5 = listEmptyList;
                list5.add(nl8VarMo2217getAndMeasurehBUhpc2);
                listEmptyList = list5;
            }
            i34++;
            index2 = index2;
        }
        int i35 = index2;
        if (listEmptyList == null) {
            listEmptyList = t82.emptyList();
        }
        List list6 = listEmptyList;
        if (i3 > 0 || i5 < 0) {
            int size3 = a60Var.size();
            ql8 ql8Var4 = ql8Var2;
            int i36 = 0;
            int i37 = i30;
            while (i36 < size3) {
                int mainAxisSizeWithSpacings6 = ((ql8) a60Var.get(i36)).getMainAxisSizeWithSpacings();
                if (i37 == 0 || mainAxisSizeWithSpacings6 > i37 || i36 == t82.getLastIndex(a60Var)) {
                    break;
                }
                i37 -= mainAxisSizeWithSpacings6;
                i36++;
                ql8Var4 = (ql8) a60Var.get(i36);
            }
            ql8Var = ql8Var4;
            i10 = i37;
        } else {
            ql8Var = ql8Var2;
            i10 = i30;
        }
        int iM2962getMaxWidthimpl = z ? ku2.m2962getMaxWidthimpl(j) : nu2.m3483constrainWidthK40F9xA(j, i9);
        int iM3482constrainHeightK40F9xA2 = z ? nu2.m3482constrainHeightK40F9xA(j, i9) : ku2.m2961getMaxHeightimpl(j);
        int i38 = i33;
        List<nl8> listCalculateItemsOffsets = calculateItemsOffsets(a60Var, list4, list6, iM2962getMaxWidthimpl, iM3482constrainHeightK40F9xA2, i9, i2, i29, z, mVar, eVar, z2, cz3Var);
        int i39 = i9;
        lazyLayoutItemAnimator.onMeasured((int) f3, iM2962getMaxWidthimpl, iM3482constrainHeightK40F9xA2, listCalculateItemsOffsets, pl8Var.getKeyIndexMap(), pl8Var, z, false, i8, false, i10, i39, r13Var, ex6Var);
        long jM432getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m432getMinSizeToFitDisappearingItemsYbymL2g();
        if (xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g2, xu7.b.m5253getZeroYbymL2g())) {
            iM3483constrainWidthK40F9xA = iM2962getMaxWidthimpl;
            iM3482constrainHeightK40F9xA = iM3482constrainHeightK40F9xA2;
        } else {
            int i40 = z ? iM3482constrainHeightK40F9xA2 : iM2962getMaxWidthimpl;
            iM3483constrainWidthK40F9xA = nu2.m3483constrainWidthK40F9xA(j, Math.max(iM2962getMaxWidthimpl, xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
            iM3482constrainHeightK40F9xA = nu2.m3482constrainHeightK40F9xA(j, Math.max(iM3482constrainHeightK40F9xA2, xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
            int i41 = z ? iM3482constrainHeightK40F9xA : iM3483constrainWidthK40F9xA;
            if (i41 != i40) {
                int size4 = listCalculateItemsOffsets.size();
                for (int i42 = 0; i42 < size4; i42++) {
                    listCalculateItemsOffsets.get(i42).updateMainAxisLayoutSize(i41);
                }
            }
        }
        if (i35 == i - 1 && i39 <= i2) {
            z3 = false;
        }
        jy9 jy9VarInvoke = an6Var.invoke(Integer.valueOf(iM3483constrainWidthK40F9xA), Integer.valueOf(iM3482constrainHeightK40F9xA), new b(listCalculateItemsOffsets, jqaVar));
        if (list4.isEmpty() && list6.isEmpty()) {
            list2 = listCalculateItemsOffsets;
        } else {
            ArrayList arrayList = new ArrayList(listCalculateItemsOffsets.size());
            int size5 = listCalculateItemsOffsets.size();
            int i43 = 0;
            while (i43 < size5) {
                nl8 nl8Var3 = listCalculateItemsOffsets.get(i43);
                int index3 = nl8Var3.getIndex();
                int i44 = i38;
                if (i44 <= index3 && index3 <= i35) {
                    arrayList.add(nl8Var3);
                }
                i43++;
                i38 = i44;
            }
            list2 = arrayList;
        }
        return new ml8(ql8Var, i10, z3, f3, jy9VarInvoke, z5, r13Var, cz3Var, i8, gm6Var, list2, i13, i17, i, z2, z ? xqb.Vertical : xqb.Horizontal, i4, i5);
    }
}
