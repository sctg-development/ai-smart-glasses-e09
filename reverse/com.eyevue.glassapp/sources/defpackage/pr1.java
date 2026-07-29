package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class pr1 {
    public static final boolean a = false;
    public static final boolean b = false;

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r8 r16
      0x0033: PHI (r8v39 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v6 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r8 r16
      0x0035: PHI (r8v3 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:323:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [yt8] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [r8f] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [iu2] */
    public static void a(ju2 ju2Var, yt8 yt8Var, int i, int i2, qr1 qr1Var) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj;
        int i3;
        cu2 cu2Var;
        r8f r8fVar;
        r8f r8fVar2;
        cu2 cu2Var2;
        r8f r8fVar3;
        ?? r5;
        r8f r8fVar4;
        int size;
        cu2 cu2Var3;
        int i4;
        int i5 = i;
        iu2 iu2Var = qr1Var.a;
        iu2 iu2Var2 = qr1Var.c;
        iu2 iu2Var3 = qr1Var.b;
        iu2 iu2Var4 = qr1Var.d;
        iu2 iu2Var5 = qr1Var.e;
        float f = qr1Var.k;
        boolean z4 = ju2Var.b0[i5] == iu2.b.WRAP_CONTENT;
        if (i5 == 0) {
            int i6 = iu2Var5.J0;
            z = i6 == 0;
            z2 = i6 == 1;
            if (i6 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            int i7 = iu2Var5.K0;
            z = i7 == 0;
            z2 = i7 == 1;
            if (i7 == 2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        boolean z5 = z2;
        boolean z6 = false;
        boolean z7 = z;
        ?? r8 = iu2Var;
        while (true) {
            obj = null;
            if (z6) {
                break;
            }
            cu2 cu2Var4 = r8.Y[i2];
            int i8 = z3 ? 1 : 4;
            int margin = cu2Var4.getMargin();
            iu2.b bVar = r8.b0[i5];
            float f2 = f;
            iu2.b bVar2 = iu2.b.MATCH_CONSTRAINT;
            boolean z8 = bVar == bVar2 && r8.y[i5] == 0;
            cu2 cu2Var5 = cu2Var4.f;
            if (cu2Var5 != null && r8 != iu2Var) {
                margin += cu2Var5.getMargin();
            }
            int i9 = margin;
            if (z3 && r8 != iu2Var && r8 != iu2Var3) {
                i8 = 8;
            }
            cu2 cu2Var6 = cu2Var4.f;
            if (cu2Var6 != null) {
                if (r8 == iu2Var3) {
                    yt8Var.addGreaterThan(cu2Var4.i, cu2Var6.i, i9, 6);
                } else {
                    yt8Var.addGreaterThan(cu2Var4.i, cu2Var6.i, i9, 8);
                }
                if (z8 && !z3) {
                    i8 = 5;
                }
                yt8Var.addEquality(cu2Var4.i, cu2Var4.f.i, i9, (r8 == iu2Var3 && z3 && r8.isInBarrier(i5)) ? 5 : i8);
            } else {
                iu2Var = iu2Var;
            }
            if (z4) {
                if (r8.getVisibility() == 8 || r8.b0[i5] != bVar2) {
                    i4 = 0;
                } else {
                    cu2[] cu2VarArr = r8.Y;
                    i4 = 0;
                    yt8Var.addGreaterThan(cu2VarArr[i2 + 1].i, cu2VarArr[i2].i, 0, 5);
                }
                yt8Var.addGreaterThan(r8.Y[i2].i, ju2Var.Y[i2].i, i4, 8);
            }
            cu2 cu2Var7 = r8.Y[i2 + 1].f;
            if (cu2Var7 != null) {
                iu2 iu2Var6 = cu2Var7.d;
                cu2 cu2Var8 = iu2Var6.Y[i2].f;
                if (cu2Var8 != null && cu2Var8.d == r8) {
                    obj = iu2Var6;
                }
            }
            if (obj != null) {
                r8 = obj;
                z6 = z6;
            } else {
                z6 = true;
            }
            iu2Var5 = iu2Var5;
            f = f2;
            iu2Var = iu2Var;
            r8 = r8;
        }
        iu2 iu2Var7 = iu2Var5;
        float f3 = f;
        iu2 iu2Var8 = iu2Var;
        if (iu2Var4 != null) {
            int i10 = i2 + 1;
            if (iu2Var2.Y[i10].f != null) {
                cu2 cu2Var9 = iu2Var4.Y[i10];
                if (iu2Var4.b0[i5] == iu2.b.MATCH_CONSTRAINT && iu2Var4.y[i5] == 0 && !z3) {
                    cu2 cu2Var10 = cu2Var9.f;
                    if (cu2Var10.d == ju2Var) {
                        yt8Var.addEquality(cu2Var9.i, cu2Var10.i, -cu2Var9.getMargin(), 5);
                    } else if (z3) {
                        cu2Var3 = cu2Var9.f;
                        if (cu2Var3.d == ju2Var) {
                            yt8Var.addEquality(cu2Var9.i, cu2Var3.i, -cu2Var9.getMargin(), 4);
                        }
                    }
                } else if (z3) {
                    cu2Var3 = cu2Var9.f;
                    if (cu2Var3.d == ju2Var) {
                        yt8Var.addEquality(cu2Var9.i, cu2Var3.i, -cu2Var9.getMargin(), 4);
                    }
                }
                yt8Var.addLowerThan(cu2Var9.i, iu2Var2.Y[i10].f.i, -cu2Var9.getMargin(), 6);
            }
        }
        if (z4) {
            int i11 = i2 + 1;
            r8f r8fVar5 = ju2Var.Y[i11].i;
            cu2 cu2Var11 = iu2Var2.Y[i11];
            yt8Var.addGreaterThan(r8fVar5, cu2Var11.i, cu2Var11.getMargin(), 8);
        }
        ArrayList<iu2> arrayList = qr1Var.h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f4 = (!qr1Var.r || qr1Var.t) ? f3 : qr1Var.j;
            float f5 = 0.0f;
            float f6 = 0.0f;
            iu2 iu2Var9 = null;
            int i12 = 0;
            while (i12 < size) {
                iu2 iu2Var10 = arrayList.get(i12);
                float f7 = iu2Var10.N0[i5];
                if (f7 < f5) {
                    if (qr1Var.t) {
                        cu2[] cu2VarArr2 = iu2Var10.Y;
                        yt8Var.addEquality(cu2VarArr2[i2 + 1].i, cu2VarArr2[i2].i, 0, 4);
                    } else {
                        f7 = 1.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i12++;
                    size = size;
                    arrayList = arrayList;
                    f5 = 0.0f;
                }
                if (f7 == 0.0f) {
                    cu2[] cu2VarArr3 = iu2Var10.Y;
                    yt8Var.addEquality(cu2VarArr3[i2 + 1].i, cu2VarArr3[i2].i, 0, 8);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (iu2Var9 != null) {
                        cu2[] cu2VarArr4 = iu2Var9.Y;
                        r8f r8fVar6 = cu2VarArr4[i2].i;
                        int i13 = i2 + 1;
                        r8f r8fVar7 = cu2VarArr4[i13].i;
                        cu2[] cu2VarArr5 = iu2Var10.Y;
                        r8f r8fVar8 = cu2VarArr5[i2].i;
                        r8f r8fVar9 = cu2VarArr5[i13].i;
                        a70 a70VarCreateRow = yt8Var.createRow();
                        a70VarCreateRow.createRowEqualMatchDimensions(f6, f4, f7, r8fVar6, r8fVar7, r8fVar8, r8fVar9);
                        yt8Var.addConstraint(a70VarCreateRow);
                    }
                    iu2Var9 = iu2Var10;
                    f6 = f7;
                }
                i12++;
                size = size;
                arrayList = arrayList;
                f5 = 0.0f;
            }
        }
        if (iu2Var3 != null && (iu2Var3 == iu2Var4 || z3)) {
            cu2 cu2Var12 = iu2Var8.Y[i2];
            int i14 = i2 + 1;
            cu2 cu2Var13 = iu2Var2.Y[i14];
            cu2 cu2Var14 = cu2Var12.f;
            r8f r8fVar10 = cu2Var14 != null ? cu2Var14.i : null;
            cu2 cu2Var15 = cu2Var13.f;
            r8f r8fVar11 = cu2Var15 != null ? cu2Var15.i : null;
            cu2 cu2Var16 = iu2Var3.Y[i2];
            if (iu2Var4 != null) {
                cu2Var13 = iu2Var4.Y[i14];
            }
            if (r8fVar10 != null && r8fVar11 != null) {
                yt8Var.addCentering(cu2Var16.i, r8fVar10, cu2Var16.getMargin(), i5 == 0 ? iu2Var7.q0 : iu2Var7.r0, r8fVar11, cu2Var13.i, cu2Var13.getMargin(), 7);
            }
        } else if (!z7 || iu2Var3 == null) {
            int i15 = 8;
            if (z5 && iu2Var3 != null) {
                int i16 = qr1Var.j;
                boolean z9 = i16 > 0 && qr1Var.i == i16;
                iu2 iu2Var11 = iu2Var3;
                iu2 iu2Var12 = iu2Var11;
                while (iu2Var12 != null) {
                    iu2 iu2Var13 = iu2Var12.P0[i5];
                    while (iu2Var13 != null && iu2Var13.getVisibility() == i15) {
                        iu2Var13 = iu2Var13.P0[i5];
                    }
                    if (iu2Var12 == iu2Var3 || iu2Var12 == iu2Var4 || iu2Var13 == null) {
                        iu2Var11 = iu2Var11;
                        i3 = i15;
                    } else {
                        iu2 iu2Var14 = iu2Var13 == iu2Var4 ? null : iu2Var13;
                        cu2 cu2Var17 = iu2Var12.Y[i2];
                        r8f r8fVar12 = cu2Var17.i;
                        cu2 cu2Var18 = cu2Var17.f;
                        if (cu2Var18 != null) {
                            r8f r8fVar13 = cu2Var18.i;
                        }
                        int i17 = i2 + 1;
                        r8f r8fVar14 = iu2Var11.Y[i17].i;
                        int margin2 = cu2Var17.getMargin();
                        int margin3 = iu2Var12.Y[i17].getMargin();
                        if (iu2Var14 != null) {
                            cu2Var = iu2Var14.Y[i2];
                            r8f r8fVar15 = cu2Var.i;
                            cu2 cu2Var19 = cu2Var.f;
                            r8fVar2 = cu2Var19 != null ? cu2Var19.i : null;
                            r8fVar = r8fVar15;
                        } else {
                            cu2Var = iu2Var4.Y[i2];
                            r8fVar = cu2Var != null ? cu2Var.i : null;
                            r8fVar2 = iu2Var12.Y[i17].i;
                        }
                        if (cu2Var != null) {
                            margin3 += cu2Var.getMargin();
                        }
                        int i18 = margin3;
                        int margin4 = iu2Var11.Y[i17].getMargin() + margin2;
                        int i19 = z9 ? 8 : 4;
                        if (r8fVar12 == null || r8fVar14 == null || r8fVar == null || r8fVar2 == null) {
                            i3 = 8;
                        } else {
                            i3 = 8;
                            yt8Var.addCentering(r8fVar12, r8fVar14, margin4, 0.5f, r8fVar, r8fVar2, i18, i19);
                        }
                        iu2Var13 = iu2Var14;
                    }
                    iu2Var11 = iu2Var12.getVisibility() != i3 ? iu2Var12 : iu2Var11;
                    iu2Var12 = iu2Var13;
                    i15 = i3;
                    i5 = i;
                }
                cu2 cu2Var20 = iu2Var3.Y[i2];
                cu2 cu2Var21 = iu2Var8.Y[i2].f;
                int i20 = i2 + 1;
                cu2 cu2Var22 = iu2Var4.Y[i20];
                cu2 cu2Var23 = iu2Var2.Y[i20].f;
                if (cu2Var21 != null) {
                    if (iu2Var3 != iu2Var4) {
                        yt8Var.addEquality(cu2Var20.i, cu2Var21.i, cu2Var20.getMargin(), 5);
                    } else if (cu2Var23 != null) {
                        yt8Var.addCentering(cu2Var20.i, cu2Var21.i, cu2Var20.getMargin(), 0.5f, cu2Var22.i, cu2Var23.i, cu2Var22.getMargin(), 5);
                    }
                }
                if (cu2Var23 != null && iu2Var3 != iu2Var4) {
                    yt8Var.addEquality(cu2Var22.i, cu2Var23.i, -cu2Var22.getMargin(), 5);
                }
            }
        } else {
            int i21 = qr1Var.j;
            boolean z10 = i21 > 0 && qr1Var.i == i21;
            iu2 iu2Var15 = iu2Var3;
            iu2 iu2Var16 = iu2Var15;
            while (iu2Var16 != null) {
                iu2 iu2Var17 = iu2Var16.P0[i5];
                while (iu2Var17 != null && iu2Var17.getVisibility() == 8) {
                    iu2Var17 = iu2Var17.P0[i5];
                }
                if (iu2Var17 != null || iu2Var16 == iu2Var4) {
                    cu2 cu2Var24 = iu2Var16.Y[i2];
                    r8f r8fVar16 = cu2Var24.i;
                    cu2 cu2Var25 = cu2Var24.f;
                    r8f r8fVar17 = cu2Var25 != null ? cu2Var25.i : null;
                    if (iu2Var15 != iu2Var16) {
                        r8fVar17 = iu2Var15.Y[i2 + 1].i;
                    } else if (iu2Var16 == iu2Var3) {
                        cu2 cu2Var26 = iu2Var8.Y[i2].f;
                        r8fVar17 = cu2Var26 != null ? cu2Var26.i : null;
                    }
                    int margin5 = cu2Var24.getMargin();
                    int i22 = i2 + 1;
                    int margin6 = iu2Var16.Y[i22].getMargin();
                    if (iu2Var17 != null) {
                        cu2Var2 = iu2Var17.Y[i2];
                        r8fVar3 = cu2Var2.i;
                    } else {
                        cu2Var2 = iu2Var2.Y[i22].f;
                        if (cu2Var2 != null) {
                            r8fVar3 = cu2Var2.i;
                        } else {
                            r8fVar3 = null;
                        }
                        r8f r8fVar18 = iu2Var16.Y[i22].i;
                        if (cu2Var2 != null) {
                            margin6 += cu2Var2.getMargin();
                        }
                        int margin7 = margin5 + iu2Var15.Y[i22].getMargin();
                        if (r8fVar16 == null && r8fVar17 != null && r8fVar3 != null && r8fVar18 != null) {
                            if (iu2Var16 == iu2Var3) {
                                margin7 = iu2Var3.Y[i2].getMargin();
                            }
                            iu2Var17 = iu2Var17;
                            yt8Var.addCentering(r8fVar16, r8fVar17, margin7, 0.5f, r8fVar3, r8fVar18, iu2Var16 == iu2Var4 ? iu2Var4.Y[i22].getMargin() : margin6, z10 ? 8 : 5);
                        }
                        if (iu2Var16.getVisibility() != 8) {
                            iu2Var16 = iu2Var15;
                        }
                        iu2Var15 = iu2Var16;
                        iu2Var16 = iu2Var17;
                    }
                    r8f r8fVar19 = iu2Var16.Y[i22].i;
                    if (cu2Var2 != null) {
                        margin6 += cu2Var2.getMargin();
                    }
                    int margin8 = margin5 + iu2Var15.Y[i22].getMargin();
                    if (r8fVar16 == null) {
                    }
                }
                if (iu2Var16.getVisibility() != 8) {
                    iu2Var16 = iu2Var15;
                }
                iu2Var15 = iu2Var16;
                iu2Var16 = iu2Var17;
            }
        }
        if ((!z7 && !z5) || iu2Var3 == null || iu2Var3 == iu2Var4) {
            return;
        }
        cu2[] cu2VarArr6 = iu2Var3.Y;
        cu2 cu2Var27 = cu2VarArr6[i2];
        if (iu2Var4 == null) {
            iu2Var4 = iu2Var3;
        }
        int i23 = i2 + 1;
        cu2 cu2Var28 = iu2Var4.Y[i23];
        cu2 cu2Var29 = cu2Var27.f;
        r8f r8fVar20 = cu2Var29 != null ? cu2Var29.i : null;
        cu2 cu2Var30 = cu2Var28.f;
        if (cu2Var30 != null) {
            r8fVar4 = cu2Var30.i;
        } else {
            r5 = 0;
        }
        if (iu2Var2 != iu2Var4) {
            cu2 cu2Var31 = iu2Var2.Y[i23].f;
            if (cu2Var31 != null) {
                r5 = r8fVar4;
                obj = cu2Var31.i;
            }
            r5 = r8fVar4;
            r5 = obj;
        }
        if (iu2Var3 == iu2Var4) {
            cu2Var28 = cu2VarArr6[i23];
        }
        if (r8fVar20 == null || r5 == 0) {
            return;
        }
        yt8Var.addCentering(cu2Var27.i, r8fVar20, cu2Var27.getMargin(), 0.5f, r5, cu2Var28.i, iu2Var4.Y[i23].getMargin(), 5);
    }

    public static void applyChainConstraints(ju2 ju2Var, yt8 yt8Var, ArrayList<iu2> arrayList, int i) {
        int i2;
        qr1[] qr1VarArr;
        int i3;
        if (i == 0) {
            i2 = ju2Var.M1;
            qr1VarArr = ju2Var.P1;
            i3 = 0;
        } else {
            i2 = ju2Var.N1;
            qr1VarArr = ju2Var.O1;
            i3 = 2;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            qr1 qr1Var = qr1VarArr[i4];
            qr1Var.define();
            if (arrayList == null || arrayList.contains(qr1Var.a)) {
                a(ju2Var, yt8Var, i, i3, qr1Var);
            }
        }
    }
}
