package defpackage;

import android.os.Trace;
import android.view.View;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVectorWithMutationTracking.kt\nandroidx/compose/ui/node/MutableVectorWithMutationTracking\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 7 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 10 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 11 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 12 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 13 NodeKind.kt\nandroidx/compose/ui/node/NodeKind\n+ 14 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n+ 15 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinator\n*L\n1#1,1554:1\n1323#1,7:1561\n1323#1,7:1673\n1148#1,2:1690\n1150#1,2:1704\n203#1:1707\n1311#1,7:2072\n203#1:2247\n203#1:2259\n203#1:2271\n1323#1,7:2290\n1208#2:1555\n1187#2,2:1556\n1208#2:1558\n1187#2,2:1559\n1208#2:1568\n1187#2,2:1569\n1208#2:1762\n1187#2,2:1763\n1208#2:1836\n1187#2,2:1837\n1208#2:1910\n1187#2,2:1911\n1208#2:2033\n1187#2,2:2034\n1208#2:2115\n1187#2,2:2116\n1208#2:2200\n1187#2,2:2201\n48#3:1571\n48#3:1627\n48#3:1661\n48#3:1692\n460#4,7:1572\n146#4:1579\n467#4,4:1580\n460#4,11:1584\n476#4,11:1595\n460#4,11:1628\n460#4,11:1662\n460#4,11:1693\n146#4:1706\n460#4,11:1708\n460#4,11:2154\n460#4,11:2248\n460#4,11:2260\n460#4,11:2272\n42#5,7:1606\n42#5,7:1613\n96#5,7:1620\n42#5,7:1644\n42#5,7:1651\n66#5,9:1680\n66#5,9:1949\n96#5,7:1958\n96#5,7:1965\n42#5,7:1973\n96#5,7:2283\n26#6,3:1639\n30#6:1643\n80#7:1642\n80#7:1659\n92#7:1660\n80#7:1689\n82#7:1722\n78#7:1727\n82#7:1801\n105#7:1875\n92#7:1972\n94#7,3:1980\n98#7:1984\n94#7:1989\n96#7,3:1991\n90#7:1997\n90#7:2017\n76#7:2079\n76#7:2099\n88#7:2165\n78#7:2234\n76#7:2235\n76#7:2239\n76#7:2241\n78#7:2242\n1#8:1658\n720#9,3:1719\n723#9,3:1724\n697#9,8:1728\n720#9,3:1736\n705#9,2:1739\n698#9:1741\n699#9,11:1785\n723#9,3:1796\n710#9:1799\n700#9:1800\n697#9,8:1802\n720#9,3:1810\n705#9,2:1813\n698#9:1815\n699#9,11:1859\n723#9,3:1870\n710#9:1873\n700#9:1874\n697#9,8:1876\n720#9,3:1884\n705#9,2:1887\n698#9:1889\n699#9,11:1933\n723#9,3:1944\n710#9:1947\n700#9:1948\n720#9,3:1986\n723#9,3:1994\n697#9,8:1998\n720#9,3:2006\n705#9,2:2009\n698#9:2011\n699#9,11:2056\n723#9,3:2067\n710#9:2070\n700#9:2071\n697#9,8:2080\n720#9,3:2088\n705#9,2:2091\n698#9:2093\n699#9,11:2138\n723#9,3:2149\n710#9:2152\n700#9:2153\n720#9,3:2236\n723#9,3:2244\n264#10:1723\n264#10:1748\n264#10:1822\n264#10:1896\n264#10:1990\n264#10:2019\n264#10:2101\n264#10:2186\n264#10:2240\n264#10:2243\n432#11,6:1742\n442#11,2:1749\n444#11,8:1754\n452#11,9:1765\n461#11,8:1777\n432#11,6:1816\n442#11,2:1823\n444#11,8:1828\n452#11,9:1839\n461#11,8:1851\n432#11,6:1890\n442#11,2:1897\n444#11,8:1902\n452#11,9:1913\n461#11,8:1925\n432#11,5:2012\n437#11:2018\n442#11,2:2020\n444#11,8:2025\n452#11,9:2036\n461#11,8:2048\n432#11,5:2094\n437#11:2100\n442#11,2:2102\n444#11,8:2107\n452#11,9:2118\n461#11,8:2130\n432#11,6:2180\n442#11,2:2187\n444#11,8:2192\n452#11,9:2203\n461#11,8:2215\n245#12,3:1751\n248#12,3:1774\n245#12,3:1825\n248#12,3:1848\n245#12,3:1899\n248#12,3:1922\n245#12,3:2022\n248#12,3:2045\n245#12,3:2104\n248#12,3:2127\n245#12,3:2189\n248#12,3:2212\n51#13:1983\n56#14:1985\n115#15:2166\n104#15,13:2167\n117#15:2223\n109#15,10:2224\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n120#1:1561,7\n509#1:1673,7\n542#1:1690,2\n542#1:1704,2\n611#1:1707\n1191#1:2072,7\n1359#1:2247\n1381#1:2259\n1393#1:2271\n1439#1:2290,7\n134#1:1555\n134#1:1556,2\n557#1:1558\n557#1:1559,2\n146#1:1568\n146#1:1569,2\n726#1:1762\n726#1:1763,2\n739#1:1836\n739#1:1837,2\n751#1:1910\n751#1:1911,2\n1175#1:2033\n1175#1:2034,2\n1273#1:2115\n1273#1:2116,2\n1302#1:2200\n1302#1:2201,2\n150#1:1571\n376#1:1627\n499#1:1661\n543#1:1692\n150#1:1572,7\n152#1:1579\n150#1:1580,4\n203#1:1584,11\n205#1:1595,11\n376#1:1628,11\n499#1:1662,11\n543#1:1693,11\n573#1:1706\n611#1:1708,11\n1277#1:2154,11\n1359#1:2248,11\n1381#1:2260,11\n1393#1:2272,11\n290#1:1606,7\n295#1:1613,7\n336#1:1620,7\n453#1:1644,7\n456#1:1651,7\n525#1:1680,9\n883#1:1949,9\n913#1:1958,7\n916#1:1965,7\n1101#1:1973,7\n1408#1:2283,7\n425#1:1639,3\n425#1:1643\n426#1:1642\n478#1:1659\n491#1:1660\n538#1:1689\n705#1:1722\n726#1:1727\n739#1:1801\n751#1:1875\n930#1:1972\n1138#1:1980,3\n1138#1:1984\n1140#1:1989\n1140#1:1991,3\n1175#1:1997\n1176#1:2017\n1273#1:2079\n1274#1:2099\n1302#1:2165\n1332#1:2234\n1332#1:2235\n1334#1:2239\n1335#1:2241\n1339#1:2242\n704#1:1719,3\n704#1:1724,3\n726#1:1728,8\n726#1:1736,3\n726#1:1739,2\n726#1:1741\n726#1:1785,11\n726#1:1796,3\n726#1:1799\n726#1:1800\n739#1:1802,8\n739#1:1810,3\n739#1:1813,2\n739#1:1815\n739#1:1859,11\n739#1:1870,3\n739#1:1873\n739#1:1874\n751#1:1876,8\n751#1:1884,3\n751#1:1887,2\n751#1:1889\n751#1:1933,11\n751#1:1944,3\n751#1:1947\n751#1:1948\n1139#1:1986,3\n1139#1:1994,3\n1175#1:1998,8\n1175#1:2006,3\n1175#1:2009,2\n1175#1:2011\n1175#1:2056,11\n1175#1:2067,3\n1175#1:2070\n1175#1:2071\n1273#1:2080,8\n1273#1:2088,3\n1273#1:2091,2\n1273#1:2093\n1273#1:2138,11\n1273#1:2149,3\n1273#1:2152\n1273#1:2153\n1333#1:2236,3\n1333#1:2244,3\n705#1:1723\n726#1:1748\n739#1:1822\n751#1:1896\n1140#1:1990\n1175#1:2019\n1273#1:2101\n1302#1:2186\n1334#1:2240\n1339#1:2243\n726#1:1742,6\n726#1:1749,2\n726#1:1754,8\n726#1:1765,9\n726#1:1777,8\n739#1:1816,6\n739#1:1823,2\n739#1:1828,8\n739#1:1839,9\n739#1:1851,8\n751#1:1890,6\n751#1:1897,2\n751#1:1902,8\n751#1:1913,9\n751#1:1925,8\n1175#1:2012,5\n1175#1:2018\n1175#1:2020,2\n1175#1:2025,8\n1175#1:2036,9\n1175#1:2048,8\n1273#1:2094,5\n1273#1:2100\n1273#1:2102,2\n1273#1:2107,8\n1273#1:2118,9\n1273#1:2130,8\n1302#1:2180,6\n1302#1:2187,2\n1302#1:2192,8\n1302#1:2203,9\n1302#1:2215,8\n726#1:1751,3\n726#1:1774,3\n739#1:1825,3\n739#1:1848,3\n751#1:1899,3\n751#1:1922,3\n1175#1:2022,3\n1175#1:2045,3\n1273#1:2104,3\n1273#1:2127,3\n1302#1:2189,3\n1302#1:2212,3\n1138#1:1983\n1138#1:1985\n1302#1:2166\n1302#1:2167,13\n1302#1:2223\n1302#1:2224,10\n*E\n"})
public final class qj8 implements zl2, zfd, htb, cj8, hm2, qz7, gtb.b {
    public static final int D1 = Integer.MAX_VALUE;

    @k1b
    public pqa<qj8> C;
    public boolean F;

    @k1b
    public qj8 H;

    @k1b
    public gtb L;

    @k1b
    public AndroidViewHolder M;
    public int N;
    public boolean Q;

    @k1b
    public mee X;

    @dza
    public final pqa<qj8> Y;
    public boolean Z;
    public final boolean a;
    public int b;
    public int c;
    public boolean d;

    @k1b
    public qj8 e;
    public int f;

    @dza
    public iy9 g1;

    @k1b
    public x08 h1;

    @dza
    public cz3 i1;

    @dza
    public ti8 j1;

    @dza
    public bgh k1;

    @dza
    public wn2 l1;

    @dza
    public final rqa<qj8> m;

    @dza
    public g m1;

    @dza
    public g n1;
    public boolean o1;

    @dza
    public final lxa p1;

    @dza
    public final vj8 q1;

    @k1b
    public androidx.compose.ui.layout.i r1;

    @k1b
    public nxa s1;
    public boolean t1;

    @dza
    public androidx.compose.ui.e u1;

    @k1b
    public androidx.compose.ui.e v1;

    @k1b
    public gm6<? super gtb, u1h> w1;

    @k1b
    public gm6<? super gtb, u1h> x1;
    public boolean y1;
    public boolean z1;

    @dza
    public static final d A1 = new d(null);
    public static final int B1 = 8;

    @dza
    public static final f C1 = new c();

    @dza
    public static final dm6<qj8> E1 = a.a;

    @dza
    public static final bgh F1 = new b();

    @dza
    public static final Comparator<qj8> G1 = new Comparator() { // from class: pj8
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return qj8.ZComparator$lambda$42((qj8) obj, (qj8) obj2);
        }
    };

    public static final class a extends ah8 implements dm6<qj8> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.dm6
        @dza
        public final qj8 invoke() {
            return new qj8(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    public static final class b implements bgh {
        @Override // defpackage.bgh
        public long getDoubleTapMinTimeMillis() {
            return 40L;
        }

        @Override // defpackage.bgh
        public long getDoubleTapTimeoutMillis() {
            return 300L;
        }

        @Override // defpackage.bgh
        public long getLongPressTimeoutMillis() {
            return 400L;
        }

        @Override // defpackage.bgh
        /* JADX INFO: renamed from: getMinimumTouchTargetSize-MYxV2XQ */
        public long mo903getMinimumTouchTargetSizeMYxV2XQ() {
            return dg4.b.m1343getZeroMYxV2XQ();
        }

        @Override // defpackage.bgh
        public float getTouchSlop() {
            return 16.0f;
        }
    }

    public static final class c extends f {
        public c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // defpackage.iy9
        /* JADX INFO: renamed from: measure-3p2s80s */
        public /* bridge */ /* synthetic */ jy9 mo188measure3p2s80s(n nVar, List list, long j) {
            return (jy9) m3988measure3p2s80s(nVar, (List<? extends fy9>) list, j);
        }

        @dza
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public Void m3988measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    public static final class d {
        public /* synthetic */ d(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ void getNotPlacedPlaceOrder$ui_release$annotations() {
        }

        @dza
        public final dm6<qj8> getConstructor$ui_release() {
            return qj8.E1;
        }

        @dza
        public final bgh getDummyViewConfiguration$ui_release() {
            return qj8.F1;
        }

        @dza
        public final Comparator<qj8> getZComparator$ui_release() {
            return qj8.G1;
        }

        private d() {
        }
    }

    public enum e {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    @ddf(parameters = 1)
    public static abstract class f implements iy9 {
        public static final int b = 0;

        @dza
        public final String a;

        public f(@dza String str) {
            this.a = str;
        }

        @Override // defpackage.iy9
        public /* bridge */ /* synthetic */ int maxIntrinsicHeight(n08 n08Var, List list, int i) {
            return ((Number) m3989maxIntrinsicHeight(n08Var, (List<? extends l08>) list, i)).intValue();
        }

        @Override // defpackage.iy9
        public /* bridge */ /* synthetic */ int maxIntrinsicWidth(n08 n08Var, List list, int i) {
            return ((Number) m3990maxIntrinsicWidth(n08Var, (List<? extends l08>) list, i)).intValue();
        }

        @Override // defpackage.iy9
        public /* bridge */ /* synthetic */ int minIntrinsicHeight(n08 n08Var, List list, int i) {
            return ((Number) m3991minIntrinsicHeight(n08Var, (List<? extends l08>) list, i)).intValue();
        }

        @Override // defpackage.iy9
        public /* bridge */ /* synthetic */ int minIntrinsicWidth(n08 n08Var, List list, int i) {
            return ((Number) m3992minIntrinsicWidth(n08Var, (List<? extends l08>) list, i)).intValue();
        }

        @dza
        /* JADX INFO: renamed from: maxIntrinsicHeight, reason: collision with other method in class */
        public Void m3989maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @dza
        /* JADX INFO: renamed from: maxIntrinsicWidth, reason: collision with other method in class */
        public Void m3990maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @dza
        /* JADX INFO: renamed from: minIntrinsicHeight, reason: collision with other method in class */
        public Void m3991minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            throw new IllegalStateException(this.a.toString());
        }

        @dza
        /* JADX INFO: renamed from: minIntrinsicWidth, reason: collision with other method in class */
        public Void m3992minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
            throw new IllegalStateException(this.a.toString());
        }
    }

    public enum g {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    public /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final class i extends ah8 implements dm6<u1h> {
        public i() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            qj8.this.getLayoutDelegate$ui_release().markChildrenDirty();
        }
    }

    @p9f({"SMAP\nLayoutNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$collapsedSemantics$1$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,1554:1\n80#2:1555\n736#3,18:1556\n754#3,3:1618\n432#4,5:1574\n437#4:1580\n442#4,2:1582\n444#4,8:1587\n452#4,9:1598\n461#4,8:1610\n1#5:1579\n264#6:1581\n245#7,3:1584\n248#7,3:1607\n1208#8:1595\n1187#8,2:1596\n*S KotlinDebug\n*F\n+ 1 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode$collapsedSemantics$1$1\n*L\n432#1:1555\n432#1:1556,18\n432#1:1618,3\n432#1:1574,5\n432#1:1580\n432#1:1582,2\n432#1:1587,8\n432#1:1598,9\n432#1:1610,8\n432#1:1581\n432#1:1584,3\n432#1:1607,3\n432#1:1595\n432#1:1596,2\n*E\n"})
    public static final class j extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.h<mee> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(gdd.h<mee> hVar) {
            super(0);
            this.b = hVar;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r6v7, types: [T, mee] */
        /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
            	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
            	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
            */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            /*
                r11 = this;
                qj8 r0 = defpackage.qj8.this
                lxa r0 = r0.getNodes$ui_release()
                r1 = 8
                int r1 = defpackage.qxa.m4014constructorimpl(r1)
                gdd$h<mee> r2 = r11.b
                int r3 = defpackage.lxa.access$getAggregateChildKindSet(r0)
                r3 = r3 & r1
                if (r3 == 0) goto L9d
                androidx.compose.ui.e$d r0 = r0.getTail$ui_release()
            L19:
                if (r0 == 0) goto L9d
                int r3 = r0.getKindSet$ui_release()
                r3 = r3 & r1
                if (r3 == 0) goto L97
                r3 = 0
                r4 = r0
                r5 = r3
            L25:
                if (r4 == 0) goto L97
                boolean r6 = r4 instanceof defpackage.qee
                r7 = 1
                if (r6 == 0) goto L53
                qee r4 = (defpackage.qee) r4
                boolean r6 = r4.getShouldClearDescendantSemantics()
                if (r6 == 0) goto L3e
                mee r6 = new mee
                r6.<init>()
                r2.a = r6
                r6.setClearingSemantics(r7)
            L3e:
                boolean r6 = r4.getShouldMergeDescendantSemantics()
                if (r6 == 0) goto L4b
                T r6 = r2.a
                mee r6 = (defpackage.mee) r6
                r6.setMergingSemanticsOfDescendants(r7)
            L4b:
                T r6 = r2.a
                mee r6 = (defpackage.mee) r6
                r4.applySemantics(r6)
                goto L92
            L53:
                int r6 = r4.getKindSet$ui_release()
                r6 = r6 & r1
                if (r6 == 0) goto L92
                boolean r6 = r4 instanceof defpackage.ex3
                if (r6 == 0) goto L92
                r6 = r4
                ex3 r6 = (defpackage.ex3) r6
                androidx.compose.ui.e$d r6 = r6.getDelegate$ui_release()
                r8 = 0
                r9 = r8
            L67:
                if (r6 == 0) goto L8f
                int r10 = r6.getKindSet$ui_release()
                r10 = r10 & r1
                if (r10 == 0) goto L8a
                int r9 = r9 + 1
                if (r9 != r7) goto L76
                r4 = r6
                goto L8a
            L76:
                if (r5 != 0) goto L81
                pqa r5 = new pqa
                r10 = 16
                androidx.compose.ui.e$d[] r10 = new androidx.compose.ui.e.d[r10]
                r5.<init>(r10, r8)
            L81:
                if (r4 == 0) goto L87
                r5.add(r4)
                r4 = r3
            L87:
                r5.add(r6)
            L8a:
                androidx.compose.ui.e$d r6 = r6.getChild$ui_release()
                goto L67
            L8f:
                if (r9 != r7) goto L92
                goto L25
            L92:
                androidx.compose.ui.e$d r4 = defpackage.xw3.access$pop(r5)
                goto L25
            L97:
                androidx.compose.ui.e$d r0 = r0.getParent$ui_release()
                goto L19
            L9d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: qj8.j.invoke2():void");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qj8() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ZComparator$lambda$42(qj8 qj8Var, qj8 qj8Var2) {
        return qj8Var.getZIndex() == qj8Var2.getZIndex() ? t08.compare(qj8Var.getPlaceOrder$ui_release(), qj8Var2.getPlaceOrder$ui_release()) : Float.compare(qj8Var.getZIndex(), qj8Var2.getZIndex());
    }

    private final void applyModifier(androidx.compose.ui.e eVar) {
        this.u1 = eVar;
        this.p1.updateFrom$ui_release(eVar);
        this.q1.updateParentData();
        if (this.e == null && this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(512))) {
            setLookaheadRoot(this);
        }
    }

    public static /* synthetic */ String b(qj8 qj8Var, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 0;
        }
        return qj8Var.debugTreeToString(i2);
    }

    private final void clearSubtreePlacementIntrinsicsUsage() {
        this.n1 = this.m1;
        this.m1 = g.NotUsed;
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                qj8 qj8Var = content[i2];
                if (qj8Var.m1 == g.InLayoutBlock) {
                    qj8Var.clearSubtreePlacementIntrinsicsUsage();
                }
                i2++;
            } while (i2 < size);
        }
    }

    private final String debugTreeToString(int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(ou6.a.d);
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i4 = 0;
            do {
                sb.append(content[i4].debugTreeToString(i2 + 1));
                i4++;
            } while (i4 < size);
        }
        String string = sb.toString();
        if (i2 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @qz3(message = "Temporary API to support ConstraintLayout prototyping.")
    public static /* synthetic */ void getCanMultiMeasure$ui_release$annotations() {
    }

    @o55
    public static /* synthetic */ void getCompositeKeyHash$annotations() {
    }

    private final nxa getInnerLayerCoordinator() {
        if (this.t1) {
            nxa innerCoordinator$ui_release = getInnerCoordinator$ui_release();
            nxa wrappedBy$ui_release = getOuterCoordinator$ui_release().getWrappedBy$ui_release();
            this.s1 = null;
            while (!t08.areEqual(innerCoordinator$ui_release, wrappedBy$ui_release)) {
                if ((innerCoordinator$ui_release != null ? innerCoordinator$ui_release.getLayer() : null) != null) {
                    this.s1 = innerCoordinator$ui_release;
                    break;
                }
                innerCoordinator$ui_release = innerCoordinator$ui_release != null ? innerCoordinator$ui_release.getWrappedBy$ui_release() : null;
            }
        }
        nxa nxaVar = this.s1;
        if (nxaVar == null || nxaVar.getLayer() != null) {
            return nxaVar;
        }
        op7.throwIllegalStateExceptionForNullCheck("layer was not set");
        throw new bg8();
    }

    private final x08 getOrCreateIntrinsicsPolicy() {
        x08 x08Var = this.h1;
        if (x08Var != null) {
            return x08Var;
        }
        x08 x08Var2 = new x08(this, getMeasurePolicy());
        this.h1 = x08Var2;
        return x08Var2;
    }

    private final float getZIndex() {
        return getMeasurePassDelegate$ui_release().getZIndex$ui_release();
    }

    @o1d
    public static /* synthetic */ void getZSortedChildren$annotations() {
    }

    /* JADX INFO: renamed from: hitTest-M_7yMNQ$ui_release$default, reason: not valid java name */
    public static /* synthetic */ void m3980hitTestM_7yMNQ$ui_release$default(qj8 qj8Var, long j2, r77 r77Var, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i2 & 8) != 0) {
            z2 = true;
        }
        qj8Var.m3984hitTestM_7yMNQ$ui_release(j2, r77Var, z3, z2);
    }

    private final void invalidateFocusOnAttach() {
        if (this.p1.has$ui_release(qxa.m4014constructorimpl(1024) | qxa.m4014constructorimpl(2048) | qxa.m4014constructorimpl(4096))) {
            for (androidx.compose.ui.e.d head$ui_release = this.p1.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                if (((qxa.m4014constructorimpl(1024) & head$ui_release.getKindSet$ui_release()) != 0) | ((qxa.m4014constructorimpl(2048) & head$ui_release.getKindSet$ui_release()) != 0) | ((qxa.m4014constructorimpl(4096) & head$ui_release.getKindSet$ui_release()) != 0)) {
                    rxa.autoInvalidateInsertedNode(head$ui_release);
                }
            }
        }
    }

    public static /* synthetic */ void invalidateSubtree$default(qj8 qj8Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        qj8Var.invalidateSubtree(z);
    }

    private final void invalidateUnfoldedVirtualChildren() {
        qj8 qj8Var;
        if (this.f > 0) {
            this.F = true;
        }
        if (!this.a || (qj8Var = this.H) == null) {
            return;
        }
        qj8Var.invalidateUnfoldedVirtualChildren();
    }

    /* JADX INFO: renamed from: lookaheadRemeasure-_Sx5XlM$ui_release$default, reason: not valid java name */
    public static /* synthetic */ boolean m3982lookaheadRemeasure_Sx5XlM$ui_release$default(qj8 qj8Var, ku2 ku2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ku2Var = qj8Var.q1.m4901getLastLookaheadConstraintsDWUhwKw();
        }
        return qj8Var.m3986lookaheadRemeasure_Sx5XlM$ui_release(ku2Var);
    }

    private final void onChildRemoved(qj8 qj8Var) {
        if (qj8Var.q1.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            vj8 vj8Var = this.q1;
            vj8Var.setChildrenAccessingCoordinatesDuringPlacement(vj8Var.getChildrenAccessingCoordinatesDuringPlacement() - 1);
        }
        if (this.L != null) {
            qj8Var.detach$ui_release();
        }
        qj8Var.H = null;
        qj8Var.getOuterCoordinator$ui_release().setWrappedBy$ui_release(null);
        if (qj8Var.a) {
            this.f--;
            pqa<qj8> vector = qj8Var.m.getVector();
            int size = vector.getSize();
            if (size > 0) {
                qj8[] content = vector.getContent();
                int i2 = 0;
                do {
                    content[i2].getOuterCoordinator$ui_release().setWrappedBy$ui_release(null);
                    i2++;
                } while (i2 < size);
            }
        }
        invalidateUnfoldedVirtualChildren();
        onZSortedChildrenInvalidated$ui_release();
    }

    private final void onDensityOrLayoutDirectionChanged() {
        invalidateMeasurements$ui_release();
        qj8 parent$ui_release = getParent$ui_release();
        if (parent$ui_release != null) {
            parent$ui_release.invalidateLayer$ui_release();
        }
        invalidateLayers$ui_release();
    }

    private final void recreateUnfoldedChildrenIfDirty() {
        if (this.F) {
            int i2 = 0;
            this.F = false;
            pqa<qj8> pqaVar = this.C;
            if (pqaVar == null) {
                pqaVar = new pqa<>(new qj8[16], 0);
                this.C = pqaVar;
            }
            pqaVar.clear();
            pqa<qj8> vector = this.m.getVector();
            int size = vector.getSize();
            if (size > 0) {
                qj8[] content = vector.getContent();
                do {
                    qj8 qj8Var = content[i2];
                    if (qj8Var.a) {
                        pqaVar.addAll(pqaVar.getSize(), qj8Var.get_children$ui_release());
                    } else {
                        pqaVar.add(qj8Var);
                    }
                    i2++;
                } while (i2 < size);
            }
            this.q1.markChildrenDirty();
        }
    }

    /* JADX INFO: renamed from: remeasure-_Sx5XlM$ui_release$default, reason: not valid java name */
    public static /* synthetic */ boolean m3983remeasure_Sx5XlM$ui_release$default(qj8 qj8Var, ku2 ku2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            ku2Var = qj8Var.q1.m4900getLastConstraintsDWUhwKw();
        }
        return qj8Var.m3987remeasure_Sx5XlM$ui_release(ku2Var);
    }

    public static /* synthetic */ void requestLookaheadRelayout$ui_release$default(qj8 qj8Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        qj8Var.requestLookaheadRelayout$ui_release(z);
    }

    public static /* synthetic */ void requestLookaheadRemeasure$ui_release$default(qj8 qj8Var, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        qj8Var.requestLookaheadRemeasure$ui_release(z, z2, z3);
    }

    public static /* synthetic */ void requestRelayout$ui_release$default(qj8 qj8Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        qj8Var.requestRelayout$ui_release(z);
    }

    public static /* synthetic */ void requestRemeasure$ui_release$default(qj8 qj8Var, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        qj8Var.requestRemeasure$ui_release(z, z2, z3);
    }

    private final void resetModifierState() {
        this.p1.resetState$ui_release();
    }

    private final void setLookaheadRoot(qj8 qj8Var) {
        if (t08.areEqual(qj8Var, this.e)) {
            return;
        }
        this.e = qj8Var;
        if (qj8Var != null) {
            this.q1.ensureLookaheadDelegateCreated$ui_release();
            nxa wrapped$ui_release = getInnerCoordinator$ui_release().getWrapped$ui_release();
            for (nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
                outerCoordinator$ui_release.ensureLookaheadDelegateCreated();
            }
        }
        invalidateMeasurements$ui_release();
    }

    private final boolean shouldInvalidateParentLayer() {
        if (this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(4)) && !this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(2))) {
            return true;
        }
        for (androidx.compose.ui.e.d head$ui_release = this.p1.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
            if ((qxa.m4014constructorimpl(2) & head$ui_release.getKindSet$ui_release()) != 0 && xw3.m5280requireCoordinator64DMado(head$ui_release, qxa.m4014constructorimpl(2)).getLayer() != null) {
                return false;
            }
            if ((qxa.m4014constructorimpl(4) & head$ui_release.getKindSet$ui_release()) != 0) {
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final void attach$ui_release(@dza gtb gtbVar) {
        boolean z;
        qj8 qj8Var;
        int i2 = 0;
        if (!(this.L == null)) {
            op7.throwIllegalStateException("Cannot attach " + this + " as it already is attached.  Tree: " + b(this, 0, 1, null));
        }
        qj8 qj8Var2 = this.H;
        if (qj8Var2 == null) {
            z = true;
        } else if (t08.areEqual(qj8Var2 != null ? qj8Var2.L : null, gtbVar)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append("Attaching to a different owner(");
            sb.append(gtbVar);
            sb.append(") than the parent's owner(");
            qj8 parent$ui_release = getParent$ui_release();
            sb.append(parent$ui_release != null ? parent$ui_release.L : null);
            sb.append("). This tree: ");
            sb.append(b(this, 0, 1, null));
            sb.append(" Parent tree: ");
            qj8 qj8Var3 = this.H;
            sb.append(qj8Var3 != null ? b(qj8Var3, 0, 1, null) : null);
            op7.throwIllegalStateException(sb.toString());
        }
        qj8 parent$ui_release2 = getParent$ui_release();
        if (parent$ui_release2 == null) {
            getMeasurePassDelegate$ui_release().setPlaced$ui_release(true);
            vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
            if (lookaheadPassDelegate$ui_release != null) {
                lookaheadPassDelegate$ui_release.setPlaced(true);
            }
        }
        getOuterCoordinator$ui_release().setWrappedBy$ui_release(parent$ui_release2 != null ? parent$ui_release2.getInnerCoordinator$ui_release() : null);
        this.L = gtbVar;
        this.N = (parent$ui_release2 != null ? parent$ui_release2.N : -1) + 1;
        androidx.compose.ui.e eVar = this.v1;
        if (eVar != null) {
            applyModifier(eVar);
        }
        this.v1 = null;
        if (this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8))) {
            invalidateSemantics$ui_release();
        }
        gtbVar.onAttach(this);
        if (this.d) {
            setLookaheadRoot(this);
        } else {
            qj8 qj8Var4 = this.H;
            if (qj8Var4 == null || (qj8Var = qj8Var4.e) == null) {
                qj8Var = this.e;
            }
            setLookaheadRoot(qj8Var);
            if (this.e == null && this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(512))) {
                setLookaheadRoot(this);
            }
        }
        if (!isDeactivated()) {
            this.p1.markAsAttached();
        }
        pqa<qj8> vector = this.m.getVector();
        int size = vector.getSize();
        if (size > 0) {
            qj8[] content = vector.getContent();
            do {
                content[i2].attach$ui_release(gtbVar);
                i2++;
            } while (i2 < size);
        }
        if (!isDeactivated()) {
            this.p1.runAttachLifecycle();
        }
        invalidateMeasurements$ui_release();
        if (parent$ui_release2 != null) {
            parent$ui_release2.invalidateMeasurements$ui_release();
        }
        nxa wrapped$ui_release = getInnerCoordinator$ui_release().getWrapped$ui_release();
        for (nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
            outerCoordinator$ui_release.onLayoutNodeAttach();
        }
        gm6<? super gtb, u1h> gm6Var = this.w1;
        if (gm6Var != null) {
            gm6Var.invoke(gtbVar);
        }
        this.q1.updateParentData();
        if (isDeactivated()) {
            return;
        }
        invalidateFocusOnAttach();
    }

    public final void clearSubtreeIntrinsicsUsage$ui_release() {
        this.n1 = this.m1;
        this.m1 = g.NotUsed;
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                qj8 qj8Var = content[i2];
                if (qj8Var.m1 != g.NotUsed) {
                    qj8Var.clearSubtreeIntrinsicsUsage$ui_release();
                }
                i2++;
            } while (i2 < size);
        }
    }

    public final void detach$ui_release() {
        gtb gtbVar = this.L;
        if (gtbVar == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot detach node that is already detached!  Tree: ");
            qj8 parent$ui_release = getParent$ui_release();
            sb.append(parent$ui_release != null ? b(parent$ui_release, 0, 1, null) : null);
            op7.throwIllegalStateExceptionForNullCheck(sb.toString());
            throw new bg8();
        }
        qj8 parent$ui_release2 = getParent$ui_release();
        if (parent$ui_release2 != null) {
            parent$ui_release2.invalidateLayer$ui_release();
            parent$ui_release2.invalidateMeasurements$ui_release();
            vj8.b measurePassDelegate$ui_release = getMeasurePassDelegate$ui_release();
            g gVar = g.NotUsed;
            measurePassDelegate$ui_release.setMeasuredByParent$ui_release(gVar);
            vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
            if (lookaheadPassDelegate$ui_release != null) {
                lookaheadPassDelegate$ui_release.setMeasuredByParent$ui_release(gVar);
            }
        }
        this.q1.resetAlignmentLines();
        gm6<? super gtb, u1h> gm6Var = this.x1;
        if (gm6Var != null) {
            gm6Var.invoke(gtbVar);
        }
        if (this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8))) {
            invalidateSemantics$ui_release();
        }
        this.p1.runDetachLifecycle$ui_release();
        this.Q = true;
        pqa<qj8> vector = this.m.getVector();
        int size = vector.getSize();
        if (size > 0) {
            qj8[] content = vector.getContent();
            int i2 = 0;
            do {
                content[i2].detach$ui_release();
                i2++;
            } while (i2 < size);
        }
        this.Q = false;
        this.p1.markAsDetached$ui_release();
        gtbVar.onDetach(this);
        this.L = null;
        setLookaheadRoot(null);
        this.N = 0;
        getMeasurePassDelegate$ui_release().onNodeDetached();
        vj8.a lookaheadPassDelegate$ui_release2 = getLookaheadPassDelegate$ui_release();
        if (lookaheadPassDelegate$ui_release2 != null) {
            lookaheadPassDelegate$ui_release2.onNodeDetached();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void dispatchOnPositionedCallbacks$ui_release() {
        if (getLayoutState$ui_release() != e.Idle || getLayoutPending$ui_release() || getMeasurePending$ui_release() || isDeactivated() || !isPlaced()) {
            return;
        }
        lxa lxaVar = this.p1;
        int iM4014constructorimpl = qxa.m4014constructorimpl(256);
        if ((lxaVar.getAggregateChildKindSet() & iM4014constructorimpl) != 0) {
            for (androidx.compose.ui.e.d head$ui_release = lxaVar.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                if ((head$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                    androidx.compose.ui.e.d dVarPop = head$ui_release;
                    pqa pqaVar = null;
                    while (dVarPop != 0) {
                        if (dVarPop instanceof cv6) {
                            cv6 cv6Var = (cv6) dVarPop;
                            cv6Var.onGloballyPositioned(xw3.m5280requireCoordinator64DMado(cv6Var, qxa.m4014constructorimpl(256)));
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
                if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                    return;
                }
            }
        }
    }

    public final void draw$ui_release(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        getOuterCoordinator$ui_release().draw(cp1Var, gx6Var);
    }

    public final void forEachChild(@dza gm6<? super qj8, u1h> gm6Var) {
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                gm6Var.invoke(content[i2]);
                i2++;
            } while (i2 < size);
        }
    }

    public final void forEachChildIndexed(@dza wm6<? super Integer, ? super qj8, u1h> wm6Var) {
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                wm6Var.invoke(Integer.valueOf(i2), content[i2]);
                i2++;
            } while (i2 < size);
        }
    }

    public final void forEachCoordinator$ui_release(@dza gm6<? super kj8, u1h> gm6Var) {
        nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release();
        nxa innerCoordinator$ui_release = getInnerCoordinator$ui_release();
        while (outerCoordinator$ui_release != innerCoordinator$ui_release) {
            t08.checkNotNull(outerCoordinator$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            kj8 kj8Var = (kj8) outerCoordinator$ui_release;
            gm6Var.invoke(kj8Var);
            outerCoordinator$ui_release = kj8Var.getWrapped$ui_release();
        }
    }

    public final void forEachCoordinatorIncludingInner$ui_release(@dza gm6<? super nxa, u1h> gm6Var) {
        nxa wrapped$ui_release = getInnerCoordinator$ui_release().getWrapped$ui_release();
        for (nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
            gm6Var.invoke(outerCoordinator$ui_release);
        }
    }

    @Override // defpackage.zfd
    public void forceRemeasure() {
        if (this.e != null) {
            requestLookaheadRemeasure$ui_release$default(this, false, false, false, 5, null);
        } else {
            requestRemeasure$ui_release$default(this, false, false, false, 5, null);
        }
        ku2 ku2VarM4900getLastConstraintsDWUhwKw = this.q1.m4900getLastConstraintsDWUhwKw();
        if (ku2VarM4900getLastConstraintsDWUhwKw != null) {
            gtb gtbVar = this.L;
            if (gtbVar != null) {
                gtbVar.mo717measureAndLayout0kLqBqw(this, ku2VarM4900getLastConstraintsDWUhwKw.m2968unboximpl());
                return;
            }
            return;
        }
        gtb gtbVar2 = this.L;
        if (gtbVar2 != null) {
            gtb.measureAndLayout$default(gtbVar2, false, 1, null);
        }
    }

    public final boolean getAlignmentLinesRequired$ui_release() {
        tm alignmentLines;
        vj8 vj8Var = this.q1;
        if (vj8Var.getAlignmentLinesOwner$ui_release().getAlignmentLines().getRequired$ui_release()) {
            return true;
        }
        um lookaheadAlignmentLinesOwner$ui_release = vj8Var.getLookaheadAlignmentLinesOwner$ui_release();
        return (lookaheadAlignmentLinesOwner$ui_release == null || (alignmentLines = lookaheadAlignmentLinesOwner$ui_release.getAlignmentLines()) == null || !alignmentLines.getRequired$ui_release()) ? false : true;
    }

    public final boolean getApplyingModifierOnAttach$ui_release() {
        return this.v1 != null;
    }

    public final boolean getCanMultiMeasure$ui_release() {
        return this.o1;
    }

    @dza
    public final List<fy9> getChildLookaheadMeasurables$ui_release() {
        vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
        t08.checkNotNull(lookaheadPassDelegate$ui_release);
        return lookaheadPassDelegate$ui_release.getChildDelegates$ui_release();
    }

    @dza
    public final List<fy9> getChildMeasurables$ui_release() {
        return getMeasurePassDelegate$ui_release().getChildDelegates$ui_release();
    }

    @dza
    public final List<qj8> getChildren$ui_release() {
        return get_children$ui_release().asMutableList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, mee] */
    @k1b
    public final mee getCollapsedSemantics$ui_release() {
        Trace.beginSection("collapseSemantics");
        try {
            if (this.p1.m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)) && this.X == null) {
                gdd.h hVar = new gdd.h();
                hVar.a = new mee();
                uj8.requireOwner(this).getSnapshotObserver().observeSemanticsReads$ui_release(this, new j(hVar));
                T t = hVar.a;
                this.X = (mee) t;
                return (mee) t;
            }
            return this.X;
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.hm2
    @o55
    public int getCompositeKeyHash() {
        return this.c;
    }

    @Override // defpackage.hm2
    @dza
    public wn2 getCompositionLocalMap() {
        return this.l1;
    }

    @Override // defpackage.cj8
    @dza
    public ri8 getCoordinates() {
        return getInnerCoordinator$ui_release();
    }

    @Override // defpackage.cj8, defpackage.hm2
    @dza
    public cz3 getDensity() {
        return this.i1;
    }

    public final int getDepth$ui_release() {
        return this.N;
    }

    @dza
    public final List<qj8> getFoldedChildren$ui_release() {
        return this.m.asList();
    }

    public final boolean getHasFixedInnerContentConstraints$ui_release() {
        long jM3509getLastMeasurementConstraintsmsEJaDk$ui_release = getInnerCoordinator$ui_release().m3509getLastMeasurementConstraintsmsEJaDk$ui_release();
        return ku2.m2960getHasFixedWidthimpl(jM3509getLastMeasurementConstraintsmsEJaDk$ui_release) && ku2.m2959getHasFixedHeightimpl(jM3509getLastMeasurementConstraintsmsEJaDk$ui_release);
    }

    @Override // defpackage.cj8
    public int getHeight() {
        return this.q1.getHeight$ui_release();
    }

    @dza
    public final nxa getInnerCoordinator$ui_release() {
        return this.p1.getInnerCoordinator$ui_release();
    }

    public final boolean getInnerLayerCoordinatorIsDirty$ui_release() {
        return this.t1;
    }

    @Override // defpackage.qz7
    @k1b
    @px7
    public View getInteropView() {
        AndroidViewHolder androidViewHolder = this.M;
        if (androidViewHolder != null) {
            return androidViewHolder.getInteropView();
        }
        return null;
    }

    @k1b
    public final AndroidViewHolder getInteropViewFactoryHolder$ui_release() {
        return this.M;
    }

    @dza
    public final g getIntrinsicsUsageByParent$ui_release() {
        return this.m1;
    }

    @dza
    public final vj8 getLayoutDelegate$ui_release() {
        return this.q1;
    }

    @Override // defpackage.cj8, defpackage.hm2
    @dza
    public ti8 getLayoutDirection() {
        return this.j1;
    }

    public final boolean getLayoutPending$ui_release() {
        return this.q1.getLayoutPending$ui_release();
    }

    @dza
    public final e getLayoutState$ui_release() {
        return this.q1.getLayoutState$ui_release();
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
        return this.q1.getLookaheadLayoutPending$ui_release();
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
        return this.q1.getLookaheadMeasurePending$ui_release();
    }

    @k1b
    public final vj8.a getLookaheadPassDelegate$ui_release() {
        return this.q1.getLookaheadPassDelegate$ui_release();
    }

    @k1b
    public final qj8 getLookaheadRoot$ui_release() {
        return this.e;
    }

    @dza
    public final sj8 getMDrawScope$ui_release() {
        return uj8.requireOwner(this).getSharedDrawScope();
    }

    @dza
    public final vj8.b getMeasurePassDelegate$ui_release() {
        return this.q1.getMeasurePassDelegate$ui_release();
    }

    public final boolean getMeasurePending$ui_release() {
        return this.q1.getMeasurePending$ui_release();
    }

    @Override // defpackage.hm2
    @dza
    public iy9 getMeasurePolicy() {
        return this.g1;
    }

    @dza
    public final g getMeasuredByParent$ui_release() {
        return getMeasurePassDelegate$ui_release().getMeasuredByParent$ui_release();
    }

    @dza
    public final g getMeasuredByParentInLookahead$ui_release() {
        g measuredByParent$ui_release;
        vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
        return (lookaheadPassDelegate$ui_release == null || (measuredByParent$ui_release = lookaheadPassDelegate$ui_release.getMeasuredByParent$ui_release()) == null) ? g.NotUsed : measuredByParent$ui_release;
    }

    @Override // defpackage.hm2
    @dza
    public androidx.compose.ui.e getModifier() {
        return this.u1;
    }

    @Override // defpackage.cj8
    @dza
    public List<rga> getModifierInfo() {
        return this.p1.getModifierInfo();
    }

    public final boolean getNeedsOnPositionedDispatch$ui_release() {
        return this.y1;
    }

    @dza
    public final lxa getNodes$ui_release() {
        return this.p1;
    }

    @k1b
    public final gm6<gtb, u1h> getOnAttach$ui_release() {
        return this.w1;
    }

    @k1b
    public final gm6<gtb, u1h> getOnDetach$ui_release() {
        return this.x1;
    }

    @dza
    public final nxa getOuterCoordinator$ui_release() {
        return this.p1.getOuterCoordinator$ui_release();
    }

    @k1b
    public final gtb getOwner$ui_release() {
        return this.L;
    }

    @k1b
    public final qj8 getParent$ui_release() {
        qj8 qj8Var = this.H;
        while (qj8Var != null && qj8Var.a) {
            qj8Var = qj8Var.H;
        }
        return qj8Var;
    }

    @Override // defpackage.cj8
    @k1b
    public cj8 getParentInfo() {
        return getParent$ui_release();
    }

    public final int getPlaceOrder$ui_release() {
        return getMeasurePassDelegate$ui_release().getPlaceOrder$ui_release();
    }

    @Override // defpackage.cj8
    public int getSemanticsId() {
        return this.b;
    }

    @k1b
    public final androidx.compose.ui.layout.i getSubcompositionsState$ui_release() {
        return this.r1;
    }

    @Override // defpackage.cj8, defpackage.hm2
    @dza
    public bgh getViewConfiguration() {
        return this.k1;
    }

    @Override // defpackage.cj8
    public int getWidth() {
        return this.q1.getWidth$ui_release();
    }

    @dza
    public final pqa<qj8> getZSortedChildren() {
        if (this.Z) {
            this.Y.clear();
            pqa<qj8> pqaVar = this.Y;
            pqaVar.addAll(pqaVar.getSize(), get_children$ui_release());
            this.Y.sortWith(G1);
            this.Z = false;
        }
        return this.Y;
    }

    @dza
    public final pqa<qj8> get_children$ui_release() {
        updateChildrenIfDirty$ui_release();
        if (this.f == 0) {
            return this.m.getVector();
        }
        pqa<qj8> pqaVar = this.C;
        t08.checkNotNull(pqaVar);
        return pqaVar;
    }

    /* JADX INFO: renamed from: hitTest-M_7yMNQ$ui_release, reason: not valid java name */
    public final void m3984hitTestM_7yMNQ$ui_release(long j2, @dza r77 r77Var, boolean z, boolean z2) {
        getOuterCoordinator$ui_release().m3512hitTestYqVAtuI(nxa.C1.getPointerInputSource(), nxa.m3498fromParentPosition8S9VItk$default(getOuterCoordinator$ui_release(), j2, false, 2, null), r77Var, z, z2);
    }

    /* JADX INFO: renamed from: hitTestSemantics-M_7yMNQ$ui_release, reason: not valid java name */
    public final void m3985hitTestSemanticsM_7yMNQ$ui_release(long j2, @dza r77 r77Var, boolean z, boolean z2) {
        getOuterCoordinator$ui_release().m3512hitTestYqVAtuI(nxa.C1.getSemanticsSource(), nxa.m3498fromParentPosition8S9VItk$default(getOuterCoordinator$ui_release(), j2, false, 2, null), r77Var, true, z2);
    }

    public final void ignoreRemeasureRequests$ui_release(@dza dm6<u1h> dm6Var) {
        this.Q = true;
        dm6Var.invoke();
        this.Q = false;
    }

    public final void insertAt$ui_release(int i2, @dza qj8 qj8Var) {
        if (!(qj8Var.H == null)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot insert ");
            sb.append(qj8Var);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(b(this, 0, 1, null));
            sb.append(" Other tree: ");
            qj8 qj8Var2 = qj8Var.H;
            sb.append(qj8Var2 != null ? b(qj8Var2, 0, 1, null) : null);
            op7.throwIllegalStateException(sb.toString());
        }
        if (!(qj8Var.L == null)) {
            op7.throwIllegalStateException("Cannot insert " + qj8Var + " because it already has an owner. This tree: " + b(this, 0, 1, null) + " Other tree: " + b(qj8Var, 0, 1, null));
        }
        qj8Var.H = this;
        this.m.add(i2, qj8Var);
        onZSortedChildrenInvalidated$ui_release();
        if (qj8Var.a) {
            this.f++;
        }
        invalidateUnfoldedVirtualChildren();
        gtb gtbVar = this.L;
        if (gtbVar != null) {
            qj8Var.attach$ui_release(gtbVar);
        }
        if (qj8Var.q1.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            vj8 vj8Var = this.q1;
            vj8Var.setChildrenAccessingCoordinatesDuringPlacement(vj8Var.getChildrenAccessingCoordinatesDuringPlacement() + 1);
        }
    }

    public final void invalidateLayer$ui_release() {
        nxa innerLayerCoordinator = getInnerLayerCoordinator();
        if (innerLayerCoordinator != null) {
            innerLayerCoordinator.invalidateLayer();
            return;
        }
        qj8 parent$ui_release = getParent$ui_release();
        if (parent$ui_release != null) {
            parent$ui_release.invalidateLayer$ui_release();
        }
    }

    public final void invalidateLayers$ui_release() {
        nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release();
        nxa innerCoordinator$ui_release = getInnerCoordinator$ui_release();
        while (outerCoordinator$ui_release != innerCoordinator$ui_release) {
            t08.checkNotNull(outerCoordinator$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            kj8 kj8Var = (kj8) outerCoordinator$ui_release;
            ftb layer = kj8Var.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            outerCoordinator$ui_release = kj8Var.getWrapped$ui_release();
        }
        ftb layer2 = getInnerCoordinator$ui_release().getLayer();
        if (layer2 != null) {
            layer2.invalidate();
        }
    }

    public final void invalidateMeasurements$ui_release() {
        if (this.e != null) {
            requestLookaheadRemeasure$ui_release$default(this, false, false, false, 7, null);
        } else {
            requestRemeasure$ui_release$default(this, false, false, false, 7, null);
        }
    }

    public final void invalidateOnPositioned$ui_release() {
        if (getLayoutPending$ui_release() || getMeasurePending$ui_release() || this.y1) {
            return;
        }
        uj8.requireOwner(this).requestOnPositionedCallback(this);
    }

    public final void invalidateParentData$ui_release() {
        this.q1.invalidateParentData();
    }

    public final void invalidateSemantics$ui_release() {
        this.X = null;
        uj8.requireOwner(this).onSemanticsChange();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    public final void invalidateSubtree(boolean r11) {
        /*
            r10 = this;
            if (r11 == 0) goto Lb
            qj8 r11 = r10.getParent$ui_release()
            if (r11 == 0) goto Lb
            r11.invalidateLayer$ui_release()
        Lb:
            r10.invalidateSemantics$ui_release()
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r10
            requestRemeasure$ui_release$default(r0, r1, r2, r3, r4, r5)
            lxa r11 = r10.p1
            r0 = 2
            int r1 = defpackage.qxa.m4014constructorimpl(r0)
            int r2 = defpackage.lxa.access$getAggregateChildKindSet(r11)
            r2 = r2 & r1
            r3 = 1
            r4 = 0
            if (r2 == 0) goto La0
            androidx.compose.ui.e$d r11 = r11.getHead$ui_release()
        L2b:
            if (r11 == 0) goto La0
            int r2 = r11.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L94
            r2 = 0
            r5 = r11
            r6 = r2
        L37:
            if (r5 == 0) goto L94
            boolean r7 = r5 instanceof defpackage.jj8
            if (r7 == 0) goto L51
            jj8 r5 = (defpackage.jj8) r5
            int r7 = defpackage.qxa.m4014constructorimpl(r0)
            nxa r5 = defpackage.xw3.m5280requireCoordinator64DMado(r5, r7)
            ftb r5 = r5.getLayer()
            if (r5 == 0) goto L8f
            r5.invalidate()
            goto L8f
        L51:
            int r7 = r5.getKindSet$ui_release()
            r7 = r7 & r1
            if (r7 == 0) goto L8f
            boolean r7 = r5 instanceof defpackage.ex3
            if (r7 == 0) goto L8f
            r7 = r5
            ex3 r7 = (defpackage.ex3) r7
            androidx.compose.ui.e$d r7 = r7.getDelegate$ui_release()
            r8 = r4
        L64:
            if (r7 == 0) goto L8c
            int r9 = r7.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L87
            int r8 = r8 + 1
            if (r8 != r3) goto L73
            r5 = r7
            goto L87
        L73:
            if (r6 != 0) goto L7e
            pqa r6 = new pqa
            r9 = 16
            androidx.compose.ui.e$d[] r9 = new androidx.compose.ui.e.d[r9]
            r6.<init>(r9, r4)
        L7e:
            if (r5 == 0) goto L84
            r6.add(r5)
            r5 = r2
        L84:
            r6.add(r7)
        L87:
            androidx.compose.ui.e$d r7 = r7.getChild$ui_release()
            goto L64
        L8c:
            if (r8 != r3) goto L8f
            goto L37
        L8f:
            androidx.compose.ui.e$d r5 = defpackage.xw3.access$pop(r6)
            goto L37
        L94:
            int r2 = r11.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto La0
            androidx.compose.ui.e$d r11 = r11.getChild$ui_release()
            goto L2b
        La0:
            pqa r11 = r10.get_children$ui_release()
            int r0 = r11.getSize()
            if (r0 <= 0) goto Lb9
            java.lang.Object[] r11 = r11.getContent()
            r1 = r4
        Laf:
            r2 = r11[r1]
            qj8 r2 = (defpackage.qj8) r2
            r2.invalidateSubtree(r4)
            int r1 = r1 + r3
            if (r1 < r0) goto Laf
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj8.invalidateSubtree(boolean):void");
    }

    @Override // defpackage.cj8
    public boolean isAttached() {
        return this.L != null;
    }

    @Override // defpackage.cj8
    public boolean isDeactivated() {
        return this.z1;
    }

    @Override // defpackage.cj8
    public boolean isPlaced() {
        return getMeasurePassDelegate$ui_release().isPlaced();
    }

    public final boolean isPlacedByParent() {
        return getMeasurePassDelegate$ui_release().isPlacedByParent();
    }

    @k1b
    public final Boolean isPlacedInLookahead() {
        vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
        if (lookaheadPassDelegate$ui_release != null) {
            return Boolean.valueOf(lookaheadPassDelegate$ui_release.isPlaced());
        }
        return null;
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return isAttached();
    }

    public final boolean isVirtualLookaheadRoot$ui_release() {
        return this.d;
    }

    /* JADX INFO: renamed from: lookaheadRemeasure-_Sx5XlM$ui_release, reason: not valid java name */
    public final boolean m3986lookaheadRemeasure_Sx5XlM$ui_release(@k1b ku2 ku2Var) {
        if (ku2Var == null || this.e == null) {
            return false;
        }
        vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
        t08.checkNotNull(lookaheadPassDelegate$ui_release);
        return lookaheadPassDelegate$ui_release.m4905remeasureBRTryo0(ku2Var.m2968unboximpl());
    }

    public final void lookaheadReplace$ui_release() {
        if (this.m1 == g.NotUsed) {
            clearSubtreePlacementIntrinsicsUsage();
        }
        vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
        t08.checkNotNull(lookaheadPassDelegate$ui_release);
        lookaheadPassDelegate$ui_release.replace();
    }

    public final void markLayoutPending$ui_release() {
        this.q1.markLayoutPending$ui_release();
    }

    public final void markLookaheadLayoutPending$ui_release() {
        this.q1.markLookaheadLayoutPending$ui_release();
    }

    public final void markLookaheadMeasurePending$ui_release() {
        this.q1.markLookaheadMeasurePending$ui_release();
    }

    public final void markMeasurePending$ui_release() {
        this.q1.markMeasurePending$ui_release();
    }

    public final int maxIntrinsicHeight(int i2) {
        return getOrCreateIntrinsicsPolicy().maxIntrinsicHeight(i2);
    }

    public final int maxIntrinsicWidth(int i2) {
        return getOrCreateIntrinsicsPolicy().maxIntrinsicWidth(i2);
    }

    public final int maxLookaheadIntrinsicHeight(int i2) {
        return getOrCreateIntrinsicsPolicy().maxLookaheadIntrinsicHeight(i2);
    }

    public final int maxLookaheadIntrinsicWidth(int i2) {
        return getOrCreateIntrinsicsPolicy().maxLookaheadIntrinsicWidth(i2);
    }

    public final int minIntrinsicHeight(int i2) {
        return getOrCreateIntrinsicsPolicy().minIntrinsicHeight(i2);
    }

    public final int minIntrinsicWidth(int i2) {
        return getOrCreateIntrinsicsPolicy().minIntrinsicWidth(i2);
    }

    public final int minLookaheadIntrinsicHeight(int i2) {
        return getOrCreateIntrinsicsPolicy().minLookaheadIntrinsicHeight(i2);
    }

    public final int minLookaheadIntrinsicWidth(int i2) {
        return getOrCreateIntrinsicsPolicy().minLookaheadIntrinsicWidth(i2);
    }

    public final void move$ui_release(int i2, int i3, int i4) {
        if (i2 == i3) {
            return;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            this.m.add(i2 > i3 ? i3 + i5 : (i3 + i4) - 2, this.m.removeAt(i2 > i3 ? i2 + i5 : i2));
        }
        onZSortedChildrenInvalidated$ui_release();
        invalidateUnfoldedVirtualChildren();
        invalidateMeasurements$ui_release();
    }

    @Override // defpackage.zl2
    public void onDeactivate() {
        AndroidViewHolder androidViewHolder = this.M;
        if (androidViewHolder != null) {
            androidViewHolder.onDeactivate();
        }
        androidx.compose.ui.layout.i iVar = this.r1;
        if (iVar != null) {
            iVar.onDeactivate();
        }
        this.z1 = true;
        resetModifierState();
        if (isAttached()) {
            invalidateSemantics$ui_release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // gtb.b
    public void onLayoutComplete() {
        nxa innerCoordinator$ui_release = getInnerCoordinator$ui_release();
        int iM4014constructorimpl = qxa.m4014constructorimpl(128);
        boolean zM4249getIncludeSelfInTraversalH91voCI = rxa.m4249getIncludeSelfInTraversalH91voCI(iM4014constructorimpl);
        androidx.compose.ui.e.d tail = innerCoordinator$ui_release.getTail();
        if (!zM4249getIncludeSelfInTraversalH91voCI && (tail = tail.getParent$ui_release()) == null) {
            return;
        }
        for (androidx.compose.ui.e.d dVarHeadNode = innerCoordinator$ui_release.headNode(zM4249getIncludeSelfInTraversalH91voCI); dVarHeadNode != null && (dVarHeadNode.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0; dVarHeadNode = dVarHeadNode.getChild$ui_release()) {
            if ((dVarHeadNode.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                androidx.compose.ui.e.d dVarPop = dVarHeadNode;
                pqa pqaVar = null;
                while (dVarPop != 0) {
                    if (dVarPop instanceof ni8) {
                        ((ni8) dVarPop).onPlaced(getInnerCoordinator$ui_release());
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

    @Override // defpackage.zl2
    public void onRelease() {
        AndroidViewHolder androidViewHolder = this.M;
        if (androidViewHolder != null) {
            androidViewHolder.onRelease();
        }
        androidx.compose.ui.layout.i iVar = this.r1;
        if (iVar != null) {
            iVar.onRelease();
        }
        nxa wrapped$ui_release = getInnerCoordinator$ui_release().getWrapped$ui_release();
        for (nxa outerCoordinator$ui_release = getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
            outerCoordinator$ui_release.onRelease();
        }
    }

    @Override // defpackage.zl2
    public void onReuse() {
        if (!isAttached()) {
            op7.throwIllegalArgumentException("onReuse is only expected on attached node");
        }
        AndroidViewHolder androidViewHolder = this.M;
        if (androidViewHolder != null) {
            androidViewHolder.onReuse();
        }
        androidx.compose.ui.layout.i iVar = this.r1;
        if (iVar != null) {
            iVar.onReuse();
        }
        if (isDeactivated()) {
            this.z1 = false;
            invalidateSemantics$ui_release();
        } else {
            resetModifierState();
        }
        setSemanticsId(pee.generateSemanticsId());
        this.p1.markAsAttached();
        this.p1.runAttachLifecycle();
        rescheduleRemeasureOrRelayout$ui_release(this);
    }

    public final void onZSortedChildrenInvalidated$ui_release() {
        if (!this.a) {
            this.Z = true;
            return;
        }
        qj8 parent$ui_release = getParent$ui_release();
        if (parent$ui_release != null) {
            parent$ui_release.onZSortedChildrenInvalidated$ui_release();
        }
    }

    public final void place$ui_release(int i2, int i3) {
        t.a placementScope;
        nxa innerCoordinator$ui_release;
        if (this.m1 == g.NotUsed) {
            clearSubtreePlacementIntrinsicsUsage();
        }
        qj8 parent$ui_release = getParent$ui_release();
        if (parent$ui_release == null || (innerCoordinator$ui_release = parent$ui_release.getInnerCoordinator$ui_release()) == null || (placementScope = innerCoordinator$ui_release.getPlacementScope()) == null) {
            placementScope = uj8.requireOwner(this).getPlacementScope();
        }
        t.a.placeRelative$default(placementScope, getMeasurePassDelegate$ui_release(), i2, i3, 0.0f, 4, null);
    }

    /* JADX INFO: renamed from: remeasure-_Sx5XlM$ui_release, reason: not valid java name */
    public final boolean m3987remeasure_Sx5XlM$ui_release(@k1b ku2 ku2Var) {
        if (ku2Var == null) {
            return false;
        }
        if (this.m1 == g.NotUsed) {
            clearSubtreeIntrinsicsUsage$ui_release();
        }
        return getMeasurePassDelegate$ui_release().m4909remeasureBRTryo0(ku2Var.m2968unboximpl());
    }

    public final void removeAll$ui_release() {
        int size = this.m.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                this.m.clear();
                return;
            }
            onChildRemoved(this.m.get(size));
        }
    }

    public final void removeAt$ui_release(int i2, int i3) {
        if (!(i3 >= 0)) {
            op7.throwIllegalArgumentException("count (" + i3 + ") must be greater than 0");
        }
        int i4 = (i3 + i2) - 1;
        if (i2 > i4) {
            return;
        }
        while (true) {
            onChildRemoved(this.m.get(i4));
            this.m.removeAt(i4);
            if (i4 == i2) {
                return;
            } else {
                i4--;
            }
        }
    }

    public final void replace$ui_release() {
        if (this.m1 == g.NotUsed) {
            clearSubtreePlacementIntrinsicsUsage();
        }
        getMeasurePassDelegate$ui_release().replace();
    }

    public final void requestLookaheadRelayout$ui_release(boolean z) {
        gtb gtbVar;
        if (this.a || (gtbVar = this.L) == null) {
            return;
        }
        gtbVar.onRequestRelayout(this, true, z);
    }

    public final void requestLookaheadRemeasure$ui_release(boolean z, boolean z2, boolean z3) {
        if (!(this.e != null)) {
            op7.throwIllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        gtb gtbVar = this.L;
        if (gtbVar == null || this.Q || this.a) {
            return;
        }
        gtbVar.onRequestMeasure(this, true, z, z2);
        if (z3) {
            vj8.a lookaheadPassDelegate$ui_release = getLookaheadPassDelegate$ui_release();
            t08.checkNotNull(lookaheadPassDelegate$ui_release);
            lookaheadPassDelegate$ui_release.invalidateIntrinsicsParent(z);
        }
    }

    public final void requestRelayout$ui_release(boolean z) {
        gtb gtbVar;
        if (this.a || (gtbVar = this.L) == null) {
            return;
        }
        gtb.onRequestRelayout$default(gtbVar, this, false, z, 2, null);
    }

    public final void requestRemeasure$ui_release(boolean z, boolean z2, boolean z3) {
        gtb gtbVar;
        if (this.Q || this.a || (gtbVar = this.L) == null) {
            return;
        }
        gtb.onRequestMeasure$default(gtbVar, this, false, z, z2, 2, null);
        if (z3) {
            getMeasurePassDelegate$ui_release().invalidateIntrinsicsParent(z);
        }
    }

    public final void rescheduleRemeasureOrRelayout$ui_release(@dza qj8 qj8Var) {
        if (h.a[qj8Var.getLayoutState$ui_release().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + qj8Var.getLayoutState$ui_release());
        }
        if (qj8Var.getLookaheadMeasurePending$ui_release()) {
            requestLookaheadRemeasure$ui_release$default(qj8Var, true, false, false, 6, null);
            return;
        }
        if (qj8Var.getLookaheadLayoutPending$ui_release()) {
            qj8Var.requestLookaheadRelayout$ui_release(true);
        }
        if (qj8Var.getMeasurePending$ui_release()) {
            requestRemeasure$ui_release$default(qj8Var, true, false, false, 6, null);
        } else if (qj8Var.getLayoutPending$ui_release()) {
            qj8Var.requestRelayout$ui_release(true);
        }
    }

    public final void resetSubtreeIntrinsicsUsage$ui_release() {
        pqa<qj8> pqaVar = get_children$ui_release();
        int size = pqaVar.getSize();
        if (size > 0) {
            qj8[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                qj8 qj8Var = content[i2];
                g gVar = qj8Var.n1;
                qj8Var.m1 = gVar;
                if (gVar != g.NotUsed) {
                    qj8Var.resetSubtreeIntrinsicsUsage$ui_release();
                }
                i2++;
            } while (i2 < size);
        }
    }

    public final void setCanMultiMeasure$ui_release(boolean z) {
        this.o1 = z;
    }

    @Override // defpackage.hm2
    @o55
    public void setCompositeKeyHash(int i2) {
        this.c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "result" is null
        	at jadx.core.dex.visitors.PrepareForCodeGen.removeInstructions(PrepareForCodeGen.java:118)
        	at jadx.core.dex.visitors.PrepareForCodeGen.visit(PrepareForCodeGen.java:85)
        */
    @Override // defpackage.hm2
    public void setCompositionLocalMap(@defpackage.dza defpackage.wn2 r10) {
        /*
            r9 = this;
            r9.l1 = r10
            uzc r0 = defpackage.yn2.getLocalDensity()
            java.lang.Object r0 = r10.get(r0)
            cz3 r0 = (defpackage.cz3) r0
            r9.setDensity(r0)
            uzc r0 = defpackage.yn2.getLocalLayoutDirection()
            java.lang.Object r0 = r10.get(r0)
            ti8 r0 = (defpackage.ti8) r0
            r9.setLayoutDirection(r0)
            uzc r0 = defpackage.yn2.getLocalViewConfiguration()
            java.lang.Object r10 = r10.get(r0)
            bgh r10 = (defpackage.bgh) r10
            r9.setViewConfiguration(r10)
            lxa r10 = r9.p1
            r0 = 32768(0x8000, float:4.5918E-41)
            int r0 = defpackage.qxa.m4014constructorimpl(r0)
            int r1 = defpackage.lxa.access$getAggregateChildKindSet(r10)
            r1 = r1 & r0
            if (r1 == 0) goto Lb4
            androidx.compose.ui.e$d r10 = r10.getHead$ui_release()
        L3d:
            if (r10 == 0) goto Lb4
            int r1 = r10.getKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto La8
            r1 = 0
            r2 = r10
            r3 = r1
        L49:
            if (r2 == 0) goto La8
            boolean r4 = r2 instanceof defpackage.sn2
            r5 = 1
            if (r4 == 0) goto L64
            sn2 r2 = (defpackage.sn2) r2
            androidx.compose.ui.e$d r2 = r2.getNode()
            boolean r4 = r2.isAttached()
            if (r4 == 0) goto L60
            defpackage.rxa.autoInvalidateUpdatedNode(r2)
            goto La3
        L60:
            r2.setUpdatedNodeAwaitingAttachForInvalidation$ui_release(r5)
            goto La3
        L64:
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto La3
            boolean r4 = r2 instanceof defpackage.ex3
            if (r4 == 0) goto La3
            r4 = r2
            ex3 r4 = (defpackage.ex3) r4
            androidx.compose.ui.e$d r4 = r4.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L78:
            if (r4 == 0) goto La0
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L9b
            int r7 = r7 + 1
            if (r7 != r5) goto L87
            r2 = r4
            goto L9b
        L87:
            if (r3 != 0) goto L92
            pqa r3 = new pqa
            r8 = 16
            androidx.compose.ui.e$d[] r8 = new androidx.compose.ui.e.d[r8]
            r3.<init>(r8, r6)
        L92:
            if (r2 == 0) goto L98
            r3.add(r2)
            r2 = r1
        L98:
            r3.add(r4)
        L9b:
            androidx.compose.ui.e$d r4 = r4.getChild$ui_release()
            goto L78
        La0:
            if (r7 != r5) goto La3
            goto L49
        La3:
            androidx.compose.ui.e$d r2 = defpackage.xw3.access$pop(r3)
            goto L49
        La8:
            int r1 = r10.getAggregateChildKindSet$ui_release()
            r1 = r1 & r0
            if (r1 == 0) goto Lb4
            androidx.compose.ui.e$d r10 = r10.getChild$ui_release()
            goto L3d
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj8.setCompositionLocalMap(wn2):void");
    }

    @Override // defpackage.hm2
    public void setDensity(@dza cz3 cz3Var) {
        if (t08.areEqual(this.i1, cz3Var)) {
            return;
        }
        this.i1 = cz3Var;
        onDensityOrLayoutDirectionChanged();
        for (androidx.compose.ui.e.d head$ui_release = this.p1.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
            if ((qxa.m4014constructorimpl(16) & head$ui_release.getKindSet$ui_release()) != 0) {
                ((wkc) head$ui_release).onDensityChange();
            } else if (head$ui_release instanceof lk1) {
                ((lk1) head$ui_release).invalidateDrawCache();
            }
        }
    }

    public final void setDepth$ui_release(int i2) {
        this.N = i2;
    }

    public final void setInnerLayerCoordinatorIsDirty$ui_release(boolean z) {
        this.t1 = z;
    }

    public final void setInteropViewFactoryHolder$ui_release(@k1b AndroidViewHolder androidViewHolder) {
        this.M = androidViewHolder;
    }

    public final void setIntrinsicsUsageByParent$ui_release(@dza g gVar) {
        this.m1 = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // defpackage.hm2
    public void setLayoutDirection(@dza ti8 ti8Var) {
        if (this.j1 != ti8Var) {
            this.j1 = ti8Var;
            onDensityOrLayoutDirectionChanged();
            lxa lxaVar = this.p1;
            int iM4014constructorimpl = qxa.m4014constructorimpl(4);
            if ((lxaVar.getAggregateChildKindSet() & iM4014constructorimpl) != 0) {
                for (androidx.compose.ui.e.d head$ui_release = lxaVar.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                    if ((head$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        androidx.compose.ui.e.d dVarPop = head$ui_release;
                        pqa pqaVar = null;
                        while (dVarPop != 0) {
                            if (dVarPop instanceof th4) {
                                th4 th4Var = (th4) dVarPop;
                                if (th4Var instanceof lk1) {
                                    ((lk1) th4Var).invalidateDrawCache();
                                }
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
                    if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.hm2
    public void setMeasurePolicy(@dza iy9 iy9Var) {
        if (t08.areEqual(this.g1, iy9Var)) {
            return;
        }
        this.g1 = iy9Var;
        x08 x08Var = this.h1;
        if (x08Var != null) {
            x08Var.updateFrom(getMeasurePolicy());
        }
        invalidateMeasurements$ui_release();
    }

    @Override // defpackage.hm2
    public void setModifier(@dza androidx.compose.ui.e eVar) {
        if (!(!this.a || getModifier() == androidx.compose.ui.e.m0)) {
            op7.throwIllegalArgumentException("Modifiers are not supported on virtual LayoutNodes");
        }
        if (isDeactivated()) {
            op7.throwIllegalArgumentException("modifier is updated when deactivated");
        }
        if (isAttached()) {
            applyModifier(eVar);
        } else {
            this.v1 = eVar;
        }
    }

    public final void setNeedsOnPositionedDispatch$ui_release(boolean z) {
        this.y1 = z;
    }

    public final void setOnAttach$ui_release(@k1b gm6<? super gtb, u1h> gm6Var) {
        this.w1 = gm6Var;
    }

    public final void setOnDetach$ui_release(@k1b gm6<? super gtb, u1h> gm6Var) {
        this.x1 = gm6Var;
    }

    public void setSemanticsId(int i2) {
        this.b = i2;
    }

    public final void setSubcompositionsState$ui_release(@k1b androidx.compose.ui.layout.i iVar) {
        this.r1 = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // defpackage.hm2
    public void setViewConfiguration(@dza bgh bghVar) {
        if (t08.areEqual(this.k1, bghVar)) {
            return;
        }
        this.k1 = bghVar;
        lxa lxaVar = this.p1;
        int iM4014constructorimpl = qxa.m4014constructorimpl(16);
        if ((lxaVar.getAggregateChildKindSet() & iM4014constructorimpl) != 0) {
            for (androidx.compose.ui.e.d head$ui_release = lxaVar.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                if ((head$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                    androidx.compose.ui.e.d dVarPop = head$ui_release;
                    pqa pqaVar = null;
                    while (dVarPop != 0) {
                        if (dVarPop instanceof wkc) {
                            ((wkc) dVarPop).onViewConfigurationChange();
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
                if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                    return;
                }
            }
        }
    }

    public final void setVirtualLookaheadRoot$ui_release(boolean z) {
        this.d = z;
    }

    @dza
    public String toString() {
        return ma8.simpleIdentityToString(this, null) + " children: " + getChildren$ui_release().size() + " measurePolicy: " + getMeasurePolicy();
    }

    public final void updateChildrenIfDirty$ui_release() {
        if (this.f > 0) {
            recreateUnfoldedChildrenIfDirty();
        }
    }

    public qj8(boolean z, int i2) {
        this.a = z;
        this.b = i2;
        this.m = new rqa<>(new pqa(new qj8[16], 0), new i());
        this.Y = new pqa<>(new qj8[16], 0);
        this.Z = true;
        this.g1 = C1;
        this.i1 = uj8.b;
        this.j1 = ti8.Ltr;
        this.k1 = F1;
        this.l1 = wn2.q.getEmpty();
        g gVar = g.NotUsed;
        this.m1 = gVar;
        this.n1 = gVar;
        this.p1 = new lxa(this);
        this.q1 = new vj8(this);
        this.t1 = true;
        this.u1 = androidx.compose.ui.e.m0;
    }

    public /* synthetic */ qj8(boolean z, int i2, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? pee.generateSemanticsId() : i2);
    }
}
