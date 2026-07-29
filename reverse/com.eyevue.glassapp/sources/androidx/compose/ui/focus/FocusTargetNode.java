package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.aha;
import defpackage.ahb;
import defpackage.bg8;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ex3;
import defpackage.gdd;
import defpackage.gha;
import defpackage.gm6;
import defpackage.ib6;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.lxa;
import defpackage.ms7;
import defpackage.op7;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.sn2;
import defpackage.t08;
import defpackage.tb6;
import defpackage.u1h;
import defpackage.vb6;
import defpackage.wa6;
import defpackage.wp7;
import defpackage.xb6;
import defpackage.xw3;
import defpackage.xy0;
import defpackage.yy0;
import defpackage.zgb;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFocusTargetNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,268:1\n1#2:269\n1#2:277\n1#2:289\n1#2:373\n1#2:387\n40#3,7:270\n47#3,4:280\n40#3,7:366\n47#3,4:376\n728#4,2:278\n728#4,2:374\n96#5:284\n94#5:285\n94#5:380\n94#5:446\n262#6,2:286\n62#6:288\n63#6,8:290\n264#6:298\n265#6,2:300\n432#6,12:302\n444#6,8:317\n452#6,9:328\n461#6,8:340\n268#6:348\n72#6,7:349\n269#6:356\n251#6,5:381\n62#6:386\n63#6,8:388\n432#6,6:396\n442#6,2:403\n444#6,8:408\n452#6,9:419\n461#6,8:431\n72#6,7:439\n310#6:447\n167#6:448\n168#6:456\n169#6,12:460\n311#6:472\n432#6,5:473\n312#6,2:478\n437#6:480\n442#6,2:482\n444#6,17:487\n461#6,8:507\n314#6:515\n181#6,8:516\n315#6:524\n264#7:299\n264#7:402\n264#7:481\n245#8,3:314\n248#8,3:337\n245#8,3:405\n248#8,3:428\n245#8,3:484\n248#8,3:504\n1208#9:325\n1187#9,2:326\n1208#9:416\n1187#9,2:417\n1208#9:457\n1187#9,2:458\n66#10,9:357\n42#10,7:449\n*S KotlinDebug\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n105#1:277\n119#1:289\n250#1:373\n225#1:387\n105#1:270,7\n105#1:280,4\n250#1:366,7\n250#1:376,4\n105#1:278,2\n250#1:374,2\n119#1:284\n119#1:285\n225#1:380\n237#1:446\n119#1:286,2\n119#1:288\n119#1:290,8\n119#1:298\n119#1:300,2\n119#1:302,12\n119#1:317,8\n119#1:328,9\n119#1:340,8\n119#1:348\n119#1:349,7\n119#1:356\n225#1:381,5\n225#1:386\n225#1:388,8\n225#1:396,6\n225#1:403,2\n225#1:408,8\n225#1:419,9\n225#1:431,8\n225#1:439,7\n237#1:447\n237#1:448\n237#1:456\n237#1:460,12\n237#1:472\n237#1:473,5\n237#1:478,2\n237#1:480\n237#1:482,2\n237#1:487,17\n237#1:507,8\n237#1:515\n237#1:516,8\n237#1:524\n119#1:299\n225#1:402\n237#1:481\n119#1:314,3\n119#1:337,3\n225#1:405,3\n225#1:428,3\n237#1:484,3\n237#1:504,3\n119#1:325\n119#1:326,2\n225#1:416\n225#1:417,2\n237#1:457\n237#1:458,2\n181#1:357,9\n237#1:449,7\n*E\n"})
public final class FocusTargetNode extends androidx.compose.ui.e.d implements sn2, tb6, zgb, aha {
    public static final int i1 = 8;
    public boolean X;
    public boolean Y;

    @k1b
    public rb6 Z;
    public final boolean g1;
    public int h1;

    @ddf(parameters = 1)
    public static final class FocusTargetElement extends gha<FocusTargetNode> {

        @dza
        public static final FocusTargetElement c = new FocusTargetElement();
        public static final int d = 0;

        private FocusTargetElement() {
        }

        @Override // defpackage.gha
        public boolean equals(@k1b Object obj) {
            return obj == this;
        }

        @Override // defpackage.gha
        public int hashCode() {
            return 1739042953;
        }

        @Override // defpackage.gha
        public void inspectableProperties(@dza ms7 ms7Var) {
            ms7Var.setName("focusTarget");
        }

        @Override // defpackage.gha
        public void update(@dza FocusTargetNode focusTargetNode) {
        }

        @Override // defpackage.gha
        @dza
        public FocusTargetNode create() {
            return new FocusTargetNode();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rb6.values().length];
            try {
                iArr[rb6.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rb6.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rb6.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rb6.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.h<i> a;
        public final /* synthetic */ FocusTargetNode b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gdd.h<i> hVar, FocusTargetNode focusTargetNode) {
            super(0);
            this.a = hVar;
            this.b = focusTargetNode;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, androidx.compose.ui.focus.i] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.a = this.b.fetchFocusProperties$ui_release();
        }
    }

    public static /* synthetic */ void getFocusState$annotations() {
    }

    private final void initializeFocusState() {
        if (initializeFocusState$isInitialized(this)) {
            throw new IllegalStateException("Re-initializing focus target node.");
        }
        xb6 xb6VarRequireTransactionManager = vb6.requireTransactionManager(this);
        try {
            if (xb6VarRequireTransactionManager.c) {
                xb6VarRequireTransactionManager.cancelTransaction();
            }
            xb6VarRequireTransactionManager.beginTransaction();
            setFocusState((initializeFocusState$isInActiveSubTree(this) && initializeFocusState$hasActiveChild(this)) ? rb6.ActiveParent : rb6.Inactive);
            u1h u1hVar = u1h.a;
        } finally {
            xb6VarRequireTransactionManager.commitTransaction();
        }
    }

    private static final boolean initializeFocusState$hasActiveChild(FocusTargetNode focusTargetNode) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            op7.throwIllegalStateException("visitSubtreeIf called on an unattached node");
        }
        pqa pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar, focusTargetNode.getNode());
        } else {
            pqaVar.add(child$ui_release);
        }
        while (pqaVar.isNotEmpty()) {
            androidx.compose.ui.e.d dVar = (androidx.compose.ui.e.d) pqaVar.removeAt(pqaVar.getSize() - 1);
            if ((dVar.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                for (androidx.compose.ui.e.d child$ui_release2 = dVar; child$ui_release2 != null; child$ui_release2 = child$ui_release2.getChild$ui_release()) {
                    if ((child$ui_release2.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        androidx.compose.ui.e.d dVarPop = child$ui_release2;
                        pqa pqaVar2 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVarPop;
                                if (initializeFocusState$isInitialized(focusTargetNode2)) {
                                    int i = a.a[focusTargetNode2.getFocusState().ordinal()];
                                    if (i == 1 || i == 2 || i == 3) {
                                        return true;
                                    }
                                    if (i == 4) {
                                        return false;
                                    }
                                    throw new ixa();
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i2 = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar2 == null) {
                                                pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar2.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar2.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar2);
                        }
                    }
                }
            }
            xw3.addLayoutNodeChildren(pqaVar, dVar);
        }
        return false;
    }

    private static final boolean initializeFocusState$isInActiveSubTree(FocusTargetNode focusTargetNode) {
        lxa nodes$ui_release;
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d parent$ui_release = focusTargetNode.getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
        while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        androidx.compose.ui.e.d dVarPop = parent$ui_release;
                        pqa pqaVar = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVarPop;
                                if (initializeFocusState$isInitialized(focusTargetNode2)) {
                                    int i = a.a[focusTargetNode2.getFocusState().ordinal()];
                                    if (i == 1 || i == 2) {
                                        return false;
                                    }
                                    if (i == 3) {
                                        return true;
                                    }
                                    if (i == 4) {
                                        return false;
                                    }
                                    throw new ixa();
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i2 = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar == null) {
                                                pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar);
                        }
                    }
                    parent$ui_release = parent$ui_release.getParent$ui_release();
                }
            }
            qj8VarRequireLayoutNode = qj8VarRequireLayoutNode.getParent$ui_release();
            parent$ui_release = (qj8VarRequireLayoutNode == null || (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        return false;
    }

    private static final boolean initializeFocusState$isInitialized(FocusTargetNode focusTargetNode) {
        return focusTargetNode.Z != null;
    }

    public final void commitFocusState$ui_release() {
        rb6 uncommittedFocusState = vb6.requireTransactionManager(this).getUncommittedFocusState(this);
        if (uncommittedFocusState != null) {
            this.Z = uncommittedFocusState;
        } else {
            op7.throwIllegalStateExceptionForNullCheck("committing a node that was not updated in the current transaction");
            throw new bg8();
        }
    }

    /* JADX INFO: renamed from: fetchCustomEnter-aToIllA$ui_release, reason: not valid java name */
    public final void m483fetchCustomEnteraToIllA$ui_release(int i, @dza gm6<? super l, u1h> gm6Var) {
        if (this.Y) {
            return;
        }
        this.Y = true;
        try {
            l lVarInvoke = fetchFocusProperties$ui_release().getEnter().invoke(c.m486boximpl(i));
            if (lVarInvoke != l.b.getDefault()) {
                gm6Var.invoke(lVarInvoke);
            }
        } finally {
            wp7.finallyStart(1);
            this.Y = false;
            wp7.finallyEnd(1);
        }
    }

    /* JADX INFO: renamed from: fetchCustomExit-aToIllA$ui_release, reason: not valid java name */
    public final void m484fetchCustomExitaToIllA$ui_release(int i, @dza gm6<? super l, u1h> gm6Var) {
        if (this.X) {
            return;
        }
        this.X = true;
        try {
            l lVarInvoke = fetchFocusProperties$ui_release().getExit().invoke(c.m486boximpl(i));
            if (lVarInvoke != l.b.getDefault()) {
                gm6Var.invoke(lVarInvoke);
            }
        } finally {
            wp7.finallyStart(1);
            this.X = false;
            wp7.finallyEnd(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14 */
    @dza
    public final i fetchFocusProperties$ui_release() {
        lxa nodes$ui_release;
        j jVar = new j();
        int iM4014constructorimpl = qxa.m4014constructorimpl(2048);
        int iM4014constructorimpl2 = qxa.m4014constructorimpl(1024);
        androidx.compose.ui.e.d node = getNode();
        int i = iM4014constructorimpl | iM4014constructorimpl2;
        if (!getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d node2 = getNode();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(this);
        loop0: while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & i) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui_release() & i) != 0) {
                        if (node2 != node && (node2.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                            androidx.compose.ui.e.d dVarPop = node2;
                            pqa pqaVar = null;
                            while (dVarPop != 0) {
                                if (dVarPop instanceof ib6) {
                                    ((ib6) dVarPop).applyFocusProperties(jVar);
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
                    node2 = node2.getParent$ui_release();
                }
            }
            qj8VarRequireLayoutNode = qj8VarRequireLayoutNode.getParent$ui_release();
            node2 = (qj8VarRequireLayoutNode == null || (nodes$ui_release = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
        }
        return jVar;
    }

    @k1b
    public final xy0 getBeyondBoundsLayoutParent() {
        return (xy0) getCurrent(yy0.getModifierLocalBeyondBoundsLayout());
    }

    public final int getPreviouslyFocusedChildHash() {
        return this.h1;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.g1;
    }

    public final void invalidateFocus$ui_release() {
        i iVar;
        if (this.Z == null) {
            initializeFocusState();
        }
        int i = a.a[getFocusState().ordinal()];
        if (i == 1 || i == 2) {
            gdd.h hVar = new gdd.h();
            ahb.observeReads(this, new b(hVar, this));
            T t = hVar.a;
            if (t == 0) {
                t08.throwUninitializedPropertyAccessException("focusProperties");
                iVar = null;
            } else {
                iVar = (i) t;
            }
            if (iVar.getCanFocus()) {
                return;
            }
            xw3.requireOwner(this).getFocusOwner().clearFocus(true);
        }
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        int i = a.a[getFocusState().ordinal()];
        if (i == 1 || i == 2) {
            xw3.requireOwner(this).getFocusOwner().mo476clearFocusI7lrPNg(true, true, false, c.b.m497getExitdhqQ8s());
            vb6.invalidateFocusTarget(this);
        } else if (i == 3) {
            xb6 xb6VarRequireTransactionManager = vb6.requireTransactionManager(this);
            try {
                if (xb6VarRequireTransactionManager.c) {
                    xb6VarRequireTransactionManager.cancelTransaction();
                }
                xb6VarRequireTransactionManager.beginTransaction();
                setFocusState(rb6.Inactive);
                u1h u1hVar = u1h.a;
                xb6VarRequireTransactionManager.commitTransaction();
            } catch (Throwable th) {
                xb6VarRequireTransactionManager.commitTransaction();
                throw th;
            }
        }
        this.Z = null;
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        rb6 focusState = getFocusState();
        invalidateFocus$ui_release();
        if (focusState != getFocusState()) {
            wa6.refreshFocusEventNodes(this);
        }
    }

    public void setFocusState(@dza rb6 rb6Var) {
        vb6.requireTransactionManager(this).setUncommittedFocusState(this, rb6Var);
    }

    public final void setPreviouslyFocusedChildHash(int i) {
        this.h1 = i;
    }

    @Override // defpackage.tb6
    @dza
    public rb6 getFocusState() {
        rb6 uncommittedFocusState;
        xb6 focusTransactionManager = vb6.getFocusTransactionManager(this);
        if (focusTransactionManager != null && (uncommittedFocusState = focusTransactionManager.getUncommittedFocusState(this)) != null) {
            return uncommittedFocusState;
        }
        rb6 rb6Var = this.Z;
        return rb6Var == null ? rb6.Inactive : rb6Var;
    }
}
