package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class sr1 extends nrh {
    public ArrayList<nrh> k;
    public int l;

    public sr1(iu2 iu2Var, int i) {
        super(iu2Var);
        this.k = new ArrayList<>();
        this.f = i;
        build();
    }

    private void build() {
        iu2 iu2Var;
        iu2 iu2Var2 = this.b;
        iu2 previousChainMember = iu2Var2.getPreviousChainMember(this.f);
        while (true) {
            iu2 iu2Var3 = previousChainMember;
            iu2Var = iu2Var2;
            iu2Var2 = iu2Var3;
            if (iu2Var2 == null) {
                break;
            } else {
                previousChainMember = iu2Var2.getPreviousChainMember(this.f);
            }
        }
        this.b = iu2Var;
        this.k.add(iu2Var.getRun(this.f));
        iu2 nextChainMember = iu2Var.getNextChainMember(this.f);
        while (nextChainMember != null) {
            this.k.add(nextChainMember.getRun(this.f));
            nextChainMember = nextChainMember.getNextChainMember(this.f);
        }
        for (nrh nrhVar : this.k) {
            int i = this.f;
            if (i == 0) {
                nrhVar.b.c = this;
            } else if (i == 1) {
                nrhVar.b.d = this;
            }
        }
        if (this.f == 0 && ((ju2) this.b.getParent()).isRtl() && this.k.size() > 1) {
            ArrayList<nrh> arrayList = this.k;
            this.b = arrayList.get(arrayList.size() - 1).b;
        }
        this.l = this.f == 0 ? this.b.getHorizontalChainStyle() : this.b.getVerticalChainStyle();
    }

    private iu2 getFirstVisibleWidget() {
        for (int i = 0; i < this.k.size(); i++) {
            nrh nrhVar = this.k.get(i);
            if (nrhVar.b.getVisibility() != 8) {
                return nrhVar.b;
            }
        }
        return null;
    }

    private iu2 getLastVisibleWidget() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            nrh nrhVar = this.k.get(size);
            if (nrhVar.b.getVisibility() != 8) {
                return nrhVar.b;
            }
        }
        return null;
    }

    @Override // defpackage.nrh
    public void applyToWidget() {
        for (int i = 0; i < this.k.size(); i++) {
            this.k.get(i).applyToWidget();
        }
    }

    @Override // defpackage.nrh
    public void c() {
        Iterator<nrh> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        int size = this.k.size();
        if (size < 1) {
            return;
        }
        iu2 iu2Var = this.k.get(0).b;
        iu2 iu2Var2 = this.k.get(size - 1).b;
        if (this.f == 0) {
            cu2 cu2Var = iu2Var.Q;
            cu2 cu2Var2 = iu2Var2.S;
            pz3 pz3VarG = g(cu2Var, 0);
            int margin = cu2Var.getMargin();
            iu2 firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.Q.getMargin();
            }
            if (pz3VarG != null) {
                a(this.h, pz3VarG, margin);
            }
            pz3 pz3VarG2 = g(cu2Var2, 0);
            int margin2 = cu2Var2.getMargin();
            iu2 lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.S.getMargin();
            }
            if (pz3VarG2 != null) {
                a(this.i, pz3VarG2, -margin2);
            }
        } else {
            cu2 cu2Var3 = iu2Var.R;
            cu2 cu2Var4 = iu2Var2.T;
            pz3 pz3VarG3 = g(cu2Var3, 1);
            int margin3 = cu2Var3.getMargin();
            iu2 firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.R.getMargin();
            }
            if (pz3VarG3 != null) {
                a(this.h, pz3VarG3, margin3);
            }
            pz3 pz3VarG4 = g(cu2Var4, 1);
            int margin4 = cu2Var4.getMargin();
            iu2 lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.T.getMargin();
            }
            if (pz3VarG4 != null) {
                a(this.i, pz3VarG4, -margin4);
            }
        }
        this.h.a = this;
        this.i.a = this;
    }

    @Override // defpackage.nrh
    public void d() {
        this.c = null;
        Iterator<nrh> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // defpackage.nrh
    public long getWrapDimension() {
        int size = this.k.size();
        long wrapDimension = 0;
        for (int i = 0; i < size; i++) {
            nrh nrhVar = this.k.get(i);
            wrapDimension = wrapDimension + ((long) nrhVar.h.f) + nrhVar.getWrapDimension() + ((long) nrhVar.i.f);
        }
        return wrapDimension;
    }

    @Override // defpackage.nrh
    public void h() {
        this.h.j = false;
        this.i.j = false;
    }

    @Override // defpackage.nrh
    public boolean i() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!this.k.get(i).i()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        for (nrh nrhVar : this.k) {
            sb.append("<");
            sb.append(nrhVar);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    @Override // defpackage.nrh, defpackage.jz3
    public void update(jz3 jz3Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f2;
        if (this.h.j && this.i.j) {
            iu2 parent = this.b.getParent();
            boolean zIsRtl = parent instanceof ju2 ? ((ju2) parent).isRtl() : false;
            int i14 = this.i.g - this.h.g;
            int size = this.k.size();
            int i15 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i15 >= size) {
                    i15 = -1;
                    break;
                } else if (this.k.get(i15).b.getVisibility() != 8) {
                    break;
                } else {
                    i15++;
                }
            }
            int i16 = size - 1;
            for (int i17 = i16; i17 >= 0; i17--) {
                if (this.k.get(i17).b.getVisibility() != 8) {
                    i = i17;
                    break;
                }
            }
            int i18 = 0;
            while (true) {
                if (i18 >= 2) {
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    f = 0.0f;
                    break;
                }
                int i19 = 0;
                i4 = 0;
                i5 = 0;
                int i20 = 0;
                f = 0.0f;
                while (i19 < size) {
                    nrh nrhVar = this.k.get(i19);
                    if (nrhVar.b.getVisibility() != i2) {
                        i20++;
                        if (i19 > 0 && i19 >= i15) {
                            i4 += nrhVar.h.f;
                        }
                        c64 c64Var = nrhVar.e;
                        int i21 = c64Var.g;
                        boolean z2 = nrhVar.d != iu2.b.MATCH_CONSTRAINT;
                        if (z2) {
                            int i22 = this.f;
                            if (i22 == 0 && !nrhVar.b.e.e.j) {
                                return;
                            }
                            if (i22 == 1 && !nrhVar.b.f.e.j) {
                                return;
                            } else {
                                i12 = i21;
                            }
                        } else {
                            i12 = i21;
                            if (nrhVar.a == 1 && i18 == 0) {
                                i13 = c64Var.m;
                                i5++;
                            } else {
                                if (c64Var.j) {
                                    i13 = i12;
                                }
                                if (z2) {
                                    i4 += i13;
                                } else {
                                    i5++;
                                    f2 = nrhVar.b.N0[this.f];
                                    if (f2 >= 0.0f) {
                                        f += f2;
                                    }
                                }
                                if (i19 >= i16 && i19 < i) {
                                    i4 += -nrhVar.i.f;
                                }
                            }
                            z2 = true;
                            if (z2) {
                                i5++;
                                f2 = nrhVar.b.N0[this.f];
                                if (f2 >= 0.0f) {
                                    f += f2;
                                }
                            } else {
                                i4 += i13;
                            }
                            if (i19 >= i16) {
                            }
                        }
                        i13 = i12;
                        if (z2) {
                            i5++;
                            f2 = nrhVar.b.N0[this.f];
                            if (f2 >= 0.0f) {
                                f += f2;
                            }
                        } else {
                            i4 += i13;
                        }
                        if (i19 >= i16) {
                        }
                    }
                    i19++;
                    i2 = 8;
                }
                if (i4 < i14 || i5 == 0) {
                    i3 = i20;
                    break;
                } else {
                    i18++;
                    i2 = 8;
                }
            }
            int i23 = this.h.g;
            if (zIsRtl) {
                i23 = this.i.g;
            }
            if (i4 > i14) {
                i23 = zIsRtl ? i23 + ((int) (((i4 - i14) / 2.0f) + 0.5f)) : i23 - ((int) (((i4 - i14) / 2.0f) + 0.5f));
            }
            if (i5 > 0) {
                float f3 = i14 - i4;
                int i24 = (int) ((f3 / i5) + 0.5f);
                int i25 = 0;
                int i26 = 0;
                while (i25 < size) {
                    nrh nrhVar2 = this.k.get(i25);
                    int i27 = i24;
                    int i28 = i4;
                    if (nrhVar2.b.getVisibility() != 8 && nrhVar2.d == iu2.b.MATCH_CONSTRAINT) {
                        c64 c64Var2 = nrhVar2.e;
                        if (c64Var2.j) {
                            zIsRtl = zIsRtl;
                            i23 = i23;
                            f3 = f3;
                        } else {
                            int i29 = f > 0.0f ? (int) (((nrhVar2.b.N0[this.f] * f3) / f) + 0.5f) : i27;
                            if (this.f == 0) {
                                iu2 iu2Var = nrhVar2.b;
                                i11 = iu2Var.A;
                                i10 = iu2Var.z;
                            } else {
                                iu2 iu2Var2 = nrhVar2.b;
                                int i30 = iu2Var2.D;
                                i10 = iu2Var2.C;
                                i11 = i30;
                            }
                            int iMax = Math.max(i10, nrhVar2.a == 1 ? Math.min(i29, c64Var2.m) : i29);
                            if (i11 > 0) {
                                iMax = Math.min(i11, iMax);
                            }
                            if (iMax != i29) {
                                i26++;
                                i29 = iMax;
                            }
                            nrhVar2.e.resolve(i29);
                        }
                    } else {
                        zIsRtl = zIsRtl;
                        i23 = i23;
                        f3 = f3;
                    }
                    i25++;
                    i24 = i27;
                    i4 = i28;
                    i23 = i23;
                    f3 = f3;
                    zIsRtl = zIsRtl;
                    i3 = i3;
                }
                z = zIsRtl;
                i6 = i3;
                i7 = i23;
                int i31 = i4;
                if (i26 > 0) {
                    i5 -= i26;
                    i4 = 0;
                    for (int i32 = 0; i32 < size; i32++) {
                        nrh nrhVar3 = this.k.get(i32);
                        if (nrhVar3.b.getVisibility() != 8) {
                            if (i32 > 0 && i32 >= i15) {
                                i4 += nrhVar3.h.f;
                            }
                            i4 += nrhVar3.e.g;
                            if (i32 < i16 && i32 < i) {
                                i4 += -nrhVar3.i.f;
                            }
                        }
                    }
                } else {
                    i4 = i31;
                }
                i9 = 2;
                if (this.l == 2 && i26 == 0) {
                    i8 = 0;
                    this.l = 0;
                } else {
                    i8 = 0;
                }
            } else {
                z = zIsRtl;
                i6 = i3;
                i7 = i23;
                i8 = 0;
                i9 = 2;
            }
            if (i4 > i14) {
                this.l = i9;
            }
            if (i6 > 0 && i5 == 0 && i15 == i) {
                this.l = i9;
            }
            int i33 = this.l;
            if (i33 == 1) {
                int i34 = i6;
                int i35 = i34 > 1 ? (i14 - i4) / (i34 - 1) : i34 == 1 ? (i14 - i4) / 2 : i8;
                if (i5 > 0) {
                    i35 = i8;
                }
                int i36 = i7;
                for (int i37 = i8; i37 < size; i37++) {
                    nrh nrhVar4 = this.k.get(z ? size - (i37 + 1) : i37);
                    if (nrhVar4.b.getVisibility() == 8) {
                        nrhVar4.h.resolve(i36);
                        nrhVar4.i.resolve(i36);
                    } else {
                        if (i37 > 0) {
                            i36 = z ? i36 - i35 : i36 + i35;
                        }
                        if (i37 > 0 && i37 >= i15) {
                            i36 = z ? i36 - nrhVar4.h.f : i36 + nrhVar4.h.f;
                        }
                        if (z) {
                            nrhVar4.i.resolve(i36);
                        } else {
                            nrhVar4.h.resolve(i36);
                        }
                        c64 c64Var3 = nrhVar4.e;
                        int i38 = c64Var3.g;
                        if (nrhVar4.d == iu2.b.MATCH_CONSTRAINT && nrhVar4.a == 1) {
                            i38 = c64Var3.m;
                        }
                        i36 = z ? i36 - i38 : i36 + i38;
                        if (z) {
                            nrhVar4.h.resolve(i36);
                        } else {
                            nrhVar4.i.resolve(i36);
                        }
                        nrhVar4.g = true;
                        if (i37 < i16 && i37 < i) {
                            i36 = z ? i36 - (-nrhVar4.i.f) : i36 + (-nrhVar4.i.f);
                        }
                    }
                }
                return;
            }
            int i39 = i6;
            if (i33 == 0) {
                int i40 = (i14 - i4) / (i39 + 1);
                if (i5 > 0) {
                    i40 = i8;
                }
                int i41 = i7;
                for (int i42 = i8; i42 < size; i42++) {
                    nrh nrhVar5 = this.k.get(z ? size - (i42 + 1) : i42);
                    if (nrhVar5.b.getVisibility() == 8) {
                        nrhVar5.h.resolve(i41);
                        nrhVar5.i.resolve(i41);
                    } else {
                        int i43 = z ? i41 - i40 : i41 + i40;
                        if (i42 > 0 && i42 >= i15) {
                            i43 = z ? i43 - nrhVar5.h.f : i43 + nrhVar5.h.f;
                        }
                        if (z) {
                            nrhVar5.i.resolve(i43);
                        } else {
                            nrhVar5.h.resolve(i43);
                        }
                        c64 c64Var4 = nrhVar5.e;
                        int iMin = c64Var4.g;
                        if (nrhVar5.d == iu2.b.MATCH_CONSTRAINT && nrhVar5.a == 1) {
                            iMin = Math.min(iMin, c64Var4.m);
                        }
                        i41 = z ? i43 - iMin : i43 + iMin;
                        if (z) {
                            nrhVar5.h.resolve(i41);
                        } else {
                            nrhVar5.i.resolve(i41);
                        }
                        if (i42 < i16 && i42 < i) {
                            i41 = z ? i41 - (-nrhVar5.i.f) : i41 + (-nrhVar5.i.f);
                        }
                    }
                }
                return;
            }
            if (i33 == 2) {
                float horizontalBiasPercent = this.f == 0 ? this.b.getHorizontalBiasPercent() : this.b.getVerticalBiasPercent();
                if (z) {
                    horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                }
                int i44 = (int) (((i14 - i4) * horizontalBiasPercent) + 0.5f);
                if (i44 < 0 || i5 > 0) {
                    i44 = i8;
                }
                int i45 = z ? i7 - i44 : i7 + i44;
                for (int i46 = i8; i46 < size; i46++) {
                    nrh nrhVar6 = this.k.get(z ? size - (i46 + 1) : i46);
                    if (nrhVar6.b.getVisibility() == 8) {
                        nrhVar6.h.resolve(i45);
                        nrhVar6.i.resolve(i45);
                    } else {
                        if (i46 > 0 && i46 >= i15) {
                            i45 = z ? i45 - nrhVar6.h.f : i45 + nrhVar6.h.f;
                        }
                        if (z) {
                            nrhVar6.i.resolve(i45);
                        } else {
                            nrhVar6.h.resolve(i45);
                        }
                        c64 c64Var5 = nrhVar6.e;
                        int i47 = c64Var5.g;
                        if (nrhVar6.d == iu2.b.MATCH_CONSTRAINT && nrhVar6.a == 1) {
                            i47 = c64Var5.m;
                        }
                        i45 = z ? i45 - i47 : i45 + i47;
                        if (z) {
                            nrhVar6.h.resolve(i45);
                        } else {
                            nrhVar6.i.resolve(i45);
                        }
                        if (i46 < i16 && i46 < i) {
                            i45 = z ? i45 - (-nrhVar6.i.f) : i45 + (-nrhVar6.i.f);
                        }
                    }
                }
            }
        }
    }
}
