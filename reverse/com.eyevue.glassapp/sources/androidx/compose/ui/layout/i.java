package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.c99;
import defpackage.cg4;
import defpackage.crg;
import defpackage.d92;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dof;
import defpackage.drg;
import defpackage.dza;
import defpackage.edf;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.hud;
import defpackage.iy9;
import defpackage.j6f;
import defpackage.jl2;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.jqa;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.lxa;
import defpackage.o7f;
import defpackage.ocd;
import defpackage.oo3;
import defpackage.op7;
import defpackage.oyh;
import defpackage.p9f;
import defpackage.pm;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.t08;
import defpackage.t82;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.uj8;
import defpackage.vj8;
import defpackage.wk2;
import defpackage.wm6;
import defpackage.y82;
import defpackage.yqd;
import defpackage.zl2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 6 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1013:1\n870#1:1051\n870#1:1063\n870#1:1092\n870#1:1097\n1208#2:1014\n1187#2,2:1015\n42#3,7:1017\n53#3,7:1027\n361#4,3:1024\n364#4,4:1034\n361#4,7:1038\n361#4,7:1083\n602#5,6:1045\n609#5:1056\n602#5,6:1057\n609#5:1068\n602#5,8:1069\n1148#6,4:1052\n1148#6,4:1064\n1148#6,2:1077\n1150#6,2:1081\n1148#6,4:1093\n1148#6,4:1098\n1148#6,4:1102\n1855#7,2:1079\n215#8,2:1090\n33#9,6:1106\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n486#1:1051\n556#1:1063\n858#1:1092\n864#1:1097\n400#1:1014\n400#1:1015,2\n429#1:1017,7\n441#1:1027,7\n437#1:1024,3\n437#1:1034,4\n473#1:1038,7\n779#1:1083,7\n485#1:1045,6\n485#1:1056\n543#1:1057,6\n543#1:1068\n583#1:1069,8\n486#1:1052,4\n556#1:1064,4\n607#1:1077,2\n607#1:1081,2\n858#1:1093,4\n864#1:1098,4\n870#1:1102,4\n608#1:1079,2\n847#1:1090,2\n973#1:1106,6\n*E\n"})
public final class i implements zl2 {
    public static final int Z = 8;
    public int Q;
    public int X;

    @dza
    public final qj8 a;

    @k1b
    public jn2 b;

    @dza
    public z c;
    public int d;
    public int e;

    @dza
    public final HashMap<qj8, a> f = new HashMap<>();

    @dza
    public final HashMap<Object, qj8> m = new HashMap<>();

    @dza
    public final c C = new c();

    @dza
    public final b F = new b();

    @dza
    public final HashMap<Object, qj8> H = new HashMap<>();

    @dza
    public final z.a L = new z.a(null, 1, null);

    @dza
    public final Map<Object, y.a> M = new LinkedHashMap();

    @dza
    public final pqa<Object> N = new pqa<>(new Object[16], 0);

    @dza
    public final String Y = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    public final class b implements dof, n {
        public final /* synthetic */ c a;

        public b() {
            this.a = i.this.C;
        }

        @Override // defpackage.cz3
        public float getDensity() {
            return this.a.getDensity();
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return this.a.getFontScale();
        }

        @Override // defpackage.n08
        @dza
        public ti8 getLayoutDirection() {
            return this.a.getLayoutDirection();
        }

        @Override // defpackage.n08
        public boolean isLookingAhead() {
            return this.a.isLookingAhead();
        }

        @Override // androidx.compose.ui.layout.n
        @dza
        public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @dza gm6<? super t.a, u1h> gm6Var) {
            return this.a.layout(i, i2, map, gm6Var);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: roundToPx--R2X_6o */
        public int mo641roundToPxR2X_6o(long j) {
            return this.a.mo641roundToPxR2X_6o(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: roundToPx-0680j_4 */
        public int mo642roundToPx0680j_4(float f) {
            return this.a.mo642roundToPx0680j_4(f);
        }

        @Override // defpackage.dof
        @dza
        public List<fy9> subcompose(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            qj8 qj8Var = (qj8) i.this.m.get(obj);
            List<fy9> childMeasurables$ui_release = qj8Var != null ? qj8Var.getChildMeasurables$ui_release() : null;
            return childMeasurables$ui_release != null ? childMeasurables$ui_release : i.this.postLookaheadSubcompose(obj, wm6Var);
        }

        @Override // defpackage.ld6
        @edf
        /* JADX INFO: renamed from: toDp-GaN1DYA */
        public float mo643toDpGaN1DYA(long j) {
            return this.a.mo643toDpGaN1DYA(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public float mo644toDpu2uoSUM(float f) {
            return this.a.mo644toDpu2uoSUM(f);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDpSize-k-rfVVM */
        public long mo646toDpSizekrfVVM(long j) {
            return this.a.mo646toDpSizekrfVVM(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toPx--R2X_6o */
        public float mo647toPxR2X_6o(long j) {
            return this.a.mo647toPxR2X_6o(j);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toPx-0680j_4 */
        public float mo648toPx0680j_4(float f) {
            return this.a.mo648toPx0680j_4(f);
        }

        @Override // defpackage.cz3
        @dza
        @edf
        public ocd toRect(@dza cg4 cg4Var) {
            return this.a.toRect(cg4Var);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSize-XkaWNTQ */
        public long mo649toSizeXkaWNTQ(long j) {
            return this.a.mo649toSizeXkaWNTQ(j);
        }

        @Override // defpackage.ld6
        @edf
        /* JADX INFO: renamed from: toSp-0xMU5do */
        public long mo650toSp0xMU5do(float f) {
            return this.a.mo650toSp0xMU5do(f);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSp-kPz2Gy4 */
        public long mo651toSpkPz2Gy4(float f) {
            return this.a.mo651toSpkPz2Gy4(f);
        }

        @Override // androidx.compose.ui.layout.n
        @dza
        public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
            return this.a.layout(i, i2, map, gm6Var, gm6Var2);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toDp-u2uoSUM */
        public float mo645toDpu2uoSUM(int i) {
            return this.a.mo645toDpu2uoSUM(i);
        }

        @Override // defpackage.cz3
        @edf
        /* JADX INFO: renamed from: toSp-kPz2Gy4 */
        public long mo652toSpkPz2Gy4(int i) {
            return this.a.mo652toSpkPz2Gy4(i);
        }
    }

    @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1013:1\n341#2:1014\n342#2:1020\n345#2:1022\n42#3,5:1015\n48#3:1021\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n*L\n904#1:1014\n904#1:1020\n904#1:1022\n904#1:1015,5\n904#1:1021\n*E\n"})
    public final class c implements dof {

        @dza
        public ti8 a = ti8.Rtl;
        public float b;
        public float c;

        public static final class a implements jy9 {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ Map<pm, Integer> c;
            public final /* synthetic */ gm6<hud, u1h> d;
            public final /* synthetic */ c e;
            public final /* synthetic */ i f;
            public final /* synthetic */ gm6<t.a, u1h> g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int i, int i2, Map<pm, Integer> map, gm6<? super hud, u1h> gm6Var, c cVar, i iVar, gm6<? super t.a, u1h> gm6Var2) {
                this.a = i;
                this.b = i2;
                this.c = map;
                this.d = gm6Var;
                this.e = cVar;
                this.f = iVar;
                this.g = gm6Var2;
            }

            @Override // defpackage.jy9
            @dza
            public Map<pm, Integer> getAlignmentLines() {
                return this.c;
            }

            @Override // defpackage.jy9
            public int getHeight() {
                return this.b;
            }

            @Override // defpackage.jy9
            @k1b
            public gm6<hud, u1h> getRulers() {
                return this.d;
            }

            @Override // defpackage.jy9
            public int getWidth() {
                return this.a;
            }

            @Override // defpackage.jy9
            public void placeChildren() {
                c99 lookaheadDelegate;
                if (!this.e.isLookingAhead() || (lookaheadDelegate = this.f.a.getInnerCoordinator$ui_release().getLookaheadDelegate()) == null) {
                    this.g.invoke(this.f.a.getInnerCoordinator$ui_release().getPlacementScope());
                } else {
                    this.g.invoke(lookaheadDelegate.getPlacementScope());
                }
            }
        }

        public c() {
        }

        @Override // defpackage.cz3
        public float getDensity() {
            return this.b;
        }

        @Override // defpackage.ld6
        public float getFontScale() {
            return this.c;
        }

        @Override // defpackage.n08
        @dza
        public ti8 getLayoutDirection() {
            return this.a;
        }

        @Override // defpackage.n08
        public boolean isLookingAhead() {
            return i.this.a.getLayoutState$ui_release() == qj8.e.LookaheadLayingOut || i.this.a.getLayoutState$ui_release() == qj8.e.LookaheadMeasuring;
        }

        @Override // androidx.compose.ui.layout.n
        @dza
        public jy9 layout(int i, int i2, @dza Map<pm, Integer> map, @k1b gm6<? super hud, u1h> gm6Var, @dza gm6<? super t.a, u1h> gm6Var2) {
            if (!((i & (-16777216)) == 0 && ((-16777216) & i2) == 0)) {
                op7.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(i, i2, map, gm6Var, this, i.this, gm6Var2);
        }

        public void setDensity(float f) {
            this.b = f;
        }

        public void setFontScale(float f) {
            this.c = f;
        }

        public void setLayoutDirection(@dza ti8 ti8Var) {
            this.a = ti8Var;
        }

        @Override // defpackage.dof
        @dza
        public List<fy9> subcompose(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            return i.this.subcompose(obj, wm6Var);
        }
    }

    @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n1#1,1013:1\n753#2,5:1014\n753#2,5:1019\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n717#1:1014,5\n727#1:1019,5\n*E\n"})
    public static final class d extends qj8.f {
        public final /* synthetic */ wm6<dof, ku2, jy9> d;

        @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1013:1\n718#2,5:1014\n*E\n"})
        public static final class a implements jy9 {
            public final /* synthetic */ jy9 a;
            public final /* synthetic */ i b;
            public final /* synthetic */ int c;
            public final /* synthetic */ jy9 d;

            public a(jy9 jy9Var, i iVar, int i, jy9 jy9Var2) {
                this.b = iVar;
                this.c = i;
                this.d = jy9Var2;
                this.a = jy9Var;
            }

            @Override // defpackage.jy9
            @dza
            public Map<pm, Integer> getAlignmentLines() {
                return this.a.getAlignmentLines();
            }

            @Override // defpackage.jy9
            public int getHeight() {
                return this.a.getHeight();
            }

            @Override // defpackage.jy9
            @k1b
            public gm6<hud, u1h> getRulers() {
                return this.a.getRulers();
            }

            @Override // defpackage.jy9
            public int getWidth() {
                return this.a.getWidth();
            }

            @Override // defpackage.jy9
            public void placeChildren() {
                this.b.e = this.c;
                this.d.placeChildren();
                this.b.disposeUnusedSlotsInPostLookahead();
            }
        }

        @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1013:1\n728#2,4:1014\n*E\n"})
        public static final class b implements jy9 {
            public final /* synthetic */ jy9 a;
            public final /* synthetic */ i b;
            public final /* synthetic */ int c;
            public final /* synthetic */ jy9 d;

            public b(jy9 jy9Var, i iVar, int i, jy9 jy9Var2) {
                this.b = iVar;
                this.c = i;
                this.d = jy9Var2;
                this.a = jy9Var;
            }

            @Override // defpackage.jy9
            @dza
            public Map<pm, Integer> getAlignmentLines() {
                return this.a.getAlignmentLines();
            }

            @Override // defpackage.jy9
            public int getHeight() {
                return this.a.getHeight();
            }

            @Override // defpackage.jy9
            @k1b
            public gm6<hud, u1h> getRulers() {
                return this.a.getRulers();
            }

            @Override // defpackage.jy9
            public int getWidth() {
                return this.a.getWidth();
            }

            @Override // defpackage.jy9
            public void placeChildren() {
                this.b.d = this.c;
                this.d.placeChildren();
                i iVar = this.b;
                iVar.disposeOrReuseStartingFromIndex(iVar.d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(wm6<? super dof, ? super ku2, ? extends jy9> wm6Var, String str) {
            super(str);
            this.d = wm6Var;
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            i.this.C.setLayoutDirection(nVar.getLayoutDirection());
            i.this.C.setDensity(nVar.getDensity());
            i.this.C.setFontScale(nVar.getFontScale());
            if (nVar.isLookingAhead() || i.this.a.getLookaheadRoot$ui_release() == null) {
                i.this.d = 0;
                jy9 jy9VarInvoke = this.d.invoke(i.this.C, ku2.m2950boximpl(j));
                return new b(jy9VarInvoke, i.this, i.this.d, jy9VarInvoke);
            }
            i.this.e = 0;
            jy9 jy9VarInvoke2 = this.d.invoke(i.this.F, ku2.m2950boximpl(j));
            return new a(jy9VarInvoke2, i.this, i.this.e, jy9VarInvoke2);
        }
    }

    @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n*L\n1#1,1013:1\n*E\n"})
    public static final class e implements jy9 {
        public final /* synthetic */ jy9 a;
        public final /* synthetic */ dm6<u1h> b;

        public e(jy9 jy9Var, dm6<u1h> dm6Var) {
            this.b = dm6Var;
            this.a = jy9Var;
        }

        @Override // defpackage.jy9
        @dza
        public Map<pm, Integer> getAlignmentLines() {
            return this.a.getAlignmentLines();
        }

        @Override // defpackage.jy9
        public int getHeight() {
            return this.a.getHeight();
        }

        @Override // defpackage.jy9
        @k1b
        public gm6<hud, u1h> getRulers() {
            return this.a.getRulers();
        }

        @Override // defpackage.jy9
        public int getWidth() {
            return this.a.getWidth();
        }

        @Override // defpackage.jy9
        public void placeChildren() {
            this.b.invoke();
        }
    }

    public static final class f extends ah8 implements gm6<Map.Entry<Object, y.a>, Boolean> {
        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza Map.Entry<Object, y.a> entry) {
            boolean z;
            Object key = entry.getKey();
            y.a value = entry.getValue();
            int iIndexOf = i.this.N.indexOf(key);
            if (iIndexOf < 0 || iIndexOf >= i.this.e) {
                value.dispose();
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class g implements y.a {
        @Override // androidx.compose.ui.layout.y.a
        public void dispose() {
        }
    }

    @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precompose$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n*L\n1#1,1013:1\n1#2:1014\n1148#3,4:1015\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precompose$2\n*L\n827#1:1015,4\n*E\n"})
    public static final class h implements y.a {
        public final /* synthetic */ Object b;

        public h(Object obj) {
            this.b = obj;
        }

        @Override // androidx.compose.ui.layout.y.a
        public void dispose() {
            i.this.makeSureStateIsConsistent();
            qj8 qj8Var = (qj8) i.this.H.remove(this.b);
            if (qj8Var != null) {
                if (i.this.X <= 0) {
                    throw new IllegalStateException("No pre-composed items to dispose");
                }
                int iIndexOf = i.this.a.getFoldedChildren$ui_release().indexOf(qj8Var);
                if (iIndexOf < i.this.a.getFoldedChildren$ui_release().size() - i.this.X) {
                    throw new IllegalStateException("Item is not in pre-composed item range");
                }
                i.this.Q++;
                i.this.X--;
                int size = (i.this.a.getFoldedChildren$ui_release().size() - i.this.X) - i.this.Q;
                i.this.move(iIndexOf, size, 1);
                i.this.disposeOrReuseStartingFromIndex(size);
            }
        }

        @Override // androidx.compose.ui.layout.y.a
        public int getPlaceablesCount() {
            List<qj8> children$ui_release;
            qj8 qj8Var = (qj8) i.this.H.get(this.b);
            if (qj8Var == null || (children$ui_release = qj8Var.getChildren$ui_release()) == null) {
                return 0;
            }
            return children$ui_release.size();
        }

        @Override // androidx.compose.ui.layout.y.a
        /* JADX INFO: renamed from: premeasure-0kLqBqw, reason: not valid java name */
        public void mo654premeasure0kLqBqw(int i, long j) {
            qj8 qj8Var = (qj8) i.this.H.get(this.b);
            if (qj8Var == null || !qj8Var.isAttached()) {
                return;
            }
            int size = qj8Var.getChildren$ui_release().size();
            if (i < 0 || i >= size) {
                throw new IndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + size + ')');
            }
            if (qj8Var.isPlaced()) {
                throw new IllegalArgumentException("Pre-measure called on node that is not placed");
            }
            qj8 qj8Var2 = i.this.a;
            qj8Var2.Q = true;
            uj8.requireOwner(qj8Var).mo717measureAndLayout0kLqBqw(qj8Var.getChildren$ui_release().get(i), j);
            qj8Var2.Q = false;
        }

        @Override // androidx.compose.ui.layout.y.a
        public void traverseDescendants(@k1b Object obj, @dza gm6<? super crg, ? extends crg.a.EnumC0305a> gm6Var) {
            lxa nodes$ui_release;
            androidx.compose.ui.e.d head$ui_release;
            qj8 qj8Var = (qj8) i.this.H.get(this.b);
            if (qj8Var == null || (nodes$ui_release = qj8Var.getNodes$ui_release()) == null || (head$ui_release = nodes$ui_release.getHead$ui_release()) == null) {
                return;
            }
            drg.traverseDescendants(head$ui_release, obj, gm6Var);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.i$i, reason: collision with other inner class name */
    @p9f({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$3$1$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1013:1\n173#2,9:1014\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$3$1$1\n*L\n494#1:1014,9\n*E\n"})
    public static final class C0104i extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ a a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0104i(a aVar, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            super(2);
            this.a = aVar;
            this.b = wm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1750409193, i, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:493)");
            }
            boolean active = this.a.getActive();
            wm6<jm2, Integer, u1h> wm6Var = this.b;
            jm2Var.startReusableGroup(qm2.q, Boolean.valueOf(active));
            boolean zChanged = jm2Var.changed(active);
            jm2Var.startReplaceGroup(-869707859);
            if (active) {
                wm6Var.invoke(jm2Var, 0);
            } else {
                jm2Var.deactivateToEndGroup(zChanged);
            }
            jm2Var.endReplaceGroup();
            jm2Var.endReusableGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public i(@dza qj8 qj8Var, @dza z zVar) {
        this.a = qj8Var;
        this.c = zVar;
    }

    public static /* synthetic */ void a(i iVar, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        iVar.move(i, i2, i3);
    }

    private final jy9 createMeasureResult(jy9 jy9Var, dm6<u1h> dm6Var) {
        return new e(jy9Var, dm6Var);
    }

    private final qj8 createNodeAt(int i) {
        qj8 qj8Var = new qj8(true, 0, 2, null);
        qj8 qj8Var2 = this.a;
        qj8Var2.Q = true;
        this.a.insertAt$ui_release(i, qj8Var);
        qj8Var2.Q = false;
        return qj8Var;
    }

    private final void disposeCurrentNodes() {
        qj8 qj8Var = this.a;
        qj8Var.Q = true;
        Iterator<T> it = this.f.values().iterator();
        while (it.hasNext()) {
            yqd composition = ((a) it.next()).getComposition();
            if (composition != null) {
                composition.dispose();
            }
        }
        this.a.removeAll$ui_release();
        qj8Var.Q = false;
        this.f.clear();
        this.m.clear();
        this.X = 0;
        this.Q = 0;
        this.H.clear();
        makeSureStateIsConsistent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disposeUnusedSlotsInPostLookahead() {
        y82.removeAll(this.M.entrySet(), new f());
    }

    private final Object getSlotIdAtIndex(int i) {
        a aVar = this.f.get(this.a.getFoldedChildren$ui_release().get(i));
        t08.checkNotNull(aVar);
        return aVar.getSlotId();
    }

    private final void ignoreRemeasureRequests(dm6<u1h> dm6Var) {
        qj8 qj8Var = this.a;
        qj8Var.Q = true;
        dm6Var.invoke();
        qj8Var.Q = false;
    }

    private final void markActiveNodesAsReused(boolean z) {
        this.X = 0;
        this.H.clear();
        int size = this.a.getFoldedChildren$ui_release().size();
        if (this.Q != size) {
            this.Q = size;
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            for (int i = 0; i < size; i++) {
                try {
                    qj8 qj8Var = this.a.getFoldedChildren$ui_release().get(i);
                    a aVar2 = this.f.get(qj8Var);
                    if (aVar2 != null && aVar2.getActive()) {
                        resetLayoutState(qj8Var);
                        if (z) {
                            yqd composition = aVar2.getComposition();
                            if (composition != null) {
                                composition.deactivate();
                            }
                            aVar2.setActiveState(o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null));
                        } else {
                            aVar2.setActive(false);
                        }
                        aVar2.setSlotId(x.a);
                    }
                } catch (Throwable th) {
                    aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            u1h u1hVar = u1h.a;
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            this.m.clear();
        }
        makeSureStateIsConsistent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void move(int i, int i2, int i3) {
        qj8 qj8Var = this.a;
        qj8Var.Q = true;
        this.a.move$ui_release(i, i2, i3);
        qj8Var.Q = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<fy9> postLookaheadSubcompose(Object obj, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (this.N.getSize() < this.e) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        int size = this.N.getSize();
        int i = this.e;
        if (size == i) {
            this.N.add(obj);
        } else {
            this.N.set(i, obj);
        }
        this.e++;
        if (!this.H.containsKey(obj)) {
            this.M.put(obj, precompose(obj, wm6Var));
            if (this.a.getLayoutState$ui_release() == qj8.e.LayingOut) {
                this.a.requestLookaheadRelayout$ui_release(true);
            } else {
                qj8.requestLookaheadRemeasure$ui_release$default(this.a, true, false, false, 6, null);
            }
        }
        qj8 qj8Var = this.H.get(obj);
        if (qj8Var == null) {
            return t82.emptyList();
        }
        List<vj8.b> childDelegates$ui_release = qj8Var.getMeasurePassDelegate$ui_release().getChildDelegates$ui_release();
        int size2 = childDelegates$ui_release.size();
        for (int i2 = 0; i2 < size2; i2++) {
            childDelegates$ui_release.get(i2).markDetachedFromParentLookaheadPass$ui_release();
        }
        return childDelegates$ui_release;
    }

    private final void resetLayoutState(qj8 qj8Var) {
        vj8.b measurePassDelegate$ui_release = qj8Var.getMeasurePassDelegate$ui_release();
        qj8.g gVar = qj8.g.NotUsed;
        measurePassDelegate$ui_release.setMeasuredByParent$ui_release(gVar);
        vj8.a lookaheadPassDelegate$ui_release = qj8Var.getLookaheadPassDelegate$ui_release();
        if (lookaheadPassDelegate$ui_release != null) {
            lookaheadPassDelegate$ui_release.setMeasuredByParent$ui_release(gVar);
        }
    }

    @sk2(scheme = "[0[0]]")
    private final yqd subcomposeInto(yqd yqdVar, qj8 qj8Var, boolean z, jn2 jn2Var, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (yqdVar == null || yqdVar.isDisposed()) {
            yqdVar = oyh.createSubcomposition(qj8Var, jn2Var);
        }
        if (z) {
            yqdVar.setContentWithReuse(wm6Var);
        } else {
            yqdVar.setContent(wm6Var);
        }
        return yqdVar;
    }

    private final qj8 takeNodeFromReusables(Object obj) {
        int i;
        if (this.Q == 0) {
            return null;
        }
        int size = this.a.getFoldedChildren$ui_release().size() - this.X;
        int i2 = size - this.Q;
        int i3 = size - 1;
        int i4 = i3;
        while (true) {
            if (i4 < i2) {
                i = -1;
                break;
            }
            if (t08.areEqual(getSlotIdAtIndex(i4), obj)) {
                i = i4;
                break;
            }
            i4--;
        }
        if (i == -1) {
            while (true) {
                if (i3 < i2) {
                    i4 = i3;
                    break;
                }
                a aVar = this.f.get(this.a.getFoldedChildren$ui_release().get(i3));
                t08.checkNotNull(aVar);
                a aVar2 = aVar;
                if (aVar2.getSlotId() == x.a || this.c.areCompatible(obj, aVar2.getSlotId())) {
                    aVar2.setSlotId(obj);
                    i4 = i3;
                    i = i4;
                    break;
                }
                i3--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i4 != i2) {
            move(i4, i2, 1);
        }
        this.Q--;
        qj8 qj8Var = this.a.getFoldedChildren$ui_release().get(i2);
        a aVar3 = this.f.get(qj8Var);
        t08.checkNotNull(aVar3);
        a aVar4 = aVar3;
        aVar4.setActiveState(o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null));
        aVar4.setForceReuse(true);
        aVar4.setForceRecompose(true);
        return qj8Var;
    }

    @dza
    public final iy9 createMeasurePolicy(@dza wm6<? super dof, ? super ku2, ? extends jy9> wm6Var) {
        return new d(wm6Var, this.Y);
    }

    public final void disposeOrReuseStartingFromIndex(int i) {
        boolean z = false;
        this.Q = 0;
        int size = (this.a.getFoldedChildren$ui_release().size() - this.X) - 1;
        if (i <= size) {
            this.L.clear();
            if (i <= size) {
                int i2 = i;
                while (true) {
                    this.L.add(getSlotIdAtIndex(i2));
                    if (i2 == size) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.c.getSlotsToRetain(this.L);
            j6f.a aVar = j6f.e;
            j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
            boolean z2 = false;
            while (size >= i) {
                try {
                    qj8 qj8Var = this.a.getFoldedChildren$ui_release().get(size);
                    a aVar2 = this.f.get(qj8Var);
                    t08.checkNotNull(aVar2);
                    a aVar3 = aVar2;
                    Object slotId = aVar3.getSlotId();
                    if (this.L.contains(slotId)) {
                        this.Q++;
                        if (aVar3.getActive()) {
                            resetLayoutState(qj8Var);
                            aVar3.setActive(false);
                            z2 = true;
                        }
                    } else {
                        qj8 qj8Var2 = this.a;
                        qj8Var2.Q = true;
                        this.f.remove(qj8Var);
                        yqd composition = aVar3.getComposition();
                        if (composition != null) {
                            composition.dispose();
                        }
                        this.a.removeAt$ui_release(size, 1);
                        qj8Var2.Q = false;
                    }
                    this.m.remove(slotId);
                    size--;
                } catch (Throwable th) {
                    aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                    throw th;
                }
            }
            u1h u1hVar = u1h.a;
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            z = z2;
        }
        if (z) {
            j6f.e.sendApplyNotifications();
        }
        makeSureStateIsConsistent();
    }

    public final void forceRecomposeChildren() {
        if (this.Q != this.a.getFoldedChildren$ui_release().size()) {
            Iterator<Map.Entry<qj8, a>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().setForceRecompose(true);
            }
            if (this.a.getMeasurePending$ui_release()) {
                return;
            }
            qj8.requestRemeasure$ui_release$default(this.a, false, false, false, 7, null);
        }
    }

    @k1b
    public final jn2 getCompositionContext() {
        return this.b;
    }

    @dza
    public final z getSlotReusePolicy() {
        return this.c;
    }

    public final void makeSureStateIsConsistent() {
        int size = this.a.getFoldedChildren$ui_release().size();
        if (this.f.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + this.f.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.Q) - this.X >= 0) {
            if (this.H.size() == this.X) {
                return;
            }
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.X + ". Map size " + this.H.size()).toString());
        }
        throw new IllegalArgumentException(("Incorrect state. Total children " + size + ". Reusable children " + this.Q + ". Precomposed children " + this.X).toString());
    }

    @Override // defpackage.zl2
    public void onDeactivate() {
        markActiveNodesAsReused(true);
    }

    @Override // defpackage.zl2
    public void onRelease() {
        disposeCurrentNodes();
    }

    @Override // defpackage.zl2
    public void onReuse() {
        markActiveNodesAsReused(false);
    }

    @dza
    public final y.a precompose(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (!this.a.isAttached()) {
            return new g();
        }
        makeSureStateIsConsistent();
        if (!this.m.containsKey(obj)) {
            this.M.remove(obj);
            HashMap<Object, qj8> map = this.H;
            qj8 qj8VarTakeNodeFromReusables = map.get(obj);
            if (qj8VarTakeNodeFromReusables == null) {
                qj8VarTakeNodeFromReusables = takeNodeFromReusables(obj);
                if (qj8VarTakeNodeFromReusables != null) {
                    move(this.a.getFoldedChildren$ui_release().indexOf(qj8VarTakeNodeFromReusables), this.a.getFoldedChildren$ui_release().size(), 1);
                    this.X++;
                } else {
                    qj8VarTakeNodeFromReusables = createNodeAt(this.a.getFoldedChildren$ui_release().size());
                    this.X++;
                }
                map.put(obj, qj8VarTakeNodeFromReusables);
            }
            subcompose(qj8VarTakeNodeFromReusables, obj, wm6Var);
        }
        return new h(obj);
    }

    public final void setCompositionContext(@k1b jn2 jn2Var) {
        this.b = jn2Var;
    }

    public final void setSlotReusePolicy(@dza z zVar) {
        if (this.c != zVar) {
            this.c = zVar;
            markActiveNodesAsReused(false);
            qj8.requestRemeasure$ui_release$default(this.a, false, false, false, 7, null);
        }
    }

    @dza
    public final List<fy9> subcompose(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        makeSureStateIsConsistent();
        qj8.e layoutState$ui_release = this.a.getLayoutState$ui_release();
        qj8.e eVar = qj8.e.Measuring;
        if (!(layoutState$ui_release == eVar || layoutState$ui_release == qj8.e.LayingOut || layoutState$ui_release == qj8.e.LookaheadMeasuring || layoutState$ui_release == qj8.e.LookaheadLayingOut)) {
            op7.throwIllegalStateException("subcompose can only be used inside the measure or layout blocks");
        }
        HashMap<Object, qj8> map = this.m;
        qj8 qj8VarRemove = map.get(obj);
        if (qj8VarRemove == null) {
            qj8VarRemove = this.H.remove(obj);
            if (qj8VarRemove != null) {
                if (!(this.X > 0)) {
                    op7.throwIllegalStateException("Check failed.");
                }
                this.X--;
            } else {
                qj8 qj8VarTakeNodeFromReusables = takeNodeFromReusables(obj);
                if (qj8VarTakeNodeFromReusables == null) {
                    qj8VarTakeNodeFromReusables = createNodeAt(this.d);
                }
                qj8VarRemove = qj8VarTakeNodeFromReusables;
            }
            map.put(obj, qj8VarRemove);
        }
        qj8 qj8Var = qj8VarRemove;
        if (d92.getOrNull(this.a.getFoldedChildren$ui_release(), this.d) != qj8Var) {
            int iIndexOf = this.a.getFoldedChildren$ui_release().indexOf(qj8Var);
            int i = this.d;
            if (iIndexOf < i) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i != iIndexOf) {
                a(this, iIndexOf, i, 0, 4, null);
            }
        }
        this.d++;
        subcompose(qj8Var, obj, wm6Var);
        return (layoutState$ui_release == eVar || layoutState$ui_release == qj8.e.LayingOut) ? qj8Var.getChildMeasurables$ui_release() : qj8Var.getChildLookaheadMeasurables$ui_release();
    }

    public static final class a {

        @k1b
        public Object a;

        @dza
        public wm6<? super jm2, ? super Integer, u1h> b;

        @k1b
        public yqd c;
        public boolean d;
        public boolean e;

        @dza
        public jqa<Boolean> f;

        public a(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b yqd yqdVar) {
            this.a = obj;
            this.b = wm6Var;
            this.c = yqdVar;
            this.f = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        }

        public final boolean getActive() {
            return this.f.getValue().booleanValue();
        }

        @dza
        public final jqa<Boolean> getActiveState() {
            return this.f;
        }

        @k1b
        public final yqd getComposition() {
            return this.c;
        }

        @dza
        public final wm6<jm2, Integer, u1h> getContent() {
            return this.b;
        }

        public final boolean getForceRecompose() {
            return this.d;
        }

        public final boolean getForceReuse() {
            return this.e;
        }

        @k1b
        public final Object getSlotId() {
            return this.a;
        }

        public final void setActive(boolean z) {
            this.f.setValue(Boolean.valueOf(z));
        }

        public final void setActiveState(@dza jqa<Boolean> jqaVar) {
            this.f = jqaVar;
        }

        public final void setComposition(@k1b yqd yqdVar) {
            this.c = yqdVar;
        }

        public final void setContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
            this.b = wm6Var;
        }

        public final void setForceRecompose(boolean z) {
            this.d = z;
        }

        public final void setForceReuse(boolean z) {
            this.e = z;
        }

        public final void setSlotId(@k1b Object obj) {
            this.a = obj;
        }

        public /* synthetic */ a(Object obj, wm6 wm6Var, yqd yqdVar, int i, oo3 oo3Var) {
            this(obj, wm6Var, (i & 4) != 0 ? null : yqdVar);
        }
    }

    private final void subcompose(qj8 qj8Var, Object obj, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        HashMap<qj8, a> map = this.f;
        a aVar = map.get(qj8Var);
        if (aVar == null) {
            aVar = new a(obj, jl2.a.m2482getLambda1$ui_release(), null, 4, null);
            map.put(qj8Var, aVar);
        }
        a aVar2 = aVar;
        yqd composition = aVar2.getComposition();
        boolean hasInvalidations = composition != null ? composition.getHasInvalidations() : true;
        if (aVar2.getContent() != wm6Var || hasInvalidations || aVar2.getForceRecompose()) {
            aVar2.setContent(wm6Var);
            subcompose(qj8Var, aVar2);
            aVar2.setForceRecompose(false);
        }
    }

    private final void subcompose(qj8 qj8Var, a aVar) {
        j6f.a aVar2 = j6f.e;
        j6f currentThreadSnapshot = aVar2.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar2.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            qj8 qj8Var2 = this.a;
            qj8Var2.Q = true;
            wm6<jm2, Integer, u1h> content = aVar.getContent();
            yqd composition = aVar.getComposition();
            jn2 jn2Var = this.b;
            if (jn2Var != null) {
                aVar.setComposition(subcomposeInto(composition, qj8Var, aVar.getForceReuse(), jn2Var, wk2.composableLambdaInstance(-1750409193, true, new C0104i(aVar, content))));
                aVar.setForceReuse(false);
                qj8Var2.Q = false;
                u1h u1hVar = u1h.a;
                aVar2.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                return;
            }
            throw new IllegalStateException("parent composition reference not set");
        } catch (Throwable th) {
            aVar2.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }
}
