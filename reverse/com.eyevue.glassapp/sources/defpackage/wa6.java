package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.FocusTargetNode;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusEventModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusEventModifierNode.kt\nandroidx/compose/ui/focus/FocusEventModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,71:1\n94#2:72\n98#2:182\n94#2:183\n303#3:73\n432#3,6:74\n442#3,2:81\n444#3,8:86\n452#3,9:97\n461#3,8:109\n304#3:117\n137#3:118\n138#3,8:120\n146#3,9:129\n432#3,37:138\n155#3,6:175\n305#3:181\n262#3,2:184\n62#3:186\n63#3,8:188\n264#3:196\n265#3,2:198\n432#3,12:200\n444#3,8:215\n452#3,9:226\n461#3,8:238\n268#3:246\n72#3,7:247\n269#3:254\n264#4:80\n264#4:197\n245#5,3:83\n248#5,3:106\n245#5,3:212\n248#5,3:235\n1208#6:94\n1187#6,2:95\n1208#6:223\n1187#6,2:224\n1#7:119\n1#7:187\n48#8:128\n*S KotlinDebug\n*F\n+ 1 FocusEventModifierNode.kt\nandroidx/compose/ui/focus/FocusEventModifierNodeKt\n*L\n47#1:72\n66#1:182\n66#1:183\n47#1:73\n47#1:74,6\n47#1:81,2\n47#1:86,8\n47#1:97,9\n47#1:109,8\n47#1:117\n47#1:118\n47#1:120,8\n47#1:129,9\n47#1:138,37\n47#1:175,6\n47#1:181\n66#1:184,2\n66#1:186\n66#1:188,8\n66#1:196\n66#1:198,2\n66#1:200,12\n66#1:215,8\n66#1:226,9\n66#1:238,8\n66#1:246\n66#1:247,7\n66#1:254\n47#1:80\n66#1:197\n47#1:83,3\n47#1:106,3\n66#1:212,3\n66#1:235,3\n47#1:94\n47#1:95,2\n66#1:223\n66#1:224,2\n47#1:119\n66#1:187\n47#1:128\n*E\n"})
public final class wa6 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rb6.values().length];
            try {
                iArr[rb6.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rb6.ActiveParent.ordinal()] = 2;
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

    @dza
    public static final qb6 getFocusState(@dza va6 va6Var) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        e.d node = va6Var.getNode();
        pqa pqaVar = null;
        while (node != null) {
            if (node instanceof FocusTargetNode) {
                rb6 focusState = ((FocusTargetNode) node).getFocusState();
                int i = a.a[focusState.ordinal()];
                if (i == 1 || i == 2 || i == 3) {
                    return focusState;
                }
            } else if ((node.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (node instanceof ex3)) {
                int i2 = 0;
                for (e.d delegate$ui_release = ((ex3) node).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        i2++;
                        if (i2 == 1) {
                            node = delegate$ui_release;
                        } else {
                            if (pqaVar == null) {
                                pqaVar = new pqa(new e.d[16], 0);
                            }
                            if (node != null) {
                                pqaVar.add(node);
                                node = null;
                            }
                            pqaVar.add(delegate$ui_release);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            node = xw3.pop(pqaVar);
        }
        if (!va6Var.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar2 = new pqa(new e.d[16], 0);
        e.d child$ui_release = va6Var.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar2, va6Var.getNode());
        } else {
            pqaVar2.add(child$ui_release);
        }
        while (pqaVar2.isNotEmpty()) {
            e.d dVarPop = (e.d) pqaVar2.removeAt(pqaVar2.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar2, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar3 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                rb6 focusState2 = ((FocusTargetNode) dVarPop).getFocusState();
                                int i3 = a.a[focusState2.ordinal()];
                                if (i3 == 1 || i3 == 2 || i3 == 3) {
                                    return focusState2;
                                }
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i4 = 0;
                                for (e.d delegate$ui_release2 = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release2 != null; delegate$ui_release2 = delegate$ui_release2.getChild$ui_release()) {
                                    if ((delegate$ui_release2.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            dVarPop = delegate$ui_release2;
                                        } else {
                                            if (pqaVar3 == null) {
                                                pqaVar3 = new pqa(new e.d[16], 0);
                                            }
                                            if (dVarPop != null) {
                                                pqaVar3.add(dVarPop);
                                                dVarPop = null;
                                            }
                                            pqaVar3.add(delegate$ui_release2);
                                        }
                                    }
                                }
                                if (i4 == 1) {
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
        return rb6.Inactive;
    }

    public static final void invalidateFocusEvent(@dza va6 va6Var) {
        xw3.requireOwner(va6Var).getFocusOwner().scheduleInvalidation(va6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14 */
    public static final void refreshFocusEventNodes(@dza FocusTargetNode focusTargetNode) {
        lxa nodes$ui_release;
        int iM4014constructorimpl = qxa.m4014constructorimpl(4096);
        int iM4014constructorimpl2 = qxa.m4014constructorimpl(1024);
        e.d node = focusTargetNode.getNode();
        int i = iM4014constructorimpl | iM4014constructorimpl2;
        if (!focusTargetNode.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        e.d node2 = focusTargetNode.getNode();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
        while (qj8VarRequireLayoutNode != null) {
            if ((qj8VarRequireLayoutNode.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & i) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui_release() & i) != 0) {
                        if (node2 != node && (node2.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                            return;
                        }
                        if ((node2.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                            e.d dVarPop = node2;
                            pqa pqaVar = null;
                            while (dVarPop != 0) {
                                if (dVarPop instanceof va6) {
                                    va6 va6Var = (va6) dVarPop;
                                    va6Var.onFocusEvent(getFocusState(va6Var));
                                } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                    e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release();
                                    int i2 = 0;
                                    dVarPop = dVarPop;
                                    while (delegate$ui_release != null) {
                                        if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                dVarPop = delegate$ui_release;
                                            } else {
                                                if (pqaVar == null) {
                                                    pqaVar = new pqa(new e.d[16], 0);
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
    }
}
