package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.ex3;
import defpackage.gm6;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.lxa;
import defpackage.nxa;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.si8;
import defpackage.t08;
import defpackage.ti8;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,173:1\n1#2:174\n1#2:178\n1#2:249\n1#2:324\n94#3:175\n94#3:246\n94#3:317\n297#4:176\n137#4:177\n138#4:179\n139#4,7:183\n146#4,9:191\n432#4,6:200\n442#4,2:207\n444#4,17:212\n461#4,8:232\n155#4,6:240\n297#4:247\n137#4:248\n138#4:250\n139#4,7:254\n146#4,9:262\n432#4,6:271\n442#4,2:278\n444#4,17:283\n461#4,8:303\n155#4,6:311\n251#4,5:318\n62#4:323\n63#4,8:325\n432#4,6:333\n442#4,2:340\n444#4,8:345\n452#4,9:356\n461#4,8:368\n72#4,7:376\n1208#5:180\n1187#5,2:181\n1208#5:251\n1187#5,2:252\n1208#5:353\n1187#5,2:354\n48#6:190\n48#6:261\n264#7:206\n264#7:277\n264#7:339\n245#8,3:209\n248#8,3:229\n245#8,3:280\n248#8,3:300\n245#8,3:342\n248#8,3:365\n*S KotlinDebug\n*F\n+ 1 FocusTraversal.kt\nandroidx/compose/ui/focus/FocusTraversalKt\n*L\n143#1:178\n157#1:249\n168#1:324\n143#1:175\n157#1:246\n168#1:317\n143#1:176\n143#1:177\n143#1:179\n143#1:183,7\n143#1:191,9\n143#1:200,6\n143#1:207,2\n143#1:212,17\n143#1:232,8\n143#1:240,6\n157#1:247\n157#1:248\n157#1:250\n157#1:254,7\n157#1:262,9\n157#1:271,6\n157#1:278,2\n157#1:283,17\n157#1:303,8\n157#1:311,6\n168#1:318,5\n168#1:323\n168#1:325,8\n168#1:333,6\n168#1:340,2\n168#1:345,8\n168#1:356,9\n168#1:368,8\n168#1:376,7\n143#1:180\n143#1:181,2\n157#1:251\n157#1:252,2\n168#1:353\n168#1:354,2\n143#1:190\n157#1:261\n143#1:206\n157#1:277\n168#1:339\n143#1:209,3\n143#1:229,3\n157#1:280,3\n157#1:300,3\n168#1:342,3\n168#1:365,3\n*E\n"})
public final class r {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[rb6.values().length];
            try {
                iArr2[rb6.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[rb6.ActiveParent.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[rb6.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[rb6.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    @dza
    /* JADX INFO: renamed from: customFocusSearch--OM-vw8, reason: not valid java name */
    public static final l m516customFocusSearchOMvw8(@dza FocusTargetNode focusTargetNode, int i, @dza ti8 ti8Var) {
        l end;
        i iVarFetchFocusProperties$ui_release = focusTargetNode.fetchFocusProperties$ui_release();
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s())) {
            return iVarFetchFocusProperties$ui_release.getNext();
        }
        if (c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s())) {
            return iVarFetchFocusProperties$ui_release.getPrevious();
        }
        if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            return iVarFetchFocusProperties$ui_release.getUp();
        }
        if (c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
            return iVarFetchFocusProperties$ui_release.getDown();
        }
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            int i2 = a.a[ti8Var.ordinal()];
            if (i2 == 1) {
                end = iVarFetchFocusProperties$ui_release.getStart();
            } else {
                if (i2 != 2) {
                    throw new ixa();
                }
                end = iVarFetchFocusProperties$ui_release.getEnd();
            }
            if (end == l.b.getDefault()) {
                end = null;
            }
            if (end == null) {
                return iVarFetchFocusProperties$ui_release.getLeft();
            }
        } else {
            if (!c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
                if (c.m489equalsimpl0(i, aVar.m496getEnterdhqQ8s())) {
                    return iVarFetchFocusProperties$ui_release.getEnter().invoke(c.m486boximpl(i));
                }
                if (c.m489equalsimpl0(i, aVar.m497getExitdhqQ8s())) {
                    return iVarFetchFocusProperties$ui_release.getExit().invoke(c.m486boximpl(i));
                }
                throw new IllegalStateException("invalid FocusDirection");
            }
            int i3 = a.a[ti8Var.ordinal()];
            if (i3 == 1) {
                end = iVarFetchFocusProperties$ui_release.getEnd();
            } else {
                if (i3 != 2) {
                    throw new ixa();
                }
                end = iVarFetchFocusProperties$ui_release.getStart();
            }
            if (end == l.b.getDefault()) {
                end = null;
            }
            if (end == null) {
                return iVarFetchFocusProperties$ui_release.getRight();
            }
        }
        return end;
    }

    @k1b
    public static final FocusTargetNode findActiveFocusNode(@dza FocusTargetNode focusTargetNode) {
        int i = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i != 1) {
            if (i == 2) {
                int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
                if (!focusTargetNode.getNode().isAttached()) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                pqa pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
                androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
                if (child$ui_release == null) {
                    xw3.addLayoutNodeChildren(pqaVar, focusTargetNode.getNode());
                } else {
                    pqaVar.add(child$ui_release);
                }
                while (pqaVar.isNotEmpty()) {
                    androidx.compose.ui.e.d dVarPop = (androidx.compose.ui.e.d) pqaVar.removeAt(pqaVar.getSize() - 1);
                    if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                        xw3.addLayoutNodeChildren(pqaVar, dVarPop);
                    } else {
                        while (dVarPop != null) {
                            if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                pqa pqaVar2 = null;
                                while (dVarPop != null) {
                                    if (dVarPop instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNodeFindActiveFocusNode = findActiveFocusNode((FocusTargetNode) dVarPop);
                                        if (focusTargetNodeFindActiveFocusNode != null) {
                                            return focusTargetNodeFindActiveFocusNode;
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
                                break;
                            }
                            dVarPop = dVarPop.getChild$ui_release();
                        }
                    }
                }
                return null;
            }
            if (i != 3) {
                if (i == 4) {
                    return null;
                }
                throw new ixa();
            }
        }
        return focusTargetNode;
    }

    private static final FocusTargetNode findNonDeactivatedParent(FocusTargetNode focusTargetNode) {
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
                                if (focusTargetNode2.fetchFocusProperties$ui_release().getCanFocus()) {
                                    return focusTargetNode2;
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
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
        return null;
    }

    @dza
    public static final ocd focusRect(@dza FocusTargetNode focusTargetNode) {
        ocd ocdVarLocalBoundingBoxOf;
        nxa coordinator$ui_release = focusTargetNode.getCoordinator$ui_release();
        return (coordinator$ui_release == null || (ocdVarLocalBoundingBoxOf = si8.findRootCoordinates(coordinator$ui_release).localBoundingBoxOf(coordinator$ui_release, false)) == null) ? ocd.e.getZero() : ocdVarLocalBoundingBoxOf;
    }

    @k1b
    /* JADX INFO: renamed from: focusSearch-0X8WOeE, reason: not valid java name */
    public static final Boolean m517focusSearch0X8WOeE(@dza FocusTargetNode focusTargetNode, int i, @dza ti8 ti8Var, @k1b ocd ocdVar, @dza gm6<? super FocusTargetNode, Boolean> gm6Var) {
        int iM501getRightdhqQ8s;
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s())) {
            return Boolean.valueOf(s.m520oneDimensionalFocusSearchOMvw8(focusTargetNode, i, gm6Var));
        }
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
            return t.m529twoDimensionalFocusSearchsMXa3k8(focusTargetNode, i, ocdVar, gm6Var);
        }
        if (!c.m489equalsimpl0(i, aVar.m496getEnterdhqQ8s())) {
            if (c.m489equalsimpl0(i, aVar.m497getExitdhqQ8s())) {
                FocusTargetNode focusTargetNodeFindActiveFocusNode = findActiveFocusNode(focusTargetNode);
                FocusTargetNode focusTargetNodeFindNonDeactivatedParent = focusTargetNodeFindActiveFocusNode != null ? findNonDeactivatedParent(focusTargetNodeFindActiveFocusNode) : null;
                return Boolean.valueOf((focusTargetNodeFindNonDeactivatedParent == null || t08.areEqual(focusTargetNodeFindNonDeactivatedParent, focusTargetNode)) ? false : gm6Var.invoke(focusTargetNodeFindNonDeactivatedParent).booleanValue());
            }
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) c.m491toStringimpl(i))).toString());
        }
        int i2 = a.a[ti8Var.ordinal()];
        if (i2 == 1) {
            iM501getRightdhqQ8s = aVar.m501getRightdhqQ8s();
        } else {
            if (i2 != 2) {
                throw new ixa();
            }
            iM501getRightdhqQ8s = aVar.m498getLeftdhqQ8s();
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode2 = findActiveFocusNode(focusTargetNode);
        if (focusTargetNodeFindActiveFocusNode2 != null) {
            return t.m529twoDimensionalFocusSearchsMXa3k8(focusTargetNodeFindActiveFocusNode2, iM501getRightdhqQ8s, ocdVar, gm6Var);
        }
        return null;
    }

    @k1b
    public static final FocusTargetNode getActiveChild(@dza FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.getNode().isAttached()) {
            return null;
        }
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = focusTargetNode.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar, focusTargetNode.getNode());
        } else {
            pqaVar.add(child$ui_release);
        }
        while (pqaVar.isNotEmpty()) {
            androidx.compose.ui.e.d dVarPop = (androidx.compose.ui.e.d) pqaVar.removeAt(pqaVar.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar2 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVarPop;
                                if (focusTargetNode2.getNode().isAttached()) {
                                    int i = a.b[focusTargetNode2.getFocusState().ordinal()];
                                    if (i == 1 || i == 2 || i == 3) {
                                        return focusTargetNode2;
                                    }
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
                        break;
                    }
                    dVarPop = dVarPop.getChild$ui_release();
                }
            }
        }
        return null;
    }

    public static final boolean isEligibleForFocusSearch(@dza FocusTargetNode focusTargetNode) {
        qj8 layoutNode;
        nxa coordinator$ui_release;
        qj8 layoutNode2;
        nxa coordinator$ui_release2 = focusTargetNode.getCoordinator$ui_release();
        return (coordinator$ui_release2 == null || (layoutNode = coordinator$ui_release2.getLayoutNode()) == null || !layoutNode.isPlaced() || (coordinator$ui_release = focusTargetNode.getCoordinator$ui_release()) == null || (layoutNode2 = coordinator$ui_release.getLayoutNode()) == null || !layoutNode2.isAttached()) ? false : true;
    }
}
