package defpackage;

import androidx.compose.ui.layout.t;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n+ 2 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 3 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 4 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 8 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 10 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,1484:1\n104#1,5:1485\n109#1,4:1533\n104#1,9:1537\n115#1:1548\n104#1,13:1549\n117#1:1605\n109#1,10:1606\n115#1:1691\n104#1,13:1692\n117#1:1748\n109#1,10:1749\n115#1:1769\n104#1,13:1770\n117#1:1826\n109#1,10:1827\n432#2,6:1490\n442#2,2:1497\n444#2,8:1502\n452#2,9:1513\n461#2,8:1525\n432#2,6:1562\n442#2,2:1569\n444#2,8:1574\n452#2,9:1585\n461#2,8:1597\n432#2,6:1623\n442#2,2:1630\n444#2,8:1635\n452#2,9:1646\n461#2,8:1658\n432#2,6:1705\n442#2,2:1712\n444#2,8:1717\n452#2,9:1728\n461#2,8:1740\n432#2,6:1783\n442#2,2:1790\n444#2,8:1795\n452#2,9:1806\n461#2,8:1818\n220#2:1904\n221#2,8:1912\n233#2:1922\n204#2:1923\n205#2,6:1931\n234#2:1937\n432#2,6:1938\n442#2,2:1945\n444#2,8:1950\n452#2,9:1961\n461#2,8:1973\n235#2:1981\n212#2,3:1982\n264#3:1496\n264#3:1568\n264#3:1621\n264#3:1629\n264#3:1711\n264#3:1789\n264#3:1944\n245#4,3:1499\n248#4,3:1522\n245#4,3:1571\n248#4,3:1594\n245#4,3:1632\n248#4,3:1655\n245#4,3:1714\n248#4,3:1737\n245#4,3:1792\n248#4,3:1815\n245#4,3:1947\n248#4,3:1970\n1208#5:1510\n1187#5,2:1511\n1208#5:1582\n1187#5,2:1583\n1208#5:1643\n1187#5,2:1644\n1208#5:1725\n1187#5,2:1726\n1208#5:1803\n1187#5,2:1804\n1208#5:1958\n1187#5,2:1959\n1#6:1546\n78#7:1547\n86#7:1616\n86#7:1620\n86#7:1622\n88#7:1683\n88#7:1690\n78#7:1767\n88#7:1768\n76#7:1860\n76#7:1903\n82#7:1920\n82#7:1921\n751#8,3:1617\n754#8,3:1666\n42#9,7:1669\n42#9,7:1676\n96#9,7:1760\n96#9,7:1837\n66#9,9:1844\n42#9,7:1853\n42#9,7:1861\n42#9,7:1868\n42#9,7:1875\n42#9,7:1882\n42#9,7:1889\n42#9,7:1896\n42#9,7:1905\n42#9,7:1924\n602#10,6:1684\n609#10:1759\n66#11,5:1985\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n115#1:1485,5\n115#1:1533,4\n125#1:1537,9\n234#1:1548\n234#1:1549,13\n234#1:1605\n234#1:1606,10\n313#1:1691\n313#1:1692,13\n313#1:1748\n313#1:1749,10\n459#1:1769\n459#1:1770,13\n459#1:1826\n459#1:1827,10\n116#1:1490,6\n116#1:1497,2\n116#1:1502,8\n116#1:1513,9\n116#1:1525,8\n234#1:1562,6\n234#1:1569,2\n234#1:1574,8\n234#1:1585,9\n234#1:1597,8\n258#1:1623,6\n258#1:1630,2\n258#1:1635,8\n258#1:1646,9\n258#1:1658,8\n313#1:1705,6\n313#1:1712,2\n313#1:1717,8\n313#1:1728,9\n313#1:1740,8\n459#1:1783,6\n459#1:1790,2\n459#1:1795,8\n459#1:1806,9\n459#1:1818,8\n1192#1:1904\n1192#1:1912,8\n1230#1:1922\n1230#1:1923\n1230#1:1931,6\n1230#1:1937\n1230#1:1938,6\n1230#1:1945,2\n1230#1:1950,8\n1230#1:1961,9\n1230#1:1973,8\n1230#1:1981\n1230#1:1982,3\n116#1:1496\n234#1:1568\n257#1:1621\n258#1:1629\n313#1:1711\n459#1:1789\n1230#1:1944\n116#1:1499,3\n116#1:1522,3\n234#1:1571,3\n234#1:1594,3\n258#1:1632,3\n258#1:1655,3\n313#1:1714,3\n313#1:1737,3\n459#1:1792,3\n459#1:1815,3\n1230#1:1947,3\n1230#1:1970,3\n116#1:1510\n116#1:1511,2\n234#1:1582\n234#1:1583,2\n258#1:1643\n258#1:1644,2\n313#1:1725\n313#1:1726,2\n459#1:1803\n459#1:1804,2\n1230#1:1958\n1230#1:1959,2\n234#1:1547\n250#1:1616\n257#1:1620\n258#1:1622\n311#1:1683\n313#1:1690\n445#1:1767\n459#1:1768\n746#1:1860\n1192#1:1903\n1224#1:1920\n1230#1:1921\n256#1:1617,3\n256#1:1666,3\n275#1:1669,7\n282#1:1676,7\n355#1:1760,7\n484#1:1837,7\n531#1:1844,9\n552#1:1853,7\n816#1:1861,7\n824#1:1868,7\n831#1:1875,7\n933#1:1882,7\n934#1:1889,7\n992#1:1896,7\n1192#1:1905,7\n1230#1:1924,7\n312#1:1684,6\n312#1:1759\n1274#1:1985,5\n*E\n"})
public abstract class nxa extends b99 implements fy9, ri8, htb {
    public static final int D1 = 0;

    @dza
    public static final String E1 = "LayoutCoordinate operations are only valid when isAttached is true";

    @dza
    public static final String F1 = "Asking for measurement result of unmeasured layout modifier";

    @k1b
    public ftb A1;

    @k1b
    public gx6 B1;

    @dza
    public final qj8 g1;
    public boolean h1;
    public boolean i1;

    @k1b
    public nxa j1;

    @k1b
    public nxa k1;
    public boolean l1;
    public boolean m1;

    @k1b
    public gm6<? super androidx.compose.ui.graphics.c, u1h> n1;

    @k1b
    public jy9 r1;

    @k1b
    public Map<pm, Integer> s1;
    public float u1;

    @k1b
    public aqa v1;

    @k1b
    public ei8 w1;
    public boolean z1;

    @dza
    public static final e C1 = new e(null);

    @dza
    public static final gm6<nxa, u1h> G1 = d.a;

    @dza
    public static final gm6<nxa, u1h> H1 = c.a;

    @dza
    public static final androidx.compose.ui.graphics.d I1 = new androidx.compose.ui.graphics.d();

    @dza
    public static final ei8 J1 = new ei8();

    @dza
    public static final float[] K1 = nq9.m3439constructorimpl$default(null, 1, null);

    @dza
    public static final f L1 = new a();

    @dza
    public static final f M1 = new b();

    @dza
    public cz3 o1 = getLayoutNode().getDensity();

    @dza
    public ti8 p1 = getLayoutNode().getLayoutDirection();
    public float q1 = 0.8f;
    public long t1 = gu7.b.m2089getZeronOccac();

    @dza
    public final wm6<cp1, gx6, u1h> x1 = new g();

    @dza
    public final dm6<u1h> y1 = new j();

    @p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1484:1\n82#2:1485\n82#2:1486\n432#3,6:1487\n442#3,2:1494\n444#3,8:1499\n452#3,9:1510\n461#3,8:1522\n264#4:1493\n245#5,3:1496\n248#5,3:1519\n1208#6:1507\n1187#6,2:1508\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$PointerInputSource$1\n*L\n1367#1:1485\n1370#1:1486\n1370#1:1487,6\n1370#1:1494,2\n1370#1:1499,8\n1370#1:1510,9\n1370#1:1522,8\n1370#1:1493\n1370#1:1496,3\n1370#1:1519,3\n1370#1:1507\n1370#1:1508,2\n*E\n"})
    public static final class a implements f {
        @Override // nxa.f
        /* JADX INFO: renamed from: childHitTest-YqVAtuI, reason: not valid java name */
        public void mo3518childHitTestYqVAtuI(@dza qj8 qj8Var, long j, @dza r77 r77Var, boolean z, boolean z2) {
            qj8Var.m3984hitTestM_7yMNQ$ui_release(j, r77Var, z, z2);
        }

        @Override // nxa.f
        /* JADX INFO: renamed from: entityType-OLwlOKw, reason: not valid java name */
        public int mo3519entityTypeOLwlOKw() {
            return qxa.m4014constructorimpl(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v7 */
        /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
            	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
            	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
            */
        @Override // nxa.f
        public boolean interceptOutOfBoundsChildEvents(@defpackage.dza androidx.compose.ui.e.d r10) {
            /*
                r9 = this;
                r0 = 16
                int r1 = defpackage.qxa.m4014constructorimpl(r0)
                r2 = 0
                r3 = r2
            L8:
                r4 = 0
                if (r10 == 0) goto L5a
                boolean r5 = r10 instanceof defpackage.wkc
                r6 = 1
                if (r5 == 0) goto L19
                wkc r10 = (defpackage.wkc) r10
                boolean r10 = r10.interceptOutOfBoundsChildEvents()
                if (r10 == 0) goto L55
                return r6
            L19:
                int r5 = r10.getKindSet$ui_release()
                r5 = r5 & r1
                if (r5 == 0) goto L55
                boolean r5 = r10 instanceof defpackage.ex3
                if (r5 == 0) goto L55
                r5 = r10
                ex3 r5 = (defpackage.ex3) r5
                androidx.compose.ui.e$d r5 = r5.getDelegate$ui_release()
                r7 = r4
            L2c:
                if (r5 == 0) goto L52
                int r8 = r5.getKindSet$ui_release()
                r8 = r8 & r1
                if (r8 == 0) goto L4d
                int r7 = r7 + 1
                if (r7 != r6) goto L3b
                r10 = r5
                goto L4d
            L3b:
                if (r3 != 0) goto L44
                pqa r3 = new pqa
                androidx.compose.ui.e$d[] r8 = new androidx.compose.ui.e.d[r0]
                r3.<init>(r8, r4)
            L44:
                if (r10 == 0) goto L4a
                r3.add(r10)
                r10 = r2
            L4a:
                r3.add(r5)
            L4d:
                androidx.compose.ui.e$d r5 = r5.getChild$ui_release()
                goto L2c
            L52:
                if (r7 != r6) goto L55
                goto L8
            L55:
                androidx.compose.ui.e$d r10 = defpackage.xw3.access$pop(r3)
                goto L8
            L5a:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: nxa.a.interceptOutOfBoundsChildEvents(androidx.compose.ui.e$d):boolean");
        }

        @Override // nxa.f
        public boolean shouldHitTestChildren(@dza qj8 qj8Var) {
            return true;
        }
    }

    @p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1484:1\n80#2:1485\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$Companion$SemanticsSource$1\n*L\n1392#1:1485\n*E\n"})
    public static final class b implements f {
        @Override // nxa.f
        /* JADX INFO: renamed from: childHitTest-YqVAtuI */
        public void mo3518childHitTestYqVAtuI(@dza qj8 qj8Var, long j, @dza r77 r77Var, boolean z, boolean z2) {
            qj8Var.m3985hitTestSemanticsM_7yMNQ$ui_release(j, r77Var, z, z2);
        }

        @Override // nxa.f
        /* JADX INFO: renamed from: entityType-OLwlOKw */
        public int mo3519entityTypeOLwlOKw() {
            return qxa.m4014constructorimpl(8);
        }

        @Override // nxa.f
        public boolean interceptOutOfBoundsChildEvents(@dza androidx.compose.ui.e.d dVar) {
            return false;
        }

        @Override // nxa.f
        public boolean shouldHitTestChildren(@dza qj8 qj8Var) {
            mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
            boolean z = false;
            if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isClearingSemantics()) {
                z = true;
            }
            return !z;
        }
    }

    public static final class c extends ah8 implements gm6<nxa, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(nxa nxaVar) {
            invoke2(nxaVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza nxa nxaVar) {
            ftb layer = nxaVar.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
        }
    }

    public static final class d extends ah8 implements gm6<nxa, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(nxa nxaVar) {
            invoke2(nxaVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza nxa nxaVar) {
            if (nxaVar.isValidOwnerScope()) {
                ei8 ei8Var = nxaVar.w1;
                if (ei8Var == null) {
                    nxa.r(nxaVar, false, 1, null);
                    return;
                }
                nxa.J1.copyFrom(ei8Var);
                nxa.r(nxaVar, false, 1, null);
                if (nxa.J1.hasSameValuesAs(ei8Var)) {
                    return;
                }
                qj8 layoutNode = nxaVar.getLayoutNode();
                vj8 layoutDelegate$ui_release = layoutNode.getLayoutDelegate$ui_release();
                if (layoutDelegate$ui_release.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                    if (layoutDelegate$ui_release.getCoordinatesAccessedDuringModifierPlacement() || layoutDelegate$ui_release.getCoordinatesAccessedDuringPlacement()) {
                        qj8.requestRelayout$ui_release$default(layoutNode, false, 1, null);
                    }
                    layoutDelegate$ui_release.getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                }
                gtb owner$ui_release = layoutNode.getOwner$ui_release();
                if (owner$ui_release != null) {
                    owner$ui_release.requestOnPositionedCallback(layoutNode);
                }
            }
        }
    }

    public static final class e {
        public /* synthetic */ e(oo3 oo3Var) {
            this();
        }

        @dza
        public final f getPointerInputSource() {
            return nxa.L1;
        }

        @dza
        public final f getSemanticsSource() {
            return nxa.M1;
        }

        private e() {
        }
    }

    public interface f {
        /* JADX INFO: renamed from: childHitTest-YqVAtuI */
        void mo3518childHitTestYqVAtuI(@dza qj8 qj8Var, long j, @dza r77 r77Var, boolean z, boolean z2);

        /* JADX INFO: renamed from: entityType-OLwlOKw */
        int mo3519entityTypeOLwlOKw();

        boolean interceptOutOfBoundsChildEvents(@dza androidx.compose.ui.e.d dVar);

        boolean shouldHitTestChildren(@dza qj8 qj8Var);
    }

    public static final class g extends ah8 implements wm6<cp1, gx6, u1h> {

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ nxa a;
            public final /* synthetic */ cp1 b;
            public final /* synthetic */ gx6 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(nxa nxaVar, cp1 cp1Var, gx6 gx6Var) {
                super(0);
                this.a = nxaVar;
                this.b = cp1Var;
                this.c = gx6Var;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.drawContainedDrawModifiers(this.b, this.c);
            }
        }

        public g() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(cp1 cp1Var, gx6 gx6Var) {
            invoke2(cp1Var, gx6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
            if (!nxa.this.getLayoutNode().isPlaced()) {
                nxa.this.z1 = true;
            } else {
                nxa.this.getSnapshotObserver().observeReads$ui_release(nxa.this, nxa.H1, new a(nxa.this, cp1Var, gx6Var));
                nxa.this.z1 = false;
            }
        }
    }

    @p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$hit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1484:1\n76#2:1485\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$hit$1\n*L\n675#1:1485\n*E\n"})
    public static final class h extends ah8 implements dm6<u1h> {
        public final /* synthetic */ androidx.compose.ui.e.d b;
        public final /* synthetic */ f c;
        public final /* synthetic */ long d;
        public final /* synthetic */ r77 e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(androidx.compose.ui.e.d dVar, f fVar, long j, r77 r77Var, boolean z, boolean z2) {
            super(0);
            this.b = dVar;
            this.c = fVar;
            this.d = j;
            this.e = r77Var;
            this.f = z;
            this.m = z2;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            nxa.this.m3500hit1hIXUjU(oxa.m3818nextUntilhw7D004(this.b, this.c.mo3519entityTypeOLwlOKw(), qxa.m4014constructorimpl(2)), this.c, this.d, this.e, this.f, this.m);
        }
    }

    @p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$hitNear$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1484:1\n76#2:1485\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$hitNear$1\n*L\n702#1:1485\n*E\n"})
    public static final class i extends ah8 implements dm6<u1h> {
        public final /* synthetic */ float C;
        public final /* synthetic */ androidx.compose.ui.e.d b;
        public final /* synthetic */ f c;
        public final /* synthetic */ long d;
        public final /* synthetic */ r77 e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(androidx.compose.ui.e.d dVar, f fVar, long j, r77 r77Var, boolean z, boolean z2, float f) {
            super(0);
            this.b = dVar;
            this.c = fVar;
            this.d = j;
            this.e = r77Var;
            this.f = z;
            this.m = z2;
            this.C = f;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            nxa.this.m3501hitNearJHbHoSQ(oxa.m3818nextUntilhw7D004(this.b, this.c.mo3519entityTypeOLwlOKw(), qxa.m4014constructorimpl(2)), this.c, this.d, this.e, this.f, this.m, this.C);
        }
    }

    public static final class j extends ah8 implements dm6<u1h> {
        public j() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            nxa wrappedBy$ui_release = nxa.this.getWrappedBy$ui_release();
            if (wrappedBy$ui_release != null) {
                wrappedBy$ui_release.invalidateLayer();
            }
        }
    }

    @p9f({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,1484:1\n76#2:1485\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator$speculativeHit$1\n*L\n736#1:1485\n*E\n"})
    public static final class k extends ah8 implements dm6<u1h> {
        public final /* synthetic */ float C;
        public final /* synthetic */ androidx.compose.ui.e.d b;
        public final /* synthetic */ f c;
        public final /* synthetic */ long d;
        public final /* synthetic */ r77 e;
        public final /* synthetic */ boolean f;
        public final /* synthetic */ boolean m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(androidx.compose.ui.e.d dVar, f fVar, long j, r77 r77Var, boolean z, boolean z2, float f) {
            super(0);
            this.b = dVar;
            this.c = fVar;
            this.d = j;
            this.e = r77Var;
            this.f = z;
            this.m = z2;
            this.C = f;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            nxa.this.m3504speculativeHitJHbHoSQ(oxa.m3818nextUntilhw7D004(this.b, this.c.mo3519entityTypeOLwlOKw(), qxa.m4014constructorimpl(2)), this.c, this.d, this.e, this.f, this.m, this.C);
        }
    }

    public static final class l extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gm6<androidx.compose.ui.graphics.c, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            super(0);
            this.a = gm6Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.invoke(nxa.I1);
            nxa.I1.updateOutline$ui_release();
        }
    }

    public nxa(@dza qj8 qj8Var) {
        this.g1 = qj8Var;
    }

    private final void ancestorToLocal(nxa nxaVar, aqa aqaVar, boolean z) {
        if (nxaVar == this) {
            return;
        }
        nxa nxaVar2 = this.k1;
        if (nxaVar2 != null) {
            nxaVar2.ancestorToLocal(nxaVar, aqaVar, z);
        }
        fromParentRect(aqaVar, z);
    }

    /* JADX INFO: renamed from: ancestorToLocal-S_NoaFU, reason: not valid java name */
    private final long m3497ancestorToLocalS_NoaFU(nxa nxaVar, long j2, boolean z) {
        if (nxaVar == this) {
            return j2;
        }
        nxa nxaVar2 = this.k1;
        return (nxaVar2 == null || t08.areEqual(nxaVar, nxaVar2)) ? m3508fromParentPosition8S9VItk(j2, z) : m3508fromParentPosition8S9VItk(nxaVar2.m3497ancestorToLocalS_NoaFU(nxaVar, j2, z), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawContainedDrawModifiers(cp1 cp1Var, gx6 gx6Var) {
        androidx.compose.ui.e.d dVarM3511headH91voCI = m3511headH91voCI(qxa.m4014constructorimpl(4));
        if (dVarM3511headH91voCI == null) {
            performDraw(cp1Var, gx6Var);
        } else {
            getLayoutNode().getMDrawScope$ui_release().m4367draweZhPAX0$ui_release(cp1Var, yu7.m5556toSizeozmzZPI(mo1626getSizeYbymL2g()), this, dVarM3511headH91voCI, gx6Var);
        }
    }

    /* JADX INFO: renamed from: fromParentPosition-8S9VItk$default, reason: not valid java name */
    public static /* synthetic */ long m3498fromParentPosition8S9VItk$default(nxa nxaVar, long j2, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return nxaVar.m3508fromParentPosition8S9VItk(j2, z);
    }

    private final void fromParentRect(aqa aqaVar, boolean z) {
        float fM2079getXimpl = gu7.m2079getXimpl(mo876getPositionnOccac());
        aqaVar.setLeft(aqaVar.getLeft() - fM2079getXimpl);
        aqaVar.setRight(aqaVar.getRight() - fM2079getXimpl);
        float fM2080getYimpl = gu7.m2080getYimpl(mo876getPositionnOccac());
        aqaVar.setTop(aqaVar.getTop() - fM2080getYimpl);
        aqaVar.setBottom(aqaVar.getBottom() - fM2080getYimpl);
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.mapBounds(aqaVar, true);
            if (this.m1 && z) {
                aqaVar.intersect(0.0f, 0.0f, xu7.m5248getWidthimpl(mo1626getSizeYbymL2g()), xu7.m5247getHeightimpl(mo1626getSizeYbymL2g()));
                aqaVar.isEmpty();
            }
        }
    }

    private static /* synthetic */ void getDrawBlock$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final itb getSnapshotObserver() {
        return uj8.requireOwner(getLayoutNode()).getSnapshotObserver();
    }

    /* JADX INFO: renamed from: hasNode-H91voCI, reason: not valid java name */
    private final boolean m3499hasNodeH91voCI(int i2) {
        androidx.compose.ui.e.d dVarHeadNode = headNode(rxa.m4249getIncludeSelfInTraversalH91voCI(i2));
        return dVarHeadNode != null && xw3.m5278has64DMado(dVarHeadNode, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.e.d headNode(boolean z) {
        androidx.compose.ui.e.d tail;
        if (getLayoutNode().getOuterCoordinator$ui_release() == this) {
            return getLayoutNode().getNodes$ui_release().getHead$ui_release();
        }
        if (z) {
            nxa nxaVar = this.k1;
            if (nxaVar != null && (tail = nxaVar.getTail()) != null) {
                return tail.getChild$ui_release();
            }
        } else {
            nxa nxaVar2 = this.k1;
            if (nxaVar2 != null) {
                return nxaVar2.getTail();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hit-1hIXUjU, reason: not valid java name */
    public final void m3500hit1hIXUjU(androidx.compose.ui.e.d dVar, f fVar, long j2, r77 r77Var, boolean z, boolean z2) {
        if (dVar == null) {
            mo2486hitTestChildYqVAtuI(fVar, j2, r77Var, z, z2);
        } else {
            r77Var.hit(dVar, z2, new h(dVar, fVar, j2, r77Var, z, z2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hitNear-JHbHoSQ, reason: not valid java name */
    public final void m3501hitNearJHbHoSQ(androidx.compose.ui.e.d dVar, f fVar, long j2, r77 r77Var, boolean z, boolean z2, float f2) {
        if (dVar == null) {
            mo2486hitTestChildYqVAtuI(fVar, j2, r77Var, z, z2);
        } else {
            r77Var.hitInMinimumTouchTarget(dVar, f2, z2, new i(dVar, fVar, j2, r77Var, z, z2, f2));
        }
    }

    /* JADX INFO: renamed from: offsetFromEdge-MK-Hz9U, reason: not valid java name */
    private final long m3502offsetFromEdgeMKHz9U(long j2) {
        float fM2899getXimpl = kib.m2899getXimpl(j2);
        float fMax = Math.max(0.0f, fM2899getXimpl < 0.0f ? -fM2899getXimpl : fM2899getXimpl - getMeasuredWidth());
        float fM2900getYimpl = kib.m2900getYimpl(j2);
        return oib.Offset(fMax, Math.max(0.0f, fM2900getYimpl < 0.0f ? -fM2900getYimpl : fM2900getYimpl - getMeasuredHeight()));
    }

    /* JADX INFO: renamed from: placeSelf-MLgxB_4, reason: not valid java name */
    private final void m3503placeSelfMLgxB_4(long j2, float f2, gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, gx6 gx6Var) {
        if (gx6Var != null) {
            if (!(gm6Var == null)) {
                op7.throwIllegalArgumentException("both ways to create layers shouldn't be used together");
            }
            if (this.B1 != gx6Var) {
                this.B1 = null;
                updateLayerBlock$default(this, null, false, 2, null);
                this.B1 = gx6Var;
            }
            if (this.A1 == null) {
                ftb ftbVarCreateLayer = uj8.requireOwner(getLayoutNode()).createLayer(this.x1, this.y1, gx6Var);
                ftbVarCreateLayer.mo170resizeozmzZPI(b());
                ftbVarCreateLayer.mo169movegyyYBs(j2);
                this.A1 = ftbVarCreateLayer;
                getLayoutNode().setInnerLayerCoordinatorIsDirty$ui_release(true);
                this.y1.invoke();
            }
        } else {
            if (this.B1 != null) {
                this.B1 = null;
                updateLayerBlock$default(this, null, false, 2, null);
            }
            updateLayerBlock$default(this, gm6Var, false, 2, null);
        }
        if (!gu7.m2078equalsimpl0(mo876getPositionnOccac(), j2)) {
            m3515setPositiongyyYBs(j2);
            getLayoutNode().getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
            ftb ftbVar = this.A1;
            if (ftbVar != null) {
                ftbVar.mo169movegyyYBs(j2);
            } else {
                nxa nxaVar = this.k1;
                if (nxaVar != null) {
                    nxaVar.invalidateLayer();
                }
            }
            h(this);
            gtb owner$ui_release = getLayoutNode().getOwner$ui_release();
            if (owner$ui_release != null) {
                owner$ui_release.onLayoutChange(getLayoutNode());
            }
        }
        this.u1 = f2;
        if (isPlacingForAlignment$ui_release()) {
            return;
        }
        captureRulers$ui_release(getMeasureResult$ui_release());
    }

    public static /* synthetic */ void r(nxa nxaVar, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        nxaVar.updateLayerParameters(z);
    }

    public static /* synthetic */ void rectInParent$ui_release$default(nxa nxaVar, aqa aqaVar, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        nxaVar.rectInParent$ui_release(aqaVar, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: speculativeHit-JHbHoSQ, reason: not valid java name */
    public final void m3504speculativeHitJHbHoSQ(androidx.compose.ui.e.d dVar, f fVar, long j2, r77 r77Var, boolean z, boolean z2, float f2) {
        if (dVar == null) {
            mo2486hitTestChildYqVAtuI(fVar, j2, r77Var, z, z2);
        } else if (fVar.interceptOutOfBoundsChildEvents(dVar)) {
            r77Var.speculativeHit(dVar, f2, z2, new k(dVar, fVar, j2, r77Var, z, z2, f2));
        } else {
            m3504speculativeHitJHbHoSQ(oxa.m3818nextUntilhw7D004(dVar, fVar.mo3519entityTypeOLwlOKw(), qxa.m4014constructorimpl(2)), fVar, j2, r77Var, z, z2, f2);
        }
    }

    private final nxa toCoordinator(ri8 ri8Var) {
        nxa coordinator;
        e99 e99Var = ri8Var instanceof e99 ? (e99) ri8Var : null;
        if (e99Var != null && (coordinator = e99Var.getCoordinator()) != null) {
            return coordinator;
        }
        t08.checkNotNull(ri8Var, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (nxa) ri8Var;
    }

    /* JADX INFO: renamed from: toParentPosition-8S9VItk$default, reason: not valid java name */
    public static /* synthetic */ long m3505toParentPosition8S9VItk$default(nxa nxaVar, long j2, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return nxaVar.m3516toParentPosition8S9VItk(j2, z);
    }

    /* JADX INFO: renamed from: transformFromAncestor-EL8BTi8, reason: not valid java name */
    private final void m3506transformFromAncestorEL8BTi8(nxa nxaVar, float[] fArr) {
        if (t08.areEqual(nxaVar, this)) {
            return;
        }
        nxa nxaVar2 = this.k1;
        t08.checkNotNull(nxaVar2);
        nxaVar2.m3506transformFromAncestorEL8BTi8(nxaVar, fArr);
        if (!gu7.m2078equalsimpl0(mo876getPositionnOccac(), gu7.b.m2089getZeronOccac())) {
            float[] fArr2 = K1;
            nq9.m3448resetimpl(fArr2);
            nq9.m3459translateimpl$default(fArr2, -gu7.m2079getXimpl(mo876getPositionnOccac()), -gu7.m2080getYimpl(mo876getPositionnOccac()), 0.0f, 4, null);
            nq9.m3456timesAssign58bKbWc(fArr, fArr2);
        }
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.mo166inverseTransform58bKbWc(fArr);
        }
    }

    /* JADX INFO: renamed from: transformToAncestor-EL8BTi8, reason: not valid java name */
    private final void m3507transformToAncestorEL8BTi8(nxa nxaVar, float[] fArr) {
        nxa nxaVar2 = this;
        while (!t08.areEqual(nxaVar2, nxaVar)) {
            ftb ftbVar = nxaVar2.A1;
            if (ftbVar != null) {
                ftbVar.mo171transform58bKbWc(fArr);
            }
            long jMo876getPositionnOccac = nxaVar2.mo876getPositionnOccac();
            if (!gu7.m2078equalsimpl0(jMo876getPositionnOccac, gu7.b.m2089getZeronOccac())) {
                float[] fArr2 = K1;
                nq9.m3448resetimpl(fArr2);
                nq9.m3459translateimpl$default(fArr2, gu7.m2079getXimpl(jMo876getPositionnOccac), gu7.m2080getYimpl(jMo876getPositionnOccac), 0.0f, 4, null);
                nq9.m3456timesAssign58bKbWc(fArr, fArr2);
            }
            nxaVar2 = nxaVar2.k1;
            t08.checkNotNull(nxaVar2);
        }
    }

    public static /* synthetic */ void updateLayerBlock$default(nxa nxaVar, gm6 gm6Var, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        nxaVar.updateLayerBlock(gm6Var, z);
    }

    private final void updateLayerParameters(boolean z) {
        gtb owner$ui_release;
        if (this.B1 != null) {
            return;
        }
        ftb ftbVar = this.A1;
        if (ftbVar == null) {
            if (this.n1 == null) {
                return;
            }
            op7.throwIllegalStateException("null layer with a non-null layerBlock");
            return;
        }
        gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var = this.n1;
        if (gm6Var == null) {
            op7.throwIllegalStateExceptionForNullCheck("updateLayerParameters requires a non-null layerBlock");
            throw new bg8();
        }
        androidx.compose.ui.graphics.d dVar = I1;
        dVar.reset();
        dVar.setGraphicsDensity$ui_release(getLayoutNode().getDensity());
        dVar.setLayoutDirection$ui_release(getLayoutNode().getLayoutDirection());
        dVar.m605setSizeuvyYCjk(yu7.m5556toSizeozmzZPI(mo1626getSizeYbymL2g()));
        getSnapshotObserver().observeReads$ui_release(this, G1, new l(gm6Var));
        ei8 ei8Var = this.w1;
        if (ei8Var == null) {
            ei8Var = new ei8();
            this.w1 = ei8Var;
        }
        ei8Var.copyFrom(dVar);
        ftbVar.updateLayerProperties(dVar);
        this.m1 = dVar.getClip();
        this.q1 = dVar.getAlpha();
        if (!z || (owner$ui_release = getLayoutNode().getOwner$ui_release()) == null) {
            return;
        }
        owner$ui_release.onLayoutChange(getLayoutNode());
    }

    @Override // androidx.compose.ui.layout.t
    public void d(long j2, float f2, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
        if (!this.h1) {
            m3503placeSelfMLgxB_4(j2, f2, gm6Var, null);
            return;
        }
        c99 lookaheadDelegate = getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        m3503placeSelfMLgxB_4(lookaheadDelegate.mo876getPositionnOccac(), f2, gm6Var, null);
    }

    public final void draw(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.drawLayer(cp1Var, gx6Var);
            return;
        }
        float fM2079getXimpl = gu7.m2079getXimpl(mo876getPositionnOccac());
        float fM2080getYimpl = gu7.m2080getYimpl(mo876getPositionnOccac());
        cp1Var.translate(fM2079getXimpl, fM2080getYimpl);
        drawContainedDrawModifiers(cp1Var, gx6Var);
        cp1Var.translate(-fM2079getXimpl, -fM2080getYimpl);
    }

    @Override // androidx.compose.ui.layout.t
    public void e(long j2, float f2, @dza gx6 gx6Var) {
        if (!this.h1) {
            m3503placeSelfMLgxB_4(j2, f2, null, gx6Var);
            return;
        }
        c99 lookaheadDelegate = getLookaheadDelegate();
        t08.checkNotNull(lookaheadDelegate);
        m3503placeSelfMLgxB_4(lookaheadDelegate.mo876getPositionnOccac(), f2, null, gx6Var);
    }

    public abstract void ensureLookaheadDelegateCreated();

    @dza
    public final nxa findCommonAncestor$ui_release(@dza nxa nxaVar) {
        qj8 layoutNode = nxaVar.getLayoutNode();
        qj8 layoutNode2 = getLayoutNode();
        if (layoutNode == layoutNode2) {
            androidx.compose.ui.e.d tail = nxaVar.getTail();
            androidx.compose.ui.e.d tail2 = getTail();
            int iM4014constructorimpl = qxa.m4014constructorimpl(2);
            if (!tail2.getNode().isAttached()) {
                op7.throwIllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (androidx.compose.ui.e.d parent$ui_release = tail2.getNode().getParent$ui_release(); parent$ui_release != null; parent$ui_release = parent$ui_release.getParent$ui_release()) {
                if ((parent$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0 && parent$ui_release == tail) {
                    return nxaVar;
                }
            }
            return this;
        }
        while (layoutNode.getDepth$ui_release() > layoutNode2.getDepth$ui_release()) {
            layoutNode = layoutNode.getParent$ui_release();
            t08.checkNotNull(layoutNode);
        }
        while (layoutNode2.getDepth$ui_release() > layoutNode.getDepth$ui_release()) {
            layoutNode2 = layoutNode2.getParent$ui_release();
            t08.checkNotNull(layoutNode2);
        }
        while (layoutNode != layoutNode2) {
            layoutNode = layoutNode.getParent$ui_release();
            layoutNode2 = layoutNode2.getParent$ui_release();
            if (layoutNode == null || layoutNode2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode2 == getLayoutNode()) {
            return this;
        }
        return layoutNode == nxaVar.getLayoutNode() ? nxaVar : layoutNode.getInnerCoordinator$ui_release();
    }

    /* JADX INFO: renamed from: fromParentPosition-8S9VItk, reason: not valid java name */
    public long m3508fromParentPosition8S9VItk(long j2, boolean z) {
        if (z || !isPlacedUnderMotionFrameOfReference()) {
            j2 = hu7.m2234minusNvtHpc(j2, mo876getPositionnOccac());
        }
        ftb ftbVar = this.A1;
        return ftbVar != null ? ftbVar.mo168mapOffset8S9VItk(j2, true) : j2;
    }

    @Override // defpackage.b99
    @dza
    public um getAlignmentLinesOwner() {
        return getLayoutNode().getLayoutDelegate$ui_release().getAlignmentLinesOwner$ui_release();
    }

    @Override // defpackage.b99
    @k1b
    public b99 getChild() {
        return this.j1;
    }

    @Override // defpackage.b99
    @dza
    public ri8 getCoordinates() {
        return this;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return getLayoutNode().getDensity().getDensity();
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return getLayoutNode().getDensity().getFontScale();
    }

    public final boolean getForceMeasureWithLookaheadConstraints$ui_release() {
        return this.i1;
    }

    public final boolean getForcePlaceWithLookaheadOffset$ui_release() {
        return this.h1;
    }

    @Override // defpackage.b99
    public boolean getHasMeasureResult() {
        return this.r1 != null;
    }

    @Override // defpackage.ri8
    public boolean getIntroducesMotionFrameOfReference() {
        return isPlacedUnderMotionFrameOfReference();
    }

    public final boolean getLastLayerDrawingWasSkipped$ui_release() {
        return this.z1;
    }

    /* JADX INFO: renamed from: getLastMeasurementConstraints-msEJaDk$ui_release, reason: not valid java name */
    public final long m3509getLastMeasurementConstraintsmsEJaDk$ui_release() {
        return c();
    }

    @k1b
    public final ftb getLayer() {
        return this.A1;
    }

    @Override // defpackage.n08
    @dza
    public ti8 getLayoutDirection() {
        return getLayoutNode().getLayoutDirection();
    }

    @Override // defpackage.b99, defpackage.ly9
    @dza
    public qj8 getLayoutNode() {
        return this.g1;
    }

    @k1b
    public abstract c99 getLookaheadDelegate();

    @Override // defpackage.b99
    @dza
    public jy9 getMeasureResult$ui_release() {
        jy9 jy9Var = this.r1;
        if (jy9Var != null) {
            return jy9Var;
        }
        throw new IllegalStateException(F1);
    }

    /* JADX INFO: renamed from: getMinimumTouchTargetSize-NH-jbRc, reason: not valid java name */
    public final long m3510getMinimumTouchTargetSizeNHjbRc() {
        return this.o1.mo649toSizeXkaWNTQ(getLayoutNode().getViewConfiguration().mo903getMinimumTouchTargetSizeMYxV2XQ());
    }

    @Override // defpackage.b99
    @k1b
    public b99 getParent() {
        return this.k1;
    }

    @Override // defpackage.ri8
    @k1b
    public final ri8 getParentCoordinates() {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        onCoordinatesUsed$ui_release();
        return this.k1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.oy9, defpackage.l08
    @k1b
    public Object getParentData() {
        if (!getLayoutNode().getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(64))) {
            return null;
        }
        getTail();
        gdd.h hVar = new gdd.h();
        for (androidx.compose.ui.e.d tail$ui_release = getLayoutNode().getNodes$ui_release().getTail$ui_release(); tail$ui_release != null; tail$ui_release = tail$ui_release.getParent$ui_release()) {
            if ((qxa.m4014constructorimpl(64) & tail$ui_release.getKindSet$ui_release()) != 0) {
                int iM4014constructorimpl = qxa.m4014constructorimpl(64);
                pqa pqaVar = null;
                androidx.compose.ui.e.d dVarPop = tail$ui_release;
                while (dVarPop != 0) {
                    if (dVarPop instanceof i0c) {
                        hVar.a = ((i0c) dVarPop).modifyParentData(getLayoutNode().getDensity(), hVar.a);
                    } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                        androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                        int i2 = 0;
                        dVarPop = dVarPop;
                        while (delegate$ui_release != null) {
                            if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                i2++;
                                if (i2 == 1) {
                                    dVarPop = delegate$ui_release;
                                } else {
                                    if (pqaVar == null) {
                                        pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                    }
                                    if (dVarPop != 0) {
                                        pqaVar.add(dVarPop);
                                        dVarPop = 0;
                                    }
                                    pqaVar.add(delegate$ui_release);
                                }
                            }
                            delegate$ui_release = delegate$ui_release.getChild$ui_release();
                            dVarPop = dVarPop;
                        }
                        if (i2 == 1) {
                        }
                    }
                    dVarPop = xw3.pop(pqaVar);
                }
            }
        }
        return hVar.a;
    }

    @Override // defpackage.ri8
    @k1b
    public final ri8 getParentLayoutCoordinates() {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        onCoordinatesUsed$ui_release();
        return getLayoutNode().getOuterCoordinator$ui_release().k1;
    }

    @Override // defpackage.b99
    /* JADX INFO: renamed from: getPosition-nOcc-ac */
    public long mo876getPositionnOccac() {
        return this.t1;
    }

    @Override // defpackage.ri8
    @dza
    public Set<pm> getProvidedAlignmentLines() {
        LinkedHashSet linkedHashSet = null;
        for (nxa nxaVar = this; nxaVar != null; nxaVar = nxaVar.j1) {
            jy9 jy9Var = nxaVar.r1;
            Map<pm, Integer> alignmentLines = jy9Var != null ? jy9Var.getAlignmentLines() : null;
            if (alignmentLines != null && (!alignmentLines.isEmpty())) {
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.addAll(alignmentLines.keySet());
            }
        }
        return linkedHashSet == null ? vne.emptySet() : linkedHashSet;
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public final long mo1626getSizeYbymL2g() {
        return b();
    }

    @dza
    public abstract androidx.compose.ui.e.d getTail();

    @k1b
    public final nxa getWrapped$ui_release() {
        return this.j1;
    }

    @k1b
    public final nxa getWrappedBy$ui_release() {
        return this.k1;
    }

    public final float getZIndex() {
        return this.u1;
    }

    @k1b
    /* JADX INFO: renamed from: head-H91voCI, reason: not valid java name */
    public final androidx.compose.ui.e.d m3511headH91voCI(int i2) {
        boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(i2);
        androidx.compose.ui.e.d tail = getTail();
        if (!zM4249getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui_release()) == null) {
            return null;
        }
        for (androidx.compose.ui.e.d dVarHeadNode = headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & i2) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
            if ((dVarHeadNode.getKindSet$ui_release() & i2) != 0) {
                return dVarHeadNode;
            }
            if (dVarHeadNode == tail) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: hitTest-YqVAtuI, reason: not valid java name */
    public final void m3512hitTestYqVAtuI(@dza f fVar, long j2, @dza r77 r77Var, boolean z, boolean z2) {
        androidx.compose.ui.e.d dVarM3511headH91voCI = m3511headH91voCI(fVar.mo3519entityTypeOLwlOKw());
        if (!t(j2)) {
            if (z) {
                float fJ = j(j2, m3510getMinimumTouchTargetSizeNHjbRc());
                if (Float.isInfinite(fJ) || Float.isNaN(fJ) || !r77Var.isHitInMinimumTouchTargetBetter(fJ, false)) {
                    return;
                }
                m3501hitNearJHbHoSQ(dVarM3511headH91voCI, fVar, j2, r77Var, z, false, fJ);
                return;
            }
            return;
        }
        if (dVarM3511headH91voCI == null) {
            mo2486hitTestChildYqVAtuI(fVar, j2, r77Var, z, z2);
            return;
        }
        if (n(j2)) {
            m3500hit1hIXUjU(dVarM3511headH91voCI, fVar, j2, r77Var, z, z2);
            return;
        }
        float fJ2 = !z ? Float.POSITIVE_INFINITY : j(j2, m3510getMinimumTouchTargetSizeNHjbRc());
        if (!Float.isInfinite(fJ2) && !Float.isNaN(fJ2)) {
            if (r77Var.isHitInMinimumTouchTargetBetter(fJ2, z2)) {
                m3501hitNearJHbHoSQ(dVarM3511headH91voCI, fVar, j2, r77Var, z, z2, fJ2);
                return;
            }
        }
        m3504speculativeHitJHbHoSQ(dVarM3511headH91voCI, fVar, j2, r77Var, z, z2, fJ2);
    }

    /* JADX INFO: renamed from: hitTestChild-YqVAtuI */
    public void mo2486hitTestChildYqVAtuI(@dza f fVar, long j2, @dza r77 r77Var, boolean z, boolean z2) {
        nxa nxaVar = this.j1;
        if (nxaVar != null) {
            nxaVar.m3512hitTestYqVAtuI(fVar, m3498fromParentPosition8S9VItk$default(nxaVar, j2, false, 2, null), r77Var, z, z2);
        }
    }

    public final long i(long j2) {
        return c4f.Size(Math.max(0.0f, (v3f.m4818getWidthimpl(j2) - getMeasuredWidth()) / 2.0f), Math.max(0.0f, (v3f.m4815getHeightimpl(j2) - getMeasuredHeight()) / 2.0f));
    }

    public void invalidateLayer() {
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.invalidate();
            return;
        }
        nxa nxaVar = this.k1;
        if (nxaVar != null) {
            nxaVar.invalidateLayer();
        }
    }

    @Override // defpackage.ri8
    public boolean isAttached() {
        return getTail().isAttached();
    }

    public final boolean isTransparent() {
        if (this.A1 != null && this.q1 <= 0.0f) {
            return true;
        }
        nxa nxaVar = this.k1;
        if (nxaVar != null) {
            return nxaVar.isTransparent();
        }
        return false;
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return (this.A1 == null || this.l1 || !getLayoutNode().isAttached()) ? false : true;
    }

    public final float j(long j2, long j3) {
        if (getMeasuredWidth() >= v3f.m4818getWidthimpl(j3) && getMeasuredHeight() >= v3f.m4815getHeightimpl(j3)) {
            return Float.POSITIVE_INFINITY;
        }
        long jI = i(j3);
        float fM4818getWidthimpl = v3f.m4818getWidthimpl(jI);
        float fM4815getHeightimpl = v3f.m4815getHeightimpl(jI);
        long jM3502offsetFromEdgeMKHz9U = m3502offsetFromEdgeMKHz9U(j2);
        if ((fM4818getWidthimpl > 0.0f || fM4815getHeightimpl > 0.0f) && kib.m2899getXimpl(jM3502offsetFromEdgeMKHz9U) <= fM4818getWidthimpl && kib.m2900getYimpl(jM3502offsetFromEdgeMKHz9U) <= fM4815getHeightimpl) {
            return kib.m2898getDistanceSquaredimpl(jM3502offsetFromEdgeMKHz9U);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final void k(@dza cp1 cp1Var, @dza pvb pvbVar) {
        cp1Var.drawRect(new ocd(0.5f, 0.5f, xu7.m5248getWidthimpl(b()) - 0.5f, xu7.m5247getHeightimpl(b()) - 0.5f), pvbVar);
    }

    @k1b
    public final gm6<androidx.compose.ui.graphics.c, u1h> l() {
        return this.n1;
    }

    @Override // defpackage.ri8
    @dza
    public ocd localBoundingBoxOf(@dza ri8 ri8Var, boolean z) {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        if (!ri8Var.isAttached()) {
            op7.throwIllegalStateException("LayoutCoordinates " + ri8Var + " is not attached!");
        }
        nxa coordinator = toCoordinator(ri8Var);
        coordinator.onCoordinatesUsed$ui_release();
        nxa nxaVarFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        aqa aqaVarM = m();
        aqaVarM.setLeft(0.0f);
        aqaVarM.setTop(0.0f);
        aqaVarM.setRight(xu7.m5248getWidthimpl(ri8Var.mo1626getSizeYbymL2g()));
        aqaVarM.setBottom(xu7.m5247getHeightimpl(ri8Var.mo1626getSizeYbymL2g()));
        while (coordinator != nxaVarFindCommonAncestor$ui_release) {
            rectInParent$ui_release$default(coordinator, aqaVarM, z, false, 4, null);
            if (aqaVarM.isEmpty()) {
                return ocd.e.getZero();
            }
            coordinator = coordinator.k1;
            t08.checkNotNull(coordinator);
        }
        ancestorToLocal(nxaVarFindCommonAncestor$ui_release, aqaVarM, z);
        return bqa.toRect(aqaVarM);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    public long mo1627localPositionOfR5De75A(@dza ri8 ri8Var, long j2) {
        return mo1628localPositionOfS_NoaFU(ri8Var, j2, true);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localPositionOf-S_NoaFU */
    public long mo1628localPositionOfS_NoaFU(@dza ri8 ri8Var, long j2, boolean z) {
        if (ri8Var instanceof e99) {
            ((e99) ri8Var).getCoordinator().onCoordinatesUsed$ui_release();
            return kib.m2908unaryMinusF1C5BW0(ri8Var.mo1628localPositionOfS_NoaFU(this, kib.m2908unaryMinusF1C5BW0(j2), z));
        }
        nxa coordinator = toCoordinator(ri8Var);
        coordinator.onCoordinatesUsed$ui_release();
        nxa nxaVarFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        while (coordinator != nxaVarFindCommonAncestor$ui_release) {
            j2 = coordinator.m3516toParentPosition8S9VItk(j2, z);
            coordinator = coordinator.k1;
            t08.checkNotNull(coordinator);
        }
        return m3497ancestorToLocalS_NoaFU(nxaVarFindCommonAncestor$ui_release, j2, z);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    public long mo1629localToRootMKHz9U(long j2) {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        onCoordinatesUsed$ui_release();
        long jM3505toParentPosition8S9VItk$default = j2;
        for (nxa nxaVar = this; nxaVar != null; nxaVar = nxaVar.k1) {
            jM3505toParentPosition8S9VItk$default = m3505toParentPosition8S9VItk$default(nxaVar, jM3505toParentPosition8S9VItk$default, false, 2, null);
        }
        return jM3505toParentPosition8S9VItk$default;
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U */
    public long mo1630localToScreenMKHz9U(long j2) {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        return uj8.requireOwner(getLayoutNode()).mo716localToScreenMKHz9U(mo1629localToRootMKHz9U(j2));
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    public long mo1631localToWindowMKHz9U(long j2) {
        return uj8.requireOwner(getLayoutNode()).mo713calculatePositionInWindowMKHz9U(mo1629localToRootMKHz9U(j2));
    }

    @dza
    public final aqa m() {
        aqa aqaVar = this.v1;
        if (aqaVar != null) {
            return aqaVar;
        }
        aqa aqaVar2 = new aqa(0.0f, 0.0f, 0.0f, 0.0f);
        this.v1 = aqaVar2;
        return aqaVar2;
    }

    public final boolean n(long j2) {
        float fM2899getXimpl = kib.m2899getXimpl(j2);
        float fM2900getYimpl = kib.m2900getYimpl(j2);
        return fM2899getXimpl >= 0.0f && fM2900getYimpl >= 0.0f && fM2899getXimpl < ((float) getMeasuredWidth()) && fM2900getYimpl < ((float) getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    public void o(int i2, int i3) {
        nxa nxaVar;
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.mo170resizeozmzZPI(yu7.IntSize(i2, i3));
        } else if (getLayoutNode().isPlaced() && (nxaVar = this.k1) != null) {
            nxaVar.invalidateLayer();
        }
        f(yu7.IntSize(i2, i3));
        if (this.n1 != null) {
            updateLayerParameters(false);
        }
        int iM4014constructorimpl = qxa.m4014constructorimpl(4);
        boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(iM4014constructorimpl);
        androidx.compose.ui.e.d tail = getTail();
        if (zM4249getIncludeSelfInTraversalH91voCI || (tail = tail.getParent$ui_release()) != null) {
            for (androidx.compose.ui.e.d dVarHeadNode = headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
                if ((dVarHeadNode.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                    androidx.compose.ui.e.d dVarPop = dVarHeadNode;
                    pqa pqaVar = null;
                    while (dVarPop != 0) {
                        if (dVarPop instanceof th4) {
                            ((th4) dVarPop).onMeasureResultChanged();
                        } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                            androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                            int i4 = 0;
                            dVarPop = dVarPop;
                            while (delegate$ui_release != null) {
                                if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        dVarPop = delegate$ui_release;
                                    } else {
                                        if (pqaVar == null) {
                                            pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                        }
                                        if (dVarPop != 0) {
                                            pqaVar.add(dVarPop);
                                            dVarPop = 0;
                                        }
                                        pqaVar.add(delegate$ui_release);
                                    }
                                }
                                delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                dVarPop = dVarPop;
                            }
                            if (i4 == 1) {
                            }
                        }
                        dVarPop = xw3.pop(pqaVar);
                    }
                }
                if (dVarHeadNode == tail) {
                    break;
                }
            }
        }
        gtb owner$ui_release = getLayoutNode().getOwner$ui_release();
        if (owner$ui_release != null) {
            owner$ui_release.onLayoutChange(getLayoutNode());
        }
    }

    public final void onCoordinatesUsed$ui_release() {
        getLayoutNode().getLayoutDelegate$ui_release().onCoordinatesUsed();
    }

    public void onLayoutModifierNodeChanged() {
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.invalidate();
        }
    }

    public final void onLayoutNodeAttach() {
        updateLayerBlock(this.n1, true);
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            ftbVar.invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    public final void onMeasured() {
        androidx.compose.ui.e.d parent$ui_release;
        if (m3499hasNodeH91voCI(qxa.m4014constructorimpl(128))) {
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            try {
                int iM4014constructorimpl = qxa.m4014constructorimpl(128);
                boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(iM4014constructorimpl);
                if (!zM4249getIncludeSelfInTraversalH91voCI) {
                    parent$ui_release = getTail().getParent$ui_release();
                    if (parent$ui_release == null) {
                    }
                    u1h u1hVar = u1h.a;
                }
                parent$ui_release = getTail();
                for (androidx.compose.ui.e.d dVarHeadNode = headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
                    if ((dVarHeadNode.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar = null;
                        androidx.compose.ui.e.d dVarPop = dVarHeadNode;
                        while (dVarPop != 0) {
                            if (dVarPop instanceof ni8) {
                                ((ni8) dVarPop).mo2295onRemeasuredozmzZPI(b());
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                                int i2 = 0;
                                dVarPop = dVarPop;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar == null) {
                                                pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != 0) {
                                                pqaVar.add(dVarPop);
                                                dVarPop = 0;
                                            }
                                            pqaVar.add(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                    dVarPop = dVarPop;
                                }
                                if (i2 == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar);
                        }
                    }
                    if (dVarHeadNode == parent$ui_release) {
                        break;
                    }
                }
                u1h u1hVar2 = u1h.a;
            } finally {
                aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void onPlaced() {
        int iM4014constructorimpl = qxa.m4014constructorimpl(128);
        boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(iM4014constructorimpl);
        androidx.compose.ui.e.d tail = getTail();
        if (!zM4249getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui_release()) == null) {
            return;
        }
        for (androidx.compose.ui.e.d dVarHeadNode = headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
            if ((dVarHeadNode.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                androidx.compose.ui.e.d dVarPop = dVarHeadNode;
                pqa pqaVar = null;
                while (dVarPop != 0) {
                    if (dVarPop instanceof ni8) {
                        ((ni8) dVarPop).onPlaced(this);
                    } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                        androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                        int i2 = 0;
                        dVarPop = dVarPop;
                        while (delegate$ui_release != null) {
                            if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                i2++;
                                if (i2 == 1) {
                                    dVarPop = delegate$ui_release;
                                } else {
                                    if (pqaVar == null) {
                                        pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                    }
                                    if (dVarPop != 0) {
                                        pqaVar.add(dVarPop);
                                        dVarPop = 0;
                                    }
                                    pqaVar.add(delegate$ui_release);
                                }
                            }
                            delegate$ui_release = delegate$ui_release.getChild$ui_release();
                            dVarPop = dVarPop;
                        }
                        if (i2 == 1) {
                        }
                    }
                    dVarPop = xw3.pop(pqaVar);
                }
            }
            if (dVarHeadNode == tail) {
                return;
            }
        }
    }

    public final void onRelease() {
        this.l1 = true;
        this.y1.invoke();
        releaseLayer();
    }

    public abstract void p(@k1b c99 c99Var);

    public void performDraw(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        nxa nxaVar = this.j1;
        if (nxaVar != null) {
            nxaVar.draw(cp1Var, gx6Var);
        }
    }

    @dza
    /* JADX INFO: renamed from: performingMeasure-K40F9xA, reason: not valid java name */
    public final t m3513performingMeasureK40F9xA(long j2, @dza dm6<? extends t> dm6Var) {
        g(j2);
        return dm6Var.invoke();
    }

    /* JADX INFO: renamed from: placeSelfApparentToRealOffset-MLgxB_4, reason: not valid java name */
    public final void m3514placeSelfApparentToRealOffsetMLgxB_4(long j2, float f2, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, @k1b gx6 gx6Var) {
        m3503placeSelfMLgxB_4(gu7.m2083plusqkQi6aY(j2, a()), f2, gm6Var, gx6Var);
    }

    public final void q(float f2) {
        this.u1 = f2;
    }

    public final void rectInParent$ui_release(@dza aqa aqaVar, boolean z, boolean z2) {
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            if (this.m1) {
                if (z2) {
                    long jM3510getMinimumTouchTargetSizeNHjbRc = m3510getMinimumTouchTargetSizeNHjbRc();
                    float fM4818getWidthimpl = v3f.m4818getWidthimpl(jM3510getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    float fM4815getHeightimpl = v3f.m4815getHeightimpl(jM3510getMinimumTouchTargetSizeNHjbRc) / 2.0f;
                    aqaVar.intersect(-fM4818getWidthimpl, -fM4815getHeightimpl, xu7.m5248getWidthimpl(mo1626getSizeYbymL2g()) + fM4818getWidthimpl, xu7.m5247getHeightimpl(mo1626getSizeYbymL2g()) + fM4815getHeightimpl);
                } else if (z) {
                    aqaVar.intersect(0.0f, 0.0f, xu7.m5248getWidthimpl(mo1626getSizeYbymL2g()), xu7.m5247getHeightimpl(mo1626getSizeYbymL2g()));
                }
                if (aqaVar.isEmpty()) {
                    return;
                }
            }
            ftbVar.mapBounds(aqaVar, false);
        }
        float fM2079getXimpl = gu7.m2079getXimpl(mo876getPositionnOccac());
        aqaVar.setLeft(aqaVar.getLeft() + fM2079getXimpl);
        aqaVar.setRight(aqaVar.getRight() + fM2079getXimpl);
        float fM2080getYimpl = gu7.m2080getYimpl(mo876getPositionnOccac());
        aqaVar.setTop(aqaVar.getTop() + fM2080getYimpl);
        aqaVar.setBottom(aqaVar.getBottom() + fM2080getYimpl);
    }

    public final void releaseLayer() {
        if (this.A1 != null) {
            if (this.B1 != null) {
                this.B1 = null;
            }
            updateLayerBlock$default(this, null, false, 2, null);
            qj8.requestRelayout$ui_release$default(getLayoutNode(), false, 1, null);
        }
    }

    @Override // defpackage.b99
    public void replace$ui_release() {
        gx6 gx6Var = this.B1;
        if (gx6Var != null) {
            e(mo876getPositionnOccac(), this.u1, gx6Var);
        } else {
            d(mo876getPositionnOccac(), this.u1, this.n1);
        }
    }

    public final void s(@dza cp1 cp1Var, @dza gm6<? super cp1, u1h> gm6Var) {
        float fM2079getXimpl = gu7.m2079getXimpl(mo876getPositionnOccac());
        float fM2080getYimpl = gu7.m2080getYimpl(mo876getPositionnOccac());
        cp1Var.translate(fM2079getXimpl, fM2080getYimpl);
        gm6Var.invoke(cp1Var);
        cp1Var.translate(-fM2079getXimpl, -fM2080getYimpl);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U */
    public long mo1632screenToLocalMKHz9U(long j2) {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        return mo1627localPositionOfR5De75A(si8.findRootCoordinates(this), uj8.requireOwner(getLayoutNode()).mo718screenToLocalMKHz9U(j2));
    }

    public final void setForceMeasureWithLookaheadConstraints$ui_release(boolean z) {
        this.i1 = z;
    }

    public final void setForcePlaceWithLookaheadOffset$ui_release(boolean z) {
        this.h1 = z;
    }

    public void setMeasureResult$ui_release(@dza jy9 jy9Var) {
        jy9 jy9Var2 = this.r1;
        if (jy9Var != jy9Var2) {
            this.r1 = jy9Var;
            if (jy9Var2 == null || jy9Var.getWidth() != jy9Var2.getWidth() || jy9Var.getHeight() != jy9Var2.getHeight()) {
                o(jy9Var.getWidth(), jy9Var.getHeight());
            }
            Map<pm, Integer> map = this.s1;
            if (((map == null || map.isEmpty()) && jy9Var.getAlignmentLines().isEmpty()) || t08.areEqual(jy9Var.getAlignmentLines(), this.s1)) {
                return;
            }
            getAlignmentLinesOwner().getAlignmentLines().onAlignmentsChanged();
            Map linkedHashMap = this.s1;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.s1 = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(jy9Var.getAlignmentLines());
        }
    }

    /* JADX INFO: renamed from: setPosition--gyyYBs, reason: not valid java name */
    public void m3515setPositiongyyYBs(long j2) {
        this.t1 = j2;
    }

    public final void setWrapped$ui_release(@k1b nxa nxaVar) {
        this.j1 = nxaVar;
    }

    public final void setWrappedBy$ui_release(@k1b nxa nxaVar) {
        this.k1 = nxaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    public final boolean shouldSharePointerInputWithSiblings() {
        /*
            r11 = this;
            r0 = 16
            int r1 = defpackage.qxa.m4014constructorimpl(r0)
            boolean r1 = defpackage.rxa.m4249getIncludeSelfInTraversalH91voCI(r1)
            androidx.compose.ui.e$d r1 = r11.headNode(r1)
            r2 = 0
            if (r1 != 0) goto L12
            return r2
        L12:
            boolean r3 = r1.isAttached()
            if (r3 == 0) goto L98
            int r3 = defpackage.qxa.m4014constructorimpl(r0)
            androidx.compose.ui.e$d r4 = r1.getNode()
            boolean r4 = r4.isAttached()
            if (r4 != 0) goto L2b
            java.lang.String r4 = "visitLocalDescendants called on an unattached node"
            defpackage.op7.throwIllegalStateException(r4)
        L2b:
            androidx.compose.ui.e$d r1 = r1.getNode()
            int r4 = r1.getAggregateChildKindSet$ui_release()
            r4 = r4 & r3
            if (r4 == 0) goto L98
        L36:
            if (r1 == 0) goto L98
            int r4 = r1.getKindSet$ui_release()
            r4 = r4 & r3
            if (r4 == 0) goto L93
            r4 = 0
            r5 = r1
            r6 = r4
        L42:
            if (r5 == 0) goto L93
            boolean r7 = r5 instanceof defpackage.wkc
            r8 = 1
            if (r7 == 0) goto L52
            wkc r5 = (defpackage.wkc) r5
            boolean r5 = r5.sharePointerInputWithSiblings()
            if (r5 == 0) goto L8e
            return r8
        L52:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r3
            if (r7 == 0) goto L8e
            boolean r7 = r5 instanceof defpackage.ex3
            if (r7 == 0) goto L8e
            r7 = r5
            ex3 r7 = (defpackage.ex3) r7
            androidx.compose.ui.e$d r7 = r7.getDelegate$ui_release()
            r9 = r2
        L65:
            if (r7 == 0) goto L8b
            int r10 = r7.getKindSet$ui_release()
            r10 = r10 & r3
            if (r10 == 0) goto L86
            int r9 = r9 + 1
            if (r9 != r8) goto L74
            r5 = r7
            goto L86
        L74:
            if (r6 != 0) goto L7d
            pqa r6 = new pqa
            androidx.compose.ui.e$d[] r10 = new androidx.compose.ui.e.d[r0]
            r6.<init>(r10, r2)
        L7d:
            if (r5 == 0) goto L83
            r6.add(r5)
            r5 = r4
        L83:
            r6.add(r7)
        L86:
            androidx.compose.ui.e$d r7 = r7.getChild$ui_release()
            goto L65
        L8b:
            if (r9 != r8) goto L8e
            goto L42
        L8e:
            androidx.compose.ui.e$d r5 = defpackage.xw3.access$pop(r6)
            goto L42
        L93:
            androidx.compose.ui.e$d r1 = r1.getChild$ui_release()
            goto L36
        L98:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxa.shouldSharePointerInputWithSiblings():boolean");
    }

    public final boolean t(long j2) {
        if (!oib.m3584isFinitek4lQ0M(j2)) {
            return false;
        }
        ftb ftbVar = this.A1;
        return ftbVar == null || !this.m1 || ftbVar.mo167isInLayerk4lQ0M(j2);
    }

    /* JADX INFO: renamed from: toParentPosition-8S9VItk, reason: not valid java name */
    public long m3516toParentPosition8S9VItk(long j2, boolean z) {
        ftb ftbVar = this.A1;
        if (ftbVar != null) {
            j2 = ftbVar.mo168mapOffset8S9VItk(j2, false);
        }
        return (z || !isPlacedUnderMotionFrameOfReference()) ? hu7.m2236plusNvtHpc(j2, mo876getPositionnOccac()) : j2;
    }

    @dza
    public final ocd touchBoundsInRoot() {
        if (!isAttached()) {
            return ocd.e.getZero();
        }
        ri8 ri8VarFindRootCoordinates = si8.findRootCoordinates(this);
        aqa aqaVarM = m();
        long jI = i(m3510getMinimumTouchTargetSizeNHjbRc());
        aqaVarM.setLeft(-v3f.m4818getWidthimpl(jI));
        aqaVarM.setTop(-v3f.m4815getHeightimpl(jI));
        aqaVarM.setRight(getMeasuredWidth() + v3f.m4818getWidthimpl(jI));
        aqaVarM.setBottom(getMeasuredHeight() + v3f.m4815getHeightimpl(jI));
        nxa nxaVar = this;
        while (nxaVar != ri8VarFindRootCoordinates) {
            nxaVar.rectInParent$ui_release(aqaVarM, false, true);
            if (aqaVarM.isEmpty()) {
                return ocd.e.getZero();
            }
            nxaVar = nxaVar.k1;
            t08.checkNotNull(nxaVar);
        }
        return bqa.toRect(aqaVarM);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    public void mo1633transformFromEL8BTi8(@dza ri8 ri8Var, @dza float[] fArr) {
        nxa coordinator = toCoordinator(ri8Var);
        coordinator.onCoordinatesUsed$ui_release();
        nxa nxaVarFindCommonAncestor$ui_release = findCommonAncestor$ui_release(coordinator);
        nq9.m3448resetimpl(fArr);
        coordinator.m3507transformToAncestorEL8BTi8(nxaVarFindCommonAncestor$ui_release, fArr);
        m3506transformFromAncestorEL8BTi8(nxaVarFindCommonAncestor$ui_release, fArr);
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: transformToScreen-58bKbWc */
    public void mo1634transformToScreen58bKbWc(@dza float[] fArr) {
        gtb gtbVarRequireOwner = uj8.requireOwner(getLayoutNode());
        m3507transformToAncestorEL8BTi8(toCoordinator(si8.findRootCoordinates(this)), fArr);
        gtbVarRequireOwner.mo715localToScreen58bKbWc(fArr);
    }

    public final void updateLayerBlock(@k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, boolean z) {
        gtb owner$ui_release;
        if (!(gm6Var == null || this.B1 == null)) {
            op7.throwIllegalArgumentException("layerBlock can't be provided when explicitLayer is provided");
        }
        qj8 layoutNode = getLayoutNode();
        boolean z2 = (!z && this.n1 == gm6Var && t08.areEqual(this.o1, layoutNode.getDensity()) && this.p1 == layoutNode.getLayoutDirection()) ? false : true;
        this.o1 = layoutNode.getDensity();
        this.p1 = layoutNode.getLayoutDirection();
        if (!layoutNode.isAttached() || gm6Var == null) {
            this.n1 = null;
            ftb ftbVar = this.A1;
            if (ftbVar != null) {
                ftbVar.destroy();
                layoutNode.setInnerLayerCoordinatorIsDirty$ui_release(true);
                this.y1.invoke();
                if (isAttached() && (owner$ui_release = layoutNode.getOwner$ui_release()) != null) {
                    owner$ui_release.onLayoutChange(layoutNode);
                }
            }
            this.A1 = null;
            this.z1 = false;
            return;
        }
        this.n1 = gm6Var;
        if (this.A1 != null) {
            if (z2) {
                r(this, false, 1, null);
                return;
            }
            return;
        }
        ftb ftbVarCreateLayer$default = gtb.createLayer$default(uj8.requireOwner(layoutNode), this.x1, this.y1, null, 4, null);
        ftbVarCreateLayer$default.mo170resizeozmzZPI(b());
        ftbVarCreateLayer$default.mo169movegyyYBs(mo876getPositionnOccac());
        this.A1 = ftbVarCreateLayer$default;
        r(this, false, 1, null);
        layoutNode.setInnerLayerCoordinatorIsDirty$ui_release(true);
        this.y1.invoke();
    }

    public final void visitNodes(int i2, boolean z, @dza gm6<? super androidx.compose.ui.e.d, u1h> gm6Var) {
        androidx.compose.ui.e.d tail = getTail();
        if (!z && (tail = tail.getParent$ui_release()) == null) {
            return;
        }
        for (androidx.compose.ui.e.d dVarHeadNode = headNode(z); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & i2) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
            if ((dVarHeadNode.getKindSet$ui_release() & i2) != 0) {
                gm6Var.invoke(dVarHeadNode);
            }
            if (dVarHeadNode == tail) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: visitNodes-aLcG6gQ, reason: not valid java name */
    public final /* synthetic */ <T> void m3517visitNodesaLcG6gQ(int i2, gm6<? super T, u1h> gm6Var) {
        boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(i2);
        androidx.compose.ui.e.d tail = getTail();
        if (!zM4249getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui_release()) == null) {
            return;
        }
        for (androidx.compose.ui.e.d dVarHeadNode = headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & i2) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
            if ((dVarHeadNode.getKindSet$ui_release() & i2) != 0) {
                for (androidx.compose.ui.e.d dVarPop = dVarHeadNode; dVarPop != null; dVarPop = xw3.pop(null)) {
                    t08.reifiedOperationMarker(3, "T");
                    gm6Var.invoke(dVarPop);
                }
            }
            if (dVarHeadNode == tail) {
                return;
            }
        }
    }

    @Override // defpackage.ri8
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    public long mo1635windowToLocalMKHz9U(long j2) {
        if (!isAttached()) {
            op7.throwIllegalStateException(E1);
        }
        ri8 ri8VarFindRootCoordinates = si8.findRootCoordinates(this);
        return mo1627localPositionOfR5De75A(ri8VarFindRootCoordinates, kib.m2903minusMKHz9U(uj8.requireOwner(getLayoutNode()).mo712calculateLocalPositionMKHz9U(j2), si8.positionInRoot(ri8VarFindRootCoordinates)));
    }
}
