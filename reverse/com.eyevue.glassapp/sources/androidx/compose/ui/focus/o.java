package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.d3e;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ex3;
import defpackage.f3e;
import defpackage.k1b;
import defpackage.o55;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qxa;
import defpackage.tn2;
import defpackage.vec;
import defpackage.wec;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusRestorer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRestorer.kt\nandroidx/compose/ui/focus/FocusRestorerKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,145:1\n94#2:146\n94#2:217\n297#3:147\n137#3:148\n138#3:150\n139#3,7:154\n146#3,9:162\n432#3,6:171\n442#3,2:178\n444#3,17:183\n461#3,8:203\n155#3,6:211\n297#3:218\n137#3:219\n138#3:221\n139#3,7:225\n146#3,9:233\n432#3,6:242\n442#3,2:249\n444#3,17:254\n461#3,8:274\n155#3,6:282\n1#4:149\n1#4:220\n1208#5:151\n1187#5,2:152\n1208#5:222\n1187#5,2:223\n48#6:161\n48#6:232\n264#7:177\n264#7:248\n245#8,3:180\n248#8,3:200\n245#8,3:251\n248#8,3:271\n*S KotlinDebug\n*F\n+ 1 FocusRestorer.kt\nandroidx/compose/ui/focus/FocusRestorerKt\n*L\n39#1:146\n59#1:217\n39#1:147\n39#1:148\n39#1:150\n39#1:154,7\n39#1:162,9\n39#1:171,6\n39#1:178,2\n39#1:183,17\n39#1:203,8\n39#1:211,6\n59#1:218\n59#1:219\n59#1:221\n59#1:225,7\n59#1:233,9\n59#1:242,6\n59#1:249,2\n59#1:254,17\n59#1:274,8\n59#1:282,6\n39#1:149\n59#1:220\n39#1:151\n39#1:152,2\n59#1:222\n59#1:223,2\n39#1:161\n59#1:232\n39#1:177\n59#1:248\n39#1:180,3\n39#1:200,3\n59#1:251,3\n59#1:271,3\n*E\n"})
public final class o {

    @dza
    public static final String a = "previouslyFocusedChildHash";

    public static final class a extends ah8 implements dm6<Object> {
        public final /* synthetic */ FocusTargetNode a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FocusTargetNode focusTargetNode) {
            super(0);
            this.a = focusTargetNode;
        }

        @Override // defpackage.dm6
        @k1b
        public final Object invoke() {
            return Integer.valueOf(this.a.getPreviouslyFocusedChildHash());
        }
    }

    @dza
    @o55
    public static final androidx.compose.ui.e focusRestorer(@dza androidx.compose.ui.e eVar, @k1b dm6<l> dm6Var) {
        return eVar.then(new FocusRestorerElement(dm6Var));
    }

    public static /* synthetic */ androidx.compose.ui.e focusRestorer$default(androidx.compose.ui.e eVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = null;
        }
        return focusRestorer(eVar, dm6Var);
    }

    @k1b
    public static final vec.a pinFocusedChild(@dza FocusTargetNode focusTargetNode) {
        vec vecVar;
        FocusTargetNode focusTargetNodeFindActiveFocusNode = r.findActiveFocusNode(focusTargetNode);
        if (focusTargetNodeFindActiveFocusNode == null || (vecVar = (vec) tn2.currentValueOf(focusTargetNodeFindActiveFocusNode, wec.getLocalPinnableContainer())) == null) {
            return null;
        }
        return vecVar.pin();
    }

    @o55
    public static final boolean restoreFocusedChild(@dza FocusTargetNode focusTargetNode) {
        d3e d3eVar;
        Object objConsumeRestored;
        if (focusTargetNode.getPreviouslyFocusedChildHash() == 0 && (d3eVar = (d3e) tn2.currentValueOf(focusTargetNode, f3e.getLocalSaveableStateRegistry())) != null && (objConsumeRestored = d3eVar.consumeRestored(a)) != null) {
            focusTargetNode.setPreviouslyFocusedChildHash(((Integer) objConsumeRestored).intValue());
        }
        if (focusTargetNode.getPreviouslyFocusedChildHash() == 0) {
            return false;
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
                                if (focusTargetNode2.isAttached() && xw3.requireLayoutNode(focusTargetNode2).getCompositeKeyHash() == focusTargetNode.getPreviouslyFocusedChildHash()) {
                                    return restoreFocusedChild(focusTargetNode2) || q.requestFocus(focusTargetNode2);
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i == 1) {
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
        return false;
    }

    @o55
    public static final boolean saveFocusedChild(@dza FocusTargetNode focusTargetNode) {
        if (!focusTargetNode.getFocusState().getHasFocus()) {
            return false;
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
                                if (focusTargetNode2.getFocusState().getHasFocus()) {
                                    focusTargetNode.setPreviouslyFocusedChildHash(xw3.requireLayoutNode(focusTargetNode2).getCompositeKeyHash());
                                    d3e d3eVar = (d3e) tn2.currentValueOf(focusTargetNode, f3e.getLocalSaveableStateRegistry());
                                    if (d3eVar != null) {
                                        d3eVar.registerProvider(a, new a(focusTargetNode));
                                    }
                                    return true;
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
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
                                if (i == 1) {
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
        return false;
    }
}
