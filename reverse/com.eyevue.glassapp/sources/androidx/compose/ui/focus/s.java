package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.dza;
import defpackage.ex3;
import defpackage.gm6;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.lu7;
import defpackage.lxa;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.t08;
import defpackage.u1h;
import defpackage.xw3;
import defpackage.xy0;
import defpackage.yb6;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOneDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,266:1\n181#1,3:340\n184#1,2:344\n187#1,5:347\n196#1,3:352\n199#1,2:356\n202#1,5:359\n1187#2,2:267\n1208#2:274\n1187#2,2:275\n1187#2,2:364\n1208#2:371\n1187#2,2:372\n1187#2,2:448\n1208#2:455\n1187#2,2:456\n1208#2:570\n1187#2,2:571\n94#3:269\n94#3:366\n94#3:450\n94#3:532\n297#4:270\n137#4:271\n138#4:273\n139#4,7:277\n146#4,9:285\n432#4,6:294\n442#4,2:301\n444#4,17:306\n461#4,8:326\n155#4,6:334\n297#4:367\n137#4:368\n138#4:370\n139#4,7:374\n146#4,9:382\n432#4,6:391\n442#4,2:398\n444#4,17:403\n461#4,8:423\n155#4,6:431\n297#4:451\n137#4:452\n138#4:454\n139#4,7:458\n146#4,9:466\n432#4,6:475\n442#4,2:482\n444#4,17:487\n461#4,8:507\n155#4,6:515\n283#4:533\n251#4,5:534\n62#4:539\n63#4,8:541\n432#4,5:549\n284#4:554\n437#4:555\n442#4,2:557\n444#4,8:562\n452#4,9:573\n461#4,8:585\n72#4,7:593\n286#4:600\n1#5:272\n1#5:369\n1#5:453\n1#5:540\n48#6:284\n53#6:343\n523#6:346\n53#6:355\n523#6:358\n48#6:381\n204#6,11:437\n48#6:465\n492#6,11:521\n53#6:601\n523#6:602\n523#6:603\n53#6:604\n523#6:605\n523#6:606\n264#7:300\n264#7:397\n264#7:481\n264#7:556\n245#8,3:303\n248#8,3:323\n245#8,3:400\n248#8,3:420\n245#8,3:484\n248#8,3:504\n245#8,3:559\n248#8,3:582\n*S KotlinDebug\n*F\n+ 1 OneDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/OneDimensionalFocusSearchKt\n*L\n133#1:340,3\n133#1:344,2\n133#1:347,5\n136#1:352,3\n136#1:356,2\n136#1:359,5\n128#1:267,2\n129#1:274\n129#1:275,2\n154#1:364,2\n155#1:371\n155#1:372,2\n164#1:448,2\n165#1:455\n165#1:456,2\n176#1:570\n176#1:571,2\n129#1:269\n155#1:366\n165#1:450\n176#1:532\n129#1:270\n129#1:271\n129#1:273\n129#1:277,7\n129#1:285,9\n129#1:294,6\n129#1:301,2\n129#1:306,17\n129#1:326,8\n129#1:334,6\n155#1:367\n155#1:368\n155#1:370\n155#1:374,7\n155#1:382,9\n155#1:391,6\n155#1:398,2\n155#1:403,17\n155#1:423,8\n155#1:431,6\n165#1:451\n165#1:452\n165#1:454\n165#1:458,7\n165#1:466,9\n165#1:475,6\n165#1:482,2\n165#1:487,17\n165#1:507,8\n165#1:515,6\n176#1:533\n176#1:534,5\n176#1:539\n176#1:541,8\n176#1:549,5\n176#1:554\n176#1:555\n176#1:557,2\n176#1:562,8\n176#1:573,9\n176#1:585,8\n176#1:593,7\n176#1:600\n129#1:272\n155#1:369\n165#1:453\n176#1:540\n129#1:284\n133#1:343\n133#1:346\n136#1:355\n136#1:358\n155#1:381\n158#1:437,11\n165#1:465\n168#1:521,11\n183#1:601\n185#1:602\n187#1:603\n198#1:604\n200#1:605\n202#1:606\n129#1:300\n155#1:397\n165#1:481\n176#1:556\n129#1:303,3\n129#1:323,3\n155#1:400,3\n155#1:420,3\n165#1:484,3\n165#1:504,3\n176#1:559,3\n176#1:582,3\n*E\n"})
public final class s {

    @dza
    public static final String a = "This function should only be used for 1-D focus search";

    @dza
    public static final String b = "ActiveParent must have a focusedChild";

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rb6.values().length];
            try {
                iArr[rb6.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rb6.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rb6.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[rb6.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<xy0.a, Boolean> {
        public final /* synthetic */ FocusTargetNode a;
        public final /* synthetic */ FocusTargetNode b;
        public final /* synthetic */ int c;
        public final /* synthetic */ gm6<FocusTargetNode, Boolean> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
            super(1);
            this.a = focusTargetNode;
            this.b = focusTargetNode2;
            this.c = i;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        @k1b
        public final Boolean invoke(@dza xy0.a aVar) {
            boolean zM521searchChildren4C6V_qg = s.m521searchChildren4C6V_qg(this.a, this.b, this.c, this.d);
            Boolean boolValueOf = Boolean.valueOf(zM521searchChildren4C6V_qg);
            if (zM521searchChildren4C6V_qg || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final boolean backwardFocusSearch(FocusTargetNode focusTargetNode, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        rb6 focusState = focusTargetNode.getFocusState();
        int[] iArr = a.a;
        int i = iArr[focusState.ordinal()];
        if (i == 1) {
            FocusTargetNode activeChild = r.getActiveChild(focusTargetNode);
            if (activeChild == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            int i2 = iArr[activeChild.getFocusState().ordinal()];
            if (i2 != 1) {
                if (i2 == 2 || i2 == 3) {
                    return m519generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, c.b.m500getPreviousdhqQ8s(), gm6Var);
                }
                if (i2 != 4) {
                    throw new ixa();
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (!backwardFocusSearch(activeChild, gm6Var) && !m519generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, c.b.m500getPreviousdhqQ8s(), gm6Var) && (!activeChild.fetchFocusProperties$ui_release().getCanFocus() || !gm6Var.invoke(activeChild).booleanValue())) {
                return false;
            }
        } else {
            if (i == 2 || i == 3) {
                return pickChildForBackwardSearch(focusTargetNode, gm6Var);
            }
            if (i != 4) {
                throw new ixa();
            }
            if (!pickChildForBackwardSearch(focusTargetNode, gm6Var)) {
                if (!(focusTargetNode.fetchFocusProperties$ui_release().getCanFocus() ? gm6Var.invoke(focusTargetNode).booleanValue() : false)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static final <T> void forEachItemAfter(pqa<T> pqaVar, T t, gm6<? super T, u1h> gm6Var) {
        boolean z = false;
        lu7 lu7Var = new lu7(0, pqaVar.getSize() - 1);
        int first = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            if (z) {
                gm6Var.invoke(pqaVar.getContent()[first]);
            }
            if (t08.areEqual(pqaVar.getContent()[first], t)) {
                z = true;
            }
            if (first == last) {
                return;
            } else {
                first++;
            }
        }
    }

    private static final <T> void forEachItemBefore(pqa<T> pqaVar, T t, gm6<? super T, u1h> gm6Var) {
        boolean z = false;
        lu7 lu7Var = new lu7(0, pqaVar.getSize() - 1);
        int first = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first > last) {
            return;
        }
        while (true) {
            if (z) {
                gm6Var.invoke(pqaVar.getContent()[last]);
            }
            if (t08.areEqual(pqaVar.getContent()[last], t)) {
                z = true;
            }
            if (last == first) {
                return;
            } else {
                last--;
            }
        }
    }

    private static final boolean forwardFocusSearch(FocusTargetNode focusTargetNode, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        int i = a.a[focusTargetNode.getFocusState().ordinal()];
        if (i == 1) {
            FocusTargetNode activeChild = r.getActiveChild(focusTargetNode);
            if (activeChild != null) {
                return forwardFocusSearch(activeChild, gm6Var) || m519generateAndSearchChildren4C6V_qg(focusTargetNode, activeChild, c.b.m499getNextdhqQ8s(), gm6Var);
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        if (i == 2 || i == 3) {
            return pickChildForForwardSearch(focusTargetNode, gm6Var);
        }
        if (i == 4) {
            return focusTargetNode.fetchFocusProperties$ui_release().getCanFocus() ? gm6Var.invoke(focusTargetNode).booleanValue() : pickChildForForwardSearch(focusTargetNode, gm6Var);
        }
        throw new ixa();
    }

    /* JADX INFO: renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    private static final boolean m519generateAndSearchChildren4C6V_qg(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        if (m521searchChildren4C6V_qg(focusTargetNode, focusTargetNode2, i, gm6Var)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.m485searchBeyondBoundsOMvw8(focusTargetNode, i, new b(focusTargetNode, focusTargetNode2, i, gm6Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private static /* synthetic */ void getInvalidFocusDirection$annotations() {
    }

    private static /* synthetic */ void getNoActiveChild$annotations() {
    }

    private static final boolean isRoot(FocusTargetNode focusTargetNode) {
        androidx.compose.ui.e.d dVar;
        lxa nodes$ui_release;
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d parent$ui_release = focusTargetNode.getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
        loop0: while (true) {
            dVar = null;
            if (qj8VarRequireLayoutNode == null) {
                break;
            }
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        androidx.compose.ui.e.d dVarPop = parent$ui_release;
                        pqa pqaVar = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                dVar = dVarPop;
                                break loop0;
                            }
                            if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i == 1) {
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
        return dVar == null;
    }

    /* JADX INFO: renamed from: oneDimensionalFocusSearch--OM-vw8, reason: not valid java name */
    public static final boolean m520oneDimensionalFocusSearchOMvw8(@dza FocusTargetNode focusTargetNode, int i, @dza gm6<? super FocusTargetNode, Boolean> gm6Var) {
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s())) {
            return forwardFocusSearch(focusTargetNode, gm6Var);
        }
        if (c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s())) {
            return backwardFocusSearch(focusTargetNode, gm6Var);
        }
        throw new IllegalStateException(a);
    }

    private static final boolean pickChildForBackwardSearch(FocusTargetNode focusTargetNode, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        pqa pqaVar = new pqa(new FocusTargetNode[16], 0);
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar2, focusTargetNode.getNode());
        } else {
            pqaVar2.add(child$ui_release);
        }
        while (pqaVar2.isNotEmpty()) {
            androidx.compose.ui.e.d dVarPop = (androidx.compose.ui.e.d) pqaVar2.removeAt(pqaVar2.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar2, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar3 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                pqaVar.add((FocusTargetNode) dVarPop);
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar3 == null) {
                                                pqaVar3 = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar3.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar3.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar3);
                        }
                        break;
                    }
                    dVarPop = dVarPop.getChild$ui_release();
                }
            }
        }
        pqaVar.sortWith(yb6.a);
        int size = pqaVar.getSize();
        if (size > 0) {
            int i2 = size - 1;
            Object[] content = pqaVar.getContent();
            do {
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) content[i2];
                if (r.isEligibleForFocusSearch(focusTargetNode2) && backwardFocusSearch(focusTargetNode2, gm6Var)) {
                    return true;
                }
                i2--;
            } while (i2 >= 0);
        }
        return false;
    }

    private static final boolean pickChildForForwardSearch(FocusTargetNode focusTargetNode, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        pqa pqaVar = new pqa(new FocusTargetNode[16], 0);
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar2, focusTargetNode.getNode());
        } else {
            pqaVar2.add(child$ui_release);
        }
        while (pqaVar2.isNotEmpty()) {
            androidx.compose.ui.e.d dVarPop = (androidx.compose.ui.e.d) pqaVar2.removeAt(pqaVar2.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar2, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar3 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                pqaVar.add((FocusTargetNode) dVarPop);
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar3 == null) {
                                                pqaVar3 = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar3.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar3.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar3);
                        }
                        break;
                    }
                    dVarPop = dVarPop.getChild$ui_release();
                }
            }
        }
        pqaVar.sortWith(yb6.a);
        int size = pqaVar.getSize();
        if (size <= 0) {
            return false;
        }
        Object[] content = pqaVar.getContent();
        int i2 = 0;
        do {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) content[i2];
            if (r.isEligibleForFocusSearch(focusTargetNode2) && forwardFocusSearch(focusTargetNode2, gm6Var)) {
                return true;
            }
            i2++;
        } while (i2 < size);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m521searchChildren4C6V_qg(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        if (focusTargetNode.getFocusState() != rb6.ActiveParent) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        pqa pqaVar = new pqa(new FocusTargetNode[16], 0);
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar2, focusTargetNode.getNode());
        } else {
            pqaVar2.add(child$ui_release);
        }
        while (pqaVar2.isNotEmpty()) {
            androidx.compose.ui.e.d dVarPop = (androidx.compose.ui.e.d) pqaVar2.removeAt(pqaVar2.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar2, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar3 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                pqaVar.add((FocusTargetNode) dVarPop);
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i2 = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar3 == null) {
                                                pqaVar3 = new pqa(new androidx.compose.ui.e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar3.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar3.add(delegate$ui_release);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            dVarPop = xw3.pop(pqaVar3);
                        }
                        break;
                    }
                    dVarPop = dVarPop.getChild$ui_release();
                }
            }
        }
        pqaVar.sortWith(yb6.a);
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s())) {
            lu7 lu7Var = new lu7(0, pqaVar.getSize() - 1);
            int first = lu7Var.getFirst();
            int last = lu7Var.getLast();
            if (first <= last) {
                boolean z = false;
                while (true) {
                    if (z) {
                        FocusTargetNode focusTargetNode3 = (FocusTargetNode) pqaVar.getContent()[first];
                        if (r.isEligibleForFocusSearch(focusTargetNode3) && forwardFocusSearch(focusTargetNode3, gm6Var)) {
                            return true;
                        }
                    }
                    if (t08.areEqual(pqaVar.getContent()[first], focusTargetNode2)) {
                        z = true;
                    }
                    if (first == last) {
                        break;
                    }
                    first++;
                }
            }
        } else {
            if (!c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s())) {
                throw new IllegalStateException(a);
            }
            lu7 lu7Var2 = new lu7(0, pqaVar.getSize() - 1);
            int first2 = lu7Var2.getFirst();
            int last2 = lu7Var2.getLast();
            if (first2 <= last2) {
                boolean z2 = false;
                while (true) {
                    if (z2) {
                        FocusTargetNode focusTargetNode4 = (FocusTargetNode) pqaVar.getContent()[last2];
                        if (r.isEligibleForFocusSearch(focusTargetNode4) && backwardFocusSearch(focusTargetNode4, gm6Var)) {
                            return true;
                        }
                    }
                    if (t08.areEqual(pqaVar.getContent()[last2], focusTargetNode2)) {
                        z2 = true;
                    }
                    if (last2 == first2) {
                        break;
                    }
                    last2--;
                }
            }
        }
        if (c.m489equalsimpl0(i, c.b.m499getNextdhqQ8s()) || !focusTargetNode.fetchFocusProperties$ui_release().getCanFocus() || isRoot(focusTargetNode)) {
            return false;
        }
        return gm6Var.invoke(focusTargetNode).booleanValue();
    }
}
