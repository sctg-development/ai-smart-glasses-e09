package defpackage;

import androidx.compose.ui.layout.t;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1962:1\n42#2,7:1963\n1#3:1970\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate\n*L\n1769#1:1963,7\n*E\n"})
public final class vj8 {
    public static final int v = 8;

    @dza
    public final qj8 a;
    public boolean b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public boolean o;
    public boolean p;
    public int q;

    @k1b
    public a s;

    @dza
    public qj8.e c = qj8.e.Idle;

    @dza
    public final b r = new b();
    public long t = nu2.Constraints$default(0, 0, 0, 0, 15, null);

    @dza
    public final dm6<u1h> u = new d();

    @p9f({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1962:1\n1207#1:2001\n1208#1,2:2010\n1207#1:2016\n1208#1,2:2025\n1207#1:2090\n1208#1,2:2099\n1187#2,2:1963\n1857#3:1965\n1858#3,6:1974\n1864#3,5:1984\n205#4:1966\n203#4:1989\n203#4:2002\n203#4:2017\n203#4:2031\n203#4:2043\n203#4:2091\n203#4:2105\n203#4:2117\n476#5,7:1967\n483#5,4:1980\n460#5,11:1990\n460#5,7:2003\n467#5,4:2012\n460#5,7:2018\n467#5,4:2027\n460#5,11:2032\n460#5,11:2044\n460#5,7:2092\n467#5,4:2101\n460#5,11:2106\n460#5,11:2118\n42#6,7:2055\n96#6,7:2062\n42#6,7:2069\n96#6,7:2076\n42#6,7:2083\n42#6,7:2129\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate\n*L\n1270#1:2001\n1270#1:2010,2\n1285#1:2016\n1285#1:2025,2\n1670#1:2090\n1670#1:2099,2\n1183#1:1963,2\n1196#1:1965\n1196#1:1974,6\n1196#1:1984,5\n1196#1:1966\n1207#1:1989\n1270#1:2002\n1285#1:2017\n1312#1:2031\n1338#1:2043\n1670#1:2091\n1692#1:2105\n1725#1:2117\n1196#1:1967,7\n1196#1:1980,4\n1207#1:1990,11\n1270#1:2003,7\n1270#1:2012,4\n1285#1:2018,7\n1285#1:2027,4\n1312#1:2032,11\n1338#1:2044,11\n1670#1:2092,7\n1670#1:2101,4\n1692#1:2106,11\n1725#1:2118,11\n1377#1:2055,7\n1404#1:2062,7\n1427#1:2069,7\n1481#1:2076,7\n1651#1:2083,7\n1742#1:2129,7\n*E\n"})
    public final class a extends t implements fy9, um, tja {
        public boolean L;
        public boolean M;
        public boolean N;

        @k1b
        public ku2 Q;
        public float Y;

        @k1b
        public gm6<? super androidx.compose.ui.graphics.c, u1h> Z;

        @k1b
        public gx6 g1;
        public boolean h1;
        public boolean l1;
        public boolean m;
        public boolean o1;
        public boolean p1;
        public int C = Integer.MAX_VALUE;
        public int F = Integer.MAX_VALUE;

        @dza
        public qj8.g H = qj8.g.NotUsed;
        public long X = gu7.b.m2089getZeronOccac();

        @dza
        public final tm i1 = new a99(this);

        @dza
        public final pqa<a> j1 = new pqa<>(new a[16], 0);
        public boolean k1 = true;
        public boolean m1 = true;

        @k1b
        public Object n1 = getMeasurePassDelegate$ui_release().getParentData();

        /* JADX INFO: renamed from: vj8$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0739a {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[qj8.e.values().length];
                try {
                    iArr[qj8.e.LookaheadMeasuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[qj8.e.Measuring.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[qj8.e.LayingOut.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[qj8.e.LookaheadLayingOut.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
                int[] iArr2 = new int[qj8.g.values().length];
                try {
                    iArr2[qj8.g.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[qj8.g.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                b = iArr2;
            }
        }

        @p9f({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1962:1\n33#2,6:1963\n33#2,6:1969\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1\n*L\n1236#1:1963,6\n1243#1:1969,6\n*E\n"})
        public static final class b extends ah8 implements dm6<u1h> {
            public final /* synthetic */ c99 b;
            public final /* synthetic */ vj8 c;

            /* JADX INFO: renamed from: vj8$a$b$a, reason: collision with other inner class name */
            public static final class C0740a extends ah8 implements gm6<um, u1h> {
                public static final C0740a a = new C0740a();

                public C0740a() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                    invoke2(umVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza um umVar) {
                    umVar.getAlignmentLines().setUsedDuringParentLayout$ui_release(false);
                }
            }

            /* JADX INFO: renamed from: vj8$a$b$b, reason: collision with other inner class name */
            public static final class C0741b extends ah8 implements gm6<um, u1h> {
                public static final C0741b a = new C0741b();

                public C0741b() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                    invoke2(umVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza um umVar) {
                    umVar.getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(umVar.getAlignmentLines().getUsedDuringParentLayout$ui_release());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(c99 c99Var, vj8 vj8Var) {
                super(0);
                this.b = c99Var;
                this.c = vj8Var;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                a.this.clearPlaceOrder();
                a.this.forEachChildAlignmentLinesOwner(C0740a.a);
                c99 lookaheadDelegate = a.this.getInnerCoordinator().getLookaheadDelegate();
                if (lookaheadDelegate != null) {
                    boolean zIsPlacingForAlignment$ui_release = lookaheadDelegate.isPlacingForAlignment$ui_release();
                    List<qj8> children$ui_release = this.c.a.getChildren$ui_release();
                    int size = children$ui_release.size();
                    for (int i = 0; i < size; i++) {
                        c99 lookaheadDelegate2 = children$ui_release.get(i).getOuterCoordinator$ui_release().getLookaheadDelegate();
                        if (lookaheadDelegate2 != null) {
                            lookaheadDelegate2.setPlacingForAlignment$ui_release(zIsPlacingForAlignment$ui_release);
                        }
                    }
                }
                this.b.getMeasureResult$ui_release().placeChildren();
                c99 lookaheadDelegate3 = a.this.getInnerCoordinator().getLookaheadDelegate();
                if (lookaheadDelegate3 != null) {
                    lookaheadDelegate3.isPlacingForAlignment$ui_release();
                    List<qj8> children$ui_release2 = this.c.a.getChildren$ui_release();
                    int size2 = children$ui_release2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        c99 lookaheadDelegate4 = children$ui_release2.get(i2).getOuterCoordinator$ui_release().getLookaheadDelegate();
                        if (lookaheadDelegate4 != null) {
                            lookaheadDelegate4.setPlacingForAlignment$ui_release(false);
                        }
                    }
                }
                a.this.checkChildrenPlaceOrderForUpdates();
                a.this.forEachChildAlignmentLinesOwner(C0741b.a);
            }
        }

        public static final class c extends ah8 implements dm6<u1h> {
            public final /* synthetic */ vj8 a;
            public final /* synthetic */ gtb b;
            public final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(vj8 vj8Var, gtb gtbVar, long j) {
                super(0);
                this.a = vj8Var;
                this.b = gtbVar;
                this.c = j;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                c99 lookaheadDelegate;
                t.a placementScope = null;
                if (wj8.isOutMostLookaheadRoot(this.a.a)) {
                    nxa wrappedBy$ui_release = this.a.getOuterCoordinator().getWrappedBy$ui_release();
                    if (wrappedBy$ui_release != null) {
                        placementScope = wrappedBy$ui_release.getPlacementScope();
                    }
                } else {
                    nxa wrappedBy$ui_release2 = this.a.getOuterCoordinator().getWrappedBy$ui_release();
                    if (wrappedBy$ui_release2 != null && (lookaheadDelegate = wrappedBy$ui_release2.getLookaheadDelegate()) != null) {
                        placementScope = lookaheadDelegate.getPlacementScope();
                    }
                }
                if (placementScope == null) {
                    placementScope = this.b.getPlacementScope();
                }
                vj8 vj8Var = this.a;
                long j = this.c;
                c99 lookaheadDelegate2 = vj8Var.getOuterCoordinator().getLookaheadDelegate();
                t08.checkNotNull(lookaheadDelegate2);
                t.a.m684place70tqf50$default(placementScope, lookaheadDelegate2, j, 0.0f, 2, null);
            }
        }

        public static final class d extends ah8 implements gm6<um, u1h> {
            public static final d a = new d();

            public d() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                invoke2(umVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza um umVar) {
                umVar.getAlignmentLines().setUsedDuringParentMeasurement$ui_release(false);
            }
        }

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkChildrenPlaceOrderForUpdates() {
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    a lookaheadPassDelegate$ui_release = content[i].getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    t08.checkNotNull(lookaheadPassDelegate$ui_release);
                    int i2 = lookaheadPassDelegate$ui_release.C;
                    int i3 = lookaheadPassDelegate$ui_release.F;
                    if (i2 != i3 && i3 == Integer.MAX_VALUE) {
                        lookaheadPassDelegate$ui_release.markSubtreeAsNotPlaced();
                    }
                    i++;
                } while (i < size);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearPlaceOrder() {
            int i = 0;
            vj8.this.j = 0;
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                do {
                    a lookaheadPassDelegate$ui_release = content[i].getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    t08.checkNotNull(lookaheadPassDelegate$ui_release);
                    lookaheadPassDelegate$ui_release.C = lookaheadPassDelegate$ui_release.F;
                    lookaheadPassDelegate$ui_release.F = Integer.MAX_VALUE;
                    if (lookaheadPassDelegate$ui_release.H == qj8.g.InLayoutBlock) {
                        lookaheadPassDelegate$ui_release.H = qj8.g.NotUsed;
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void forEachChildDelegate(gm6<? super a, u1h> gm6Var) {
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    a lookaheadPassDelegate$ui_release = content[i].getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                    t08.checkNotNull(lookaheadPassDelegate$ui_release);
                    gm6Var.invoke(lookaheadPassDelegate$ui_release);
                    i++;
                } while (i < size);
            }
        }

        private final void markNodeAndSubtreeAsPlaced() {
            boolean zIsPlaced = isPlaced();
            setPlaced(true);
            if (!zIsPlaced && vj8.this.getLookaheadMeasurePending$ui_release()) {
                qj8.requestLookaheadRemeasure$ui_release$default(vj8.this.a, true, false, false, 6, null);
            }
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    qj8 qj8Var = content[i];
                    if (qj8Var.getPlaceOrder$ui_release() != Integer.MAX_VALUE) {
                        a lookaheadPassDelegate$ui_release = qj8Var.getLookaheadPassDelegate$ui_release();
                        t08.checkNotNull(lookaheadPassDelegate$ui_release);
                        lookaheadPassDelegate$ui_release.markNodeAndSubtreeAsPlaced();
                        qj8Var.rescheduleRemeasureOrRelayout$ui_release(qj8Var);
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void markSubtreeAsNotPlaced() {
            if (isPlaced()) {
                int i = 0;
                setPlaced(false);
                pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
                int size = pqaVar.getSize();
                if (size > 0) {
                    qj8[] content = pqaVar.getContent();
                    do {
                        a lookaheadPassDelegate$ui_release = content[i].getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                        t08.checkNotNull(lookaheadPassDelegate$ui_release);
                        lookaheadPassDelegate$ui_release.markSubtreeAsNotPlaced();
                        i++;
                    } while (i < size);
                }
            }
        }

        private final void onBeforeLayoutChildren() {
            qj8 qj8Var = vj8.this.a;
            vj8 vj8Var = vj8.this;
            pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (qj8Var2.getLookaheadMeasurePending$ui_release() && qj8Var2.getMeasuredByParentInLookahead$ui_release() == qj8.g.InMeasureBlock) {
                        a lookaheadPassDelegate$ui_release = qj8Var2.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                        t08.checkNotNull(lookaheadPassDelegate$ui_release);
                        ku2 ku2VarM4901getLastLookaheadConstraintsDWUhwKw = qj8Var2.getLayoutDelegate$ui_release().m4901getLastLookaheadConstraintsDWUhwKw();
                        t08.checkNotNull(ku2VarM4901getLastLookaheadConstraintsDWUhwKw);
                        if (lookaheadPassDelegate$ui_release.m4905remeasureBRTryo0(ku2VarM4901getLastLookaheadConstraintsDWUhwKw.m2968unboximpl())) {
                            qj8.requestLookaheadRemeasure$ui_release$default(vj8Var.a, false, false, false, 7, null);
                        }
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void onIntrinsicsQueried() {
            qj8.g intrinsicsUsageByParent$ui_release;
            qj8.requestLookaheadRemeasure$ui_release$default(vj8.this.a, false, false, false, 7, null);
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (parent$ui_release == null || vj8.this.a.getIntrinsicsUsageByParent$ui_release() != qj8.g.NotUsed) {
                return;
            }
            qj8 qj8Var = vj8.this.a;
            int i = C0739a.a[parent$ui_release.getLayoutState$ui_release().ordinal()];
            if (i != 2) {
                intrinsicsUsageByParent$ui_release = i != 3 ? parent$ui_release.getIntrinsicsUsageByParent$ui_release() : qj8.g.InLayoutBlock;
            } else {
                intrinsicsUsageByParent$ui_release = qj8.g.InMeasureBlock;
            }
            qj8Var.setIntrinsicsUsageByParent$ui_release(intrinsicsUsageByParent$ui_release);
        }

        /* JADX INFO: renamed from: placeSelf-MLgxB_4, reason: not valid java name */
        private final void m4902placeSelfMLgxB_4(long j, float f, gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, gx6 gx6Var) {
            if (vj8.this.a.isDeactivated()) {
                op7.throwIllegalArgumentException("place is called on a deactivated node");
            }
            vj8.this.c = qj8.e.LookaheadLayingOut;
            this.M = true;
            this.p1 = false;
            if (!gu7.m2078equalsimpl0(j, this.X)) {
                if (vj8.this.getLookaheadCoordinatesAccessedDuringModifierPlacement() || vj8.this.getLookaheadCoordinatesAccessedDuringPlacement()) {
                    vj8.this.h = true;
                }
                notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
            }
            gtb gtbVarRequireOwner = uj8.requireOwner(vj8.this.a);
            if (vj8.this.getLookaheadLayoutPending$ui_release() || !isPlaced()) {
                vj8.this.setLookaheadCoordinatesAccessedDuringModifierPlacement(false);
                getAlignmentLines().setUsedByModifierLayout$ui_release(false);
                itb.observeLayoutModifierSnapshotReads$ui_release$default(gtbVarRequireOwner.getSnapshotObserver(), vj8.this.a, false, new c(vj8.this, gtbVarRequireOwner, j), 2, null);
            } else {
                c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
                t08.checkNotNull(lookaheadDelegate);
                lookaheadDelegate.m1008placeSelfApparentToRealOffsetgyyYBs$ui_release(j);
                onNodePlaced$ui_release();
            }
            this.X = j;
            this.Y = f;
            this.Z = gm6Var;
            this.g1 = gx6Var;
            vj8.this.c = qj8.e.Idle;
        }

        private final void trackLookaheadMeasurementByParent(qj8 qj8Var) {
            qj8.g gVar;
            qj8 parent$ui_release = qj8Var.getParent$ui_release();
            if (parent$ui_release == null) {
                this.H = qj8.g.NotUsed;
                return;
            }
            if (!(this.H == qj8.g.NotUsed || qj8Var.getCanMultiMeasure$ui_release())) {
                op7.throwIllegalStateException(wj8.a);
            }
            int i = C0739a.a[parent$ui_release.getLayoutState$ui_release().ordinal()];
            if (i == 1 || i == 2) {
                gVar = qj8.g.InMeasureBlock;
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + parent$ui_release.getLayoutState$ui_release());
                }
                gVar = qj8.g.InLayoutBlock;
            }
            this.H = gVar;
        }

        @Override // defpackage.um
        @dza
        public Map<pm, Integer> calculateAlignmentLines() {
            if (!this.L) {
                if (vj8.this.getLayoutState$ui_release() == qj8.e.LookaheadMeasuring) {
                    getAlignmentLines().setUsedByModifierMeasurement$ui_release(true);
                    if (getAlignmentLines().getDirty$ui_release()) {
                        vj8.this.markLookaheadLayoutPending$ui_release();
                    }
                } else {
                    getAlignmentLines().setUsedByModifierLayout$ui_release(true);
                }
            }
            c99 lookaheadDelegate = getInnerCoordinator().getLookaheadDelegate();
            if (lookaheadDelegate != null) {
                lookaheadDelegate.setPlacingForAlignment$ui_release(true);
            }
            layoutChildren();
            c99 lookaheadDelegate2 = getInnerCoordinator().getLookaheadDelegate();
            if (lookaheadDelegate2 != null) {
                lookaheadDelegate2.setPlacingForAlignment$ui_release(false);
            }
            return getAlignmentLines().getLastCalculation();
        }

        @Override // androidx.compose.ui.layout.t
        public void d(long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            m4902placeSelfMLgxB_4(j, f, gm6Var, null);
        }

        @Override // androidx.compose.ui.layout.t
        public void e(long j, float f, @dza gx6 gx6Var) {
            m4902placeSelfMLgxB_4(j, f, null, gx6Var);
        }

        @Override // defpackage.um
        public void forEachChildAlignmentLinesOwner(@dza gm6<? super um, u1h> gm6Var) {
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    um lookaheadAlignmentLinesOwner$ui_release = content[i].getLayoutDelegate$ui_release().getLookaheadAlignmentLinesOwner$ui_release();
                    t08.checkNotNull(lookaheadAlignmentLinesOwner$ui_release);
                    gm6Var.invoke(lookaheadAlignmentLinesOwner$ui_release);
                    i++;
                } while (i < size);
            }
        }

        @Override // defpackage.oy9
        public int get(@dza pm pmVar) {
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if ((parent$ui_release != null ? parent$ui_release.getLayoutState$ui_release() : null) == qj8.e.LookaheadMeasuring) {
                getAlignmentLines().setUsedDuringParentMeasurement$ui_release(true);
            } else {
                qj8 parent$ui_release2 = vj8.this.a.getParent$ui_release();
                if ((parent$ui_release2 != null ? parent$ui_release2.getLayoutState$ui_release() : null) == qj8.e.LookaheadLayingOut) {
                    getAlignmentLines().setUsedDuringParentLayout$ui_release(true);
                }
            }
            this.L = true;
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            int i = lookaheadDelegate.get(pmVar);
            this.L = false;
            return i;
        }

        @Override // defpackage.um
        @dza
        public tm getAlignmentLines() {
            return this.i1;
        }

        @dza
        public final List<a> getChildDelegates$ui_release() {
            vj8.this.a.getChildren$ui_release();
            if (!this.k1) {
                return this.j1.asMutableList();
            }
            qj8 qj8Var = vj8.this.a;
            pqa<a> pqaVar = this.j1;
            pqa<qj8> pqaVar2 = qj8Var.get_children$ui_release();
            int size = pqaVar2.getSize();
            if (size > 0) {
                qj8[] content = pqaVar2.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (pqaVar.getSize() <= i) {
                        a lookaheadPassDelegate$ui_release = qj8Var2.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                        t08.checkNotNull(lookaheadPassDelegate$ui_release);
                        pqaVar.add(lookaheadPassDelegate$ui_release);
                    } else {
                        a lookaheadPassDelegate$ui_release2 = qj8Var2.getLayoutDelegate$ui_release().getLookaheadPassDelegate$ui_release();
                        t08.checkNotNull(lookaheadPassDelegate$ui_release2);
                        pqaVar.set(i, lookaheadPassDelegate$ui_release2);
                    }
                    i++;
                } while (i < size);
            }
            pqaVar.removeRange(qj8Var.getChildren$ui_release().size(), pqaVar.getSize());
            this.k1 = false;
            return this.j1.asMutableList();
        }

        public final boolean getChildDelegatesDirty$ui_release() {
            return this.k1;
        }

        public final boolean getDuringAlignmentLinesQuery$ui_release() {
            return this.L;
        }

        @Override // defpackage.um
        @dza
        public nxa getInnerCoordinator() {
            return vj8.this.a.getInnerCoordinator$ui_release();
        }

        @k1b
        /* JADX INFO: renamed from: getLastConstraints-DWUhwKw, reason: not valid java name */
        public final ku2 m4903getLastConstraintsDWUhwKw() {
            return this.Q;
        }

        @k1b
        public final gx6 getLastExplicitLayer$ui_release() {
            return this.g1;
        }

        @k1b
        public final gm6<androidx.compose.ui.graphics.c, u1h> getLastLayerBlock$ui_release() {
            return this.Z;
        }

        /* JADX INFO: renamed from: getLastPosition-nOcc-ac$ui_release, reason: not valid java name */
        public final long m4904getLastPositionnOccac$ui_release() {
            return this.X;
        }

        public final float getLastZIndex$ui_release() {
            return this.Y;
        }

        public final boolean getLayingOutChildren() {
            return this.l1;
        }

        @dza
        public final b getMeasurePassDelegate$ui_release() {
            return vj8.this.getMeasurePassDelegate$ui_release();
        }

        @dza
        public final qj8.g getMeasuredByParent$ui_release() {
            return this.H;
        }

        @Override // androidx.compose.ui.layout.t, defpackage.oy9
        public int getMeasuredHeight() {
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.getMeasuredHeight();
        }

        @Override // androidx.compose.ui.layout.t, defpackage.oy9
        public int getMeasuredWidth() {
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.getMeasuredWidth();
        }

        @Override // defpackage.um
        @k1b
        public um getParentAlignmentLinesOwner() {
            vj8 layoutDelegate$ui_release;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (parent$ui_release == null || (layoutDelegate$ui_release = parent$ui_release.getLayoutDelegate$ui_release()) == null) {
                return null;
            }
            return layoutDelegate$ui_release.getLookaheadAlignmentLinesOwner$ui_release();
        }

        @Override // defpackage.oy9, defpackage.l08
        @k1b
        public Object getParentData() {
            return this.n1;
        }

        public final int getPlaceOrder$ui_release() {
            return this.F;
        }

        public final boolean getPlacedOnce$ui_release() {
            return this.M;
        }

        public final void invalidateIntrinsicsParent(boolean z) {
            qj8 qj8Var;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            qj8.g intrinsicsUsageByParent$ui_release = vj8.this.a.getIntrinsicsUsageByParent$ui_release();
            if (parent$ui_release == null || intrinsicsUsageByParent$ui_release == qj8.g.NotUsed) {
                return;
            }
            do {
                qj8Var = parent$ui_release;
                if (qj8Var.getIntrinsicsUsageByParent$ui_release() != intrinsicsUsageByParent$ui_release) {
                    break;
                } else {
                    parent$ui_release = qj8Var.getParent$ui_release();
                }
            } while (parent$ui_release != null);
            int i = C0739a.b[intrinsicsUsageByParent$ui_release.ordinal()];
            if (i == 1) {
                if (qj8Var.getLookaheadRoot$ui_release() != null) {
                    qj8.requestLookaheadRemeasure$ui_release$default(qj8Var, z, false, false, 6, null);
                    return;
                } else {
                    qj8.requestRemeasure$ui_release$default(qj8Var, z, false, false, 6, null);
                    return;
                }
            }
            if (i != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (qj8Var.getLookaheadRoot$ui_release() != null) {
                qj8Var.requestLookaheadRelayout$ui_release(z);
            } else {
                qj8Var.requestRelayout$ui_release(z);
            }
        }

        public final void invalidateParentData() {
            this.m1 = true;
        }

        @Override // defpackage.um
        public boolean isPlaced() {
            return this.h1;
        }

        @Override // defpackage.tja
        public boolean isPlacedUnderMotionFrameOfReference() {
            return this.o1;
        }

        @Override // defpackage.um
        public void layoutChildren() {
            this.l1 = true;
            getAlignmentLines().recalculateQueryOwner();
            if (vj8.this.getLookaheadLayoutPending$ui_release()) {
                onBeforeLayoutChildren();
            }
            c99 lookaheadDelegate = getInnerCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            if (vj8.this.i || (!this.L && !lookaheadDelegate.isPlacingForAlignment$ui_release() && vj8.this.getLookaheadLayoutPending$ui_release())) {
                vj8.this.h = false;
                qj8.e layoutState$ui_release = vj8.this.getLayoutState$ui_release();
                vj8.this.c = qj8.e.LookaheadLayingOut;
                gtb gtbVarRequireOwner = uj8.requireOwner(vj8.this.a);
                vj8.this.setLookaheadCoordinatesAccessedDuringPlacement(false);
                itb.observeLayoutSnapshotReads$ui_release$default(gtbVarRequireOwner.getSnapshotObserver(), vj8.this.a, false, new b(lookaheadDelegate, vj8.this), 2, null);
                vj8.this.c = layoutState$ui_release;
                if (vj8.this.getLookaheadCoordinatesAccessedDuringPlacement() && lookaheadDelegate.isPlacingForAlignment$ui_release()) {
                    requestLayout();
                }
                vj8.this.i = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout$ui_release()) {
                getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(true);
            }
            if (getAlignmentLines().getDirty$ui_release() && getAlignmentLines().getRequired$ui_release()) {
                getAlignmentLines().recalculate();
            }
            this.l1 = false;
        }

        @Override // defpackage.l08
        public int maxIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.maxIntrinsicHeight(i);
        }

        @Override // defpackage.l08
        public int maxIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.maxIntrinsicWidth(i);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002b  */
        @Override // defpackage.fy9
        @dza
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public t mo1911measureBRTryo0(long j) {
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if ((parent$ui_release != null ? parent$ui_release.getLayoutState$ui_release() : null) == qj8.e.LookaheadMeasuring) {
                vj8.this.b = false;
            } else {
                qj8 parent$ui_release2 = vj8.this.a.getParent$ui_release();
                if ((parent$ui_release2 != null ? parent$ui_release2.getLayoutState$ui_release() : null) == qj8.e.LookaheadLayingOut) {
                    vj8.this.b = false;
                }
            }
            trackLookaheadMeasurementByParent(vj8.this.a);
            if (vj8.this.a.getIntrinsicsUsageByParent$ui_release() == qj8.g.NotUsed) {
                vj8.this.a.clearSubtreeIntrinsicsUsage$ui_release();
            }
            m4905remeasureBRTryo0(j);
            return this;
        }

        @Override // defpackage.l08
        public int minIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.minIntrinsicHeight(i);
        }

        @Override // defpackage.l08
        public int minIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            return lookaheadDelegate.minIntrinsicWidth(i);
        }

        public final void notifyChildrenUsingLookaheadCoordinatesWhilePlacing() {
            pqa<qj8> pqaVar;
            int size;
            if (vj8.this.getChildrenAccessingLookaheadCoordinatesDuringPlacement() <= 0 || (size = (pqaVar = vj8.this.a.get_children$ui_release()).getSize()) <= 0) {
                return;
            }
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                qj8 qj8Var = content[i];
                vj8 layoutDelegate$ui_release = qj8Var.getLayoutDelegate$ui_release();
                if ((layoutDelegate$ui_release.getLookaheadCoordinatesAccessedDuringPlacement() || layoutDelegate$ui_release.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate$ui_release.getLookaheadLayoutPending$ui_release()) {
                    qj8.requestLookaheadRelayout$ui_release$default(qj8Var, false, 1, null);
                }
                a lookaheadPassDelegate$ui_release = layoutDelegate$ui_release.getLookaheadPassDelegate$ui_release();
                if (lookaheadPassDelegate$ui_release != null) {
                    lookaheadPassDelegate$ui_release.notifyChildrenUsingLookaheadCoordinatesWhilePlacing();
                }
                i++;
            } while (i < size);
        }

        public final void onNodeDetached() {
            this.F = Integer.MAX_VALUE;
            this.C = Integer.MAX_VALUE;
            setPlaced(false);
        }

        public final void onNodePlaced$ui_release() {
            this.p1 = true;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (!isPlaced()) {
                markNodeAndSubtreeAsPlaced();
                if (this.m && parent$ui_release != null) {
                    qj8.requestLookaheadRelayout$ui_release$default(parent$ui_release, false, 1, null);
                }
            }
            if (parent$ui_release == null) {
                this.F = 0;
            } else if (!this.m && (parent$ui_release.getLayoutState$ui_release() == qj8.e.LayingOut || parent$ui_release.getLayoutState$ui_release() == qj8.e.LookaheadLayingOut)) {
                if (!(this.F == Integer.MAX_VALUE)) {
                    op7.throwIllegalStateException("Place was called on a node which was placed already");
                }
                this.F = parent$ui_release.getLayoutDelegate$ui_release().j;
                parent$ui_release.getLayoutDelegate$ui_release().j++;
            }
            layoutChildren();
        }

        /* JADX INFO: renamed from: remeasure-BRTryo0, reason: not valid java name */
        public final boolean m4905remeasureBRTryo0(long j) {
            if (vj8.this.a.isDeactivated()) {
                op7.throwIllegalArgumentException("measure is called on a deactivated node");
            }
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            vj8.this.a.setCanMultiMeasure$ui_release(vj8.this.a.getCanMultiMeasure$ui_release() || (parent$ui_release != null && parent$ui_release.getCanMultiMeasure$ui_release()));
            if (!vj8.this.a.getLookaheadMeasurePending$ui_release()) {
                ku2 ku2Var = this.Q;
                if (ku2Var == null ? false : ku2.m2955equalsimpl0(ku2Var.m2968unboximpl(), j)) {
                    gtb owner$ui_release = vj8.this.a.getOwner$ui_release();
                    if (owner$ui_release != null) {
                        owner$ui_release.forceMeasureTheSubtree(vj8.this.a, true);
                    }
                    vj8.this.a.resetSubtreeIntrinsicsUsage$ui_release();
                    return false;
                }
            }
            this.Q = ku2.m2950boximpl(j);
            g(j);
            getAlignmentLines().setUsedByModifierMeasurement$ui_release(false);
            forEachChildAlignmentLinesOwner(d.a);
            long jB = this.N ? b() : yu7.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.N = true;
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            if (!(lookaheadDelegate != null)) {
                op7.throwIllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
            }
            vj8.this.m4898performLookaheadMeasureBRTryo0(j);
            f(yu7.IntSize(lookaheadDelegate.getWidth(), lookaheadDelegate.getHeight()));
            return (xu7.m5248getWidthimpl(jB) == lookaheadDelegate.getWidth() && xu7.m5247getHeightimpl(jB) == lookaheadDelegate.getHeight()) ? false : true;
        }

        public final void replace() {
            qj8 parent$ui_release;
            try {
                this.m = true;
                if (!this.M) {
                    op7.throwIllegalStateException("replace() called on item that was not placed");
                }
                this.p1 = false;
                boolean zIsPlaced = isPlaced();
                m4902placeSelfMLgxB_4(this.X, 0.0f, this.Z, this.g1);
                if (zIsPlaced && !this.p1 && (parent$ui_release = vj8.this.a.getParent$ui_release()) != null) {
                    qj8.requestLookaheadRelayout$ui_release$default(parent$ui_release, false, 1, null);
                }
            } finally {
                this.m = false;
            }
        }

        @Override // defpackage.um
        public void requestLayout() {
            qj8.requestLookaheadRelayout$ui_release$default(vj8.this.a, false, 1, null);
        }

        @Override // defpackage.um
        public void requestMeasure() {
            qj8.requestLookaheadRemeasure$ui_release$default(vj8.this.a, false, false, false, 7, null);
        }

        public final void setChildDelegatesDirty$ui_release(boolean z) {
            this.k1 = z;
        }

        public final void setDuringAlignmentLinesQuery$ui_release(boolean z) {
            this.L = z;
        }

        public final void setMeasuredByParent$ui_release(@dza qj8.g gVar) {
            this.H = gVar;
        }

        public final void setPlaceOrder$ui_release(int i) {
            this.F = i;
        }

        public void setPlaced(boolean z) {
            this.h1 = z;
        }

        public final void setPlacedOnce$ui_release(boolean z) {
            this.M = z;
        }

        @Override // defpackage.tja
        public void setPlacedUnderMotionFrameOfReference(boolean z) {
            c99 lookaheadDelegate;
            c99 lookaheadDelegate2 = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            if (!t08.areEqual(Boolean.valueOf(z), lookaheadDelegate2 != null ? Boolean.valueOf(lookaheadDelegate2.isPlacedUnderMotionFrameOfReference()) : null) && (lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate()) != null) {
                lookaheadDelegate.setPlacedUnderMotionFrameOfReference(z);
            }
            this.o1 = z;
        }

        public final boolean updateParentData() {
            if (getParentData() == null) {
                c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
                t08.checkNotNull(lookaheadDelegate);
                if (lookaheadDelegate.getParentData() == null) {
                    return false;
                }
            }
            if (!this.m1) {
                return false;
            }
            this.m1 = false;
            c99 lookaheadDelegate2 = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate2);
            this.n1 = lookaheadDelegate2.getParentData();
            return true;
        }
    }

    @p9f({"SMAP\nLayoutNodeLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegateKt\n+ 4 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1962:1\n647#1:2008\n648#1,2:2017\n650#1:2023\n647#1:2057\n648#1,2:2066\n650#1:2072\n1187#2,2:1963\n1857#3:1965\n1858#3,6:1974\n1864#3,5:1984\n205#4:1966\n203#4:1989\n1323#4,7:2001\n203#4:2009\n1323#4,7:2024\n203#4:2031\n1311#4,7:2043\n203#4:2058\n203#4:2073\n203#4:2120\n203#4:2132\n203#4:2144\n476#5,7:1967\n483#5,4:1980\n460#5,11:1990\n460#5,7:2010\n467#5,4:2019\n460#5,11:2032\n460#5,7:2059\n467#5,4:2068\n460#5,11:2074\n460#5,11:2121\n460#5,11:2133\n460#5,11:2145\n42#6,7:2050\n96#6,7:2085\n42#6,7:2092\n42#6,7:2099\n96#6,7:2106\n42#6,7:2113\n66#6,9:2156\n66#6,9:2165\n66#6,9:2174\n*S KotlinDebug\n*F\n+ 1 LayoutNodeLayoutDelegate.kt\nandroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate\n*L\n505#1:2008\n505#1:2017,2\n505#1:2023\n633#1:2057\n633#1:2066,2\n633#1:2072\n400#1:1963,2\n410#1:1965\n410#1:1974,6\n410#1:1984,5\n410#1:1966\n483#1:1989\n501#1:2001,7\n505#1:2009\n524#1:2024,7\n529#1:2031\n587#1:2043,7\n633#1:2058\n647#1:2073\n980#1:2120\n1006#1:2132\n1042#1:2144\n410#1:1967,7\n410#1:1980,4\n483#1:1990,11\n505#1:2010,7\n505#1:2019,4\n529#1:2032,11\n633#1:2059,7\n633#1:2068,4\n647#1:2074,11\n980#1:2121,11\n1006#1:2133,11\n1042#1:2145,11\n613#1:2050,7\n680#1:2085,7\n719#1:2092,7\n834#1:2099,7\n848#1:2106,7\n887#1:2113,7\n1093#1:2156,9\n1096#1:2165,9\n1114#1:2174,9\n*E\n"})
    public final class b extends t implements fy9, um, tja {
        public boolean H;
        public boolean L;
        public boolean N;
        public long Q;

        @k1b
        public gm6<? super androidx.compose.ui.graphics.c, u1h> X;

        @k1b
        public gx6 Y;
        public float Z;
        public boolean g1;

        @k1b
        public Object h1;
        public boolean i1;
        public boolean j1;

        @dza
        public final tm k1;

        @dza
        public final pqa<b> l1;
        public boolean m;
        public boolean m1;
        public boolean n1;

        @dza
        public final dm6<u1h> o1;
        public float p1;
        public boolean q1;

        @k1b
        public gm6<? super androidx.compose.ui.graphics.c, u1h> r1;

        @k1b
        public gx6 s1;
        public long t1;
        public float u1;

        @dza
        public final dm6<u1h> v1;
        public boolean w1;
        public boolean x1;
        public int C = Integer.MAX_VALUE;
        public int F = Integer.MAX_VALUE;

        @dza
        public qj8.g M = qj8.g.NotUsed;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[qj8.e.values().length];
                try {
                    iArr[qj8.e.Measuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[qj8.e.LayingOut.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
                int[] iArr2 = new int[qj8.g.values().length];
                try {
                    iArr2[qj8.g.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[qj8.g.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                b = iArr2;
            }
        }

        /* JADX INFO: renamed from: vj8$b$b, reason: collision with other inner class name */
        public static final class C0742b extends ah8 implements dm6<u1h> {

            /* JADX INFO: renamed from: vj8$b$b$a */
            public static final class a extends ah8 implements gm6<um, u1h> {
                public static final a a = new a();

                public a() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                    invoke2(umVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza um umVar) {
                    umVar.getAlignmentLines().setUsedDuringParentLayout$ui_release(false);
                }
            }

            /* JADX INFO: renamed from: vj8$b$b$b, reason: collision with other inner class name */
            public static final class C0743b extends ah8 implements gm6<um, u1h> {
                public static final C0743b a = new C0743b();

                public C0743b() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                    invoke2(umVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza um umVar) {
                    umVar.getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(umVar.getAlignmentLines().getUsedDuringParentLayout$ui_release());
                }
            }

            public C0742b() {
                super(0);
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.this.clearPlaceOrder();
                b.this.forEachChildAlignmentLinesOwner(a.a);
                b.this.getInnerCoordinator().getMeasureResult$ui_release().placeChildren();
                b.this.checkChildrenPlaceOrderForUpdates();
                b.this.forEachChildAlignmentLinesOwner(C0743b.a);
            }
        }

        public static final class c extends ah8 implements dm6<u1h> {
            public final /* synthetic */ vj8 a;
            public final /* synthetic */ b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(vj8 vj8Var, b bVar) {
                super(0);
                this.a = vj8Var;
                this.b = bVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                t.a placementScope;
                nxa wrappedBy$ui_release = this.a.getOuterCoordinator().getWrappedBy$ui_release();
                if (wrappedBy$ui_release == null || (placementScope = wrappedBy$ui_release.getPlacementScope()) == null) {
                    placementScope = uj8.requireOwner(this.a.a).getPlacementScope();
                }
                t.a aVar = placementScope;
                b bVar = this.b;
                vj8 vj8Var = this.a;
                gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var = bVar.r1;
                gx6 gx6Var = bVar.s1;
                if (gx6Var != null) {
                    aVar.m699placeWithLayeraW9wM(vj8Var.getOuterCoordinator(), bVar.t1, gx6Var, bVar.u1);
                } else if (gm6Var == null) {
                    aVar.m690place70tqf50(vj8Var.getOuterCoordinator(), bVar.t1, bVar.u1);
                } else {
                    aVar.m698placeWithLayeraW9wM(vj8Var.getOuterCoordinator(), bVar.t1, bVar.u1, gm6Var);
                }
            }
        }

        public static final class d extends ah8 implements gm6<um, u1h> {
            public static final d a = new d();

            public d() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(um umVar) {
                invoke2(umVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza um umVar) {
                umVar.getAlignmentLines().setUsedDuringParentMeasurement$ui_release(false);
            }
        }

        public b() {
            gu7.a aVar = gu7.b;
            this.Q = aVar.m2089getZeronOccac();
            this.g1 = true;
            this.k1 = new rj8(this);
            this.l1 = new pqa<>(new b[16], 0);
            this.m1 = true;
            this.o1 = new C0742b();
            this.t1 = aVar.m2089getZeronOccac();
            this.v1 = new c(vj8.this, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkChildrenPlaceOrderForUpdates() {
            qj8 qj8Var = vj8.this.a;
            pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (qj8Var2.getMeasurePassDelegate$ui_release().C != qj8Var2.getPlaceOrder$ui_release()) {
                        qj8Var.onZSortedChildrenInvalidated$ui_release();
                        qj8Var.invalidateLayer$ui_release();
                        if (qj8Var2.getPlaceOrder$ui_release() == Integer.MAX_VALUE) {
                            qj8Var2.getMeasurePassDelegate$ui_release().markSubtreeAsNotPlaced();
                        }
                    }
                    i++;
                } while (i < size);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clearPlaceOrder() {
            vj8.this.k = 0;
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    b measurePassDelegate$ui_release = content[i].getMeasurePassDelegate$ui_release();
                    measurePassDelegate$ui_release.C = measurePassDelegate$ui_release.F;
                    measurePassDelegate$ui_release.F = Integer.MAX_VALUE;
                    measurePassDelegate$ui_release.j1 = false;
                    if (measurePassDelegate$ui_release.M == qj8.g.InLayoutBlock) {
                        measurePassDelegate$ui_release.M = qj8.g.NotUsed;
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void forEachChildDelegate(gm6<? super b, u1h> gm6Var) {
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    gm6Var.invoke(content[i].getMeasurePassDelegate$ui_release());
                    i++;
                } while (i < size);
            }
        }

        private final void markNodeAndSubtreeAsPlaced() {
            boolean zIsPlaced = isPlaced();
            setPlaced$ui_release(true);
            qj8 qj8Var = vj8.this.a;
            if (!zIsPlaced) {
                if (qj8Var.getMeasurePending$ui_release()) {
                    qj8.requestRemeasure$ui_release$default(qj8Var, true, false, false, 6, null);
                } else if (qj8Var.getLookaheadMeasurePending$ui_release()) {
                    qj8.requestLookaheadRemeasure$ui_release$default(qj8Var, true, false, false, 6, null);
                }
            }
            nxa wrapped$ui_release = qj8Var.getInnerCoordinator$ui_release().getWrapped$ui_release();
            for (nxa outerCoordinator$ui_release = qj8Var.getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
                if (outerCoordinator$ui_release.getLastLayerDrawingWasSkipped$ui_release()) {
                    outerCoordinator$ui_release.invalidateLayer();
                }
            }
            pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (qj8Var2.getPlaceOrder$ui_release() != Integer.MAX_VALUE) {
                        qj8Var2.getMeasurePassDelegate$ui_release().markNodeAndSubtreeAsPlaced();
                        qj8Var.rescheduleRemeasureOrRelayout$ui_release(qj8Var2);
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void markSubtreeAsNotPlaced() {
            if (isPlaced()) {
                int i = 0;
                setPlaced$ui_release(false);
                qj8 qj8Var = vj8.this.a;
                nxa wrapped$ui_release = qj8Var.getInnerCoordinator$ui_release().getWrapped$ui_release();
                for (nxa outerCoordinator$ui_release = qj8Var.getOuterCoordinator$ui_release(); !t08.areEqual(outerCoordinator$ui_release, wrapped$ui_release) && outerCoordinator$ui_release != null; outerCoordinator$ui_release = outerCoordinator$ui_release.getWrapped$ui_release()) {
                    outerCoordinator$ui_release.releaseLayer();
                }
                pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
                int size = pqaVar.getSize();
                if (size > 0) {
                    qj8[] content = pqaVar.getContent();
                    do {
                        content[i].getMeasurePassDelegate$ui_release().markSubtreeAsNotPlaced();
                        i++;
                    } while (i < size);
                }
            }
        }

        private final void onBeforeLayoutChildren() {
            qj8 qj8Var = vj8.this.a;
            vj8 vj8Var = vj8.this;
            pqa<qj8> pqaVar = qj8Var.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (qj8Var2.getMeasurePending$ui_release() && qj8Var2.getMeasuredByParent$ui_release() == qj8.g.InMeasureBlock && qj8.m3983remeasure_Sx5XlM$ui_release$default(qj8Var2, null, 1, null)) {
                        qj8.requestRemeasure$ui_release$default(vj8Var.a, false, false, false, 7, null);
                    }
                    i++;
                } while (i < size);
            }
        }

        private final void onIntrinsicsQueried() {
            qj8.g intrinsicsUsageByParent$ui_release;
            qj8.requestRemeasure$ui_release$default(vj8.this.a, false, false, false, 7, null);
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (parent$ui_release == null || vj8.this.a.getIntrinsicsUsageByParent$ui_release() != qj8.g.NotUsed) {
                return;
            }
            qj8 qj8Var = vj8.this.a;
            int i = a.a[parent$ui_release.getLayoutState$ui_release().ordinal()];
            if (i != 1) {
                intrinsicsUsageByParent$ui_release = i != 2 ? parent$ui_release.getIntrinsicsUsageByParent$ui_release() : qj8.g.InLayoutBlock;
            } else {
                intrinsicsUsageByParent$ui_release = qj8.g.InMeasureBlock;
            }
            qj8Var.setIntrinsicsUsageByParent$ui_release(intrinsicsUsageByParent$ui_release);
        }

        /* JADX INFO: renamed from: placeOuterCoordinator-MLgxB_4, reason: not valid java name */
        private final void m4906placeOuterCoordinatorMLgxB_4(long j, float f, gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, gx6 gx6Var) {
            if (vj8.this.a.isDeactivated()) {
                op7.throwIllegalArgumentException("place is called on a deactivated node");
            }
            vj8.this.c = qj8.e.LayingOut;
            this.Q = j;
            this.Z = f;
            this.X = gm6Var;
            this.Y = gx6Var;
            this.L = true;
            this.q1 = false;
            gtb gtbVarRequireOwner = uj8.requireOwner(vj8.this.a);
            if (vj8.this.getLayoutPending$ui_release() || !isPlaced()) {
                getAlignmentLines().setUsedByModifierLayout$ui_release(false);
                vj8.this.setCoordinatesAccessedDuringModifierPlacement(false);
                this.r1 = gm6Var;
                this.t1 = j;
                this.u1 = f;
                this.s1 = gx6Var;
                gtbVarRequireOwner.getSnapshotObserver().observeLayoutModifierSnapshotReads$ui_release(vj8.this.a, false, this.v1);
            } else {
                vj8.this.getOuterCoordinator().m3514placeSelfApparentToRealOffsetMLgxB_4(j, f, gm6Var, gx6Var);
                onNodePlaced$ui_release();
            }
            vj8.this.c = qj8.e.Idle;
        }

        /* JADX INFO: renamed from: placeSelf-MLgxB_4, reason: not valid java name */
        private final void m4907placeSelfMLgxB_4(long j, float f, gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var, gx6 gx6Var) {
            t.a placementScope;
            this.j1 = true;
            if (!gu7.m2078equalsimpl0(j, this.Q) || this.w1) {
                if (vj8.this.getCoordinatesAccessedDuringModifierPlacement() || vj8.this.getCoordinatesAccessedDuringPlacement() || this.w1) {
                    vj8.this.e = true;
                    this.w1 = false;
                }
                notifyChildrenUsingCoordinatesWhilePlacing();
            }
            if (wj8.isOutMostLookaheadRoot(vj8.this.a)) {
                nxa wrappedBy$ui_release = vj8.this.getOuterCoordinator().getWrappedBy$ui_release();
                if (wrappedBy$ui_release == null || (placementScope = wrappedBy$ui_release.getPlacementScope()) == null) {
                    placementScope = uj8.requireOwner(vj8.this.a).getPlacementScope();
                }
                t.a aVar = placementScope;
                vj8 vj8Var = vj8.this;
                a lookaheadPassDelegate$ui_release = vj8Var.getLookaheadPassDelegate$ui_release();
                t08.checkNotNull(lookaheadPassDelegate$ui_release);
                qj8 parent$ui_release = vj8Var.a.getParent$ui_release();
                if (parent$ui_release != null) {
                    parent$ui_release.getLayoutDelegate$ui_release().j = 0;
                }
                lookaheadPassDelegate$ui_release.setPlaceOrder$ui_release(Integer.MAX_VALUE);
                t.a.place$default(aVar, lookaheadPassDelegate$ui_release, gu7.m2079getXimpl(j), gu7.m2080getYimpl(j), 0.0f, 4, null);
            }
            a lookaheadPassDelegate$ui_release2 = vj8.this.getLookaheadPassDelegate$ui_release();
            if ((lookaheadPassDelegate$ui_release2 == null || lookaheadPassDelegate$ui_release2.getPlacedOnce$ui_release()) ? false : true) {
                op7.throwIllegalStateException("Error: Placement happened before lookahead.");
            }
            m4906placeOuterCoordinatorMLgxB_4(j, f, gm6Var, gx6Var);
        }

        private final void trackMeasurementByParent(qj8 qj8Var) {
            qj8.g gVar;
            qj8 parent$ui_release = qj8Var.getParent$ui_release();
            if (parent$ui_release == null) {
                this.M = qj8.g.NotUsed;
                return;
            }
            if (!(this.M == qj8.g.NotUsed || qj8Var.getCanMultiMeasure$ui_release())) {
                op7.throwIllegalStateException(wj8.a);
            }
            int i = a.a[parent$ui_release.getLayoutState$ui_release().ordinal()];
            if (i == 1) {
                gVar = qj8.g.InMeasureBlock;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + parent$ui_release.getLayoutState$ui_release());
                }
                gVar = qj8.g.InLayoutBlock;
            }
            this.M = gVar;
        }

        @Override // defpackage.um
        @dza
        public Map<pm, Integer> calculateAlignmentLines() {
            if (!this.N) {
                if (vj8.this.getLayoutState$ui_release() == qj8.e.Measuring) {
                    getAlignmentLines().setUsedByModifierMeasurement$ui_release(true);
                    if (getAlignmentLines().getDirty$ui_release()) {
                        vj8.this.markLayoutPending$ui_release();
                    }
                } else {
                    getAlignmentLines().setUsedByModifierLayout$ui_release(true);
                }
            }
            getInnerCoordinator().setPlacingForAlignment$ui_release(true);
            layoutChildren();
            getInnerCoordinator().setPlacingForAlignment$ui_release(false);
            return getAlignmentLines().getLastCalculation();
        }

        @Override // androidx.compose.ui.layout.t
        public void d(long j, float f, @k1b gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            m4907placeSelfMLgxB_4(j, f, gm6Var, null);
        }

        @Override // androidx.compose.ui.layout.t
        public void e(long j, float f, @dza gx6 gx6Var) {
            m4907placeSelfMLgxB_4(j, f, null, gx6Var);
        }

        @Override // defpackage.um
        public void forEachChildAlignmentLinesOwner(@dza gm6<? super um, u1h> gm6Var) {
            pqa<qj8> pqaVar = vj8.this.a.get_children$ui_release();
            int size = pqaVar.getSize();
            if (size > 0) {
                qj8[] content = pqaVar.getContent();
                int i = 0;
                do {
                    gm6Var.invoke(content[i].getLayoutDelegate$ui_release().getAlignmentLinesOwner$ui_release());
                    i++;
                } while (i < size);
            }
        }

        @Override // defpackage.oy9
        public int get(@dza pm pmVar) {
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if ((parent$ui_release != null ? parent$ui_release.getLayoutState$ui_release() : null) == qj8.e.Measuring) {
                getAlignmentLines().setUsedDuringParentMeasurement$ui_release(true);
            } else {
                qj8 parent$ui_release2 = vj8.this.a.getParent$ui_release();
                if ((parent$ui_release2 != null ? parent$ui_release2.getLayoutState$ui_release() : null) == qj8.e.LayingOut) {
                    getAlignmentLines().setUsedDuringParentLayout$ui_release(true);
                }
            }
            this.N = true;
            int i = vj8.this.getOuterCoordinator().get(pmVar);
            this.N = false;
            return i;
        }

        @Override // defpackage.um
        @dza
        public tm getAlignmentLines() {
            return this.k1;
        }

        @dza
        public final List<b> getChildDelegates$ui_release() {
            vj8.this.a.updateChildrenIfDirty$ui_release();
            if (!this.m1) {
                return this.l1.asMutableList();
            }
            qj8 qj8Var = vj8.this.a;
            pqa<b> pqaVar = this.l1;
            pqa<qj8> pqaVar2 = qj8Var.get_children$ui_release();
            int size = pqaVar2.getSize();
            if (size > 0) {
                qj8[] content = pqaVar2.getContent();
                int i = 0;
                do {
                    qj8 qj8Var2 = content[i];
                    if (pqaVar.getSize() <= i) {
                        pqaVar.add(qj8Var2.getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release());
                    } else {
                        pqaVar.set(i, qj8Var2.getLayoutDelegate$ui_release().getMeasurePassDelegate$ui_release());
                    }
                    i++;
                } while (i < size);
            }
            pqaVar.removeRange(qj8Var.getChildren$ui_release().size(), pqaVar.getSize());
            this.m1 = false;
            return this.l1.asMutableList();
        }

        public final boolean getChildDelegatesDirty$ui_release() {
            return this.m1;
        }

        public final boolean getDuringAlignmentLinesQuery$ui_release() {
            return this.N;
        }

        @Override // defpackage.um
        @dza
        public nxa getInnerCoordinator() {
            return vj8.this.a.getInnerCoordinator$ui_release();
        }

        @k1b
        /* JADX INFO: renamed from: getLastConstraints-DWUhwKw, reason: not valid java name */
        public final ku2 m4908getLastConstraintsDWUhwKw() {
            if (this.H) {
                return ku2.m2950boximpl(c());
            }
            return null;
        }

        public final boolean getLayingOutChildren() {
            return this.n1;
        }

        @dza
        public final qj8.g getMeasuredByParent$ui_release() {
            return this.M;
        }

        @Override // androidx.compose.ui.layout.t, defpackage.oy9
        public int getMeasuredHeight() {
            return vj8.this.getOuterCoordinator().getMeasuredHeight();
        }

        @Override // androidx.compose.ui.layout.t, defpackage.oy9
        public int getMeasuredWidth() {
            return vj8.this.getOuterCoordinator().getMeasuredWidth();
        }

        @Override // defpackage.um
        @k1b
        public um getParentAlignmentLinesOwner() {
            vj8 layoutDelegate$ui_release;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (parent$ui_release == null || (layoutDelegate$ui_release = parent$ui_release.getLayoutDelegate$ui_release()) == null) {
                return null;
            }
            return layoutDelegate$ui_release.getAlignmentLinesOwner$ui_release();
        }

        @Override // defpackage.oy9, defpackage.l08
        @k1b
        public Object getParentData() {
            return this.h1;
        }

        public final int getPlaceOrder$ui_release() {
            return this.F;
        }

        public final int getPreviousPlaceOrder$ui_release() {
            return this.C;
        }

        public final float getZIndex$ui_release() {
            return this.p1;
        }

        public final void invalidateIntrinsicsParent(boolean z) {
            qj8 qj8Var;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            qj8.g intrinsicsUsageByParent$ui_release = vj8.this.a.getIntrinsicsUsageByParent$ui_release();
            if (parent$ui_release == null || intrinsicsUsageByParent$ui_release == qj8.g.NotUsed) {
                return;
            }
            do {
                qj8Var = parent$ui_release;
                if (qj8Var.getIntrinsicsUsageByParent$ui_release() != intrinsicsUsageByParent$ui_release) {
                    break;
                } else {
                    parent$ui_release = qj8Var.getParent$ui_release();
                }
            } while (parent$ui_release != null);
            int i = a.b[intrinsicsUsageByParent$ui_release.ordinal()];
            if (i == 1) {
                qj8.requestRemeasure$ui_release$default(qj8Var, z, false, false, 6, null);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                qj8Var.requestRelayout$ui_release(z);
            }
        }

        public final void invalidateParentData() {
            this.g1 = true;
        }

        @Override // defpackage.um
        public boolean isPlaced() {
            return this.i1;
        }

        public final boolean isPlacedByParent() {
            return this.j1;
        }

        @Override // defpackage.tja
        public boolean isPlacedUnderMotionFrameOfReference() {
            return this.x1;
        }

        @Override // defpackage.um
        public void layoutChildren() {
            this.n1 = true;
            getAlignmentLines().recalculateQueryOwner();
            if (vj8.this.getLayoutPending$ui_release()) {
                onBeforeLayoutChildren();
            }
            if (vj8.this.f || (!this.N && !getInnerCoordinator().isPlacingForAlignment$ui_release() && vj8.this.getLayoutPending$ui_release())) {
                vj8.this.e = false;
                qj8.e layoutState$ui_release = vj8.this.getLayoutState$ui_release();
                vj8.this.c = qj8.e.LayingOut;
                vj8.this.setCoordinatesAccessedDuringPlacement(false);
                qj8 qj8Var = vj8.this.a;
                uj8.requireOwner(qj8Var).getSnapshotObserver().observeLayoutSnapshotReads$ui_release(qj8Var, false, this.o1);
                vj8.this.c = layoutState$ui_release;
                if (getInnerCoordinator().isPlacingForAlignment$ui_release() && vj8.this.getCoordinatesAccessedDuringPlacement()) {
                    requestLayout();
                }
                vj8.this.f = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout$ui_release()) {
                getAlignmentLines().setPreviousUsedDuringParentLayout$ui_release(true);
            }
            if (getAlignmentLines().getDirty$ui_release() && getAlignmentLines().getRequired$ui_release()) {
                getAlignmentLines().recalculate();
            }
            this.n1 = false;
        }

        public final void markDetachedFromParentLookaheadPass$ui_release() {
            vj8.this.b = true;
        }

        @Override // defpackage.l08
        public int maxIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return vj8.this.getOuterCoordinator().maxIntrinsicHeight(i);
        }

        @Override // defpackage.l08
        public int maxIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return vj8.this.getOuterCoordinator().maxIntrinsicWidth(i);
        }

        @Override // defpackage.fy9
        @dza
        /* JADX INFO: renamed from: measure-BRTryo0 */
        public t mo1911measureBRTryo0(long j) {
            qj8.g intrinsicsUsageByParent$ui_release = vj8.this.a.getIntrinsicsUsageByParent$ui_release();
            qj8.g gVar = qj8.g.NotUsed;
            if (intrinsicsUsageByParent$ui_release == gVar) {
                vj8.this.a.clearSubtreeIntrinsicsUsage$ui_release();
            }
            if (wj8.isOutMostLookaheadRoot(vj8.this.a)) {
                a lookaheadPassDelegate$ui_release = vj8.this.getLookaheadPassDelegate$ui_release();
                t08.checkNotNull(lookaheadPassDelegate$ui_release);
                lookaheadPassDelegate$ui_release.setMeasuredByParent$ui_release(gVar);
                lookaheadPassDelegate$ui_release.mo1911measureBRTryo0(j);
            }
            trackMeasurementByParent(vj8.this.a);
            m4909remeasureBRTryo0(j);
            return this;
        }

        public final void measureBasedOnLookahead() {
            a lookaheadPassDelegate$ui_release = vj8.this.getLookaheadPassDelegate$ui_release();
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            if (parent$ui_release == null) {
                op7.throwIllegalStateExceptionForNullCheck("layoutNode parent is not set");
                throw new bg8();
            }
            if (lookaheadPassDelegate$ui_release == null) {
                op7.throwIllegalStateExceptionForNullCheck("invalid lookaheadDelegate");
                throw new bg8();
            }
            if (lookaheadPassDelegate$ui_release.getMeasuredByParent$ui_release() == qj8.g.InMeasureBlock && parent$ui_release.getLayoutState$ui_release() == qj8.e.Measuring) {
                ku2 ku2VarM4903getLastConstraintsDWUhwKw = lookaheadPassDelegate$ui_release.m4903getLastConstraintsDWUhwKw();
                t08.checkNotNull(ku2VarM4903getLastConstraintsDWUhwKw);
                mo1911measureBRTryo0(ku2VarM4903getLastConstraintsDWUhwKw.m2968unboximpl());
            } else if (lookaheadPassDelegate$ui_release.getMeasuredByParent$ui_release() == qj8.g.InLayoutBlock && parent$ui_release.getLayoutState$ui_release() == qj8.e.LayingOut) {
                ku2 ku2VarM4903getLastConstraintsDWUhwKw2 = lookaheadPassDelegate$ui_release.m4903getLastConstraintsDWUhwKw();
                t08.checkNotNull(ku2VarM4903getLastConstraintsDWUhwKw2);
                mo1911measureBRTryo0(ku2VarM4903getLastConstraintsDWUhwKw2.m2968unboximpl());
            }
        }

        @Override // defpackage.l08
        public int minIntrinsicHeight(int i) {
            onIntrinsicsQueried();
            return vj8.this.getOuterCoordinator().minIntrinsicHeight(i);
        }

        @Override // defpackage.l08
        public int minIntrinsicWidth(int i) {
            onIntrinsicsQueried();
            return vj8.this.getOuterCoordinator().minIntrinsicWidth(i);
        }

        public final void notifyChildrenUsingCoordinatesWhilePlacing() {
            pqa<qj8> pqaVar;
            int size;
            if (vj8.this.getChildrenAccessingCoordinatesDuringPlacement() <= 0 || (size = (pqaVar = vj8.this.a.get_children$ui_release()).getSize()) <= 0) {
                return;
            }
            qj8[] content = pqaVar.getContent();
            int i = 0;
            do {
                qj8 qj8Var = content[i];
                vj8 layoutDelegate$ui_release = qj8Var.getLayoutDelegate$ui_release();
                if ((layoutDelegate$ui_release.getCoordinatesAccessedDuringPlacement() || layoutDelegate$ui_release.getCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate$ui_release.getLayoutPending$ui_release()) {
                    qj8.requestRelayout$ui_release$default(qj8Var, false, 1, null);
                }
                layoutDelegate$ui_release.getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                i++;
            } while (i < size);
        }

        public final void onNodeDetached() {
            this.F = Integer.MAX_VALUE;
            this.C = Integer.MAX_VALUE;
            setPlaced$ui_release(false);
        }

        public final void onNodePlaced$ui_release() {
            this.q1 = true;
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            float zIndex = getInnerCoordinator().getZIndex();
            qj8 qj8Var = vj8.this.a;
            nxa outerCoordinator$ui_release = qj8Var.getOuterCoordinator$ui_release();
            nxa innerCoordinator$ui_release = qj8Var.getInnerCoordinator$ui_release();
            while (outerCoordinator$ui_release != innerCoordinator$ui_release) {
                t08.checkNotNull(outerCoordinator$ui_release, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                kj8 kj8Var = (kj8) outerCoordinator$ui_release;
                zIndex += kj8Var.getZIndex();
                outerCoordinator$ui_release = kj8Var.getWrapped$ui_release();
            }
            if (zIndex != this.p1) {
                this.p1 = zIndex;
                if (parent$ui_release != null) {
                    parent$ui_release.onZSortedChildrenInvalidated$ui_release();
                }
                if (parent$ui_release != null) {
                    parent$ui_release.invalidateLayer$ui_release();
                }
            }
            if (!isPlaced()) {
                if (parent$ui_release != null) {
                    parent$ui_release.invalidateLayer$ui_release();
                }
                markNodeAndSubtreeAsPlaced();
                if (this.m && parent$ui_release != null) {
                    qj8.requestRelayout$ui_release$default(parent$ui_release, false, 1, null);
                }
            }
            if (parent$ui_release == null) {
                this.F = 0;
            } else if (!this.m && parent$ui_release.getLayoutState$ui_release() == qj8.e.LayingOut) {
                if (!(this.F == Integer.MAX_VALUE)) {
                    op7.throwIllegalStateException("Place was called on a node which was placed already");
                }
                this.F = parent$ui_release.getLayoutDelegate$ui_release().k;
                parent$ui_release.getLayoutDelegate$ui_release().k++;
            }
            layoutChildren();
        }

        public final void placeBasedOnLookahead() {
            a lookaheadPassDelegate$ui_release = vj8.this.getLookaheadPassDelegate$ui_release();
            if (lookaheadPassDelegate$ui_release != null) {
                m4907placeSelfMLgxB_4(lookaheadPassDelegate$ui_release.m4904getLastPositionnOccac$ui_release(), lookaheadPassDelegate$ui_release.getLastZIndex$ui_release(), lookaheadPassDelegate$ui_release.getLastLayerBlock$ui_release(), lookaheadPassDelegate$ui_release.getLastExplicitLayer$ui_release());
            } else {
                op7.throwIllegalStateExceptionForNullCheck("invalid lookaheadDelegate");
                throw new bg8();
            }
        }

        /* JADX INFO: renamed from: remeasure-BRTryo0, reason: not valid java name */
        public final boolean m4909remeasureBRTryo0(long j) {
            if (vj8.this.a.isDeactivated()) {
                op7.throwIllegalArgumentException("measure is called on a deactivated node");
            }
            gtb gtbVarRequireOwner = uj8.requireOwner(vj8.this.a);
            qj8 parent$ui_release = vj8.this.a.getParent$ui_release();
            boolean z = true;
            vj8.this.a.setCanMultiMeasure$ui_release(vj8.this.a.getCanMultiMeasure$ui_release() || (parent$ui_release != null && parent$ui_release.getCanMultiMeasure$ui_release()));
            if (!vj8.this.a.getMeasurePending$ui_release() && ku2.m2955equalsimpl0(c(), j)) {
                gtb.forceMeasureTheSubtree$default(gtbVarRequireOwner, vj8.this.a, false, 2, null);
                vj8.this.a.resetSubtreeIntrinsicsUsage$ui_release();
                return false;
            }
            getAlignmentLines().setUsedByModifierMeasurement$ui_release(false);
            forEachChildAlignmentLinesOwner(d.a);
            this.H = true;
            long jMo1626getSizeYbymL2g = vj8.this.getOuterCoordinator().mo1626getSizeYbymL2g();
            g(j);
            vj8.this.m4899performMeasureBRTryo0(j);
            if (xu7.m5246equalsimpl0(vj8.this.getOuterCoordinator().mo1626getSizeYbymL2g(), jMo1626getSizeYbymL2g) && vj8.this.getOuterCoordinator().getWidth() == getWidth() && vj8.this.getOuterCoordinator().getHeight() == getHeight()) {
                z = false;
            }
            f(yu7.IntSize(vj8.this.getOuterCoordinator().getWidth(), vj8.this.getOuterCoordinator().getHeight()));
            return z;
        }

        public final void replace() {
            qj8 parent$ui_release;
            try {
                this.m = true;
                if (!this.L) {
                    op7.throwIllegalStateException("replace called on unplaced item");
                }
                boolean zIsPlaced = isPlaced();
                m4906placeOuterCoordinatorMLgxB_4(this.Q, this.Z, this.X, this.Y);
                if (zIsPlaced && !this.q1 && (parent$ui_release = vj8.this.a.getParent$ui_release()) != null) {
                    qj8.requestRelayout$ui_release$default(parent$ui_release, false, 1, null);
                }
            } finally {
                this.m = false;
            }
        }

        @Override // defpackage.um
        public void requestLayout() {
            qj8.requestRelayout$ui_release$default(vj8.this.a, false, 1, null);
        }

        @Override // defpackage.um
        public void requestMeasure() {
            qj8.requestRemeasure$ui_release$default(vj8.this.a, false, false, false, 7, null);
        }

        public final void setChildDelegatesDirty$ui_release(boolean z) {
            this.m1 = z;
        }

        public final void setDuringAlignmentLinesQuery$ui_release(boolean z) {
            this.N = z;
        }

        public final void setMeasuredByParent$ui_release(@dza qj8.g gVar) {
            this.M = gVar;
        }

        public void setPlaced$ui_release(boolean z) {
            this.i1 = z;
        }

        public final void setPlacedByParent$ui_release(boolean z) {
            this.j1 = z;
        }

        @Override // defpackage.tja
        public void setPlacedUnderMotionFrameOfReference(boolean z) {
            boolean zIsPlacedUnderMotionFrameOfReference = vj8.this.getOuterCoordinator().isPlacedUnderMotionFrameOfReference();
            if (z != zIsPlacedUnderMotionFrameOfReference) {
                vj8.this.getOuterCoordinator().setPlacedUnderMotionFrameOfReference(zIsPlacedUnderMotionFrameOfReference);
                this.w1 = true;
            }
            this.x1 = z;
        }

        public final boolean updateParentData() {
            if ((getParentData() == null && vj8.this.getOuterCoordinator().getParentData() == null) || !this.g1) {
                return false;
            }
            this.g1 = false;
            this.h1 = vj8.this.getOuterCoordinator().getParentData();
            return true;
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j) {
            super(0);
            this.b = j;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            c99 lookaheadDelegate = vj8.this.getOuterCoordinator().getLookaheadDelegate();
            t08.checkNotNull(lookaheadDelegate);
            lookaheadDelegate.mo1911measureBRTryo0(this.b);
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            vj8.this.getOuterCoordinator().mo1911measureBRTryo0(vj8.this.t);
        }
    }

    public vj8(@dza qj8 qj8Var) {
        this.a = qj8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: performLookaheadMeasure-BRTryo0, reason: not valid java name */
    public final void m4898performLookaheadMeasureBRTryo0(long j) {
        this.c = qj8.e.LookaheadMeasuring;
        this.g = false;
        itb.observeMeasureSnapshotReads$ui_release$default(uj8.requireOwner(this.a).getSnapshotObserver(), this.a, false, new c(j), 2, null);
        markLookaheadLayoutPending$ui_release();
        if (wj8.isOutMostLookaheadRoot(this.a)) {
            markLayoutPending$ui_release();
        } else {
            markMeasurePending$ui_release();
        }
        this.c = qj8.e.Idle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: performMeasure-BRTryo0, reason: not valid java name */
    public final void m4899performMeasureBRTryo0(long j) {
        qj8.e eVar = this.c;
        qj8.e eVar2 = qj8.e.Idle;
        if (!(eVar == eVar2)) {
            op7.throwIllegalStateException("layout state is not idle before measure starts");
        }
        qj8.e eVar3 = qj8.e.Measuring;
        this.c = eVar3;
        this.d = false;
        this.t = j;
        uj8.requireOwner(this.a).getSnapshotObserver().observeMeasureSnapshotReads$ui_release(this.a, false, this.u);
        if (this.c == eVar3) {
            markLayoutPending$ui_release();
            this.c = eVar2;
        }
    }

    public final void ensureLookaheadDelegateCreated$ui_release() {
        if (this.s == null) {
            this.s = new a();
        }
    }

    @dza
    public final um getAlignmentLinesOwner$ui_release() {
        return this.r;
    }

    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.n;
    }

    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.q;
    }

    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.m;
    }

    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.l;
    }

    public final boolean getDetachedFromParentLookaheadPass$ui_release() {
        return this.b;
    }

    public final int getHeight$ui_release() {
        return this.r.getHeight();
    }

    @k1b
    /* JADX INFO: renamed from: getLastConstraints-DWUhwKw, reason: not valid java name */
    public final ku2 m4900getLastConstraintsDWUhwKw() {
        return this.r.m4908getLastConstraintsDWUhwKw();
    }

    @k1b
    /* JADX INFO: renamed from: getLastLookaheadConstraints-DWUhwKw, reason: not valid java name */
    public final ku2 m4901getLastLookaheadConstraintsDWUhwKw() {
        a aVar = this.s;
        if (aVar != null) {
            return aVar.m4903getLastConstraintsDWUhwKw();
        }
        return null;
    }

    public final boolean getLayoutPending$ui_release() {
        return this.e;
    }

    @dza
    public final qj8.e getLayoutState$ui_release() {
        return this.c;
    }

    @k1b
    public final um getLookaheadAlignmentLinesOwner$ui_release() {
        return this.s;
    }

    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.p;
    }

    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.o;
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
        return this.h;
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
        return this.g;
    }

    @k1b
    public final a getLookaheadPassDelegate$ui_release() {
        return this.s;
    }

    @dza
    public final b getMeasurePassDelegate$ui_release() {
        return this.r;
    }

    public final boolean getMeasurePending$ui_release() {
        return this.d;
    }

    @dza
    public final nxa getOuterCoordinator() {
        return this.a.getNodes$ui_release().getOuterCoordinator$ui_release();
    }

    public final int getWidth$ui_release() {
        return this.r.getWidth();
    }

    public final void invalidateParentData() {
        this.r.invalidateParentData();
        a aVar = this.s;
        if (aVar != null) {
            aVar.invalidateParentData();
        }
    }

    public final void markChildrenDirty() {
        this.r.setChildDelegatesDirty$ui_release(true);
        a aVar = this.s;
        if (aVar != null) {
            aVar.setChildDelegatesDirty$ui_release(true);
        }
    }

    public final void markLayoutPending$ui_release() {
        this.e = true;
        this.f = true;
    }

    public final void markLookaheadLayoutPending$ui_release() {
        this.h = true;
        this.i = true;
    }

    public final void markLookaheadMeasurePending$ui_release() {
        this.g = true;
    }

    public final void markMeasurePending$ui_release() {
        this.d = true;
    }

    public final void onCoordinatesUsed() {
        qj8.e layoutState$ui_release = this.a.getLayoutState$ui_release();
        if (layoutState$ui_release == qj8.e.LayingOut || layoutState$ui_release == qj8.e.LookaheadLayingOut) {
            if (this.r.getLayingOutChildren()) {
                setCoordinatesAccessedDuringPlacement(true);
            } else {
                setCoordinatesAccessedDuringModifierPlacement(true);
            }
        }
        if (layoutState$ui_release == qj8.e.LookaheadLayingOut) {
            a aVar = this.s;
            if (aVar == null || !aVar.getLayingOutChildren()) {
                setLookaheadCoordinatesAccessedDuringModifierPlacement(true);
            } else {
                setLookaheadCoordinatesAccessedDuringPlacement(true);
            }
        }
    }

    public final void resetAlignmentLines() {
        tm alignmentLines;
        this.r.getAlignmentLines().reset$ui_release();
        a aVar = this.s;
        if (aVar == null || (alignmentLines = aVar.getAlignmentLines()) == null) {
            return;
        }
        alignmentLines.reset$ui_release();
    }

    public final void setChildrenAccessingCoordinatesDuringPlacement(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            qj8 parent$ui_release = this.a.getParent$ui_release();
            vj8 layoutDelegate$ui_release = parent$ui_release != null ? parent$ui_release.getLayoutDelegate$ui_release() : null;
            if (layoutDelegate$ui_release != null) {
                if (i == 0) {
                    layoutDelegate$ui_release.setChildrenAccessingCoordinatesDuringPlacement(layoutDelegate$ui_release.n - 1);
                } else {
                    layoutDelegate$ui_release.setChildrenAccessingCoordinatesDuringPlacement(layoutDelegate$ui_release.n + 1);
                }
            }
        }
    }

    public final void setChildrenAccessingLookaheadCoordinatesDuringPlacement(int i) {
        int i2 = this.q;
        this.q = i;
        if ((i2 == 0) != (i == 0)) {
            qj8 parent$ui_release = this.a.getParent$ui_release();
            vj8 layoutDelegate$ui_release = parent$ui_release != null ? parent$ui_release.getLayoutDelegate$ui_release() : null;
            if (layoutDelegate$ui_release != null) {
                if (i == 0) {
                    layoutDelegate$ui_release.setChildrenAccessingLookaheadCoordinatesDuringPlacement(layoutDelegate$ui_release.q - 1);
                } else {
                    layoutDelegate$ui_release.setChildrenAccessingLookaheadCoordinatesDuringPlacement(layoutDelegate$ui_release.q + 1);
                }
            }
        }
    }

    public final void setCoordinatesAccessedDuringModifierPlacement(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z && !this.l) {
                setChildrenAccessingCoordinatesDuringPlacement(this.n + 1);
            } else {
                if (z || this.l) {
                    return;
                }
                setChildrenAccessingCoordinatesDuringPlacement(this.n - 1);
            }
        }
    }

    public final void setCoordinatesAccessedDuringPlacement(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z && !this.m) {
                setChildrenAccessingCoordinatesDuringPlacement(this.n + 1);
            } else {
                if (z || this.m) {
                    return;
                }
                setChildrenAccessingCoordinatesDuringPlacement(this.n - 1);
            }
        }
    }

    public final void setLookaheadCoordinatesAccessedDuringModifierPlacement(boolean z) {
        if (this.p != z) {
            this.p = z;
            if (z && !this.o) {
                setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q + 1);
            } else {
                if (z || this.o) {
                    return;
                }
                setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q - 1);
            }
        }
    }

    public final void setLookaheadCoordinatesAccessedDuringPlacement(boolean z) {
        if (this.o != z) {
            this.o = z;
            if (z && !this.p) {
                setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q + 1);
            } else {
                if (z || this.p) {
                    return;
                }
                setChildrenAccessingLookaheadCoordinatesDuringPlacement(this.q - 1);
            }
        }
    }

    public final void updateParentData() {
        qj8 parent$ui_release;
        if (this.r.updateParentData() && (parent$ui_release = this.a.getParent$ui_release()) != null) {
            qj8.requestRemeasure$ui_release$default(parent$ui_release, false, false, false, 7, null);
        }
        a aVar = this.s;
        if (aVar == null || !aVar.updateParentData()) {
            return;
        }
        if (wj8.isOutMostLookaheadRoot(this.a)) {
            qj8 parent$ui_release2 = this.a.getParent$ui_release();
            if (parent$ui_release2 != null) {
                qj8.requestRemeasure$ui_release$default(parent$ui_release2, false, false, false, 7, null);
                return;
            }
            return;
        }
        qj8 parent$ui_release3 = this.a.getParent$ui_release();
        if (parent$ui_release3 != null) {
            qj8.requestLookaheadRemeasure$ui_release$default(parent$ui_release3, false, false, false, 7, null);
        }
    }
}
