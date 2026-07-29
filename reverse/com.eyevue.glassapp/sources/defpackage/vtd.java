package defpackage;

import androidx.compose.foundation.layout.k;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n26#2:322\n26#2:323\n26#2:324\n26#2:326\n1#3:325\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n116#1:322\n168#1:323\n199#1:324\n210#1:326\n*E\n"})
public final class vtd {
    /* JADX WARN: Code duplicated, block: B:73:0x02a8 A[Catch: IllegalArgumentException -> 0x02ad, TryCatch #1 {IllegalArgumentException -> 0x02ad, blocks: (B:65:0x0293, B:73:0x02a8, B:78:0x02d2), top: B:119:0x0293 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d2 A[Catch: IllegalArgumentException -> 0x02ad, TRY_LEAVE, TryCatch #1 {IllegalArgumentException -> 0x02ad, blocks: (B:65:0x0293, B:73:0x02a8, B:78:0x02d2), top: B:119:0x0293 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02d7  */
    @dza
    public static final jy9 measure(@dza utd utdVar, int i, int i2, int i3, int i4, int i5, @dza n nVar, @dza List<? extends fy9> list, @dza t[] tVarArr, int i6, int i7, @k1b int[] iArr, int i8) throws Throwable {
        int[] iArr2;
        int[] iArr3;
        float f;
        String str;
        long j;
        String str2;
        String str3;
        long j2;
        String str4;
        String str5;
        int i9;
        utd utdVar2;
        int i10;
        int iCoerceIn;
        int i11;
        float f2;
        String str6;
        String str7;
        int i12;
        String str8;
        String str9;
        int i13;
        String str10;
        String str11;
        long j3;
        jw5 flowLayoutData;
        String str12;
        String str13;
        String str14;
        long j4;
        String str15;
        int i14;
        float f3;
        String str16;
        char c;
        int iIntValue;
        int iIntValue2;
        int iMax;
        int i15;
        int[] iArr4;
        jw5 flowLayoutData2;
        List<? extends fy9> list2 = list;
        int i16 = i7;
        int i17 = i16 - i6;
        int[] iArr5 = new int[i17];
        int i18 = i6;
        long j5 = i5;
        float f4 = 0.0f;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        boolean z = false;
        while (true) {
            Integer numValueOf = null;
            iArr2 = iArr5;
            if (i18 >= i16) {
                break;
            }
            int i23 = i22;
            fy9 fy9Var = list2.get(i18);
            wtd rowColumnParentData = ttd.getRowColumnParentData(fy9Var);
            float weight = ttd.getWeight(rowColumnParentData);
            z = z || ttd.isRelative(rowColumnParentData);
            if (weight > 0.0f) {
                float f5 = f4 + weight;
                i21++;
                i18 = i18;
                j5 = j5;
                iArr4 = iArr2;
                i17 = i17;
                f4 = f5;
            } else {
                if (i4 != Integer.MAX_VALUE && rowColumnParentData != null && (flowLayoutData2 = rowColumnParentData.getFlowLayoutData()) != null) {
                    numValueOf = Integer.valueOf(Math.round(flowLayoutData2.getFillCrossAxisFraction() * i4));
                }
                int i24 = i3 - i20;
                t tVarMo1911measureBRTryo0 = tVarArr[i18];
                if (tVarMo1911measureBRTryo0 == null) {
                    tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(utd.m4708createConstraintsxF2OJ5Q$default(utdVar, 0, numValueOf != null ? numValueOf.intValue() : 0, i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : y6d.coerceAtLeast(i24, 0), numValueOf != null ? numValueOf.intValue() : i4, false, 16, null));
                }
                int iMainAxisSize = utdVar.mainAxisSize(tVarMo1911measureBRTryo0);
                int iCrossAxisSize = utdVar.crossAxisSize(tVarMo1911measureBRTryo0);
                iArr4 = iArr2;
                iArr4[i18 - i6] = iMainAxisSize;
                int iMin = Math.min(i5, y6d.coerceAtLeast(i24 - iMainAxisSize, 0));
                i20 = iMainAxisSize + iMin + i20;
                int iMax2 = Math.max(i23, iCrossAxisSize);
                tVarArr[i18] = tVarMo1911measureBRTryo0;
                i23 = iMax2;
                i19 = iMin;
                i21 = i21;
            }
            i18++;
            iArr5 = iArr4;
            f4 = f4;
            i17 = i17;
            i22 = i23;
            j5 = j5;
        }
        int i25 = i20;
        int i26 = i21;
        int i27 = i22;
        long j6 = j5;
        int i28 = i17;
        float f6 = f4;
        if (i26 == 0) {
            i10 = i25 - i19;
            iArr3 = iArr2;
            iCoerceIn = 0;
            i9 = i;
            i11 = i27;
            utdVar2 = utdVar;
        } else {
            int i29 = i3 != Integer.MAX_VALUE ? i3 : i;
            iArr3 = iArr2;
            long j7 = j6 * ((long) (i26 - 1));
            long jCoerceAtLeast = y6d.coerceAtLeast(((long) (i29 - i25)) - j7, 0L);
            float f7 = jCoerceAtLeast / f6;
            int i30 = i6;
            long jRound = jCoerceAtLeast;
            while (true) {
                f = f6;
                str = "arrangementSpacingTotal ";
                j = jCoerceAtLeast;
                str2 = "fixedSpace ";
                str3 = "weightChildrenCount ";
                j2 = j7;
                str4 = "targetSpace ";
                str5 = "mainAxisMin ";
                if (i30 >= i16) {
                    break;
                }
                float weight2 = ttd.getWeight(ttd.getRowColumnParentData(list2.get(i30)));
                float f8 = f7 * weight2;
                try {
                    jRound -= (long) Math.round(f8);
                    i30++;
                    list2 = list;
                    i16 = i7;
                    f6 = f;
                    jCoerceAtLeast = j;
                    j7 = j2;
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i3 + "mainAxisMin " + i + "targetSpace " + i29 + "arrangementSpacingPx " + j6 + "weightChildrenCount " + i26 + "fixedSpace " + i25 + "arrangementSpacingTotal " + j2 + "remainingToTarget " + j + "totalWeight " + f + "weightUnitSpace " + f7 + "itemWeight " + weight2 + "weightedSize " + f8).initCause(e);
                }
            }
            i9 = i;
            String str17 = "weightedSize ";
            String str18 = "weightUnitSpace ";
            float f9 = f;
            String str19 = "totalWeight ";
            long j8 = j;
            String str20 = "remainingToTarget ";
            long j9 = j2;
            long j10 = j6;
            int i31 = i27;
            int i32 = 0;
            int i33 = i6;
            while (i33 < i7) {
                if (tVarArr[i33] == null) {
                    fy9 fy9Var2 = list.get(i33);
                    wtd rowColumnParentData2 = ttd.getRowColumnParentData(fy9Var2);
                    float weight3 = ttd.getWeight(rowColumnParentData2);
                    String str21 = str4;
                    String str22 = str17;
                    Integer numValueOf2 = (i4 == Integer.MAX_VALUE || rowColumnParentData2 == null || (flowLayoutData = rowColumnParentData2.getFlowLayoutData()) == null) ? null : Integer.valueOf(Math.round(flowLayoutData.getFillCrossAxisFraction() * i4));
                    if (weight3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int sign = fq9.getSign(jRound);
                    int i34 = i26;
                    int i35 = i25;
                    jRound -= (long) sign;
                    float f10 = f7 * weight3;
                    float f11 = f7;
                    int iMax3 = Math.max(0, Math.round(f10) + sign);
                    try {
                        try {
                            if (ttd.getFill(rowColumnParentData2)) {
                                c = 65535;
                                int i36 = iMax3 != Integer.MAX_VALUE ? iMax3 : 0;
                                if (numValueOf2 != null) {
                                    iIntValue = numValueOf2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if (numValueOf2 != null) {
                                    iIntValue2 = numValueOf2.intValue();
                                } else {
                                    iIntValue2 = i4;
                                }
                                f3 = f11;
                                str14 = str21;
                                j4 = j9;
                                str15 = str5;
                                int i37 = iIntValue;
                                i14 = i34;
                                i12 = i35;
                                str13 = str3;
                                str16 = str;
                                str12 = str2;
                                j3 = j10;
                                t tVarMo1911measureBRTryo1 = fy9Var2.mo1911measureBRTryo0(utdVar.mo349createConstraintsxF2OJ5Q(i36, i37, iMax3, iIntValue2, true));
                                int iMainAxisSize2 = utdVar.mainAxisSize(tVarMo1911measureBRTryo1);
                                int iCrossAxisSize2 = utdVar.crossAxisSize(tVarMo1911measureBRTryo1);
                                iArr3[i33 - i6] = iMainAxisSize2;
                                i32 += iMainAxisSize2;
                                int iMax4 = Math.max(i31, iCrossAxisSize2);
                                tVarArr[i33] = tVarMo1911measureBRTryo1;
                                str10 = str12;
                                i31 = iMax4;
                                str6 = str13;
                                str11 = str16;
                                str7 = str22;
                                f2 = f3;
                                j9 = j4;
                                str8 = str14;
                                str9 = str15;
                                i13 = i14;
                            } else {
                                c = 65535;
                            }
                            t tVarMo1911measureBRTryo2 = fy9Var2.mo1911measureBRTryo0(utdVar.mo349createConstraintsxF2OJ5Q(i36, i37, iMax3, iIntValue2, true));
                            int iMainAxisSize3 = utdVar.mainAxisSize(tVarMo1911measureBRTryo2);
                            int iCrossAxisSize3 = utdVar.crossAxisSize(tVarMo1911measureBRTryo2);
                            iArr3[i33 - i6] = iMainAxisSize3;
                            i32 += iMainAxisSize3;
                            int iMax5 = Math.max(i31, iCrossAxisSize3);
                            tVarArr[i33] = tVarMo1911measureBRTryo2;
                            str10 = str12;
                            i31 = iMax5;
                            str6 = str13;
                            str11 = str16;
                            str7 = str22;
                            f2 = f3;
                            j9 = j4;
                            str8 = str14;
                            str9 = str15;
                            i13 = i14;
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i3 + str15 + i9 + str14 + i29 + "arrangementSpacingPx " + j3 + str13 + i14 + str12 + i12 + str16 + j4 + str20 + j8 + str19 + f9 + str18 + f3 + "weight " + weight3 + str22 + f10 + "crossAxisDesiredSize " + numValueOf2 + "remainderUnit " + sign + "childMainAxisSize " + iMax3).initCause(e);
                        }
                        if (numValueOf2 != null) {
                            iIntValue = numValueOf2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        if (numValueOf2 != null) {
                            iIntValue2 = numValueOf2.intValue();
                        } else {
                            iIntValue2 = i4;
                        }
                        f3 = f11;
                        str14 = str21;
                        j4 = j9;
                        str15 = str5;
                        int i38 = iIntValue;
                        i14 = i34;
                        i12 = i35;
                        str13 = str3;
                        str16 = str;
                        str12 = str2;
                        j3 = j10;
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        str12 = str2;
                        str13 = str3;
                        str14 = str21;
                        j4 = j9;
                        str15 = str5;
                        i12 = i35;
                        i14 = i34;
                        f3 = f11;
                        j3 = j10;
                        str16 = str;
                    }
                } else {
                    f2 = f7;
                    str6 = str3;
                    str7 = str17;
                    i12 = i25;
                    str8 = str4;
                    int i39 = i26;
                    str9 = str5;
                    String str23 = str;
                    i13 = i39;
                    long j11 = j10;
                    str10 = str2;
                    str11 = str23;
                    j3 = j11;
                }
                i33++;
                f9 = f9;
                str5 = str9;
                str4 = str8;
                i26 = i13;
                i25 = i12;
                f7 = f2;
                str17 = str7;
                j8 = j8;
                str18 = str18;
                str19 = str19;
                str20 = str20;
                str = str11;
                long j12 = j3;
                str3 = str6;
                str2 = str10;
                j10 = j12;
            }
            utdVar2 = utdVar;
            i10 = i25;
            iCoerceIn = y6d.coerceIn((int) (((long) i32) + j9), 0, i3 - i10);
            i11 = i31;
        }
        if (z) {
            int iMax6 = 0;
            iMax = 0;
            for (int i40 = i6; i40 < i7; i40++) {
                t tVar = tVarArr[i40];
                t08.checkNotNull(tVar);
                k crossAxisAlignment = ttd.getCrossAxisAlignment(ttd.getRowColumnParentData(tVar));
                Integer numCalculateAlignmentLinePosition$foundation_layout_release = crossAxisAlignment != null ? crossAxisAlignment.calculateAlignmentLinePosition$foundation_layout_release(tVar) : null;
                if (numCalculateAlignmentLinePosition$foundation_layout_release != null) {
                    int iIntValue3 = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                    int iCrossAxisSize4 = utdVar2.crossAxisSize(tVar);
                    iMax6 = Math.max(iMax6, iIntValue3 != Integer.MIN_VALUE ? numCalculateAlignmentLinePosition$foundation_layout_release.intValue() : 0);
                    if (iIntValue3 == Integer.MIN_VALUE) {
                        iIntValue3 = iCrossAxisSize4;
                    }
                    iMax = Math.max(iMax, iCrossAxisSize4 - iIntValue3);
                }
            }
            i15 = iMax6;
        } else {
            iMax = 0;
            i15 = 0;
        }
        int iMax7 = Math.max(y6d.coerceAtLeast(i10 + iCoerceIn, 0), i9);
        int iMax8 = Math.max(i11, Math.max(i2, iMax + i15));
        int[] iArr6 = new int[i28];
        for (int i41 = 0; i41 < i28; i41++) {
            iArr6[i41] = 0;
        }
        utdVar2.populateMainAxisPositions(iMax7, iArr3, iArr6, nVar);
        return utdVar.placeHelper(tVarArr, nVar, i15, iArr6, iMax7, iMax8, iArr, i8, i6, i7);
    }
}
