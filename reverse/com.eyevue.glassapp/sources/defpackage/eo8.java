package defpackage;

import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,650:1\n1#2:651\n26#3:652\n26#3:653\n26#3:654\n33#4,6:655\n33#4,6:661\n33#4,6:667\n235#4,3:673\n33#4,4:676\n238#4,2:680\n38#4:682\n240#4:683\n116#4,2:684\n33#4,6:686\n118#4:692\n116#4,2:693\n33#4,6:695\n118#4:701\n116#4,2:702\n33#4,6:704\n118#4:710\n33#4,6:711\n51#4,6:717\n33#4,6:723\n33#4,6:729\n33#4,6:735\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n134#1:652\n259#1:653\n260#1:654\n307#1:655,6\n324#1:661,6\n380#1:667,6\n417#1:673,3\n417#1:676,4\n417#1:680,2\n417#1:682\n417#1:683\n478#1:684,2\n478#1:686,6\n478#1:692\n495#1:693,2\n495#1:695,6\n495#1:701\n497#1:702,2\n497#1:704,6\n497#1:710\n518#1:711,6\n545#1:717,6\n629#1:723,6\n636#1:729,6\n642#1:735,6\n*E\n"})
public final class eo8 {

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

    @p9f({"SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt$measureLazyList$8\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,650:1\n33#2,6:651\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt$measureLazyList$8\n*L\n406#1:651,6\n*E\n"})
    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<go8> a;
        public final /* synthetic */ go8 b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ jqa<u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<go8> list, go8 go8Var, boolean z, jqa<u1h> jqaVar) {
            super(1);
            this.a = list;
            this.b = go8Var;
            this.c = z;
            this.d = jqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List<go8> list = this.a;
            go8 go8Var = this.b;
            boolean z = this.c;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                go8 go8Var2 = list.get(i);
                if (go8Var2 != go8Var) {
                    go8Var2.place(aVar, z);
                }
            }
            go8 go8Var3 = this.b;
            if (go8Var3 != null) {
                go8Var3.place(aVar, this.c);
            }
            hdb.m2157attachToScopeimpl(this.d);
        }
    }

    private static final List<go8> calculateItemsOffsets(List<go8> list, List<go8> list2, List<go8> list3, int i, int i2, int i3, int i4, int i5, boolean z, c.m mVar, c.e eVar, boolean z2, cz3 cz3Var) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z3) {
            int size = list2.size();
            int mainAxisSizeWithSpacings = i5;
            for (int i7 = 0; i7 < size; i7++) {
                go8 go8Var = list2.get(i7);
                mainAxisSizeWithSpacings -= go8Var.getMainAxisSizeWithSpacings();
                go8Var.position(mainAxisSizeWithSpacings, i, i2);
                arrayList.add(go8Var);
            }
            int size2 = list.size();
            int mainAxisSizeWithSpacings2 = i5;
            for (int i8 = 0; i8 < size2; i8++) {
                go8 go8Var2 = list.get(i8);
                go8Var2.position(mainAxisSizeWithSpacings2, i, i2);
                arrayList.add(go8Var2);
                mainAxisSizeWithSpacings2 += go8Var2.getMainAxisSizeWithSpacings();
            }
            int size3 = list3.size();
            for (int i9 = 0; i9 < size3; i9++) {
                go8 go8Var3 = list3.get(i9);
                go8Var3.position(mainAxisSizeWithSpacings2, i, i2);
                arrayList.add(go8Var3);
                mainAxisSizeWithSpacings2 += go8Var3.getMainAxisSizeWithSpacings();
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("no extra items");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i10 = 0; i10 < size4; i10++) {
                iArr[i10] = list.get(calculateItemsOffsets$reverseAware(i10, z2, size4)).getSize();
            }
            int[] iArr2 = new int[size4];
            for (int i11 = 0; i11 < size4; i11++) {
                iArr2[i11] = 0;
            }
            if (z) {
                if (mVar == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true");
                }
                mVar.arrange(cz3Var, i6, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false");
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
                    int size5 = iArr2[first];
                    go8 go8Var4 = list.get(calculateItemsOffsets$reverseAware(first, z2, size4));
                    if (z2) {
                        size5 = (i6 - size5) - go8Var4.getSize();
                    }
                    go8Var4.position(size5, i, i2);
                    arrayList.add(go8Var4);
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

    private static final List<go8> createItemsAfterList(List<go8> list, io8 io8Var, int i, int i2, List<Integer> list2, float f, boolean z, do8 do8Var) {
        ArrayList arrayList;
        yn8 yn8Var;
        go8 go8Var;
        go8 go8Var2;
        int mainAxisSizeWithSpacings;
        go8 go8Var3;
        int index;
        int iMin;
        go8 go8Var4;
        go8 go8Var5;
        int i3 = i - 1;
        int iMin2 = Math.min(((go8) d92.last((List) list)).getIndex() + i2, i3);
        int index2 = ((go8) d92.last((List) list)).getIndex() + 1;
        if (index2 <= iMin2) {
            ArrayList arrayList2 = null;
            while (true) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList = arrayList2;
                arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, index2, 0L, 2, null));
                if (index2 == iMin2) {
                    break;
                }
                index2++;
                arrayList2 = arrayList;
            }
        } else {
            arrayList = null;
        }
        if (z && do8Var != null && !do8Var.getVisibleItemsInfo().isEmpty()) {
            List<yn8> visibleItemsInfo = do8Var.getVisibleItemsInfo();
            int size = visibleItemsInfo.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    yn8Var = null;
                    break;
                }
                if (visibleItemsInfo.get(size).getIndex() > iMin2 && (size == 0 || visibleItemsInfo.get(size - 1).getIndex() <= iMin2)) {
                    yn8Var = visibleItemsInfo.get(size);
                    break;
                }
            }
            yn8 yn8Var2 = (yn8) d92.last((List) do8Var.getVisibleItemsInfo());
            if (yn8Var != null && (index = yn8Var.getIndex()) <= (iMin = Math.min(yn8Var2.getIndex(), i3))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                go8Var5 = null;
                                break;
                            }
                            go8Var5 = arrayList.get(i4);
                            if (go8Var5.getIndex() == index) {
                                break;
                            }
                            i4++;
                        }
                        go8Var4 = go8Var5;
                    } else {
                        go8Var4 = null;
                    }
                    if (go8Var4 == null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, index, 0L, 2, null));
                    }
                    if (index == iMin) {
                        break;
                    }
                    index++;
                }
            }
            float viewportEndOffset = ((do8Var.getViewportEndOffset() - yn8Var2.getOffset()) - yn8Var2.getSize()) - f;
            if (viewportEndOffset > 0.0f) {
                int index3 = yn8Var2.getIndex() + 1;
                int i5 = 0;
                while (index3 < i && i5 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                go8Var3 = null;
                                break;
                            }
                            go8Var3 = list.get(i6);
                            if (go8Var3.getIndex() == index3) {
                                break;
                            }
                            i6++;
                        }
                        go8Var = go8Var3;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                go8Var2 = null;
                                break;
                            }
                            go8Var2 = arrayList.get(i7);
                            if (go8Var2.getIndex() == index3) {
                                break;
                            }
                            i7++;
                        }
                        go8Var = go8Var2;
                    } else {
                        go8Var = null;
                    }
                    if (go8Var != null) {
                        index3++;
                        mainAxisSizeWithSpacings = go8Var.getMainAxisSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, index3, 0L, 2, null));
                        index3++;
                        mainAxisSizeWithSpacings = ((go8) d92.last((List) arrayList)).getMainAxisSizeWithSpacings();
                    }
                    i5 += mainAxisSizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((go8) d92.last((List) arrayList)).getIndex() > iMin2) {
            iMin2 = ((go8) d92.last((List) arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i8 = 0; i8 < size5; i8++) {
            int iIntValue = list2.get(i8).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, iIntValue, 0L, 2, null));
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    private static final List<go8> createItemsBeforeList(int i, io8 io8Var, int i2, List<Integer> list) {
        int iMax = Math.max(0, i - i2);
        int i3 = i - 1;
        ArrayList arrayList = null;
        if (iMax <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, i3, 0L, 2, null));
                if (i3 == iMax) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i4 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(io8.m2299getAndMeasure0kLqBqw$default(io8Var, iIntValue, 0L, 2, null));
                }
                if (i4 < 0) {
                    break;
                }
                size = i4;
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x037d  */
    /* JADX WARN: Code duplicated, block: B:147:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:150:0x03de  */
    /* JADX WARN: Code duplicated, block: B:159:0x0410  */
    /* JADX WARN: Code duplicated, block: B:161:0x0415  */
    @dza
    /* JADX INFO: renamed from: measureLazyList-x0Ok8Vo, reason: not valid java name */
    public static final fo8 m1720measureLazyListx0Ok8Vo(int i, @dza io8 io8Var, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, @dza List<Integer> list, @k1b c.m mVar, @k1b c.e eVar, boolean z2, @dza cz3 cz3Var, @dza LazyLayoutItemAnimator<go8> lazyLayoutItemAnimator, int i8, @dza List<Integer> list2, boolean z3, boolean z4, @k1b do8 do8Var, @dza r13 r13Var, @dza jqa<u1h> jqaVar, @dza ex6 ex6Var, @dza an6<? super Integer, ? super Integer, ? super gm6<? super t.a, u1h>, ? extends jy9> an6Var) {
        int i9;
        int i10;
        int iMax;
        int i11;
        int i12;
        int i13;
        int i14;
        go8 go8Var;
        int i15;
        int iM3482constrainHeightK40F9xA;
        int i16;
        boolean z5;
        boolean z6;
        int size;
        int i17;
        List<go8> list3;
        go8 go8Var2;
        xqb xqbVar;
        int i18;
        int i19;
        if (i3 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding");
        }
        if (i <= 0) {
            int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
            lazyLayoutItemAnimator.onMeasured(0, iM2964getMinWidthimpl, iM2963getMinHeightimpl, new ArrayList(), io8Var.getKeyIndexMap(), io8Var, z, z4, 1, z3, 0, 0, r13Var, ex6Var);
            if (!z4) {
                long jM432getMinSizeToFitDisappearingItemsYbymL2g = lazyLayoutItemAnimator.m432getMinSizeToFitDisappearingItemsYbymL2g();
                if (!xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g, xu7.b.m5253getZeroYbymL2g())) {
                    iM2964getMinWidthimpl = nu2.m3483constrainWidthK40F9xA(j, xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
                    iM2963getMinHeightimpl = nu2.m3482constrainHeightK40F9xA(j, xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g));
                }
            }
            return new fo8(null, 0, false, 0.0f, an6Var.invoke(Integer.valueOf(iM2964getMinWidthimpl), Integer.valueOf(iM2963getMinHeightimpl), a.a), 0.0f, false, r13Var, cz3Var, io8Var.m2301getChildConstraintsmsEJaDk(), t82.emptyList(), -i3, i2 + i4, 0, z2, z ? xqb.Vertical : xqb.Horizontal, i4, i5, null);
        }
        int i20 = 0;
        int i21 = i6;
        if (i21 >= i) {
            i21 = i - 1;
            i9 = 0;
        } else {
            i9 = i7;
        }
        int iRound = Math.round(f);
        int i22 = i9 - iRound;
        if (i21 == 0 && i22 < 0) {
            iRound += i22;
            i22 = 0;
        }
        a60 a60Var = new a60();
        int i23 = -i3;
        int i24 = (i5 < 0 ? i5 : 0) + i23;
        int mainAxisSizeWithSpacings = i22 + i24;
        int iMax2 = 0;
        while (mainAxisSizeWithSpacings < 0 && i21 > 0) {
            i21--;
            go8 go8VarM2299getAndMeasure0kLqBqw$default = io8.m2299getAndMeasure0kLqBqw$default(io8Var, i21, 0L, 2, null);
            a60Var.add(i20, go8VarM2299getAndMeasure0kLqBqw$default);
            iMax2 = Math.max(iMax2, go8VarM2299getAndMeasure0kLqBqw$default.getCrossAxisSize());
            mainAxisSizeWithSpacings += go8VarM2299getAndMeasure0kLqBqw$default.getMainAxisSizeWithSpacings();
            i20 = 0;
        }
        if (mainAxisSizeWithSpacings < i24) {
            iRound += mainAxisSizeWithSpacings;
            mainAxisSizeWithSpacings = i24;
        }
        int i25 = mainAxisSizeWithSpacings - i24;
        int i26 = i2 + i4;
        int i27 = i21;
        int iCoerceAtLeast = y6d.coerceAtLeast(i26, 0);
        int i28 = i27;
        int i29 = iMax2;
        int mainAxisSizeWithSpacings2 = -i25;
        int i30 = 0;
        boolean z7 = false;
        while (i30 < a60Var.size()) {
            if (mainAxisSizeWithSpacings2 >= iCoerceAtLeast) {
                a60Var.remove(i30);
                z7 = true;
            } else {
                i28++;
                mainAxisSizeWithSpacings2 += ((go8) a60Var.get(i30)).getMainAxisSizeWithSpacings();
                i30++;
            }
        }
        int mainAxisSizeWithSpacings3 = i25;
        int mainAxisSizeWithSpacings4 = mainAxisSizeWithSpacings2;
        boolean z8 = z7;
        int i31 = i28;
        int iMax3 = i29;
        while (i31 < i && (mainAxisSizeWithSpacings4 < iCoerceAtLeast || mainAxisSizeWithSpacings4 <= 0 || a60Var.isEmpty())) {
            int i32 = iCoerceAtLeast;
            go8 go8VarM2299getAndMeasure0kLqBqw$default2 = io8.m2299getAndMeasure0kLqBqw$default(io8Var, i31, 0L, 2, null);
            mainAxisSizeWithSpacings4 += go8VarM2299getAndMeasure0kLqBqw$default2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings4 <= i24) {
                i18 = i24;
                if (i31 != i - 1) {
                    i19 = i31 + 1;
                    mainAxisSizeWithSpacings3 -= go8VarM2299getAndMeasure0kLqBqw$default2.getMainAxisSizeWithSpacings();
                    z8 = true;
                }
                i31++;
                iCoerceAtLeast = i32;
                i27 = i19;
                i24 = i18;
            } else {
                i18 = i24;
            }
            iMax3 = Math.max(iMax3, go8VarM2299getAndMeasure0kLqBqw$default2.getCrossAxisSize());
            a60Var.add(go8VarM2299getAndMeasure0kLqBqw$default2);
            i19 = i27;
            i31++;
            iCoerceAtLeast = i32;
            i27 = i19;
            i24 = i18;
        }
        if (mainAxisSizeWithSpacings4 < i2) {
            int i33 = i2 - mainAxisSizeWithSpacings4;
            mainAxisSizeWithSpacings3 -= i33;
            int i34 = mainAxisSizeWithSpacings4 + i33;
            iMax = iMax3;
            i13 = i27;
            while (mainAxisSizeWithSpacings3 < i3 && i13 > 0) {
                int i35 = i13 - 1;
                go8 go8VarM2299getAndMeasure0kLqBqw$default3 = io8.m2299getAndMeasure0kLqBqw$default(io8Var, i35, 0L, 2, null);
                a60Var.add(0, go8VarM2299getAndMeasure0kLqBqw$default3);
                iMax = Math.max(iMax, go8VarM2299getAndMeasure0kLqBqw$default3.getCrossAxisSize());
                mainAxisSizeWithSpacings3 += go8VarM2299getAndMeasure0kLqBqw$default3.getMainAxisSizeWithSpacings();
                i13 = i35;
                i26 = i26;
            }
            i10 = i26;
            i11 = i33 + iRound;
            if (mainAxisSizeWithSpacings3 < 0) {
                i11 += mainAxisSizeWithSpacings3;
                i12 = i34 + mainAxisSizeWithSpacings3;
                mainAxisSizeWithSpacings3 = 0;
            } else {
                i12 = i34;
            }
        } else {
            i10 = i26;
            iMax = iMax3;
            i11 = iRound;
            i12 = mainAxisSizeWithSpacings4;
            i13 = i27;
        }
        int i36 = iMax;
        float f2 = (fq9.getSign(Math.round(f)) != fq9.getSign(i11) || Math.abs(Math.round(f)) < Math.abs(i11)) ? f : i11;
        float f3 = f - f2;
        float f4 = (!z4 || i11 <= iRound || f3 > 0.0f) ? 0.0f : (i11 - iRound) + f3;
        if (mainAxisSizeWithSpacings3 < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset");
        }
        int i37 = -mainAxisSizeWithSpacings3;
        go8 go8Var3 = (go8) a60Var.first();
        if (i3 > 0 || i5 < 0) {
            int size2 = a60Var.size();
            go8 go8Var4 = go8Var3;
            int i38 = mainAxisSizeWithSpacings3;
            int i39 = 0;
            while (true) {
                if (i39 < size2) {
                    int i40 = size2;
                    int mainAxisSizeWithSpacings5 = ((go8) a60Var.get(i39)).getMainAxisSizeWithSpacings();
                    if (i38 != 0 && mainAxisSizeWithSpacings5 <= i38) {
                        i14 = i37;
                        if (i39 == t82.getLastIndex(a60Var)) {
                            break;
                        }
                        i38 -= mainAxisSizeWithSpacings5;
                        i39++;
                        go8Var4 = (go8) a60Var.get(i39);
                        i37 = i14;
                        size2 = i40;
                    }
                }
                i14 = i37;
                break;
            }
            go8Var = go8Var4;
            i15 = i38;
        } else {
            i14 = i37;
            i15 = mainAxisSizeWithSpacings3;
            go8Var = go8Var3;
        }
        List<go8> listCreateItemsBeforeList = createItemsBeforeList(i13, io8Var, i8, list2);
        int i41 = i31;
        int i42 = 0;
        int iMax4 = i36;
        for (int size3 = listCreateItemsBeforeList.size(); i42 < size3; size3 = size3) {
            iMax4 = Math.max(iMax4, listCreateItemsBeforeList.get(i42).getCrossAxisSize());
            i42++;
        }
        float f5 = f2;
        go8 go8Var5 = go8Var;
        List<go8> listCreateItemsAfterList = createItemsAfterList(a60Var, io8Var, i, i8, list2, f5, z4, do8Var);
        int size4 = listCreateItemsAfterList.size();
        for (int i43 = 0; i43 < size4; i43++) {
            iMax4 = Math.max(iMax4, listCreateItemsAfterList.get(i43).getCrossAxisSize());
        }
        boolean z9 = t08.areEqual(go8Var5, a60Var.first()) && listCreateItemsBeforeList.isEmpty() && listCreateItemsAfterList.isEmpty();
        int iM3483constrainWidthK40F9xA = nu2.m3483constrainWidthK40F9xA(j, z ? iMax4 : i12);
        if (z) {
            iMax4 = i12;
        }
        int iM3482constrainHeightK40F9xA2 = nu2.m3482constrainHeightK40F9xA(j, iMax4);
        int i44 = i10;
        int i45 = i12;
        List<go8> listCalculateItemsOffsets = calculateItemsOffsets(a60Var, listCreateItemsBeforeList, listCreateItemsAfterList, iM3483constrainWidthK40F9xA, iM3482constrainHeightK40F9xA2, i12, i2, i14, z, mVar, eVar, z2, cz3Var);
        lazyLayoutItemAnimator.onMeasured((int) f5, iM3483constrainWidthK40F9xA, iM3482constrainHeightK40F9xA2, listCalculateItemsOffsets, io8Var.getKeyIndexMap(), io8Var, z, z4, 1, z3, i15, i45, r13Var, ex6Var);
        if (z4) {
            iM3482constrainHeightK40F9xA = iM3482constrainHeightK40F9xA2;
            i16 = iM3483constrainWidthK40F9xA;
        } else {
            long jM432getMinSizeToFitDisappearingItemsYbymL2g2 = lazyLayoutItemAnimator.m432getMinSizeToFitDisappearingItemsYbymL2g();
            if (xu7.m5246equalsimpl0(jM432getMinSizeToFitDisappearingItemsYbymL2g2, xu7.b.m5253getZeroYbymL2g())) {
                iM3482constrainHeightK40F9xA = iM3482constrainHeightK40F9xA2;
                i16 = iM3483constrainWidthK40F9xA;
            } else {
                int i46 = z ? iM3482constrainHeightK40F9xA2 : iM3483constrainWidthK40F9xA;
                int iM3483constrainWidthK40F9xA2 = nu2.m3483constrainWidthK40F9xA(j, Math.max(iM3483constrainWidthK40F9xA, xu7.m5248getWidthimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
                iM3482constrainHeightK40F9xA = nu2.m3482constrainHeightK40F9xA(j, Math.max(iM3482constrainHeightK40F9xA2, xu7.m5247getHeightimpl(jM432getMinSizeToFitDisappearingItemsYbymL2g2)));
                int i47 = z ? iM3482constrainHeightK40F9xA : iM3483constrainWidthK40F9xA2;
                if (i47 != i46) {
                    int size5 = listCalculateItemsOffsets.size();
                    for (int i48 = 0; i48 < size5; i48++) {
                        listCalculateItemsOffsets.get(i48).updateMainAxisLayoutSize(i47);
                    }
                }
                i16 = iM3483constrainWidthK40F9xA2;
            }
        }
        go8 go8VarFindOrComposeLazyListHeader = !list.isEmpty() ? vn8.findOrComposeLazyListHeader(listCalculateItemsOffsets, io8Var, list, i3, i16, iM3482constrainHeightK40F9xA) : null;
        if (i41 >= i) {
            z5 = z4;
            if (i45 <= i2) {
                z6 = false;
            }
            jy9 jy9VarInvoke = an6Var.invoke(Integer.valueOf(i16), Integer.valueOf(iM3482constrainHeightK40F9xA), new b(listCalculateItemsOffsets, go8VarFindOrComposeLazyListHeader, z5, jqaVar));
            if (z9) {
                list3 = listCalculateItemsOffsets;
            } else {
                ArrayList arrayList = new ArrayList(listCalculateItemsOffsets.size());
                size = listCalculateItemsOffsets.size();
                for (i17 = 0; i17 < size; i17++) {
                    go8 go8Var6 = listCalculateItemsOffsets.get(i17);
                    go8Var2 = go8Var6;
                    if ((go8Var2.getIndex() < ((go8) a60Var.first()).getIndex() && go8Var2.getIndex() <= ((go8) a60Var.last()).getIndex()) || go8Var2 == go8VarFindOrComposeLazyListHeader) {
                        arrayList.add(go8Var6);
                    }
                }
                list3 = arrayList;
            }
            if (z) {
                xqbVar = xqb.Vertical;
            } else {
                xqbVar = xqb.Horizontal;
            }
            return new fo8(go8Var5, i15, z6, f5, jy9VarInvoke, f4, z8, r13Var, cz3Var, io8Var.m2301getChildConstraintsmsEJaDk(), list3, i23, i44, i, z2, xqbVar, i4, i5, null);
        }
        z5 = z4;
        z6 = true;
        jy9 jy9VarInvoke2 = an6Var.invoke(Integer.valueOf(i16), Integer.valueOf(iM3482constrainHeightK40F9xA), new b(listCalculateItemsOffsets, go8VarFindOrComposeLazyListHeader, z5, jqaVar));
        if (z9) {
            list3 = listCalculateItemsOffsets;
        } else {
            ArrayList arrayList2 = new ArrayList(listCalculateItemsOffsets.size());
            size = listCalculateItemsOffsets.size();
            while (i17 < size) {
                go8 go8Var7 = listCalculateItemsOffsets.get(i17);
                go8Var2 = go8Var7;
                if (go8Var2.getIndex() < ((go8) a60Var.first()).getIndex()) {
                }
            }
            list3 = arrayList2;
        }
        if (z) {
            xqbVar = xqb.Vertical;
        } else {
            xqbVar = xqb.Horizontal;
        }
        return new fo8(go8Var5, i15, z6, f5, jy9VarInvoke2, f4, z8, r13Var, cz3Var, io8Var.m2301getChildConstraintsmsEJaDk(), list3, i23, i44, i, z2, xqbVar, i4, i5, null);
    }
}
