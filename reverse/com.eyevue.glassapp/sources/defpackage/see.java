package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,486:1\n1#2:487\n80#3:488\n80#3:502\n80#3:513\n33#4,6:489\n33#4,6:507\n460#5,7:495\n467#5,4:503\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n*L\n193#1:488\n277#1:502\n392#1:513\n235#1:489,6\n371#1:507,6\n272#1:495,7\n272#1:503,4\n*E\n"})
public final class see {
    public static final int h = 8;

    @dza
    public final androidx.compose.ui.e.d a;
    public final boolean b;

    @dza
    public final qj8 c;

    @dza
    public final mee d;
    public boolean e;

    @k1b
    public see f;
    public final int g;

    public static final class a extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ asd a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(asd asdVar) {
            super(1);
            this.a = asdVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.m127setRolekuIjeqM(dfeVar, this.a.m770unboximpl());
        }
    }

    public static final class b extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.a = str;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.setContentDescription(dfeVar, this.a);
        }
    }

    public static final class c extends androidx.compose.ui.e.d implements qee {
        public final /* synthetic */ gm6<dfe, u1h> X;

        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super dfe, u1h> gm6Var) {
            this.X = gm6Var;
        }

        @Override // defpackage.qee
        public void applySemantics(@dza dfe dfeVar) {
            this.X.invoke(dfeVar);
        }
    }

    public static final class d extends ah8 implements gm6<qj8, Boolean> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
            boolean z = false;
            if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public static final class e extends ah8 implements gm6<qj8, Boolean> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
            boolean z = false;
            if (collapsedSemantics$ui_release != null && collapsedSemantics$ui_release.isMergingSemanticsOfDescendants()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    @p9f({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode$parent$2\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,486:1\n80#2:487\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode$parent$2\n*L\n359#1:487\n*E\n"})
    public static final class f extends ah8 implements gm6<qj8, Boolean> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza qj8 qj8Var) {
            return Boolean.valueOf(qj8Var.getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8)));
        }
    }

    public see(@dza androidx.compose.ui.e.d dVar, boolean z, @dza qj8 qj8Var, @dza mee meeVar) {
        this.a = dVar;
        this.b = z;
        this.c = qj8Var;
        this.d = meeVar;
        this.g = qj8Var.getSemanticsId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List a(see seeVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = new ArrayList();
        }
        return seeVar.findOneLayerOfMergingSemanticsNodes(list);
    }

    private final void emitFakeNodes(List<see> list) {
        asd role = uee.getRole(this);
        if (role != null && this.d.isMergingSemanticsOfDescendants() && !list.isEmpty()) {
            list.add(m4335fakeSemanticsNodeypyhhiA(role, new a(role)));
        }
        mee meeVar = this.d;
        yee yeeVar = yee.a;
        if (meeVar.contains(yeeVar.getContentDescription()) && !list.isEmpty() && this.d.isMergingSemanticsOfDescendants()) {
            List list2 = (List) nee.getOrNull(this.d, yeeVar.getContentDescription());
            String str = list2 != null ? (String) d92.firstOrNull(list2) : null;
            if (str != null) {
                list.add(0, m4335fakeSemanticsNodeypyhhiA(null, new b(str)));
            }
        }
    }

    /* JADX INFO: renamed from: fakeSemanticsNode-ypyhhiA, reason: not valid java name */
    private final see m4335fakeSemanticsNodeypyhhiA(asd asdVar, gm6<? super dfe, u1h> gm6Var) {
        mee meeVar = new mee();
        meeVar.setMergingSemanticsOfDescendants(false);
        meeVar.setClearingSemantics(false);
        gm6Var.invoke(meeVar);
        see seeVar = new see(new c(gm6Var), false, new qj8(true, asdVar != null ? uee.roleFakeNodeId(this) : uee.contentDescriptionFakeNodeId(this)), meeVar);
        seeVar.e = true;
        seeVar.f = this;
        return seeVar;
    }

    private final void fillOneLayerOfSemanticsWrappers(qj8 qj8Var, List<see> list, boolean z) {
        pqa<qj8> zSortedChildren = qj8Var.getZSortedChildren();
        int size = zSortedChildren.getSize();
        if (size > 0) {
            qj8[] content = zSortedChildren.getContent();
            int i = 0;
            do {
                qj8 qj8Var2 = content[i];
                if (qj8Var2.isAttached() && (z || !qj8Var2.isDeactivated())) {
                    if (qj8Var2.getNodes$ui_release().m3190hasH91voCI$ui_release(qxa.m4014constructorimpl(8))) {
                        list.add(uee.SemanticsNode(qj8Var2, this.b));
                    } else {
                        fillOneLayerOfSemanticsWrappers(qj8Var2, list, z);
                    }
                }
                i++;
            } while (i < size);
        }
    }

    private final List<see> findOneLayerOfMergingSemanticsNodes(List<see> list) {
        List listUnmergedChildren$ui_release$default = unmergedChildren$ui_release$default(this, false, false, 3, null);
        int size = listUnmergedChildren$ui_release$default.size();
        for (int i = 0; i < size; i++) {
            see seeVar = (see) listUnmergedChildren$ui_release$default.get(i);
            if (seeVar.isMergingSemanticsOfDescendants()) {
                list.add(seeVar);
            } else if (!seeVar.d.isClearingSemantics()) {
                seeVar.findOneLayerOfMergingSemanticsNodes(list);
            }
        }
        return list;
    }

    public static /* synthetic */ List getChildren$ui_release$default(see seeVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = !seeVar.b;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        return seeVar.getChildren$ui_release(z, z2, z3);
    }

    private final boolean isMergingSemanticsOfDescendants() {
        return this.b && this.d.isMergingSemanticsOfDescendants();
    }

    private final void mergeConfig(mee meeVar) {
        if (this.d.isClearingSemantics()) {
            return;
        }
        List listUnmergedChildren$ui_release$default = unmergedChildren$ui_release$default(this, false, false, 3, null);
        int size = listUnmergedChildren$ui_release$default.size();
        for (int i = 0; i < size; i++) {
            see seeVar = (see) listUnmergedChildren$ui_release$default.get(i);
            if (!seeVar.isMergingSemanticsOfDescendants()) {
                meeVar.mergeChild$ui_release(seeVar.d);
                seeVar.mergeConfig(meeVar);
            }
        }
    }

    public static /* synthetic */ List unmergedChildren$ui_release$default(see seeVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return seeVar.unmergedChildren$ui_release(z, z2);
    }

    @dza
    public final see copyWithMergingEnabled$ui_release() {
        return new see(this.a, true, this.c, this.d);
    }

    @k1b
    public final nxa findCoordinatorToGetBounds$ui_release() {
        if (this.e) {
            see parent = getParent();
            if (parent != null) {
                return parent.findCoordinatorToGetBounds$ui_release();
            }
            return null;
        }
        ww3 outerMergingSemantics = uee.getOuterMergingSemantics(this.c);
        if (outerMergingSemantics == null) {
            outerMergingSemantics = this.a;
        }
        return xw3.m5280requireCoordinator64DMado(outerMergingSemantics, qxa.m4014constructorimpl(8));
    }

    public final int getAlignmentLinePosition(@dza pm pmVar) {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            return nxaVarFindCoordinatorToGetBounds$ui_release.get(pmVar);
        }
        return Integer.MIN_VALUE;
    }

    @dza
    public final ocd getBoundsInParent$ui_release() {
        ri8 coordinates;
        see parent = getParent();
        if (parent == null) {
            return ocd.e.getZero();
        }
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null && (coordinates = nxaVarFindCoordinatorToGetBounds$ui_release.getCoordinates()) != null) {
                return ri8.localBoundingBoxOf$default(xw3.m5280requireCoordinator64DMado(parent.a, qxa.m4014constructorimpl(8)), coordinates, false, 2, null);
            }
        }
        return ocd.e.getZero();
    }

    @dza
    public final ocd getBoundsInRoot() {
        ocd ocdVarBoundsInRoot;
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null && (ocdVarBoundsInRoot = si8.boundsInRoot(nxaVarFindCoordinatorToGetBounds$ui_release)) != null) {
                return ocdVarBoundsInRoot;
            }
        }
        return ocd.e.getZero();
    }

    @dza
    public final ocd getBoundsInWindow() {
        ocd ocdVarBoundsInWindow;
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null && (ocdVarBoundsInWindow = si8.boundsInWindow(nxaVarFindCoordinatorToGetBounds$ui_release)) != null) {
                return ocdVarBoundsInWindow;
            }
        }
        return ocd.e.getZero();
    }

    @dza
    public final List<see> getChildren() {
        return getChildren$ui_release$default(this, false, false, false, 7, null);
    }

    @dza
    public final List<see> getChildren$ui_release(boolean z, boolean z2, boolean z3) {
        if (z || !this.d.isClearingSemantics()) {
            return isMergingSemanticsOfDescendants() ? a(this, null, 1, null) : unmergedChildren$ui_release(z2, z3);
        }
        return t82.emptyList();
    }

    @dza
    public final mee getConfig() {
        if (!isMergingSemanticsOfDescendants()) {
            return this.d;
        }
        mee meeVarCopy = this.d.copy();
        mergeConfig(meeVarCopy);
        return meeVarCopy;
    }

    public final int getId() {
        return this.g;
    }

    @dza
    public final cj8 getLayoutInfo() {
        return this.c;
    }

    @dza
    public final qj8 getLayoutNode$ui_release() {
        return this.c;
    }

    public final boolean getMergingEnabled() {
        return this.b;
    }

    @dza
    public final androidx.compose.ui.e.d getOuterSemanticsNode$ui_release() {
        return this.a;
    }

    @k1b
    public final see getParent() {
        see seeVar = this.f;
        if (seeVar != null) {
            return seeVar;
        }
        qj8 qj8VarFindClosestParentNode = this.b ? uee.findClosestParentNode(this.c, e.a) : null;
        if (qj8VarFindClosestParentNode == null) {
            qj8VarFindClosestParentNode = uee.findClosestParentNode(this.c, f.a);
        }
        if (qj8VarFindClosestParentNode == null) {
            return null;
        }
        return uee.SemanticsNode(qj8VarFindClosestParentNode, this.b);
    }

    /* JADX INFO: renamed from: getPositionInRoot-F1C5BW0, reason: not valid java name */
    public final long m4336getPositionInRootF1C5BW0() {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
                return si8.positionInRoot(nxaVarFindCoordinatorToGetBounds$ui_release);
            }
        }
        return kib.b.m2915getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: getPositionInWindow-F1C5BW0, reason: not valid java name */
    public final long m4337getPositionInWindowF1C5BW0() {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
                return si8.positionInWindow(nxaVarFindCoordinatorToGetBounds$ui_release);
            }
        }
        return kib.b.m2915getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
    public final long m4338getPositionOnScreenF1C5BW0() {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            if (!nxaVarFindCoordinatorToGetBounds$ui_release.isAttached()) {
                nxaVarFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
                return si8.positionOnScreen(nxaVarFindCoordinatorToGetBounds$ui_release);
            }
        }
        return kib.b.m2915getZeroF1C5BW0();
    }

    @dza
    public final List<see> getReplacedChildren$ui_release() {
        return getChildren$ui_release$default(this, false, true, false, 4, null);
    }

    @k1b
    public final tsd getRoot() {
        gtb owner$ui_release = this.c.getOwner$ui_release();
        if (owner$ui_release != null) {
            return owner$ui_release.getRootForTest();
        }
        return null;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m4339getSizeYbymL2g() {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        return nxaVarFindCoordinatorToGetBounds$ui_release != null ? nxaVarFindCoordinatorToGetBounds$ui_release.mo1626getSizeYbymL2g() : xu7.b.m5253getZeroYbymL2g();
    }

    @dza
    public final ocd getTouchBoundsInRoot() {
        ww3 outerMergingSemantics;
        if (!this.d.isMergingSemanticsOfDescendants() || (outerMergingSemantics = uee.getOuterMergingSemantics(this.c)) == null) {
            outerMergingSemantics = this.a;
        }
        return ree.touchBoundsInRoot(outerMergingSemantics.getNode(), ree.getUseMinimumTouchTarget(this.d));
    }

    @dza
    public final mee getUnmergedConfig$ui_release() {
        return this.d;
    }

    public final boolean isFake$ui_release() {
        return this.e;
    }

    public final boolean isRoot() {
        return getParent() == null;
    }

    public final boolean isTransparent$ui_release() {
        nxa nxaVarFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            return nxaVarFindCoordinatorToGetBounds$ui_release.isTransparent();
        }
        return false;
    }

    public final boolean isUnmergedLeafNode$ui_release() {
        return !this.e && getReplacedChildren$ui_release().isEmpty() && uee.findClosestParentNode(this.c, d.a) == null;
    }

    public final void setFake$ui_release(boolean z) {
        this.e = z;
    }

    @dza
    public final List<see> unmergedChildren$ui_release(boolean z, boolean z2) {
        if (this.e) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        fillOneLayerOfSemanticsWrappers(this.c, arrayList, z2);
        if (z) {
            emitFakeNodes(arrayList);
        }
        return arrayList;
    }
}
