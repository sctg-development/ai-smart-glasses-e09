package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.i;
import androidx.compose.ui.layout.n;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,452:1\n42#2,7:453\n42#2,7:466\n42#2,7:556\n42#2,7:563\n84#3:460\n80#3:462\n84#3:473\n78#3:475\n76#3:477\n88#3:479\n90#3:481\n82#3:485\n80#3:487\n88#3:489\n84#3:490\n264#4:461\n264#4:463\n264#4:474\n264#4:476\n264#4:478\n264#4:480\n264#4:482\n264#4:486\n264#4:488\n264#4:512\n735#5,2:464\n728#5,2:483\n251#6,5:491\n62#6:496\n63#6,8:498\n432#6,6:506\n442#6,2:513\n444#6,8:518\n452#6,9:529\n461#6,8:541\n72#6,7:549\n1#7:497\n245#8,3:515\n248#8,3:538\n1208#9:526\n1187#9,2:527\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n*L\n115#1:453,7\n136#1:466,7\n416#1:556,7\n424#1:563,7\n117#1:460\n127#1:462\n138#1:473\n146#1:475\n154#1:477\n170#1:479\n195#1:481\n208#1:485\n213#1:487\n223#1:489\n259#1:490\n117#1:461\n127#1:463\n138#1:474\n146#1:476\n154#1:478\n170#1:480\n195#1:482\n208#1:486\n213#1:488\n259#1:512\n131#1:464,2\n206#1:483,2\n259#1:491,5\n259#1:496\n259#1:498,8\n259#1:506,6\n259#1:513,2\n259#1:518,8\n259#1:529,9\n259#1:541,8\n259#1:549,7\n259#1:497\n259#1:515,3\n259#1:538,3\n259#1:526\n259#1:527,2\n*E\n"})
public final class in0 extends e.d implements jj8, th4, qee, wkc, aha, eha, i0c, ni8, cv6, va6, ib6, ob6, htb, xe1 {
    public static final int i1 = 8;

    @dza
    public e.c X;
    public boolean Y;

    @k1b
    public hn0 Z;

    @dza
    public HashSet<tga<?>> g1;

    @k1b
    public ri8 h1;

    public static final class a extends ah8 implements dm6<u1h> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            in0.this.updateModifierLocalConsumer();
        }
    }

    @p9f({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,452:1\n88#2:453\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n*L\n187#1:453\n*E\n"})
    public static final class b implements gtb.b {
        public b() {
        }

        @Override // gtb.b
        public void onLayoutComplete() {
            if (in0.this.h1 == null) {
                in0 in0Var = in0.this;
                in0Var.onPlaced(xw3.m5280requireCoordinator64DMado(in0Var, qxa.m4014constructorimpl(128)));
            }
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ e.c a;
        public final /* synthetic */ in0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(e.c cVar, in0 in0Var) {
            super(0);
            this.a = cVar;
            this.b = in0Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((oh4) this.a).onBuildCache(this.b);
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
            e.c element = in0.this.getElement();
            t08.checkNotNull(element, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((uga) element).onModifierLocalsUpdated(in0.this);
        }
    }

    public in0(@dza e.c cVar) {
        setKindSet$ui_release(rxa.calculateNodeKindSetFrom(cVar));
        this.X = cVar;
        this.Y = true;
        this.g1 = new HashSet<>();
    }

    private final void initializeModifier(boolean z) {
        if (!isAttached()) {
            op7.throwIllegalStateException("initializeModifier called on unattached node");
        }
        e.c cVar = this.X;
        if ((qxa.m4014constructorimpl(32) & getKindSet$ui_release()) != 0) {
            if (cVar instanceof uga) {
                sideEffect(new a());
            }
            if (cVar instanceof cha) {
                updateModifierLocalProvider((cha) cVar);
            }
        }
        if ((qxa.m4014constructorimpl(4) & getKindSet$ui_release()) != 0) {
            if (cVar instanceof oh4) {
                this.Y = true;
            }
            if (!z) {
                mj8.invalidateLayer(this);
            }
        }
        if ((qxa.m4014constructorimpl(2) & getKindSet$ui_release()) != 0) {
            if (jn0.isChainUpdate(this)) {
                nxa coordinator$ui_release = getCoordinator$ui_release();
                t08.checkNotNull(coordinator$ui_release);
                ((kj8) coordinator$ui_release).setLayoutModifierNode$ui_release(this);
                coordinator$ui_release.onLayoutModifierNodeChanged();
            }
            if (!z) {
                mj8.invalidateLayer(this);
                xw3.requireLayoutNode(this).invalidateMeasurements$ui_release();
            }
        }
        if (cVar instanceof agd) {
            ((agd) cVar).onRemeasurementAvailable(xw3.requireLayoutNode(this));
        }
        if ((qxa.m4014constructorimpl(128) & getKindSet$ui_release()) != 0) {
            if ((cVar instanceof pnb) && jn0.isChainUpdate(this)) {
                xw3.requireLayoutNode(this).invalidateMeasurements$ui_release();
            }
            if (cVar instanceof fnb) {
                this.h1 = null;
                if (jn0.isChainUpdate(this)) {
                    xw3.requireOwner(this).registerOnLayoutCompletedListener(new b());
                }
            }
        }
        if ((qxa.m4014constructorimpl(256) & getKindSet$ui_release()) != 0 && (cVar instanceof zlb) && jn0.isChainUpdate(this)) {
            xw3.requireLayoutNode(this).invalidateMeasurements$ui_release();
        }
        if (cVar instanceof nb6) {
            ((nb6) cVar).getFocusRequester().getFocusRequesterNodes$ui_release().add(this);
        }
        if ((qxa.m4014constructorimpl(16) & getKindSet$ui_release()) != 0 && (cVar instanceof vkc)) {
            ((vkc) cVar).getPointerInputFilter().setLayoutCoordinates$ui_release(getCoordinator$ui_release());
        }
        if ((qxa.m4014constructorimpl(8) & getKindSet$ui_release()) != 0) {
            xw3.requireOwner(this).onSemanticsChange();
        }
    }

    private final void unInitializeModifier() {
        if (!isAttached()) {
            op7.throwIllegalStateException("unInitializeModifier called on unattached node");
        }
        e.c cVar = this.X;
        if ((qxa.m4014constructorimpl(32) & getKindSet$ui_release()) != 0) {
            if (cVar instanceof cha) {
                xw3.requireOwner(this).getModifierLocalManager().removedProvider(this, ((cha) cVar).getKey());
            }
            if (cVar instanceof uga) {
                ((uga) cVar).onModifierLocalsUpdated(jn0.a);
            }
        }
        if ((qxa.m4014constructorimpl(8) & getKindSet$ui_release()) != 0) {
            xw3.requireOwner(this).onSemanticsChange();
        }
        if (cVar instanceof nb6) {
            ((nb6) cVar).getFocusRequester().getFocusRequesterNodes$ui_release().remove(this);
        }
    }

    private final void updateDrawCache() {
        e.c cVar = this.X;
        if (cVar instanceof oh4) {
            xw3.requireOwner(this).getSnapshotObserver().observeReads$ui_release(this, jn0.b, new c(cVar, this));
        }
        this.Y = false;
    }

    private final void updateModifierLocalProvider(cha<?> chaVar) {
        hn0 hn0Var = this.Z;
        if (hn0Var != null && hn0Var.contains$ui_release(chaVar.getKey())) {
            hn0Var.setElement(chaVar);
            xw3.requireOwner(this).getModifierLocalManager().updatedProvider(this, chaVar.getKey());
        } else {
            this.Z = new hn0(chaVar);
            if (jn0.isChainUpdate(this)) {
                xw3.requireOwner(this).getModifierLocalManager().insertedProvider(this, chaVar.getKey());
            }
        }
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        e.c cVar = this.X;
        if (!(cVar instanceof eb6)) {
            op7.throwIllegalStateException("applyFocusProperties called on wrong node");
        }
        ((eb6) cVar).populateFocusOrder(new db6(iVar));
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        mee semanticsConfiguration = ((oee) cVar).getSemanticsConfiguration();
        t08.checkNotNull(dfeVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((mee) dfeVar).collapsePeer$ui_release(semanticsConfiguration);
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        sh4 sh4Var = (sh4) cVar;
        if (this.Y && (cVar instanceof oh4)) {
            updateDrawCache();
        }
        sh4Var.draw(lv2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [androidx.compose.ui.e$d] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [pqa] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [pqa] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.aha, defpackage.eha
    public <T> T getCurrent(@dza tga<T> tgaVar) {
        lxa nodes$ui_release;
        this.g1.add(tgaVar);
        int iM4014constructorimpl = qxa.m4014constructorimpl(32);
        if (!getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        e.d parent$ui_release = getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(this);
        while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        ?? Pop = parent$ui_release;
                        ?? pqaVar = 0;
                        while (Pop != 0) {
                            if (Pop instanceof aha) {
                                aha ahaVar = (aha) Pop;
                                if (ahaVar.getProvidedValues().contains$ui_release(tgaVar)) {
                                    return (T) ahaVar.getProvidedValues().get$ui_release(tgaVar);
                                }
                            } else if ((Pop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (Pop instanceof ex3)) {
                                e.d delegate$ui_release = ((ex3) Pop).getDelegate$ui_release();
                                int i = 0;
                                Pop = Pop;
                                pqaVar = pqaVar;
                                while (delegate$ui_release != null) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
                                            pqaVar = pqaVar;
                                            Pop = delegate$ui_release;
                                        } else {
                                            if (pqaVar == 0) {
                                                pqaVar = new pqa(new e.d[16], 0);
                                            }
                                            if (Pop != 0) {
                                                pqaVar.add(Pop);
                                                Pop = 0;
                                            }
                                            pqaVar.add(delegate$ui_release);
                                        }
                                    }
                                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                    Pop = Pop;
                                    pqaVar = pqaVar;
                                }
                                if (i == 1) {
                                }
                            }
                            Pop = xw3.pop(pqaVar);
                        }
                    }
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
            qj8VarRequireLayoutNode = qj8VarRequireLayoutNode.getParent$ui_release();
            parent$ui_release = (qj8VarRequireLayoutNode == null || (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        return tgaVar.getDefaultFactory$ui_release().invoke();
    }

    @Override // defpackage.xe1
    @dza
    public cz3 getDensity() {
        return xw3.requireLayoutNode(this).getDensity();
    }

    @dza
    public final e.c getElement() {
        return this.X;
    }

    @Override // defpackage.xe1
    @dza
    public ti8 getLayoutDirection() {
        return xw3.requireLayoutNode(this).getLayoutDirection();
    }

    @Override // defpackage.aha
    @dza
    public zga getProvidedValues() {
        hn0 hn0Var = this.Z;
        return hn0Var != null ? hn0Var : bha.modifierLocalMapOf();
    }

    @dza
    public final HashSet<tga<?>> getReadValues() {
        return this.g1;
    }

    @Override // defpackage.xe1
    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public long mo2294getSizeNHjbRc() {
        return yu7.m5556toSizeozmzZPI(xw3.m5280requireCoordinator64DMado(this, qxa.m4014constructorimpl(128)).mo1626getSizeYbymL2g());
    }

    @Override // defpackage.wkc
    public boolean interceptOutOfBoundsChildEvents() {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((vkc) cVar).getPointerInputFilter().getInterceptOutOfBoundsChildEvents();
    }

    @Override // defpackage.htb
    public boolean isValidOwnerScope() {
        return isAttached();
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((hj8) cVar).maxIntrinsicHeight(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((hj8) cVar).maxIntrinsicWidth(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((hj8) cVar).mo214measure3p2s80s(nVar, fy9Var, j);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((hj8) cVar).minIntrinsicHeight(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((hj8) cVar).minIntrinsicWidth(n08Var, l08Var, i);
    }

    @Override // defpackage.i0c
    @k1b
    public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((h0c) cVar).modifyParentData(cz3Var, obj);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        initializeModifier(true);
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((vkc) cVar).getPointerInputFilter().onCancel();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        unInitializeModifier();
    }

    public final void onDrawCacheReadsChanged$ui_release() {
        this.Y = true;
        uh4.invalidateDraw(this);
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        e.c cVar = this.X;
        if (!(cVar instanceof ua6)) {
            op7.throwIllegalStateException("onFocusEvent called on wrong node");
        }
        ((ua6) cVar).onFocusEvent(qb6Var);
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((zlb) cVar).onGloballyPositioned(ri8Var);
    }

    @Override // defpackage.th4
    public void onMeasureResultChanged() {
        this.Y = true;
        uh4.invalidateDraw(this);
    }

    @Override // defpackage.ni8
    public void onPlaced(@dza ri8 ri8Var) {
        this.h1 = ri8Var;
        e.c cVar = this.X;
        if (cVar instanceof fnb) {
            ((fnb) cVar).onPlaced(ri8Var);
        }
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((vkc) cVar).getPointerInputFilter().mo910onPointerEventH0pRuoY(akcVar, ckcVar, j);
    }

    @Override // defpackage.ni8
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public void mo2295onRemeasuredozmzZPI(long j) {
        e.c cVar = this.X;
        if (cVar instanceof pnb) {
            ((pnb) cVar).m3869onRemeasuredozmzZPI(j);
        }
    }

    public final void setElement(@dza e.c cVar) {
        if (isAttached()) {
            unInitializeModifier();
        }
        this.X = cVar;
        setKindSet$ui_release(rxa.calculateNodeKindSetFrom(cVar));
        if (isAttached()) {
            initializeModifier(false);
        }
    }

    public final void setReadValues(@dza HashSet<tga<?>> hashSet) {
        this.g1 = hashSet;
    }

    @Override // defpackage.wkc
    public boolean sharePointerInputWithSiblings() {
        e.c cVar = this.X;
        t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((vkc) cVar).getPointerInputFilter().getShareWithSiblings();
    }

    @dza
    public String toString() {
        return this.X.toString();
    }

    public final void updateModifierLocalConsumer() {
        if (isAttached()) {
            this.g1.clear();
            xw3.requireOwner(this).getSnapshotObserver().observeReads$ui_release(this, jn0.c, new d());
        }
    }
}
