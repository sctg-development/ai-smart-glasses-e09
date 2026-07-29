package androidx.compose.ui.focus;

import defpackage.dza;
import defpackage.ex3;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.lxa;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.t08;
import defpackage.xw3;
import defpackage.xy0;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBeyondBoundsLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,58:1\n94#2:59\n283#3:60\n251#3,5:61\n62#3:66\n63#3,8:68\n432#3,5:76\n284#3:81\n437#3:82\n442#3,2:84\n444#3,8:89\n452#3,9:100\n461#3,8:112\n72#3,7:120\n286#3:127\n1#4:67\n264#5:83\n245#6,3:86\n248#6,3:109\n1208#7:97\n1187#7,2:98\n*S KotlinDebug\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n*L\n39#1:59\n39#1:60\n39#1:61,5\n39#1:66\n39#1:68,8\n39#1:76,5\n39#1:81\n39#1:82\n39#1:84,2\n39#1:89,8\n39#1:100,9\n39#1:112,8\n39#1:120,7\n39#1:127\n39#1:67\n39#1:83\n39#1:86,3\n39#1:109,3\n39#1:97\n39#1:98,2\n*E\n"})
public final class a {
    @k1b
    /* JADX INFO: renamed from: searchBeyondBounds--OM-vw8, reason: not valid java name */
    public static final <T> T m485searchBeyondBoundsOMvw8(@dza FocusTargetNode focusTargetNode, int i, @dza gm6<? super xy0.a, ? extends T> gm6Var) {
        androidx.compose.ui.e.d dVarPop;
        xy0 beyondBoundsLayoutParent;
        int iM5336getBeforehoxUOeE;
        lxa nodes$ui_release;
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d parent$ui_release = focusTargetNode.getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
        loop0: while (true) {
            if (qj8VarRequireLayoutNode == null) {
                dVarPop = null;
                break;
            }
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                while (parent$ui_release != null) {
                    if ((parent$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        dVarPop = parent$ui_release;
                        pqa pqaVar = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                break loop0;
                            }
                            if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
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
        FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVarPop;
        if ((focusTargetNode2 != null && t08.areEqual(focusTargetNode2.getBeyondBoundsLayoutParent(), focusTargetNode.getBeyondBoundsLayoutParent())) || (beyondBoundsLayoutParent = focusTargetNode.getBeyondBoundsLayoutParent()) == null) {
            return null;
        }
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            iM5336getBeforehoxUOeE = xy0.b.b.m5334getAbovehoxUOeE();
        } else if (c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
            iM5336getBeforehoxUOeE = xy0.b.b.m5337getBelowhoxUOeE();
        } else if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            iM5336getBeforehoxUOeE = xy0.b.b.m5338getLefthoxUOeE();
        } else if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            iM5336getBeforehoxUOeE = xy0.b.b.m5339getRighthoxUOeE();
        } else if (c.m489equalsimpl0(i, aVar.m499getNextdhqQ8s())) {
            iM5336getBeforehoxUOeE = xy0.b.b.m5335getAfterhoxUOeE();
        } else {
            if (!c.m489equalsimpl0(i, aVar.m500getPreviousdhqQ8s())) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            iM5336getBeforehoxUOeE = xy0.b.b.m5336getBeforehoxUOeE();
        }
        return (T) beyondBoundsLayoutParent.mo4182layouto7g1Pn8(iM5336getBeforehoxUOeE, gm6Var);
    }
}
