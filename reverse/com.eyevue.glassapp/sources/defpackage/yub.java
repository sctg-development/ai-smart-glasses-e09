package defpackage;

import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,681:1\n677#1,4:683\n677#1,4:687\n677#1,4:691\n677#1,4:695\n677#1,4:699\n677#1,4:703\n677#1,4:752\n1#2:682\n33#3,6:707\n33#3,6:713\n235#3,3:719\n33#3,4:722\n238#3,2:726\n38#3:728\n240#3:729\n235#3,3:730\n33#3,4:733\n238#3,2:737\n38#3:739\n240#3:740\n235#3,3:741\n33#3,4:744\n238#3,2:748\n38#3:750\n240#3:751\n33#3,6:756\n33#3,6:762\n171#3,13:768\n33#3,6:781\n33#3,6:787\n33#3,6:793\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n*L\n69#1:683,4\n134#1:687,4\n155#1:691,4\n175#1:695,4\n214#1:699,4\n236#1:703,4\n445#1:752,4\n335#1:707,6\n361#1:713,6\n401#1:719,3\n401#1:722,4\n401#1:726,2\n401#1:728\n401#1:729\n406#1:730,3\n406#1:733,4\n406#1:737,2\n406#1:739\n406#1:740\n411#1:741,3\n411#1:744,4\n411#1:748,2\n411#1:750\n411#1:751\n499#1:756,6\n524#1:762,6\n543#1:768,13\n651#1:781,6\n658#1:787,6\n664#1:793,6\n*E\n"})
public final class yub {
    public static final float a = -0.5f;
    public static final float b = 0.5f;

    @p9f({"SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt$measurePager$14\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,681:1\n33#2,6:682\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt$measurePager$14\n*L\n456#1:682,6\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<py9> a;
        public final /* synthetic */ jqa<u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<py9> list, jqa<u1h> jqaVar) {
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
            List<py9> list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).place(aVar);
            }
            hdb.m2157attachToScopeimpl(this.b);
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public static final b a = new b();

        public b() {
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

    public static final class c extends ah8 implements gm6<Integer, py9> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ int F;
        public final /* synthetic */ en8 a;
        public final /* synthetic */ long b;
        public final /* synthetic */ xub c;
        public final /* synthetic */ long d;
        public final /* synthetic */ xqb e;
        public final /* synthetic */ om.b f;
        public final /* synthetic */ om.c m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(en8 en8Var, long j, xub xubVar, long j2, xqb xqbVar, om.b bVar, om.c cVar, boolean z, int i) {
            super(1);
            this.a = en8Var;
            this.b = j;
            this.c = xubVar;
            this.d = j2;
            this.e = xqbVar;
            this.f = bVar;
            this.m = cVar;
            this.C = z;
            this.F = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ py9 invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final py9 invoke(int i) {
            en8 en8Var = this.a;
            return yub.m5558getAndMeasureSGf7dI0(en8Var, i, this.b, this.c, this.d, this.e, this.f, this.m, en8Var.getLayoutDirection(), this.C, this.F);
        }
    }

    public static final class d extends ah8 implements gm6<Integer, py9> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ int F;
        public final /* synthetic */ en8 a;
        public final /* synthetic */ long b;
        public final /* synthetic */ xub c;
        public final /* synthetic */ long d;
        public final /* synthetic */ xqb e;
        public final /* synthetic */ om.b f;
        public final /* synthetic */ om.c m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(en8 en8Var, long j, xub xubVar, long j2, xqb xqbVar, om.b bVar, om.c cVar, boolean z, int i) {
            super(1);
            this.a = en8Var;
            this.b = j;
            this.c = xubVar;
            this.d = j2;
            this.e = xqbVar;
            this.f = bVar;
            this.m = cVar;
            this.C = z;
            this.F = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ py9 invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final py9 invoke(int i) {
            en8 en8Var = this.a;
            return yub.m5558getAndMeasureSGf7dI0(en8Var, i, this.b, this.c, this.d, this.e, this.f, this.m, en8Var.getLayoutDirection(), this.C, this.F);
        }
    }

    private static final py9 calculateNewCurrentPage(int i, List<py9> list, int i2, int i3, int i4, d6f d6fVar, int i5) {
        py9 py9Var;
        if (list.isEmpty()) {
            py9Var = null;
        } else {
            py9 py9Var2 = list.get(0);
            py9 py9Var3 = py9Var2;
            float f = -Math.abs(e6f.calculateDistanceToDesiredSnapPosition(i, i2, i3, i4, py9Var3.getOffset(), py9Var3.getIndex(), d6fVar, i5));
            int lastIndex = t82.getLastIndex(list);
            int i6 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    py9 py9Var4 = list.get(i6);
                    py9 py9Var5 = py9Var4;
                    float f2 = -Math.abs(e6f.calculateDistanceToDesiredSnapPosition(i, i2, i3, i4, py9Var5.getOffset(), py9Var5.getIndex(), d6fVar, i5));
                    if (Float.compare(f, f2) < 0) {
                        py9Var2 = py9Var4;
                        f = f2;
                    }
                    if (i6 == lastIndex) {
                        break;
                    }
                    i6++;
                }
            }
            py9Var = py9Var2;
        }
        return py9Var;
    }

    private static final List<py9> calculatePagesOffsets(en8 en8Var, List<py9> list, List<py9> list2, List<py9> list3, int i, int i2, int i3, int i4, int i5, xqb xqbVar, boolean z, cz3 cz3Var, int i6, int i7) {
        int i8 = i5;
        int i9 = i7 + i6;
        int i10 = xqbVar == xqb.Vertical ? i2 : i;
        boolean z2 = i3 < Math.min(i10, i4);
        if (z2 && i8 != 0) {
            throw new IllegalStateException(("non-zero pagesScrollOffset=" + i8).toString());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size() + list3.size());
        if (!z2) {
            int size = list2.size();
            int i11 = i8;
            for (int i12 = 0; i12 < size; i12++) {
                py9 py9Var = list2.get(i12);
                i11 -= i9;
                py9Var.position(i11, i, i2);
                arrayList.add(py9Var);
            }
            int size2 = list.size();
            for (int i13 = 0; i13 < size2; i13++) {
                py9 py9Var2 = list.get(i13);
                py9Var2.position(i8, i, i2);
                arrayList.add(py9Var2);
                i8 += i9;
            }
            int size3 = list3.size();
            for (int i14 = 0; i14 < size3; i14++) {
                py9 py9Var3 = list3.get(i14);
                py9Var3.position(i8, i, i2);
                arrayList.add(py9Var3);
                i8 += i9;
            }
        } else {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new IllegalArgumentException("No extra pages");
            }
            int size4 = list.size();
            int[] iArr = new int[size4];
            for (int i15 = 0; i15 < size4; i15++) {
                iArr[i15] = i7;
            }
            int[] iArr2 = new int[size4];
            for (int i16 = 0; i16 < size4; i16++) {
                iArr2[i16] = 0;
            }
            androidx.compose.foundation.layout.c.f fVarM353spacedBy0680j_4 = androidx.compose.foundation.layout.c.a.a.m353spacedBy0680j_4(en8Var.mo645toDpu2uoSUM(i6));
            if (xqbVar == xqb.Vertical) {
                fVarM353spacedBy0680j_4.arrange(cz3Var, i10, iArr, iArr2);
            } else {
                fVarM353spacedBy0680j_4.arrange(cz3Var, i10, iArr, ti8.Ltr, iArr2);
            }
            ju7 indices = a80.getIndices(iArr2);
            if (z) {
                indices = y6d.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size5 = iArr2[first];
                    py9 py9Var4 = list.get(calculatePagesOffsets$reverseAware(first, z, size4));
                    if (z) {
                        size5 = (i10 - size5) - py9Var4.getSize();
                    }
                    py9Var4.position(size5, i, i2);
                    arrayList.add(py9Var4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        }
        return arrayList;
    }

    private static final int calculatePagesOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    private static final List<py9> createPagesAfterList(int i, int i2, int i3, List<Integer> list, gm6<? super Integer, py9> gm6Var) {
        int iMin = Math.min(i3 + i, i2 - 1);
        int i4 = i + 1;
        ArrayList arrayList = null;
        if (i4 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(gm6Var.invoke(Integer.valueOf(i4)));
                if (i4 == iMin) {
                    break;
                }
                i4++;
            }
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int iIntValue = list.get(i5).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i2) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(gm6Var.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    private static final List<py9> createPagesBeforeList(int i, int i2, List<Integer> list, gm6<? super Integer, py9> gm6Var) {
        int iMax = Math.max(0, i - i2);
        int i3 = i - 1;
        ArrayList arrayList = null;
        if (iMax <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(gm6Var.invoke(Integer.valueOf(i3)));
                if (i3 == iMax) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = list.get(i4).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(gm6Var.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? t82.emptyList() : arrayList;
    }

    private static final void debugLog(dm6<String> dm6Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAndMeasure-SGf7dI0, reason: not valid java name */
    public static final py9 m5558getAndMeasureSGf7dI0(en8 en8Var, int i, long j, xub xubVar, long j2, xqb xqbVar, om.b bVar, om.c cVar, ti8 ti8Var, boolean z, int i2) {
        return new py9(i, i2, en8Var.mo1715measure0kLqBqw(i, j), j2, xubVar.getKey(i), xqbVar, bVar, cVar, ti8Var, z, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    /* JADX INFO: renamed from: measurePager-bmk8ZPk, reason: not valid java name */
    public static final avb m5559measurePagerbmk8ZPk(@dza en8 en8Var, int i, @dza xub xubVar, int i2, int i3, int i4, int i5, int i6, int i7, long j, @dza xqb xqbVar, @k1b om.c cVar, @k1b om.b bVar, boolean z, long j2, int i8, int i9, @dza List<Integer> list, @dza d6f d6fVar, @dza jqa<u1h> jqaVar, @dza r13 r13Var, @dza an6<? super Integer, ? super Integer, ? super gm6<? super t.a, u1h>, ? extends jy9> an6Var) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        py9 py9Var;
        int i15;
        List<py9> list2;
        List arrayList;
        List arrayList2;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding");
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding");
        }
        int i16 = 0;
        int iCoerceAtLeast = y6d.coerceAtLeast(i8 + i5, 0);
        if (i <= 0) {
            return new avb(t82.emptyList(), i8, i5, i4, xqbVar, -i3, i2 + i4, false, i9, null, null, 0.0f, 0, false, d6fVar, an6Var.invoke(Integer.valueOf(ku2.m2964getMinWidthimpl(j)), Integer.valueOf(ku2.m2963getMinHeightimpl(j)), b.a), false, null, null, r13Var, 393216, null);
        }
        xqb xqbVar2 = xqb.Vertical;
        long jConstraints$default = nu2.Constraints$default(0, xqbVar == xqbVar2 ? ku2.m2962getMaxWidthimpl(j) : i8, 0, xqbVar != xqbVar2 ? ku2.m2961getMaxHeightimpl(j) : i8, 5, null);
        int i17 = i6;
        int i18 = i7;
        while (i17 > 0 && i18 > 0) {
            i17--;
            i18 -= iCoerceAtLeast;
        }
        int i19 = i18 * (-1);
        if (i17 >= i) {
            i17 = i - 1;
            i19 = 0;
        }
        a60 a60Var = new a60();
        int i20 = -i3;
        int i21 = (i5 < 0 ? i5 : 0) + i20;
        int i22 = i19 + i21;
        int iMax = 0;
        while (i22 < 0 && i17 > 0) {
            int i23 = i17 - 1;
            a60 a60Var2 = a60Var;
            int i24 = i16;
            int i25 = iCoerceAtLeast;
            py9 py9VarM5558getAndMeasureSGf7dI0 = m5558getAndMeasureSGf7dI0(en8Var, i23, jConstraints$default, xubVar, j2, xqbVar, bVar, cVar, en8Var.getLayoutDirection(), z, i8);
            a60Var2.add(i24, py9VarM5558getAndMeasureSGf7dI0);
            iMax = Math.max(iMax, py9VarM5558getAndMeasureSGf7dI0.getCrossAxisSize());
            i22 += i25;
            i17 = i23;
            i21 = i21;
            a60Var = a60Var2;
            i16 = i24;
            iCoerceAtLeast = i25;
            i20 = i20;
        }
        int i26 = i22;
        int i27 = i20;
        int i28 = i21;
        a60 a60Var3 = a60Var;
        int i29 = i16;
        int i30 = iCoerceAtLeast;
        int i31 = (i26 < i28 ? i28 : i26) - i28;
        int i32 = i2 + i4;
        int iCoerceAtLeast2 = y6d.coerceAtLeast(i32, i29);
        int i33 = -i31;
        int i34 = i29;
        int i35 = i34;
        int i36 = i17;
        while (i34 < a60Var3.size()) {
            if (i33 >= iCoerceAtLeast2) {
                a60Var3.remove(i34);
                i35 = 1;
            } else {
                i36++;
                i33 += i30;
                i34++;
            }
        }
        int i37 = i17;
        int i38 = i31;
        int i39 = i35;
        int i40 = i36;
        int i41 = i33;
        while (i40 < i && (i41 < iCoerceAtLeast2 || i41 <= 0 || a60Var3.isEmpty())) {
            int i42 = i32;
            int i43 = i40;
            int i44 = i37;
            int i45 = iCoerceAtLeast2;
            int i46 = i41;
            int i47 = i30;
            py9 py9VarM5558getAndMeasureSGf7dI1 = m5558getAndMeasureSGf7dI0(en8Var, i40, jConstraints$default, xubVar, j2, xqbVar, bVar, cVar, en8Var.getLayoutDirection(), z, i8);
            int i48 = i - 1;
            i41 = (i43 == i48 ? i8 : i47) + i46;
            if (i41 > i28 || i43 == i48) {
                iMax = Math.max(iMax, py9VarM5558getAndMeasureSGf7dI1.getCrossAxisSize());
                a60Var3.add(py9VarM5558getAndMeasureSGf7dI1);
                i37 = i44;
            } else {
                i38 -= i47;
                i37 = i43 + 1;
                i39 = 1;
            }
            i40 = i43 + 1;
            i32 = i42;
            i30 = i47;
            iCoerceAtLeast2 = i45;
        }
        int i49 = i37;
        int i50 = i32;
        int i51 = i40;
        int i52 = i41;
        int i53 = i30;
        if (i52 < i2) {
            int i54 = i2 - i52;
            int i55 = i38 - i54;
            int i56 = i54 + i52;
            i14 = i49;
            int i57 = i53;
            int i58 = i55;
            while (i58 < i3 && i14 > 0) {
                i14--;
                int i59 = i57;
                py9 py9VarM5558getAndMeasureSGf7dI2 = m5558getAndMeasureSGf7dI0(en8Var, i14, jConstraints$default, xubVar, j2, xqbVar, bVar, cVar, en8Var.getLayoutDirection(), z, i8);
                a60Var3.add(0, py9VarM5558getAndMeasureSGf7dI2);
                iMax = Math.max(iMax, py9VarM5558getAndMeasureSGf7dI2.getCrossAxisSize());
                i58 += i59;
                i57 = i59;
            }
            i10 = i57;
            i11 = 0;
            if (i58 < 0) {
                i12 = i56 + i58;
                i13 = 0;
            } else {
                i13 = i58;
                i12 = i56;
            }
        } else {
            i10 = i53;
            i11 = 0;
            i12 = i52;
            i13 = i38;
            i14 = i49;
        }
        if (i13 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i60 = -i13;
        py9 py9Var2 = (py9) a60Var3.first();
        if (i3 > 0 || i5 < 0) {
            int size = a60Var3.size();
            int i61 = i13;
            int i62 = i11;
            while (i62 < size && i61 != 0 && i10 <= i61 && i62 != t82.getLastIndex(a60Var3)) {
                i61 -= i10;
                i62++;
                py9Var2 = (py9) a60Var3.get(i62);
            }
            py9Var = py9Var2;
            i15 = i61;
        } else {
            i15 = i13;
            py9Var = py9Var2;
        }
        int i63 = iMax;
        py9 py9Var3 = py9Var;
        int i64 = i11;
        List<py9> listCreatePagesBeforeList = createPagesBeforeList(i14, i9, list, new d(en8Var, jConstraints$default, xubVar, j2, xqbVar, bVar, cVar, z, i8));
        int size2 = listCreatePagesBeforeList.size();
        int iMax2 = i63;
        for (int i65 = i64; i65 < size2; i65++) {
            iMax2 = Math.max(iMax2, listCreatePagesBeforeList.get(i65).getCrossAxisSize());
        }
        int i66 = i10;
        List<py9> listCreatePagesAfterList = createPagesAfterList(((py9) a60Var3.last()).getIndex(), i, i9, list, new c(en8Var, jConstraints$default, xubVar, j2, xqbVar, bVar, cVar, z, i8));
        int size3 = listCreatePagesAfterList.size();
        int iMax3 = iMax2;
        for (int i67 = i64; i67 < size3; i67++) {
            iMax3 = Math.max(iMax3, listCreatePagesAfterList.get(i67).getCrossAxisSize());
        }
        int i68 = (t08.areEqual(py9Var3, a60Var3.first()) && listCreatePagesBeforeList.isEmpty() && listCreatePagesAfterList.isEmpty()) ? 1 : i64;
        xqb xqbVar3 = xqb.Vertical;
        int iM3483constrainWidthK40F9xA = nu2.m3483constrainWidthK40F9xA(j, xqbVar == xqbVar3 ? iMax3 : i12);
        if (xqbVar == xqbVar3) {
            iMax3 = i12;
        }
        int iM3482constrainHeightK40F9xA = nu2.m3482constrainHeightK40F9xA(j, iMax3);
        List<py9> listCalculatePagesOffsets = calculatePagesOffsets(en8Var, a60Var3, listCreatePagesBeforeList, listCreatePagesAfterList, iM3483constrainWidthK40F9xA, iM3482constrainHeightK40F9xA, i12, i2, i60, xqbVar, z, en8Var, i5, i8);
        if (i68 != 0) {
            list2 = listCalculatePagesOffsets;
        } else {
            ArrayList arrayList3 = new ArrayList(listCalculatePagesOffsets.size());
            int size4 = listCalculatePagesOffsets.size();
            for (int i69 = i64; i69 < size4; i69++) {
                py9 py9Var4 = listCalculatePagesOffsets.get(i69);
                py9 py9Var5 = py9Var4;
                if (py9Var5.getIndex() >= ((py9) a60Var3.first()).getIndex() && py9Var5.getIndex() <= ((py9) a60Var3.last()).getIndex()) {
                    arrayList3.add(py9Var4);
                }
            }
            list2 = arrayList3;
        }
        if (listCreatePagesBeforeList.isEmpty()) {
            arrayList = t82.emptyList();
        } else {
            arrayList = new ArrayList(listCalculatePagesOffsets.size());
            int size5 = listCalculatePagesOffsets.size();
            for (int i70 = i64; i70 < size5; i70++) {
                py9 py9Var6 = listCalculatePagesOffsets.get(i70);
                if (py9Var6.getIndex() < ((py9) a60Var3.first()).getIndex()) {
                    arrayList.add(py9Var6);
                }
            }
        }
        List list3 = arrayList;
        if (listCreatePagesAfterList.isEmpty()) {
            arrayList2 = t82.emptyList();
        } else {
            arrayList2 = new ArrayList(listCalculatePagesOffsets.size());
            int size6 = listCalculatePagesOffsets.size();
            for (int i71 = i64; i71 < size6; i71++) {
                py9 py9Var7 = listCalculatePagesOffsets.get(i71);
                if (py9Var7.getIndex() > ((py9) a60Var3.last()).getIndex()) {
                    arrayList2.add(py9Var7);
                }
            }
        }
        List list4 = arrayList2;
        int i72 = i12;
        py9 py9VarCalculateNewCurrentPage = calculateNewCurrentPage(xqbVar == xqb.Vertical ? iM3482constrainHeightK40F9xA : iM3483constrainWidthK40F9xA, list2, i3, i4, i66, d6fVar, i);
        return new avb(list2, i8, i5, i4, xqbVar, i27, i50, z, i9, py9Var3, py9VarCalculateNewCurrentPage, i66 == 0 ? 0.0f : y6d.coerceIn((d6fVar.position(i2, i8, i3, i4, py9VarCalculateNewCurrentPage != null ? py9VarCalculateNewCurrentPage.getIndex() : i64, i) - (py9VarCalculateNewCurrentPage != null ? py9VarCalculateNewCurrentPage.getOffset() : i64)) / i66, -0.5f, 0.5f), i15, (i51 < i || i72 > i2) ? 1 : i64, d6fVar, an6Var.invoke(Integer.valueOf(iM3483constrainWidthK40F9xA), Integer.valueOf(iM3482constrainHeightK40F9xA), new a(listCalculatePagesOffsets, jqaVar)), i39, list3, list4, r13Var);
    }
}
