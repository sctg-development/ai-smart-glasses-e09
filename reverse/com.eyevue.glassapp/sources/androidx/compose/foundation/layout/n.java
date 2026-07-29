package androidx.compose.foundation.layout;

import defpackage.a80;
import defpackage.ah8;
import defpackage.an6;
import defpackage.b65;
import defpackage.d92;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gdd;
import defpackage.gj8;
import defpackage.gm6;
import defpackage.gu1;
import defpackage.gv5;
import defpackage.hm2;
import defpackage.hv5;
import defpackage.i8e;
import defpackage.iy9;
import defpackage.j5h;
import defpackage.jm2;
import defpackage.jw5;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.kw5;
import defpackage.l08;
import defpackage.ll2;
import defpackage.lu7;
import defpackage.ly2;
import defpackage.nl2;
import defpackage.nu2;
import defpackage.o1d;
import defpackage.oad;
import defpackage.om;
import defpackage.p9f;
import defpackage.pla;
import defpackage.pqa;
import defpackage.qm2;
import defpackage.qw5;
import defpackage.rk2;
import defpackage.rla;
import defpackage.rw5;
import defpackage.s82;
import defpackage.sk2;
import defpackage.t08;
import defpackage.tt7;
import defpackage.ttd;
import defpackage.u1h;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.wn2;
import defpackage.wtd;
import defpackage.y6d;
import defpackage.yqb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 10 IntList.kt\nandroidx/collection/IntListKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1544:1\n1223#2,6:1545\n1223#2,6:1551\n1223#2,6:1562\n1223#2,6:1600\n1223#2,6:1606\n1223#2,6:1617\n1223#2,6:1655\n1223#2,6:1661\n1223#2,6:1667\n1223#2,6:1673\n170#3,5:1557\n78#3,6:1568\n85#3,4:1583\n89#3,2:1593\n93#3:1598\n176#3:1599\n170#3,5:1612\n78#3,6:1623\n85#3,4:1638\n89#3,2:1648\n93#3:1653\n176#3:1654\n368#4,9:1574\n377#4,3:1595\n368#4,9:1629\n377#4,3:1650\n4032#5,6:1587\n4032#5,6:1642\n69#6,6:1679\n1#7:1685\n1208#8:1686\n1187#8,2:1687\n229#9:1689\n228#9:1690\n231#9:1691\n230#9:1699\n229#9:1700\n230#9:1702\n231#9:1703\n230#9:1704\n231#9:1705\n228#9:1706\n229#9:1707\n931#10:1692\n931#10:1693\n70#11:1694\n266#11,4:1695\n271#11:1701\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n94#1:1545,6\n104#1:1551,6\n111#1:1562,6\n158#1:1600,6\n168#1:1606,6\n174#1:1617,6\n381#1:1655,6\n415#1:1661,6\n444#1:1667,6\n476#1:1673,6\n111#1:1557,5\n111#1:1568,6\n111#1:1583,4\n111#1:1593,2\n111#1:1598\n111#1:1599\n174#1:1612,5\n174#1:1623,6\n174#1:1638,4\n174#1:1648,2\n174#1:1653\n174#1:1654\n111#1:1574,9\n111#1:1595,3\n174#1:1629,9\n174#1:1650,3\n111#1:1587,6\n174#1:1642,6\n905#1:1679,6\n1175#1:1686\n1175#1:1687,2\n1176#1:1689\n1177#1:1690\n1178#1:1691\n1375#1:1699\n1376#1:1700\n1497#1:1702\n1498#1:1703\n1511#1:1704\n1512#1:1705\n1524#1:1706\n1525#1:1707\n1227#1:1692\n1228#1:1693\n1351#1:1694\n1371#1:1695,4\n1371#1:1701\n*E\n"})
public final class n {

    @dza
    public static final androidx.compose.foundation.layout.k a;

    @dza
    public static final androidx.compose.foundation.layout.k b;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ l f;
        public final /* synthetic */ an6<gv5, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(androidx.compose.ui.e eVar, androidx.compose.foundation.layout.c.m mVar, androidx.compose.foundation.layout.c.e eVar2, int i, int i2, l lVar, an6<? super gv5, ? super jm2, ? super Integer, u1h> an6Var, int i3, int i4) {
            super(2);
            this.a = eVar;
            this.b = mVar;
            this.c = eVar2;
            this.d = i;
            this.e = i2;
            this.f = lVar;
            this.m = an6Var;
            this.C = i3;
            this.F = i4;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            n.FlowColumn(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an6<gv5, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(an6<? super gv5, ? super jm2, ? super Integer, u1h> an6Var) {
            super(2);
            this.a = an6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(985886665, i, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:169)");
            }
            this.a.invoke(hv5.b, jm2Var, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int C;
        public final /* synthetic */ int F;
        public final /* synthetic */ androidx.compose.ui.e a;
        public final /* synthetic */ androidx.compose.foundation.layout.c.e b;
        public final /* synthetic */ androidx.compose.foundation.layout.c.m c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ u f;
        public final /* synthetic */ an6<qw5, jm2, Integer, u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(androidx.compose.ui.e eVar, androidx.compose.foundation.layout.c.e eVar2, androidx.compose.foundation.layout.c.m mVar, int i, int i2, u uVar, an6<? super qw5, ? super jm2, ? super Integer, u1h> an6Var, int i3, int i4) {
            super(2);
            this.a = eVar;
            this.b = eVar2;
            this.c = mVar;
            this.d = i;
            this.e = i2;
            this.f = uVar;
            this.m = an6Var;
            this.C = i3;
            this.F = i4;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            n.FlowRow(this.a, this.b, this.c, this.d, this.e, this.f, this.m, jm2Var, oad.updateChangedFlags(this.C | 1), this.F);
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an6<qw5, jm2, Integer, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(an6<? super qw5, ? super jm2, ? super Integer, u1h> an6Var) {
            super(2);
            this.a = an6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @ll2(applier = "androidx.compose.ui.UiComposable")
        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-139531073, i, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:105)");
            }
            this.a.invoke(rw5.b, jm2Var, 6);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class e extends ah8 implements gm6<androidx.compose.ui.layout.t, u1h> {
        public final /* synthetic */ gdd.h<androidx.compose.ui.layout.t> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(gdd.h<androidx.compose.ui.layout.t> hVar) {
            super(1);
            this.a = hVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t tVar) {
            invoke2(tVar);
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b androidx.compose.ui.layout.t tVar) {
            this.a.a = tVar;
        }
    }

    public static final class f extends ah8 implements gm6<androidx.compose.ui.layout.t, u1h> {
        public final /* synthetic */ gdd.h<androidx.compose.ui.layout.t> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(gdd.h<androidx.compose.ui.layout.t> hVar) {
            super(1);
            this.a = hVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t tVar) {
            invoke2(tVar);
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b androidx.compose.ui.layout.t tVar) {
            this.a.a = tVar;
        }
    }

    public static final class g implements iy9 {
        public final /* synthetic */ t a;

        public g(t tVar) {
            this.a = tVar;
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends fy9> list, long j) {
            return this.a.mo414measure3p2s80s(nVar, s82.listOf(list), j);
        }
    }

    public static final class h extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public final /* synthetic */ int[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int[] iArr) {
            super(3);
            this.a = iArr;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(this.a[i]);
        }
    }

    public static final class i extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public final /* synthetic */ int[] a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(int[] iArr) {
            super(3);
            this.a = iArr;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(this.a[i]);
        }
    }

    @p9f({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt$placeHelper$5\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1544:1\n460#2,11:1545\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt$placeHelper$5\n*L\n1539#1:1545,11\n*E\n"})
    public static final class j extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public final /* synthetic */ pqa<jy9> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(pqa<jy9> pqaVar) {
            super(1);
            this.a = pqaVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
            pqa<jy9> pqaVar = this.a;
            int size = pqaVar.getSize();
            if (size > 0) {
                jy9[] content = pqaVar.getContent();
                int i = 0;
                do {
                    content[i].placeChildren();
                    i++;
                } while (i < size);
            }
        }
    }

    public static final class k implements iy9 {
        public final /* synthetic */ pla a;

        public k(pla plaVar) {
            this.a = plaVar;
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends fy9> list, long j) {
            return this.a.mo414measure3p2s80s(nVar, s82.listOf(list), j);
        }
    }

    static {
        androidx.compose.foundation.layout.k.c cVar = androidx.compose.foundation.layout.k.a;
        om.a aVar = om.a;
        a = cVar.vertical$foundation_layout_release(aVar.getTop());
        b = cVar.horizontal$foundation_layout_release(aVar.getStart());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0148  */
    /* JADX WARN: Code duplicated, block: B:115:0x0172  */
    /* JADX WARN: Code duplicated, block: B:116:0x0174  */
    /* JADX WARN: Code duplicated, block: B:119:0x017c  */
    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0186  */
    /* JADX WARN: Code duplicated, block: B:125:0x018e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:140:0x0214  */
    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:145:0x0247  */
    /* JADX WARN: Code duplicated, block: B:149:0x0257  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @b65
    @rk2
    public static final void FlowColumn(@k1b androidx.compose.ui.e eVar, @k1b androidx.compose.foundation.layout.c.m mVar, @k1b androidx.compose.foundation.layout.c.e eVar2, int i2, int i3, @k1b l lVar, @dza an6<? super gv5, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i4, int i5) {
        int i6;
        androidx.compose.foundation.layout.c.m top;
        int i7;
        androidx.compose.foundation.layout.c.e eVar3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.e eVar4;
        androidx.compose.foundation.layout.c.e start;
        int i18;
        l clip;
        int i19;
        boolean z;
        Object objRememberedValue;
        p pVar;
        l lVar2;
        pla plaVarColumnMeasurementMultiContentHelper;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue2;
        Object obj;
        boolean zChanged;
        Object objRememberedValue3;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        androidx.compose.ui.e eVar5;
        l lVar3;
        int i20;
        androidx.compose.foundation.layout.c.e eVar6;
        int i21;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1704849416);
        int i22 = i5 & 1;
        if (i22 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i4 & 48) == 0) {
                top = mVar;
                i6 |= jm2VarStartRestartGroup.changed(top) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    eVar3 = eVar2;
                    if (jm2VarStartRestartGroup.changed(eVar3)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & gu1.l) == 0) {
                        i10 = i2;
                        if (jm2VarStartRestartGroup.changed(i10)) {
                            i11 = 2048;
                        } else {
                            i11 = 1024;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 16;
                    if (i12 != 0) {
                        if ((i4 & CpioConstants.C_ISBLK) == 0) {
                            i13 = i3;
                            if (jm2VarStartRestartGroup.changed(i13)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i6 |= i14;
                        }
                        i15 = i5 & 32;
                        if (i15 != 0) {
                            i6 |= androidx.profileinstaller.d.c.k;
                        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(lVar)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i6 |= i16;
                        }
                        if ((i5 & 64) != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        if ((i6 & 599187) == 599186 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i22 != 0) {
                                eVar4 = androidx.compose.ui.e.m0;
                            } else {
                                eVar4 = eVar;
                            }
                            if (i23 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            }
                            if (i7 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            } else {
                                start = eVar3;
                            }
                            if (i9 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i10;
                            }
                            int i24 = i12 == 0 ? i13 : Integer.MAX_VALUE;
                            if (i15 != 0) {
                                clip = l.g.getClip();
                            } else {
                                clip = lVar;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                            }
                            i19 = i6 & 458752;
                            if (i19 == 131072) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            pVar = (p) objRememberedValue;
                            androidx.compose.foundation.layout.c.e eVar7 = start;
                            int i25 = i24;
                            int i26 = i24;
                            lVar2 = clip;
                            plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i25, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                            if (i19 == 131072) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((3670016 & i6) == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z3 | z2;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z4 || objRememberedValue2 == jm2.a.getEmpty()) {
                                obj = objRememberedValue2;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                                lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList);
                                jm2VarStartRestartGroup.updateRememberedValue(arrayList);
                                obj = arrayList;
                            }
                            obj = objRememberedValue2;
                            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts = gj8.combineAsVirtualLayouts((List) obj);
                            zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged || objRememberedValue3 == jm2.a.getEmpty()) {
                                objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            iy9 iy9Var = (iy9) objRememberedValue3;
                            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                            hm2.a aVar = hm2.p;
                            constructor = aVar.getConstructor();
                            if (jm2VarStartRestartGroup.getApplier() == null) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(constructor);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                            wm6VarCombineAsVirtualLayouts.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar5 = eVar4;
                            lVar3 = lVar2;
                            i20 = i18;
                            eVar6 = eVar7;
                            i21 = i26;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar5 = eVar;
                            lVar3 = lVar;
                            eVar6 = eVar3;
                            i20 = i10;
                            i21 = i13;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                        }
                    }
                    i6 |= CpioConstants.C_ISBLK;
                    i13 = i3;
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(lVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar8 = start;
                        int i27 = i24;
                        int i28 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i27, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList2);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList2);
                            obj = arrayList2;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList3);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList3);
                            obj = arrayList3;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts2 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var2 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar2 = hm2.p;
                        constructor = aVar2.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var2, aVar2.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar2.getSetModifier());
                        wm6VarCombineAsVirtualLayouts2.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar8;
                        i21 = i28;
                    } else {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar9 = start;
                        int i29 = i24;
                        int i210 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i29, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList4);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList4);
                            obj = arrayList4;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList5);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList5);
                            obj = arrayList5;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts3 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var3 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar3 = hm2.p;
                        constructor = aVar3.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var3, aVar3.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar3.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar3.getSetModifier());
                        wm6VarCombineAsVirtualLayouts3.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar9;
                        i21 = i210;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                    }
                }
                i6 |= gu1.l;
                i10 = i2;
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(lVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar10 = start;
                        int i211 = i24;
                        int i212 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList6);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList6);
                            obj = arrayList6;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList7);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList7);
                            obj = arrayList7;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts4 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var4 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar4 = hm2.p;
                        constructor = aVar4.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var4, aVar4.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar4.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar4.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier4, aVar4.getSetModifier());
                        wm6VarCombineAsVirtualLayouts4.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar10;
                        i21 = i212;
                    } else {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar11 = start;
                        int i213 = i24;
                        int i214 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i213, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList8);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList8);
                            obj = arrayList8;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList9);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList9);
                            obj = arrayList9;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts5 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var5 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar5 = hm2.p;
                        constructor = aVar5.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var5, aVar5.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar5.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar5.getSetModifier());
                        wm6VarCombineAsVirtualLayouts5.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar11;
                        i21 = i214;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar12 = start;
                    int i215 = i24;
                    int i216 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i215, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList10 = new ArrayList();
                        arrayList10.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList10);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList10);
                        obj = arrayList10;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11);
                        obj = arrayList11;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts6 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var6 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar6 = hm2.p;
                    constructor = aVar6.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var6, aVar6.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar6.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar6.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier6, aVar6.getSetModifier());
                    wm6VarCombineAsVirtualLayouts6.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar12;
                    i21 = i216;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar13 = start;
                    int i217 = i24;
                    int i218 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i217, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList12);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList12);
                        obj = arrayList12;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList13 = new ArrayList();
                        arrayList13.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList13);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList13);
                        obj = arrayList13;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts7 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var7 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar7 = hm2.p;
                    constructor = aVar7.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var7, aVar7.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar7.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar7.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar7.getSetModifier());
                    wm6VarCombineAsVirtualLayouts7.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar13;
                    i21 = i218;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= 384;
            eVar3 = eVar2;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    i10 = i2;
                    if (jm2VarStartRestartGroup.changed(i10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(lVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar14 = start;
                        int i219 = i24;
                        int i2110 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i219, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList14);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList14);
                            obj = arrayList14;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList15);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList15);
                            obj = arrayList15;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts8 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var8 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier8 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar8 = hm2.p;
                        constructor = aVar8.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var8, aVar8.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap8, aVar8.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar8.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier8, aVar8.getSetModifier());
                        wm6VarCombineAsVirtualLayouts8.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar14;
                        i21 = i2110;
                    } else {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar15 = start;
                        int i2111 = i24;
                        int i2112 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList16);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList16);
                            obj = arrayList16;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList17 = new ArrayList();
                            arrayList17.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList17);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList17);
                            obj = arrayList17;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts9 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var9 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier9 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar9 = hm2.p;
                        constructor = aVar9.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var9, aVar9.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar9.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar9.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier9, aVar9.getSetModifier());
                        wm6VarCombineAsVirtualLayouts9.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar15;
                        i21 = i2112;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar16 = start;
                    int i2113 = i24;
                    int i2114 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList18 = new ArrayList();
                        arrayList18.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList18);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList18);
                        obj = arrayList18;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList19 = new ArrayList();
                        arrayList19.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList19);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList19);
                        obj = arrayList19;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts10 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var10 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier10 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar10 = hm2.p;
                    constructor = aVar10.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var10, aVar10.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap10, aVar10.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar10.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier10, aVar10.getSetModifier());
                    wm6VarCombineAsVirtualLayouts10.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar16;
                    i21 = i2114;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar17 = start;
                    int i2115 = i24;
                    int i2116 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList110 = new ArrayList();
                        arrayList110.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList110);
                        obj = arrayList110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList111 = new ArrayList();
                        arrayList111.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList111);
                        obj = arrayList111;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts11 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var11 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier11 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar11 = hm2.p;
                    constructor = aVar11.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var11, aVar11.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar11.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar11.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier11, aVar11.getSetModifier());
                    wm6VarCombineAsVirtualLayouts11.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar17;
                    i21 = i2116;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            i10 = i2;
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar18 = start;
                    int i2117 = i24;
                    int i2118 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList112 = new ArrayList();
                        arrayList112.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList112);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList112);
                        obj = arrayList112;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList113 = new ArrayList();
                        arrayList113.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList113);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList113);
                        obj = arrayList113;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts12 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var12 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier12 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar12 = hm2.p;
                    constructor = aVar12.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var12, aVar12.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap12, aVar12.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar12.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier12, aVar12.getSetModifier());
                    wm6VarCombineAsVirtualLayouts12.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar18;
                    i21 = i2118;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar19 = start;
                    int i2119 = i24;
                    int i21110 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList114 = new ArrayList();
                        arrayList114.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList114);
                        obj = arrayList114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList115 = new ArrayList();
                        arrayList115.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList115);
                        obj = arrayList115;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts13 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var13 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier13 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar13 = hm2.p;
                    constructor = aVar13.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var13, aVar13.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar13.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar13.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier13, aVar13.getSetModifier());
                    wm6VarCombineAsVirtualLayouts13.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar19;
                    i21 = i21110;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(lVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar110 = start;
                int i21111 = i24;
                int i21112 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList116 = new ArrayList();
                    arrayList116.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList116);
                    obj = arrayList116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList117 = new ArrayList();
                    arrayList117.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList117);
                    obj = arrayList117;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts14 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var14 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier14 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar14 = hm2.p;
                constructor = aVar14.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var14, aVar14.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap14, aVar14.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar14.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier14, aVar14.getSetModifier());
                wm6VarCombineAsVirtualLayouts14.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar110;
                i21 = i21112;
            } else {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar111 = start;
                int i21113 = i24;
                int i21114 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList118 = new ArrayList();
                    arrayList118.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList118);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList118);
                    obj = arrayList118;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList119 = new ArrayList();
                    arrayList119.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList119);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList119);
                    obj = arrayList119;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts15 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var15 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap15 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier15 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar15 = hm2.p;
                constructor = aVar15.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var15, aVar15.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap15, aVar15.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar15.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier15, aVar15.getSetModifier());
                wm6VarCombineAsVirtualLayouts15.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar111;
                i21 = i21114;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
            }
        }
        i6 |= 48;
        top = mVar;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                eVar3 = eVar2;
                if (jm2VarStartRestartGroup.changed(eVar3)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    i10 = i2;
                    if (jm2VarStartRestartGroup.changed(i10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(lVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar112 = start;
                        int i21115 = i24;
                        int i21116 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1110 = new ArrayList();
                            arrayList1110.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1110);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1110);
                            obj = arrayList1110;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1111 = new ArrayList();
                            arrayList1111.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1111);
                            obj = arrayList1111;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts16 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var16 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap16 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier16 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar16 = hm2.p;
                        constructor = aVar16.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var16, aVar16.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap16, aVar16.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar16.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier16, aVar16.getSetModifier());
                        wm6VarCombineAsVirtualLayouts16.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar112;
                        i21 = i21116;
                    } else {
                        if (i22 != 0) {
                            eVar4 = androidx.compose.ui.e.m0;
                        } else {
                            eVar4 = eVar;
                        }
                        if (i23 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        }
                        if (i7 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        } else {
                            start = eVar3;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = l.g.getClip();
                        } else {
                            clip = lVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.e eVar113 = start;
                        int i21117 = i24;
                        int i21118 = i24;
                        lVar2 = clip;
                        plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1112 = new ArrayList();
                            arrayList1112.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1112);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1112);
                            obj = arrayList1112;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1113 = new ArrayList();
                            arrayList1113.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                            lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1113);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1113);
                            obj = arrayList1113;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts17 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var17 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap17 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier17 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                        hm2.a aVar17 = hm2.p;
                        constructor = aVar17.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var17, aVar17.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap17, aVar17.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar17.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier17, aVar17.getSetModifier());
                        wm6VarCombineAsVirtualLayouts17.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar5 = eVar4;
                        lVar3 = lVar2;
                        i20 = i18;
                        eVar6 = eVar113;
                        i21 = i21118;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar114 = start;
                    int i21119 = i24;
                    int i211110 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1114 = new ArrayList();
                        arrayList1114.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1114);
                        obj = arrayList1114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1115 = new ArrayList();
                        arrayList1115.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1115);
                        obj = arrayList1115;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts18 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var18 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap18 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier18 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar18 = hm2.p;
                    constructor = aVar18.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var18, aVar18.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap18, aVar18.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar18.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier18, aVar18.getSetModifier());
                    wm6VarCombineAsVirtualLayouts18.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar114;
                    i21 = i211110;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar115 = start;
                    int i211111 = i24;
                    int i211112 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1116 = new ArrayList();
                        arrayList1116.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1116);
                        obj = arrayList1116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1117 = new ArrayList();
                        arrayList1117.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1117);
                        obj = arrayList1117;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts19 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var19 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap19 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier19 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar19 = hm2.p;
                    constructor = aVar19.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var19, aVar19.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap19, aVar19.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar19.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier19, aVar19.getSetModifier());
                    wm6VarCombineAsVirtualLayouts19.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar115;
                    i21 = i211112;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            i10 = i2;
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar116 = start;
                    int i211113 = i24;
                    int i211114 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1118 = new ArrayList();
                        arrayList1118.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1118);
                        obj = arrayList1118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1119 = new ArrayList();
                        arrayList1119.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1119);
                        obj = arrayList1119;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts110 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var110 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar110 = hm2.p;
                    constructor = aVar110.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var110, aVar110.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap110, aVar110.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar110.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier110, aVar110.getSetModifier());
                    wm6VarCombineAsVirtualLayouts110.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar116;
                    i21 = i211114;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar117 = start;
                    int i211115 = i24;
                    int i211116 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11110 = new ArrayList();
                        arrayList11110.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11110);
                        obj = arrayList11110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11111 = new ArrayList();
                        arrayList11111.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11111);
                        obj = arrayList11111;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts111 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var111 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar111 = hm2.p;
                    constructor = aVar111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var111, aVar111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap111, aVar111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar111.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier111, aVar111.getSetModifier());
                    wm6VarCombineAsVirtualLayouts111.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar117;
                    i21 = i211116;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(lVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar118 = start;
                int i211117 = i24;
                int i211118 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11112 = new ArrayList();
                    arrayList11112.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11112);
                    obj = arrayList11112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11113 = new ArrayList();
                    arrayList11113.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11113);
                    obj = arrayList11113;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts112 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var112 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap112 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier112 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar112 = hm2.p;
                constructor = aVar112.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var112, aVar112.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap112, aVar112.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar112.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier112, aVar112.getSetModifier());
                wm6VarCombineAsVirtualLayouts112.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar118;
                i21 = i211118;
            } else {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar119 = start;
                int i211119 = i24;
                int i2111110 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i211119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11114 = new ArrayList();
                    arrayList11114.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11114);
                    obj = arrayList11114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11115 = new ArrayList();
                    arrayList11115.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11115);
                    obj = arrayList11115;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts113 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var113 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap113 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier113 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar113 = hm2.p;
                constructor = aVar113.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var113, aVar113.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap113, aVar113.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar113.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier113, aVar113.getSetModifier());
                wm6VarCombineAsVirtualLayouts113.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar119;
                i21 = i2111110;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
            }
        }
        i6 |= 384;
        eVar3 = eVar2;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & gu1.l) == 0) {
                i10 = i2;
                if (jm2VarStartRestartGroup.changed(i10)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i6 |= i11;
            }
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(lVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar1110 = start;
                    int i2111111 = i24;
                    int i2111112 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11116 = new ArrayList();
                        arrayList11116.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11116);
                        obj = arrayList11116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11117 = new ArrayList();
                        arrayList11117.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11117);
                        obj = arrayList11117;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts114 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var114 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap114 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier114 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar114 = hm2.p;
                    constructor = aVar114.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var114, aVar114.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap114, aVar114.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar114.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier114, aVar114.getSetModifier());
                    wm6VarCombineAsVirtualLayouts114.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar1110;
                    i21 = i2111112;
                } else {
                    if (i22 != 0) {
                        eVar4 = androidx.compose.ui.e.m0;
                    } else {
                        eVar4 = eVar;
                    }
                    if (i23 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    }
                    if (i7 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    } else {
                        start = eVar3;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = l.g.getClip();
                    } else {
                        clip = lVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.e eVar1111 = start;
                    int i2111113 = i24;
                    int i2111114 = i24;
                    lVar2 = clip;
                    plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11118 = new ArrayList();
                        arrayList11118.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11118);
                        obj = arrayList11118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11119 = new ArrayList();
                        arrayList11119.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                        lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11119);
                        obj = arrayList11119;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts115 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var115 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap115 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier115 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                    hm2.a aVar115 = hm2.p;
                    constructor = aVar115.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var115, aVar115.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap115, aVar115.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar115.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier115, aVar115.getSetModifier());
                    wm6VarCombineAsVirtualLayouts115.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar5 = eVar4;
                    lVar3 = lVar2;
                    i20 = i18;
                    eVar6 = eVar1111;
                    i21 = i2111114;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(lVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar1112 = start;
                int i2111115 = i24;
                int i2111116 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111110 = new ArrayList();
                    arrayList111110.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111110);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111110);
                    obj = arrayList111110;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111111 = new ArrayList();
                    arrayList111111.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111111);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111111);
                    obj = arrayList111111;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts116 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var116 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap116 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier116 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar116 = hm2.p;
                constructor = aVar116.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var116, aVar116.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap116, aVar116.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar116.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier116, aVar116.getSetModifier());
                wm6VarCombineAsVirtualLayouts116.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar1112;
                i21 = i2111116;
            } else {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar1113 = start;
                int i2111117 = i24;
                int i2111118 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111112 = new ArrayList();
                    arrayList111112.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111112);
                    obj = arrayList111112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111113 = new ArrayList();
                    arrayList111113.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111113);
                    obj = arrayList111113;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts117 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var117 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap117 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier117 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar117 = hm2.p;
                constructor = aVar117.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var117, aVar117.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap117, aVar117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar117.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier117, aVar117.getSetModifier());
                wm6VarCombineAsVirtualLayouts117.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar1113;
                i21 = i2111118;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
            }
        }
        i6 |= gu1.l;
        i10 = i2;
        i12 = i5 & 16;
        if (i12 != 0) {
            if ((i4 & CpioConstants.C_ISBLK) == 0) {
                i13 = i3;
                if (jm2VarStartRestartGroup.changed(i13)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i6 |= i14;
            }
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(lVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar1114 = start;
                int i2111119 = i24;
                int i21111110 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i2111119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111114 = new ArrayList();
                    arrayList111114.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111114);
                    obj = arrayList111114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111115 = new ArrayList();
                    arrayList111115.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111115);
                    obj = arrayList111115;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts118 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var118 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap118 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier118 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar118 = hm2.p;
                constructor = aVar118.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var118, aVar118.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap118, aVar118.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar118.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier118, aVar118.getSetModifier());
                wm6VarCombineAsVirtualLayouts118.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar1114;
                i21 = i21111110;
            } else {
                if (i22 != 0) {
                    eVar4 = androidx.compose.ui.e.m0;
                } else {
                    eVar4 = eVar;
                }
                if (i23 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                }
                if (i7 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                } else {
                    start = eVar3;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = l.g.getClip();
                } else {
                    clip = lVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.e eVar1115 = start;
                int i21111111 = i24;
                int i21111112 = i24;
                lVar2 = clip;
                plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21111111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111116 = new ArrayList();
                    arrayList111116.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111116);
                    obj = arrayList111116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111117 = new ArrayList();
                    arrayList111117.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                    lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111117);
                    obj = arrayList111117;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts119 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var119 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap119 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier119 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
                hm2.a aVar119 = hm2.p;
                constructor = aVar119.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var119, aVar119.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap119, aVar119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar119.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier119, aVar119.getSetModifier());
                wm6VarCombineAsVirtualLayouts119.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar5 = eVar4;
                lVar3 = lVar2;
                i20 = i18;
                eVar6 = eVar1115;
                i21 = i21111112;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
            }
        }
        i6 |= CpioConstants.C_ISBLK;
        i13 = i3;
        i15 = i5 & 32;
        if (i15 != 0) {
            i6 |= androidx.profileinstaller.d.c.k;
        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(lVar)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i6 |= i16;
        }
        if ((i5 & 64) != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        if ((i6 & 599187) == 599186) {
            if (i22 != 0) {
                eVar4 = androidx.compose.ui.e.m0;
            } else {
                eVar4 = eVar;
            }
            if (i23 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            }
            if (i7 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            } else {
                start = eVar3;
            }
            if (i9 != 0) {
                i18 = Integer.MAX_VALUE;
            } else {
                i18 = i10;
            }
            if (i12 == 0) {
            }
            if (i15 != 0) {
                clip = l.g.getClip();
            } else {
                clip = lVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
            }
            i19 = i6 & 458752;
            if (i19 == 131072) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            androidx.compose.foundation.layout.c.e eVar1116 = start;
            int i21111113 = i24;
            int i21111114 = i24;
            lVar2 = clip;
            plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21111113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
            if (i19 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((3670016 & i6) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                obj = objRememberedValue2;
                ArrayList arrayList111118 = new ArrayList();
                arrayList111118.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111118);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111118);
                obj = arrayList111118;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList111119 = new ArrayList();
                arrayList111119.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111119);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111119);
                obj = arrayList111119;
            }
            obj = objRememberedValue2;
            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts1110 = gj8.combineAsVirtualLayouts((List) obj);
            zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            iy9 iy9Var1110 = (iy9) objRememberedValue3;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
            hm2.a aVar1110 = hm2.p;
            constructor = aVar1110.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var1110, aVar1110.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1110, aVar1110.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1110.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1110, aVar1110.getSetModifier());
            wm6VarCombineAsVirtualLayouts1110.invoke(jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar5 = eVar4;
            lVar3 = lVar2;
            i20 = i18;
            eVar6 = eVar1116;
            i21 = i21111114;
        } else {
            if (i22 != 0) {
                eVar4 = androidx.compose.ui.e.m0;
            } else {
                eVar4 = eVar;
            }
            if (i23 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            }
            if (i7 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            } else {
                start = eVar3;
            }
            if (i9 != 0) {
                i18 = Integer.MAX_VALUE;
            } else {
                i18 = i10;
            }
            if (i12 == 0) {
            }
            if (i15 != 0) {
                clip = l.g.getClip();
            } else {
                clip = lVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1704849416, i6, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:156)");
            }
            i19 = i6 & 458752;
            if (i19 == 131072) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            androidx.compose.foundation.layout.c.e eVar1117 = start;
            int i21111115 = i24;
            int i21111116 = i24;
            lVar2 = clip;
            plaVarColumnMeasurementMultiContentHelper = columnMeasurementMultiContentHelper(top, start, i18, i21111115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
            if (i19 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((3670016 & i6) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                obj = objRememberedValue2;
                ArrayList arrayList1111110 = new ArrayList();
                arrayList1111110.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111110);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111110);
                obj = arrayList1111110;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList1111111 = new ArrayList();
                arrayList1111111.add(wk2.composableLambdaInstance(985886665, true, new b(an6Var)));
                lVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111111);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111111);
                obj = arrayList1111111;
            }
            obj = objRememberedValue2;
            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts1111 = gj8.combineAsVirtualLayouts((List) obj);
            zChanged = jm2VarStartRestartGroup.changed(plaVarColumnMeasurementMultiContentHelper);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarColumnMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            iy9 iy9Var1111 = (iy9) objRememberedValue3;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar4);
            hm2.a aVar1111 = hm2.p;
            constructor = aVar1111.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var1111, aVar1111.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1111, aVar1111.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1111.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1111, aVar1111.getSetModifier());
            wm6VarCombineAsVirtualLayouts1111.invoke(jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar5 = eVar4;
            lVar3 = lVar2;
            i20 = i18;
            eVar6 = eVar1117;
            i21 = i21111116;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar5, top, eVar6, i20, i21, lVar3, an6Var, i4, i5));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x0139  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:112:0x0148  */
    /* JADX WARN: Code duplicated, block: B:115:0x0172  */
    /* JADX WARN: Code duplicated, block: B:116:0x0174  */
    /* JADX WARN: Code duplicated, block: B:119:0x017c  */
    /* JADX WARN: Code duplicated, block: B:120:0x017e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0186  */
    /* JADX WARN: Code duplicated, block: B:125:0x018e  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:140:0x0214  */
    /* JADX WARN: Code duplicated, block: B:142:0x0222  */
    /* JADX WARN: Code duplicated, block: B:145:0x0247  */
    /* JADX WARN: Code duplicated, block: B:149:0x0257  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0114  */
    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @b65
    @rk2
    public static final void FlowRow(@k1b androidx.compose.ui.e eVar, @k1b androidx.compose.foundation.layout.c.e eVar2, @k1b androidx.compose.foundation.layout.c.m mVar, int i2, int i3, @k1b u uVar, @dza an6<? super qw5, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i4, int i5) {
        int i6;
        androidx.compose.foundation.layout.c.e start;
        int i7;
        androidx.compose.foundation.layout.c.m mVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.e eVar3;
        androidx.compose.foundation.layout.c.m top;
        int i18;
        u clip;
        int i19;
        boolean z;
        Object objRememberedValue;
        p pVar;
        u uVar2;
        pla plaVarRowMeasurementMultiContentHelper;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue2;
        Object obj;
        boolean zChanged;
        Object objRememberedValue3;
        int currentCompositeKeyHash;
        dm6<hm2> constructor;
        jm2 jm2VarM2420constructorimpl;
        wm6<hm2, Integer, u1h> setCompositeKeyHash;
        androidx.compose.ui.e eVar4;
        u uVar3;
        int i20;
        androidx.compose.foundation.layout.c.m mVar3;
        int i21;
        i8e i8eVarEndRestartGroup;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(437853230);
        int i22 = i5 & 1;
        if (i22 != 0) {
            i6 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i6 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i23 = i5 & 2;
        if (i23 == 0) {
            if ((i4 & 48) == 0) {
                start = eVar2;
                i6 |= jm2VarStartRestartGroup.changed(start) ? 32 : 16;
            }
            i7 = i5 & 4;
            if (i7 != 0) {
                if ((i4 & 384) == 0) {
                    mVar2 = mVar;
                    if (jm2VarStartRestartGroup.changed(mVar2)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 8;
                if (i9 != 0) {
                    if ((i4 & gu1.l) == 0) {
                        i10 = i2;
                        if (jm2VarStartRestartGroup.changed(i10)) {
                            i11 = 2048;
                        } else {
                            i11 = 1024;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 16;
                    if (i12 != 0) {
                        if ((i4 & CpioConstants.C_ISBLK) == 0) {
                            i13 = i3;
                            if (jm2VarStartRestartGroup.changed(i13)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i6 |= i14;
                        }
                        i15 = i5 & 32;
                        if (i15 != 0) {
                            i6 |= androidx.profileinstaller.d.c.k;
                        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                            if (jm2VarStartRestartGroup.changed(uVar)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i6 |= i16;
                        }
                        if ((i5 & 64) != 0) {
                            i6 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                                i17 = 1048576;
                            } else {
                                i17 = 524288;
                            }
                            i6 |= i17;
                        }
                        if ((i6 & 599187) == 599186 || !jm2VarStartRestartGroup.getSkipping()) {
                            if (i22 != 0) {
                                eVar3 = androidx.compose.ui.e.m0;
                            } else {
                                eVar3 = eVar;
                            }
                            if (i23 != 0) {
                                start = androidx.compose.foundation.layout.c.a.getStart();
                            }
                            if (i7 != 0) {
                                top = androidx.compose.foundation.layout.c.a.getTop();
                            } else {
                                top = mVar2;
                            }
                            if (i9 != 0) {
                                i18 = Integer.MAX_VALUE;
                            } else {
                                i18 = i10;
                            }
                            int i24 = i12 == 0 ? i13 : Integer.MAX_VALUE;
                            if (i15 != 0) {
                                clip = u.g.getClip();
                            } else {
                                clip = uVar;
                            }
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                            }
                            i19 = i6 & 458752;
                            if (i19 == 131072) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == jm2.a.getEmpty()) {
                                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            pVar = (p) objRememberedValue;
                            androidx.compose.foundation.layout.c.m mVar4 = top;
                            int i25 = i24;
                            int i26 = i24;
                            uVar2 = clip;
                            plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i25, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                            if (i19 == 131072) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((3670016 & i6) == 1048576) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z3 | z2;
                            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                            if (z4 || objRememberedValue2 == jm2.a.getEmpty()) {
                                obj = objRememberedValue2;
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                                uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList);
                                jm2VarStartRestartGroup.updateRememberedValue(arrayList);
                                obj = arrayList;
                            }
                            obj = objRememberedValue2;
                            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts = gj8.combineAsVirtualLayouts((List) obj);
                            zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                            if (zChanged || objRememberedValue3 == jm2.a.getEmpty()) {
                                objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            iy9 iy9Var = (iy9) objRememberedValue3;
                            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                            androidx.compose.ui.e eVarMaterializeModifier = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                            hm2.a aVar = hm2.p;
                            constructor = aVar.getConstructor();
                            if (jm2VarStartRestartGroup.getApplier() == null) {
                                nl2.invalidApplier();
                            }
                            jm2VarStartRestartGroup.startReusableNode();
                            if (jm2VarStartRestartGroup.getInserting()) {
                                jm2VarStartRestartGroup.createNode(constructor);
                            } else {
                                jm2VarStartRestartGroup.useNode();
                            }
                            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var, aVar.getSetMeasurePolicy());
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = aVar.getSetCompositeKeyHash();
                            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar.getSetModifier());
                            wm6VarCombineAsVirtualLayouts.invoke(jm2VarStartRestartGroup, 0);
                            jm2VarStartRestartGroup.endNode();
                            if (qm2.isTraceInProgress()) {
                                qm2.traceEventEnd();
                            }
                            eVar4 = eVar3;
                            uVar3 = uVar2;
                            i20 = i18;
                            mVar3 = mVar4;
                            i21 = i26;
                        } else {
                            jm2VarStartRestartGroup.skipToGroupEnd();
                            eVar4 = eVar;
                            uVar3 = uVar;
                            mVar3 = mVar2;
                            i20 = i10;
                            i21 = i13;
                        }
                        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                        if (i8eVarEndRestartGroup != null) {
                            i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                        }
                    }
                    i6 |= CpioConstants.C_ISBLK;
                    i13 = i3;
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(uVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar5 = top;
                        int i27 = i24;
                        int i28 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i27, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList2);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList2);
                            obj = arrayList2;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList3);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList3);
                            obj = arrayList3;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts2 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var2 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap2 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier2 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar2 = hm2.p;
                        constructor = aVar2.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var2, aVar2.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap2, aVar2.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier2, aVar2.getSetModifier());
                        wm6VarCombineAsVirtualLayouts2.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar5;
                        i21 = i28;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar6 = top;
                        int i29 = i24;
                        int i210 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i29, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList4 = new ArrayList();
                            arrayList4.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList4);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList4);
                            obj = arrayList4;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList5);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList5);
                            obj = arrayList5;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts3 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var3 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap3 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier3 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar3 = hm2.p;
                        constructor = aVar3.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var3, aVar3.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap3, aVar3.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier3, aVar3.getSetModifier());
                        wm6VarCombineAsVirtualLayouts3.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar6;
                        i21 = i210;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                    }
                }
                i6 |= gu1.l;
                i10 = i2;
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(uVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar7 = top;
                        int i211 = i24;
                        int i212 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList6);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList6);
                            obj = arrayList6;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList7);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList7);
                            obj = arrayList7;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts4 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var4 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap4 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier4 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar4 = hm2.p;
                        constructor = aVar4.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var4, aVar4.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap4, aVar4.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar4.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier4, aVar4.getSetModifier());
                        wm6VarCombineAsVirtualLayouts4.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar7;
                        i21 = i212;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar8 = top;
                        int i213 = i24;
                        int i214 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i213, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList8 = new ArrayList();
                            arrayList8.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList8);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList8);
                            obj = arrayList8;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList9);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList9);
                            obj = arrayList9;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts5 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var5 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap5 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier5 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar5 = hm2.p;
                        constructor = aVar5.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var5, aVar5.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap5, aVar5.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar5.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier5, aVar5.getSetModifier());
                        wm6VarCombineAsVirtualLayouts5.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar8;
                        i21 = i214;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar9 = top;
                    int i215 = i24;
                    int i216 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i215, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList10 = new ArrayList();
                        arrayList10.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList10);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList10);
                        obj = arrayList10;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11 = new ArrayList();
                        arrayList11.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11);
                        obj = arrayList11;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts6 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var6 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap6 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier6 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar6 = hm2.p;
                    constructor = aVar6.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var6, aVar6.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap6, aVar6.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar6.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier6, aVar6.getSetModifier());
                    wm6VarCombineAsVirtualLayouts6.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar9;
                    i21 = i216;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar10 = top;
                    int i217 = i24;
                    int i218 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i217, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList12 = new ArrayList();
                        arrayList12.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList12);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList12);
                        obj = arrayList12;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList13 = new ArrayList();
                        arrayList13.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList13);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList13);
                        obj = arrayList13;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts7 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var7 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap7 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier7 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar7 = hm2.p;
                    constructor = aVar7.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var7, aVar7.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap7, aVar7.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar7.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier7, aVar7.getSetModifier());
                    wm6VarCombineAsVirtualLayouts7.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar10;
                    i21 = i218;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= 384;
            mVar2 = mVar;
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    i10 = i2;
                    if (jm2VarStartRestartGroup.changed(i10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(uVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar11 = top;
                        int i219 = i24;
                        int i2110 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i219, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList14);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList14);
                            obj = arrayList14;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList15);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList15);
                            obj = arrayList15;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts8 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var8 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap8 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier8 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar8 = hm2.p;
                        constructor = aVar8.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var8, aVar8.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap8, aVar8.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar8.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier8, aVar8.getSetModifier());
                        wm6VarCombineAsVirtualLayouts8.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar11;
                        i21 = i2110;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar12 = top;
                        int i2111 = i24;
                        int i2112 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList16);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList16);
                            obj = arrayList16;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList17 = new ArrayList();
                            arrayList17.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList17);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList17);
                            obj = arrayList17;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts9 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var9 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap9 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier9 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar9 = hm2.p;
                        constructor = aVar9.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var9, aVar9.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap9, aVar9.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar9.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier9, aVar9.getSetModifier());
                        wm6VarCombineAsVirtualLayouts9.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar12;
                        i21 = i2112;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar13 = top;
                    int i2113 = i24;
                    int i2114 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList18 = new ArrayList();
                        arrayList18.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList18);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList18);
                        obj = arrayList18;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList19 = new ArrayList();
                        arrayList19.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList19);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList19);
                        obj = arrayList19;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts10 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var10 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap10 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier10 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar10 = hm2.p;
                    constructor = aVar10.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var10, aVar10.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap10, aVar10.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar10.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier10, aVar10.getSetModifier());
                    wm6VarCombineAsVirtualLayouts10.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar13;
                    i21 = i2114;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar14 = top;
                    int i2115 = i24;
                    int i2116 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList110 = new ArrayList();
                        arrayList110.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList110);
                        obj = arrayList110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList111 = new ArrayList();
                        arrayList111.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList111);
                        obj = arrayList111;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts11 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var11 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap11 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier11 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar11 = hm2.p;
                    constructor = aVar11.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var11, aVar11.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap11, aVar11.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar11.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier11, aVar11.getSetModifier());
                    wm6VarCombineAsVirtualLayouts11.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar14;
                    i21 = i2116;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            i10 = i2;
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar15 = top;
                    int i2117 = i24;
                    int i2118 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList112 = new ArrayList();
                        arrayList112.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList112);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList112);
                        obj = arrayList112;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList113 = new ArrayList();
                        arrayList113.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList113);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList113);
                        obj = arrayList113;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts12 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var12 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap12 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier12 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar12 = hm2.p;
                    constructor = aVar12.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var12, aVar12.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap12, aVar12.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar12.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier12, aVar12.getSetModifier());
                    wm6VarCombineAsVirtualLayouts12.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar15;
                    i21 = i2118;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar16 = top;
                    int i2119 = i24;
                    int i21110 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList114 = new ArrayList();
                        arrayList114.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList114);
                        obj = arrayList114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList115 = new ArrayList();
                        arrayList115.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList115);
                        obj = arrayList115;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts13 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var13 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap13 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier13 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar13 = hm2.p;
                    constructor = aVar13.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var13, aVar13.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap13, aVar13.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar13.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier13, aVar13.getSetModifier());
                    wm6VarCombineAsVirtualLayouts13.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar16;
                    i21 = i21110;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(uVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar17 = top;
                int i21111 = i24;
                int i21112 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList116 = new ArrayList();
                    arrayList116.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList116);
                    obj = arrayList116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList117 = new ArrayList();
                    arrayList117.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList117);
                    obj = arrayList117;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts14 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var14 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap14 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier14 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar14 = hm2.p;
                constructor = aVar14.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var14, aVar14.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap14, aVar14.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar14.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier14, aVar14.getSetModifier());
                wm6VarCombineAsVirtualLayouts14.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar17;
                i21 = i21112;
            } else {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar18 = top;
                int i21113 = i24;
                int i21114 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList118 = new ArrayList();
                    arrayList118.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList118);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList118);
                    obj = arrayList118;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList119 = new ArrayList();
                    arrayList119.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList119);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList119);
                    obj = arrayList119;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts15 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var15 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap15 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier15 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar15 = hm2.p;
                constructor = aVar15.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var15, aVar15.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap15, aVar15.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar15.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier15, aVar15.getSetModifier());
                wm6VarCombineAsVirtualLayouts15.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar18;
                i21 = i21114;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
            }
        }
        i6 |= 48;
        start = eVar2;
        i7 = i5 & 4;
        if (i7 != 0) {
            if ((i4 & 384) == 0) {
                mVar2 = mVar;
                if (jm2VarStartRestartGroup.changed(mVar2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i6 |= i8;
            }
            i9 = i5 & 8;
            if (i9 != 0) {
                if ((i4 & gu1.l) == 0) {
                    i10 = i2;
                    if (jm2VarStartRestartGroup.changed(i10)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 16;
                if (i12 != 0) {
                    if ((i4 & CpioConstants.C_ISBLK) == 0) {
                        i13 = i3;
                        if (jm2VarStartRestartGroup.changed(i13)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 32;
                    if (i15 != 0) {
                        i6 |= androidx.profileinstaller.d.c.k;
                    } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                        if (jm2VarStartRestartGroup.changed(uVar)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i6 |= i16;
                    }
                    if ((i5 & 64) != 0) {
                        i6 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i6 |= i17;
                    }
                    if ((i6 & 599187) == 599186) {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar19 = top;
                        int i21115 = i24;
                        int i21116 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1110 = new ArrayList();
                            arrayList1110.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1110);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1110);
                            obj = arrayList1110;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1111 = new ArrayList();
                            arrayList1111.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1111);
                            obj = arrayList1111;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts16 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var16 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap16 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier16 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar16 = hm2.p;
                        constructor = aVar16.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var16, aVar16.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap16, aVar16.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar16.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier16, aVar16.getSetModifier());
                        wm6VarCombineAsVirtualLayouts16.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar19;
                        i21 = i21116;
                    } else {
                        if (i22 != 0) {
                            eVar3 = androidx.compose.ui.e.m0;
                        } else {
                            eVar3 = eVar;
                        }
                        if (i23 != 0) {
                            start = androidx.compose.foundation.layout.c.a.getStart();
                        }
                        if (i7 != 0) {
                            top = androidx.compose.foundation.layout.c.a.getTop();
                        } else {
                            top = mVar2;
                        }
                        if (i9 != 0) {
                            i18 = Integer.MAX_VALUE;
                        } else {
                            i18 = i10;
                        }
                        if (i12 == 0) {
                        }
                        if (i15 != 0) {
                            clip = u.g.getClip();
                        } else {
                            clip = uVar;
                        }
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                        }
                        i19 = i6 & 458752;
                        if (i19 == 131072) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = clip.createOverflowState$foundation_layout_release();
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        pVar = (p) objRememberedValue;
                        androidx.compose.foundation.layout.c.m mVar110 = top;
                        int i21117 = i24;
                        int i21118 = i24;
                        uVar2 = clip;
                        plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                        if (i19 == 131072) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((3670016 & i6) == 1048576) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                        if (z4) {
                            obj = objRememberedValue2;
                            ArrayList arrayList1112 = new ArrayList();
                            arrayList1112.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1112);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1112);
                            obj = arrayList1112;
                        } else {
                            obj = objRememberedValue2;
                            ArrayList arrayList1113 = new ArrayList();
                            arrayList1113.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                            uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1113);
                            jm2VarStartRestartGroup.updateRememberedValue(arrayList1113);
                            obj = arrayList1113;
                        }
                        obj = objRememberedValue2;
                        wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts17 = gj8.combineAsVirtualLayouts((List) obj);
                        zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                        objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                            jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        iy9 iy9Var17 = (iy9) objRememberedValue3;
                        currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                        wn2 currentCompositionLocalMap17 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.ui.e eVarMaterializeModifier17 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                        hm2.a aVar17 = hm2.p;
                        constructor = aVar17.getConstructor();
                        if (jm2VarStartRestartGroup.getApplier() == null) {
                            nl2.invalidApplier();
                        }
                        jm2VarStartRestartGroup.startReusableNode();
                        if (jm2VarStartRestartGroup.getInserting()) {
                            jm2VarStartRestartGroup.createNode(constructor);
                        } else {
                            jm2VarStartRestartGroup.useNode();
                        }
                        jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var17, aVar17.getSetMeasurePolicy());
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap17, aVar17.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = aVar17.getSetCompositeKeyHash();
                        if (jm2VarM2420constructorimpl.getInserting()) {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        } else {
                            jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier17, aVar17.getSetModifier());
                        wm6VarCombineAsVirtualLayouts17.invoke(jm2VarStartRestartGroup, 0);
                        jm2VarStartRestartGroup.endNode();
                        if (qm2.isTraceInProgress()) {
                            qm2.traceEventEnd();
                        }
                        eVar4 = eVar3;
                        uVar3 = uVar2;
                        i20 = i18;
                        mVar3 = mVar110;
                        i21 = i21118;
                    }
                    i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                    if (i8eVarEndRestartGroup != null) {
                        i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                    }
                }
                i6 |= CpioConstants.C_ISBLK;
                i13 = i3;
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar111 = top;
                    int i21119 = i24;
                    int i211110 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1114 = new ArrayList();
                        arrayList1114.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1114);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1114);
                        obj = arrayList1114;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1115 = new ArrayList();
                        arrayList1115.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1115);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1115);
                        obj = arrayList1115;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts18 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var18 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap18 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier18 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar18 = hm2.p;
                    constructor = aVar18.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var18, aVar18.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap18, aVar18.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar18.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier18, aVar18.getSetModifier());
                    wm6VarCombineAsVirtualLayouts18.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar111;
                    i21 = i211110;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar112 = top;
                    int i211111 = i24;
                    int i211112 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1116 = new ArrayList();
                        arrayList1116.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1116);
                        obj = arrayList1116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1117 = new ArrayList();
                        arrayList1117.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1117);
                        obj = arrayList1117;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts19 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var19 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap19 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier19 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar19 = hm2.p;
                    constructor = aVar19.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var19, aVar19.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap19, aVar19.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar19.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier19, aVar19.getSetModifier());
                    wm6VarCombineAsVirtualLayouts19.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar112;
                    i21 = i211112;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= gu1.l;
            i10 = i2;
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar113 = top;
                    int i211113 = i24;
                    int i211114 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList1118 = new ArrayList();
                        arrayList1118.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1118);
                        obj = arrayList1118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList1119 = new ArrayList();
                        arrayList1119.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList1119);
                        obj = arrayList1119;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts110 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var110 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar110 = hm2.p;
                    constructor = aVar110.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var110, aVar110.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap110, aVar110.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar110.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier110, aVar110.getSetModifier());
                    wm6VarCombineAsVirtualLayouts110.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar113;
                    i21 = i211114;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar114 = top;
                    int i211115 = i24;
                    int i211116 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11110 = new ArrayList();
                        arrayList11110.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11110);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11110);
                        obj = arrayList11110;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11111 = new ArrayList();
                        arrayList11111.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11111);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11111);
                        obj = arrayList11111;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts111 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var111 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar111 = hm2.p;
                    constructor = aVar111.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var111, aVar111.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap111, aVar111.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar111.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier111, aVar111.getSetModifier());
                    wm6VarCombineAsVirtualLayouts111.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar114;
                    i21 = i211116;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(uVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar115 = top;
                int i211117 = i24;
                int i211118 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11112 = new ArrayList();
                    arrayList11112.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11112);
                    obj = arrayList11112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11113 = new ArrayList();
                    arrayList11113.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11113);
                    obj = arrayList11113;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts112 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var112 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap112 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier112 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar112 = hm2.p;
                constructor = aVar112.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var112, aVar112.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap112, aVar112.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar112.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier112, aVar112.getSetModifier());
                wm6VarCombineAsVirtualLayouts112.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar115;
                i21 = i211118;
            } else {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar116 = top;
                int i211119 = i24;
                int i2111110 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i211119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList11114 = new ArrayList();
                    arrayList11114.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11114);
                    obj = arrayList11114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList11115 = new ArrayList();
                    arrayList11115.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList11115);
                    obj = arrayList11115;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts113 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var113 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap113 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier113 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar113 = hm2.p;
                constructor = aVar113.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var113, aVar113.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap113, aVar113.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar113.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier113, aVar113.getSetModifier());
                wm6VarCombineAsVirtualLayouts113.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar116;
                i21 = i2111110;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
            }
        }
        i6 |= 384;
        mVar2 = mVar;
        i9 = i5 & 8;
        if (i9 != 0) {
            if ((i4 & gu1.l) == 0) {
                i10 = i2;
                if (jm2VarStartRestartGroup.changed(i10)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i6 |= i11;
            }
            i12 = i5 & 16;
            if (i12 != 0) {
                if ((i4 & CpioConstants.C_ISBLK) == 0) {
                    i13 = i3;
                    if (jm2VarStartRestartGroup.changed(i13)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 32;
                if (i15 != 0) {
                    i6 |= androidx.profileinstaller.d.c.k;
                } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                    if (jm2VarStartRestartGroup.changed(uVar)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i6 |= i16;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i6 |= i17;
                }
                if ((i6 & 599187) == 599186) {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar117 = top;
                    int i2111111 = i24;
                    int i2111112 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11116 = new ArrayList();
                        arrayList11116.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11116);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11116);
                        obj = arrayList11116;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11117 = new ArrayList();
                        arrayList11117.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11117);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11117);
                        obj = arrayList11117;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts114 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var114 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap114 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier114 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar114 = hm2.p;
                    constructor = aVar114.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var114, aVar114.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap114, aVar114.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar114.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier114, aVar114.getSetModifier());
                    wm6VarCombineAsVirtualLayouts114.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar117;
                    i21 = i2111112;
                } else {
                    if (i22 != 0) {
                        eVar3 = androidx.compose.ui.e.m0;
                    } else {
                        eVar3 = eVar;
                    }
                    if (i23 != 0) {
                        start = androidx.compose.foundation.layout.c.a.getStart();
                    }
                    if (i7 != 0) {
                        top = androidx.compose.foundation.layout.c.a.getTop();
                    } else {
                        top = mVar2;
                    }
                    if (i9 != 0) {
                        i18 = Integer.MAX_VALUE;
                    } else {
                        i18 = i10;
                    }
                    if (i12 == 0) {
                    }
                    if (i15 != 0) {
                        clip = u.g.getClip();
                    } else {
                        clip = uVar;
                    }
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                    }
                    i19 = i6 & 458752;
                    if (i19 == 131072) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = clip.createOverflowState$foundation_layout_release();
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    pVar = (p) objRememberedValue;
                    androidx.compose.foundation.layout.c.m mVar118 = top;
                    int i2111113 = i24;
                    int i2111114 = i24;
                    uVar2 = clip;
                    plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                    if (i19 == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((3670016 & i6) == 1048576) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                    if (z4) {
                        obj = objRememberedValue2;
                        ArrayList arrayList11118 = new ArrayList();
                        arrayList11118.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11118);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11118);
                        obj = arrayList11118;
                    } else {
                        obj = objRememberedValue2;
                        ArrayList arrayList11119 = new ArrayList();
                        arrayList11119.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                        uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList11119);
                        jm2VarStartRestartGroup.updateRememberedValue(arrayList11119);
                        obj = arrayList11119;
                    }
                    obj = objRememberedValue2;
                    wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts115 = gj8.combineAsVirtualLayouts((List) obj);
                    zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                    objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                        jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    iy9 iy9Var115 = (iy9) objRememberedValue3;
                    currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                    wn2 currentCompositionLocalMap115 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.ui.e eVarMaterializeModifier115 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                    hm2.a aVar115 = hm2.p;
                    constructor = aVar115.getConstructor();
                    if (jm2VarStartRestartGroup.getApplier() == null) {
                        nl2.invalidApplier();
                    }
                    jm2VarStartRestartGroup.startReusableNode();
                    if (jm2VarStartRestartGroup.getInserting()) {
                        jm2VarStartRestartGroup.createNode(constructor);
                    } else {
                        jm2VarStartRestartGroup.useNode();
                    }
                    jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var115, aVar115.getSetMeasurePolicy());
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap115, aVar115.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = aVar115.getSetCompositeKeyHash();
                    if (jm2VarM2420constructorimpl.getInserting()) {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier115, aVar115.getSetModifier());
                    wm6VarCombineAsVirtualLayouts115.invoke(jm2VarStartRestartGroup, 0);
                    jm2VarStartRestartGroup.endNode();
                    if (qm2.isTraceInProgress()) {
                        qm2.traceEventEnd();
                    }
                    eVar4 = eVar3;
                    uVar3 = uVar2;
                    i20 = i18;
                    mVar3 = mVar118;
                    i21 = i2111114;
                }
                i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
                if (i8eVarEndRestartGroup != null) {
                    i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
                }
            }
            i6 |= CpioConstants.C_ISBLK;
            i13 = i3;
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(uVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar119 = top;
                int i2111115 = i24;
                int i2111116 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111110 = new ArrayList();
                    arrayList111110.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111110);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111110);
                    obj = arrayList111110;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111111 = new ArrayList();
                    arrayList111111.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111111);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111111);
                    obj = arrayList111111;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts116 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var116 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap116 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier116 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar116 = hm2.p;
                constructor = aVar116.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var116, aVar116.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap116, aVar116.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar116.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier116, aVar116.getSetModifier());
                wm6VarCombineAsVirtualLayouts116.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar119;
                i21 = i2111116;
            } else {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar1110 = top;
                int i2111117 = i24;
                int i2111118 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111117, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111112 = new ArrayList();
                    arrayList111112.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111112);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111112);
                    obj = arrayList111112;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111113 = new ArrayList();
                    arrayList111113.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111113);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111113);
                    obj = arrayList111113;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts117 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var117 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap117 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier117 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar117 = hm2.p;
                constructor = aVar117.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var117, aVar117.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap117, aVar117.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar117.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier117, aVar117.getSetModifier());
                wm6VarCombineAsVirtualLayouts117.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar1110;
                i21 = i2111118;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
            }
        }
        i6 |= gu1.l;
        i10 = i2;
        i12 = i5 & 16;
        if (i12 != 0) {
            if ((i4 & CpioConstants.C_ISBLK) == 0) {
                i13 = i3;
                if (jm2VarStartRestartGroup.changed(i13)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i6 |= i14;
            }
            i15 = i5 & 32;
            if (i15 != 0) {
                i6 |= androidx.profileinstaller.d.c.k;
            } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
                if (jm2VarStartRestartGroup.changed(uVar)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i6 |= i16;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i6 & 599187) == 599186) {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar1111 = top;
                int i2111119 = i24;
                int i21111110 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i2111119, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111114 = new ArrayList();
                    arrayList111114.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111114);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111114);
                    obj = arrayList111114;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111115 = new ArrayList();
                    arrayList111115.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111115);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111115);
                    obj = arrayList111115;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts118 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var118 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap118 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier118 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar118 = hm2.p;
                constructor = aVar118.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var118, aVar118.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap118, aVar118.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar118.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier118, aVar118.getSetModifier());
                wm6VarCombineAsVirtualLayouts118.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar1111;
                i21 = i21111110;
            } else {
                if (i22 != 0) {
                    eVar3 = androidx.compose.ui.e.m0;
                } else {
                    eVar3 = eVar;
                }
                if (i23 != 0) {
                    start = androidx.compose.foundation.layout.c.a.getStart();
                }
                if (i7 != 0) {
                    top = androidx.compose.foundation.layout.c.a.getTop();
                } else {
                    top = mVar2;
                }
                if (i9 != 0) {
                    i18 = Integer.MAX_VALUE;
                } else {
                    i18 = i10;
                }
                if (i12 == 0) {
                }
                if (i15 != 0) {
                    clip = u.g.getClip();
                } else {
                    clip = uVar;
                }
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
                }
                i19 = i6 & 458752;
                if (i19 == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = clip.createOverflowState$foundation_layout_release();
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                pVar = (p) objRememberedValue;
                androidx.compose.foundation.layout.c.m mVar1112 = top;
                int i21111111 = i24;
                int i21111112 = i24;
                uVar2 = clip;
                plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21111111, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
                if (i19 == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((3670016 & i6) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (z4) {
                    obj = objRememberedValue2;
                    ArrayList arrayList111116 = new ArrayList();
                    arrayList111116.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111116);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111116);
                    obj = arrayList111116;
                } else {
                    obj = objRememberedValue2;
                    ArrayList arrayList111117 = new ArrayList();
                    arrayList111117.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                    uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111117);
                    jm2VarStartRestartGroup.updateRememberedValue(arrayList111117);
                    obj = arrayList111117;
                }
                obj = objRememberedValue2;
                wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts119 = gj8.combineAsVirtualLayouts((List) obj);
                zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
                objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                iy9 iy9Var119 = (iy9) objRememberedValue3;
                currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
                wn2 currentCompositionLocalMap119 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.ui.e eVarMaterializeModifier119 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
                hm2.a aVar119 = hm2.p;
                constructor = aVar119.getConstructor();
                if (jm2VarStartRestartGroup.getApplier() == null) {
                    nl2.invalidApplier();
                }
                jm2VarStartRestartGroup.startReusableNode();
                if (jm2VarStartRestartGroup.getInserting()) {
                    jm2VarStartRestartGroup.createNode(constructor);
                } else {
                    jm2VarStartRestartGroup.useNode();
                }
                jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
                j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var119, aVar119.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap119, aVar119.getSetResolvedCompositionLocals());
                setCompositeKeyHash = aVar119.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting()) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier119, aVar119.getSetModifier());
                wm6VarCombineAsVirtualLayouts119.invoke(jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                eVar4 = eVar3;
                uVar3 = uVar2;
                i20 = i18;
                mVar3 = mVar1112;
                i21 = i21111112;
            }
            i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
            if (i8eVarEndRestartGroup != null) {
                i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
            }
        }
        i6 |= CpioConstants.C_ISBLK;
        i13 = i3;
        i15 = i5 & 32;
        if (i15 != 0) {
            i6 |= androidx.profileinstaller.d.c.k;
        } else if ((i4 & androidx.profileinstaller.d.c.k) == 0) {
            if (jm2VarStartRestartGroup.changed(uVar)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i6 |= i16;
        }
        if ((i5 & 64) != 0) {
            i6 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (jm2VarStartRestartGroup.changedInstance(an6Var)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        if ((i6 & 599187) == 599186) {
            if (i22 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar;
            }
            if (i23 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            }
            if (i7 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            } else {
                top = mVar2;
            }
            if (i9 != 0) {
                i18 = Integer.MAX_VALUE;
            } else {
                i18 = i10;
            }
            if (i12 == 0) {
            }
            if (i15 != 0) {
                clip = u.g.getClip();
            } else {
                clip = uVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
            }
            i19 = i6 & 458752;
            if (i19 == 131072) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            androidx.compose.foundation.layout.c.m mVar1113 = top;
            int i21111113 = i24;
            int i21111114 = i24;
            uVar2 = clip;
            plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21111113, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
            if (i19 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((3670016 & i6) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                obj = objRememberedValue2;
                ArrayList arrayList111118 = new ArrayList();
                arrayList111118.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111118);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111118);
                obj = arrayList111118;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList111119 = new ArrayList();
                arrayList111119.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList111119);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList111119);
                obj = arrayList111119;
            }
            obj = objRememberedValue2;
            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts1110 = gj8.combineAsVirtualLayouts((List) obj);
            zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            iy9 iy9Var1110 = (iy9) objRememberedValue3;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1110 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1110 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
            hm2.a aVar1110 = hm2.p;
            constructor = aVar1110.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var1110, aVar1110.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1110, aVar1110.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1110.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1110, aVar1110.getSetModifier());
            wm6VarCombineAsVirtualLayouts1110.invoke(jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            uVar3 = uVar2;
            i20 = i18;
            mVar3 = mVar1113;
            i21 = i21111114;
        } else {
            if (i22 != 0) {
                eVar3 = androidx.compose.ui.e.m0;
            } else {
                eVar3 = eVar;
            }
            if (i23 != 0) {
                start = androidx.compose.foundation.layout.c.a.getStart();
            }
            if (i7 != 0) {
                top = androidx.compose.foundation.layout.c.a.getTop();
            } else {
                top = mVar2;
            }
            if (i9 != 0) {
                i18 = Integer.MAX_VALUE;
            } else {
                i18 = i10;
            }
            if (i12 == 0) {
            }
            if (i15 != 0) {
                clip = u.g.getClip();
            } else {
                clip = uVar;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(437853230, i6, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:92)");
            }
            i19 = i6 & 458752;
            if (i19 == 131072) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = clip.createOverflowState$foundation_layout_release();
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            pVar = (p) objRememberedValue;
            androidx.compose.foundation.layout.c.m mVar1114 = top;
            int i21111115 = i24;
            int i21111116 = i24;
            uVar2 = clip;
            plaVarRowMeasurementMultiContentHelper = rowMeasurementMultiContentHelper(start, top, i18, i21111115, pVar, jm2VarStartRestartGroup, (i6 >> 3) & nu2.n);
            if (i19 == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((3670016 & i6) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
            if (z4) {
                obj = objRememberedValue2;
                ArrayList arrayList1111110 = new ArrayList();
                arrayList1111110.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111110);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111110);
                obj = arrayList1111110;
            } else {
                obj = objRememberedValue2;
                ArrayList arrayList1111111 = new ArrayList();
                arrayList1111111.add(wk2.composableLambdaInstance(-139531073, true, new d(an6Var)));
                uVar2.addOverflowComposables$foundation_layout_release(pVar, arrayList1111111);
                jm2VarStartRestartGroup.updateRememberedValue(arrayList1111111);
                obj = arrayList1111111;
            }
            obj = objRememberedValue2;
            wm6<jm2, Integer, u1h> wm6VarCombineAsVirtualLayouts1111 = gj8.combineAsVirtualLayouts((List) obj);
            zChanged = jm2VarStartRestartGroup.changed(plaVarRowMeasurementMultiContentHelper);
            objRememberedValue3 = jm2VarStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = rla.createMeasurePolicy(plaVarRowMeasurementMultiContentHelper);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            iy9 iy9Var1111 = (iy9) objRememberedValue3;
            currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap1111 = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.ui.e eVarMaterializeModifier1111 = androidx.compose.ui.c.materializeModifier(jm2VarStartRestartGroup, eVar3);
            hm2.a aVar1111 = hm2.p;
            constructor = aVar1111.getConstructor();
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, iy9Var1111, aVar1111.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap1111, aVar1111.getSetResolvedCompositionLocals());
            setCompositeKeyHash = aVar1111.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting()) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier1111, aVar1111.getSetModifier());
            wm6VarCombineAsVirtualLayouts1111.invoke(jm2VarStartRestartGroup, 0);
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            eVar4 = eVar3;
            uVar3 = uVar2;
            i20 = i18;
            mVar3 = mVar1114;
            i21 = i21111116;
        }
        i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(eVar4, start, mVar3, i20, i21, uVar3, an6Var, i4, i5));
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r18v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v11 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v11 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v12 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r18v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v14 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r45v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r45v0 ??, new type: androidx.compose.foundation.layout.m
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r45v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r45v0 ??, new type: androidx.compose.foundation.layout.m
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r18v11 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @defpackage.dza
    /* JADX INFO: renamed from: breakDownItems-di9J0FM, reason: not valid java name */
    public static final defpackage.jy9 m396breakDownItemsdi9J0FM(@defpackage.dza androidx.compose.ui.layout.n r51, @defpackage.dza androidx.compose.foundation.layout.q r52, @defpackage.dza java.util.Iterator<? extends defpackage.fy9> r53, float r54, float r55, long r56, int r58, int r59, @defpackage.dza androidx.compose.foundation.layout.p r60) {
        /*
            Method dump skipped, instruction units count: 1099
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.n.m396breakDownItemsdi9J0FM(androidx.compose.ui.layout.n, androidx.compose.foundation.layout.q, java.util.Iterator, float, float, long, int, int, androidx.compose.foundation.layout.p):jy9");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    @o1d
    public static final iy9 columnMeasurementHelper(@dza androidx.compose.foundation.layout.c.m mVar, @dza androidx.compose.foundation.layout.c.e eVar, int i2, @k1b jm2 jm2Var, int i3) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-2013098357, i3, -1, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:442)");
        }
        if (((i3 & 14) ^ 6) > 4 && jm2Var.changed(mVar)) {
            z = true;
        } else if ((i3 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(eVar)) || (i3 & 48) == 32) | ((((i3 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i2)) || (i3 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new g(new t(false, eVar, mVar, mVar.mo356getSpacingD9Ej5fM(), b, eVar.mo356getSpacingD9Ej5fM(), i2, Integer.MAX_VALUE, u.g.getVisible().createOverflowState$foundation_layout_release(), null));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        iy9 iy9Var = (iy9) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return iy9Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    public static final pla columnMeasurementMultiContentHelper(@dza androidx.compose.foundation.layout.c.m mVar, @dza androidx.compose.foundation.layout.c.e eVar, int i2, int i3, @dza p pVar, @k1b jm2 jm2Var, int i4) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(748776953, i4, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:474)");
        }
        if (((i4 & 14) ^ 6) > 4 && jm2Var.changed(mVar)) {
            z = true;
        } else if ((i4 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean zChanged = z | ((((i4 & 112) ^ 48) > 32 && jm2Var.changed(eVar)) || (i4 & 48) == 32) | ((((i4 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i2)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(i3)) || (i4 & gu1.l) == 2048) | jm2Var.changed(pVar);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new t(false, eVar, mVar, mVar.mo356getSpacingD9Ej5fM(), b, eVar.mo356getSpacingD9Ej5fM(), i2, i3, pVar, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        t tVar = (t) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tVar;
    }

    public static final int crossAxisMin(@dza l08 l08Var, boolean z, int i2) {
        return z ? l08Var.minIntrinsicHeight(i2) : l08Var.minIntrinsicWidth(i2);
    }

    @dza
    public static final androidx.compose.foundation.layout.k getCROSS_AXIS_ALIGNMENT_START() {
        return b;
    }

    @dza
    public static final androidx.compose.foundation.layout.k getCROSS_AXIS_ALIGNMENT_TOP() {
        return a;
    }

    private static final long intrinsicCrossAxisSize(List<? extends l08> list, int[] iArr, int[] iArr2, int i2, int i3, int i4, int i5, int i6, p pVar) {
        return intrinsicCrossAxisSize(list, new h(iArr), new i(iArr2), i2, i3, i4, i5, i6, pVar);
    }

    public static final int mainAxisMin(@dza l08 l08Var, boolean z, int i2) {
        return z ? l08Var.minIntrinsicWidth(i2) : l08Var.minIntrinsicHeight(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int maxIntrinsicMainAxisSize(List<? extends l08> list, an6<? super l08, ? super Integer, ? super Integer, Integer> an6Var, int i2, int i3, int i4) {
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < size) {
            int iIntValue = an6Var.invoke(list.get(i5), Integer.valueOf(i5), Integer.valueOf(i2)).intValue() + i3;
            int i8 = i5 + 1;
            if (i8 - i6 == i4 || i8 == list.size()) {
                iMax = Math.max(iMax, (i7 + iIntValue) - i3);
                i7 = 0;
                i6 = i5;
            } else {
                i7 += iIntValue;
            }
            i5 = i8;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: measureAndCache-rqJ1uqs, reason: not valid java name */
    public static final long m397measureAndCacherqJ1uqs(@dza fy9 fy9Var, @dza q qVar, long j2, @dza gm6<? super androidx.compose.ui.layout.t, u1h> gm6Var) {
        jw5 flowLayoutData;
        if (ttd.getWeight(ttd.getRowColumnParentData(fy9Var)) == 0.0f) {
            wtd rowColumnParentData = ttd.getRowColumnParentData(fy9Var);
            if (((rowColumnParentData == null || (flowLayoutData = rowColumnParentData.getFlowLayoutData()) == null) ? null : Float.valueOf(flowLayoutData.getFillCrossAxisFraction())) == null) {
                androidx.compose.ui.layout.t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j2);
                gm6Var.invoke(tVarMo1911measureBRTryo0);
                return tt7.m4550constructorimpl(qVar.mainAxisSize(tVarMo1911measureBRTryo0), qVar.crossAxisSize(tVarMo1911measureBRTryo0));
            }
        }
        int iMainAxisMin = mainAxisMin(fy9Var, qVar.isHorizontal(), Integer.MAX_VALUE);
        return tt7.m4550constructorimpl(iMainAxisMin, crossAxisMin(fy9Var, qVar.isHorizontal(), iMainAxisMin));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Iterator, ut7] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.Iterator, ut7] */
    public static final int minIntrinsicMainAxisSize(List<? extends l08> list, an6<? super l08, ? super Integer, ? super Integer, Integer> an6Var, an6<? super l08, ? super Integer, ? super Integer, Integer> an6Var2, int i2, int i3, int i4, int i5, int i6, p pVar) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr[i7] = 0;
        }
        int size2 = list.size();
        int[] iArr2 = new int[size2];
        for (int i8 = 0; i8 < size2; i8++) {
            iArr2[i8] = 0;
        }
        int size3 = list.size();
        for (int i9 = 0; i9 < size3; i9++) {
            l08 l08Var = list.get(i9);
            int iIntValue = an6Var.invoke(l08Var, Integer.valueOf(i9), Integer.valueOf(i2)).intValue();
            iArr[i9] = iIntValue;
            iArr2[i9] = an6Var2.invoke(l08Var, Integer.valueOf(i9), Integer.valueOf(iIntValue)).intValue();
        }
        int i10 = Integer.MAX_VALUE;
        if (i6 != Integer.MAX_VALUE && i5 != Integer.MAX_VALUE) {
            i10 = i5 * i6;
        }
        int iMin = Math.min(i10 - (((i10 >= list.size() || !(pVar.getType$foundation_layout_release() == o.a.ExpandIndicator || pVar.getType$foundation_layout_release() == o.a.ExpandOrCollapseIndicator)) && (i10 < list.size() || i6 < pVar.getMinLinesToShowCollapse$foundation_layout_release() || pVar.getType$foundation_layout_release() != o.a.ExpandOrCollapseIndicator)) ? 0 : 1), list.size());
        int iSum = a80.sum(iArr) + ((list.size() - 1) * i3);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int iM4554getFirstimpl = iArr2[0];
        ?? it = new lu7(1, a80.getLastIndex(iArr2)).iterator();
        while (it.hasNext()) {
            int i11 = iArr2[it.nextInt()];
            if (iM4554getFirstimpl < i11) {
                iM4554getFirstimpl = i11;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i12 = iArr[0];
        ?? it2 = new lu7(1, a80.getLastIndex(iArr)).iterator();
        while (it2.hasNext()) {
            int i13 = iArr[it2.nextInt()];
            if (i12 < i13) {
                i12 = i13;
            }
        }
        int i14 = i12;
        int i15 = iSum;
        while (i14 <= i15 && iM4554getFirstimpl != i2) {
            iSum = (i14 + i15) / 2;
            int i16 = i15;
            int i17 = i14;
            long jIntrinsicCrossAxisSize = intrinsicCrossAxisSize(list, iArr, iArr2, iSum, i3, i4, i5, i6, pVar);
            iM4554getFirstimpl = tt7.m4554getFirstimpl(jIntrinsicCrossAxisSize);
            int iM4555getSecondimpl = tt7.m4555getSecondimpl(jIntrinsicCrossAxisSize);
            if (iM4554getFirstimpl > i2 || iM4555getSecondimpl < iMin) {
                i14 = iSum + 1;
                if (i14 > i16) {
                    return i14;
                }
                i15 = i16;
            } else {
                if (iM4554getFirstimpl >= i2) {
                    return iSum;
                }
                i15 = iSum - 1;
                i14 = i17;
            }
        }
        return iSum;
    }

    @dza
    /* JADX INFO: renamed from: placeHelper-BmaY500, reason: not valid java name */
    public static final jy9 m398placeHelperBmaY500(@dza androidx.compose.ui.layout.n nVar, long j2, int i2, int i3, @dza int[] iArr, @dza pqa<jy9> pqaVar, @dza q qVar, @dza int[] iArr2) {
        int iCoerceIn;
        boolean zIsHorizontal = qVar.isHorizontal();
        androidx.compose.foundation.layout.c.m verticalArrangement = qVar.getVerticalArrangement();
        androidx.compose.foundation.layout.c.e horizontalArrangement = qVar.getHorizontalArrangement();
        if (zIsHorizontal) {
            if (verticalArrangement == null) {
                throw new IllegalArgumentException("null verticalArrangement");
            }
            iCoerceIn = y6d.coerceIn((nVar.mo642roundToPx0680j_4(verticalArrangement.mo356getSpacingD9Ej5fM()) * (pqaVar.getSize() - 1)) + i3, ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2));
            verticalArrangement.arrange(nVar, iCoerceIn, iArr, iArr2);
        } else {
            if (horizontalArrangement == null) {
                throw new IllegalArgumentException("null horizontalArrangement");
            }
            int iCoerceIn2 = y6d.coerceIn((nVar.mo642roundToPx0680j_4(horizontalArrangement.mo356getSpacingD9Ej5fM()) * (pqaVar.getSize() - 1)) + i3, ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2));
            horizontalArrangement.arrange(nVar, iCoerceIn2, iArr, nVar.getLayoutDirection(), iArr2);
            iCoerceIn = iCoerceIn2;
        }
        int iCoerceIn3 = y6d.coerceIn(i2, ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2));
        if (!zIsHorizontal) {
            int i4 = iCoerceIn;
            iCoerceIn = iCoerceIn3;
            iCoerceIn3 = i4;
        }
        return androidx.compose.ui.layout.n.layout$default(nVar, iCoerceIn3, iCoerceIn, null, new j(pqaVar), 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    @o1d
    public static final iy9 rowMeasurementHelper(@dza androidx.compose.foundation.layout.c.e eVar, @dza androidx.compose.foundation.layout.c.m mVar, int i2, @k1b jm2 jm2Var, int i3) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1479255111, i3, -1, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:379)");
        }
        if (((i3 & 14) ^ 6) > 4 && jm2Var.changed(eVar)) {
            z = true;
        } else if ((i3 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(mVar)) || (i3 & 48) == 32) | ((((i3 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i2)) || (i3 & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z2 || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new k(new t(true, eVar, mVar, eVar.mo356getSpacingD9Ej5fM(), a, mVar.mo356getSpacingD9Ej5fM(), i2, Integer.MAX_VALUE, u.g.getVisible().createOverflowState$foundation_layout_release(), null));
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        iy9 iy9Var = (iy9) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return iy9Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    @rk2
    public static final pla rowMeasurementMultiContentHelper(@dza androidx.compose.foundation.layout.c.e eVar, @dza androidx.compose.foundation.layout.c.m mVar, int i2, int i3, @dza p pVar, @k1b jm2 jm2Var, int i4) {
        boolean z;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-2134502475, i4, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:413)");
        }
        if (((i4 & 14) ^ 6) > 4 && jm2Var.changed(eVar)) {
            z = true;
        } else if ((i4 & 6) == 4) {
            z = true;
        } else {
            z = false;
        }
        boolean zChanged = z | ((((i4 & 112) ^ 48) > 32 && jm2Var.changed(mVar)) || (i4 & 48) == 32) | ((((i4 & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(i2)) || (i4 & 384) == 256) | ((((i4 & 7168) ^ gu1.l) > 2048 && jm2Var.changed(i3)) || (i4 & gu1.l) == 2048) | jm2Var.changed(pVar);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new t(true, eVar, mVar, eVar.mo356getSpacingD9Ej5fM(), a, mVar.mo356getSpacingD9Ej5fM(), i2, i3, pVar, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        t tVar = (t) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return tVar;
    }

    private static final fy9 safeNext(Iterator<? extends fy9> it, kw5 kw5Var) {
        fy9 next;
        try {
            if (it instanceof ly2) {
                t08.checkNotNull(kw5Var);
                next = ((ly2) it).getNext$foundation_layout_release(kw5Var);
            } else {
                next = it.next();
            }
            return next;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long intrinsicCrossAxisSize(List<? extends l08> list, an6<? super l08, ? super Integer, ? super Integer, Integer> an6Var, an6<? super l08, ? super Integer, ? super Integer, Integer> an6Var2, int i2, int i3, int i4, int i5, int i6, p pVar) {
        int i7;
        int i8;
        int i9 = 0;
        if (list.isEmpty()) {
            return tt7.m4550constructorimpl(0, 0);
        }
        m mVar = new m(i5, pVar, yqb.m5530constructorimpl(0, i2, 0, Integer.MAX_VALUE), i6, i3, i4, null);
        l08 l08Var = (l08) d92.getOrNull(list, 0);
        int iIntValue = l08Var != null ? an6Var2.invoke(l08Var, 0, Integer.valueOf(i2)).intValue() : 0;
        int iIntValue2 = l08Var != null ? an6Var.invoke(l08Var, 0, Integer.valueOf(iIntValue)).intValue() : 0;
        int i10 = 0;
        int iM4555getSecondimpl = 0;
        int i11 = 0;
        if (mVar.m394getWrapInfoOpUlnko(list.size() > 1, 0, tt7.m4550constructorimpl(i2, Integer.MAX_VALUE), l08Var == null ? null : tt7.m4547boximpl(tt7.m4550constructorimpl(iIntValue2, iIntValue)), 0, 0, 0, false, false).isLastItemInContainer()) {
            tt7 tt7VarM399ellipsisSizeF35zmw$foundation_layout_release = pVar.m399ellipsisSizeF35zmw$foundation_layout_release(l08Var != null, 0, 0);
            return tt7.m4550constructorimpl(tt7VarM399ellipsisSizeF35zmw$foundation_layout_release != null ? tt7.m4555getSecondimpl(tt7VarM399ellipsisSizeF35zmw$foundation_layout_release.m4558unboximpl()) : 0, 0);
        }
        int size = list.size();
        int i12 = i2;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < size) {
            int i16 = i12 - iIntValue2;
            i7 = i13 + 1;
            int iMax = Math.max(i11, iIntValue);
            l08 l08Var2 = (l08) d92.getOrNull(list, i7);
            int iIntValue3 = l08Var2 != null ? an6Var2.invoke(l08Var2, Integer.valueOf(i7), Integer.valueOf(i2)).intValue() : i9;
            int iIntValue4 = l08Var2 != null ? an6Var.invoke(l08Var2, Integer.valueOf(i7), Integer.valueOf(iIntValue3)).intValue() + i3 : 0;
            boolean z = i13 + 2 < list.size();
            int i17 = i7 - i15;
            m.b bVarM394getWrapInfoOpUlnko = mVar.m394getWrapInfoOpUlnko(z, i17, tt7.m4550constructorimpl(i16, Integer.MAX_VALUE), l08Var2 == null ? null : tt7.m4547boximpl(tt7.m4550constructorimpl(iIntValue4, iIntValue3)), i10, iM4555getSecondimpl, iMax, false, false);
            if (bVarM394getWrapInfoOpUlnko.isLastItemInLine()) {
                iM4555getSecondimpl += iMax + i4;
                m.a wrapEllipsisInfo = mVar.getWrapEllipsisInfo(bVarM394getWrapInfoOpUlnko, l08Var2 != null, i10, iM4555getSecondimpl, i16, i17);
                int i18 = iIntValue4 - i3;
                i10++;
                if (bVarM394getWrapInfoOpUlnko.isLastItemInContainer()) {
                    if (wrapEllipsisInfo != null) {
                        long jM395getEllipsisSizeOO21N7I = wrapEllipsisInfo.m395getEllipsisSizeOO21N7I();
                        if (!wrapEllipsisInfo.getPlaceEllipsisOnLastContentLine()) {
                            iM4555getSecondimpl += tt7.m4555getSecondimpl(jM395getEllipsisSizeOO21N7I) + i4;
                        }
                    }
                    return tt7.m4550constructorimpl(iM4555getSecondimpl - i4, i7);
                }
                i8 = i2;
                iIntValue2 = i18;
                i15 = i7;
                i11 = 0;
            } else {
                i11 = iMax;
                i8 = i16;
                iIntValue2 = iIntValue4;
            }
            i13 = i7;
            i14 = i13;
            i9 = 0;
            i12 = i8;
            iIntValue = iIntValue3;
        }
        i7 = i14;
        return tt7.m4550constructorimpl(iM4555getSecondimpl - i4, i7);
    }
}
