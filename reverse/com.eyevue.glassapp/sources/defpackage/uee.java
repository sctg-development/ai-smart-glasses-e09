package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,486:1\n80#2:487\n80#2:564\n766#3:488\n697#3,8:489\n720#3,3:497\n705#3,2:500\n698#3:502\n767#3:508\n699#3,11:547\n723#3,3:558\n710#3:561\n700#3:562\n769#3:563\n690#3,15:565\n720#3,3:580\n705#3,2:583\n698#3:585\n691#3,2:591\n699#3,11:631\n723#3,3:642\n710#3:645\n700#3:646\n693#3:647\n432#4,5:503\n437#4:509\n442#4,2:511\n444#4,8:516\n452#4,9:527\n461#4,8:539\n432#4,5:586\n437#4:593\n442#4,2:595\n444#4,8:600\n452#4,9:611\n461#4,8:623\n264#5:510\n264#5:594\n245#6,3:513\n248#6,3:536\n245#6,3:597\n248#6,3:620\n1208#7:524\n1187#7,2:525\n1208#7:608\n1187#7,2:609\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n*L\n46#1:487\n461#1:564\n46#1:488\n46#1:489,8\n46#1:497,3\n46#1:500,2\n46#1:502\n46#1:508\n46#1:547,11\n46#1:558,3\n46#1:561\n46#1:562\n46#1:563\n461#1:565,15\n461#1:580,3\n461#1:583,2\n461#1:585\n461#1:591,2\n461#1:631,11\n461#1:642,3\n461#1:645\n461#1:646\n461#1:647\n46#1:503,5\n46#1:509\n46#1:511,2\n46#1:516,8\n46#1:527,9\n46#1:539,8\n461#1:586,5\n461#1:593\n461#1:595,2\n461#1:600,8\n461#1:611,9\n461#1:623,8\n46#1:510\n461#1:594\n46#1:513,3\n46#1:536,3\n461#1:597,3\n461#1:620,3\n46#1:524\n46#1:525,2\n461#1:608\n461#1:609,2\n*E\n"})
public final class uee {
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[EDGE_INSN: B:41:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    @dza
    public static final see SemanticsNode(@dza qj8 qj8Var, boolean z) {
        lxa nodes$ui_release = qj8Var.getNodes$ui_release();
        int iM4014constructorimpl = qxa.m4014constructorimpl(8);
        Object obj = null;
        if ((nodes$ui_release.getAggregateChildKindSet() & iM4014constructorimpl) != 0) {
            loop0: for (e.d head$ui_release = nodes$ui_release.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                if ((head$ui_release.getKindSet$ui_release() & iM4014constructorimpl) == 0) {
                    if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        break;
                        break;
                    }
                } else {
                    e.d dVarPop = head$ui_release;
                    pqa pqaVar = null;
                    while (dVarPop != null) {
                        if (dVarPop instanceof qee) {
                            obj = dVarPop;
                            break loop0;
                        }
                        if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                            int i = 0;
                            for (e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                    i++;
                                    if (i == 1) {
                                        dVarPop = delegate$ui_release;
                                    } else {
                                        if (pqaVar == null) {
                                            pqaVar = new pqa(new e.d[16], 0);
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
                    if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        break;
                    }
                }
            }
        }
        t08.checkNotNull(obj);
        e.d node = ((qee) obj).getNode();
        mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
        t08.checkNotNull(collapsedSemantics$ui_release);
        return new see(node, z, qj8Var, collapsedSemantics$ui_release);
    }

    public static /* synthetic */ see SemanticsNode$default(qee qeeVar, boolean z, qj8 qj8Var, int i, Object obj) {
        if ((i & 4) != 0) {
            qj8Var = xw3.requireLayoutNode(qeeVar);
        }
        return SemanticsNode(qeeVar, z, qj8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int contentDescriptionFakeNodeId(see seeVar) {
        return seeVar.getId() + 2000000000;
    }

    @k1b
    public static final qj8 findClosestParentNode(@dza qj8 qj8Var, @dza gm6<? super qj8, Boolean> gm6Var) {
        for (qj8 parent$ui_release = qj8Var.getParent$ui_release(); parent$ui_release != null; parent$ui_release = parent$ui_release.getParent$ui_release()) {
            if (gm6Var.invoke(parent$ui_release).booleanValue()) {
                return parent$ui_release;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007e A[LOOP:0: B:5:0x0016->B:38:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0083 A[EDGE_INSN: B:43:0x0083->B:39:0x0083 BREAK  A[LOOP:0: B:5:0x0016->B:38:0x007e], SYNTHETIC] */
    @k1b
    public static final qee getOuterMergingSemantics(@dza qj8 qj8Var) {
        lxa nodes$ui_release = qj8Var.getNodes$ui_release();
        int iM4014constructorimpl = qxa.m4014constructorimpl(8);
        Object obj = null;
        if ((nodes$ui_release.getAggregateChildKindSet() & iM4014constructorimpl) != 0) {
            loop0: for (e.d head$ui_release = nodes$ui_release.getHead$ui_release(); head$ui_release != null; head$ui_release = head$ui_release.getChild$ui_release()) {
                if ((head$ui_release.getKindSet$ui_release() & iM4014constructorimpl) == 0) {
                    if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        break;
                        break;
                    }
                } else {
                    e.d dVarPop = head$ui_release;
                    pqa pqaVar = null;
                    while (dVarPop != null) {
                        if (dVarPop instanceof qee) {
                            if (((qee) dVarPop).getShouldMergeDescendantSemantics()) {
                                obj = dVarPop;
                                break loop0;
                            }
                        } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                            int i = 0;
                            for (e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                    i++;
                                    if (i == 1) {
                                        dVarPop = delegate$ui_release;
                                    } else {
                                        if (pqaVar == null) {
                                            pqaVar = new pqa(new e.d[16], 0);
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
                    if ((head$ui_release.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        break;
                    }
                }
            }
        }
        return (qee) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final asd getRole(see seeVar) {
        return (asd) nee.getOrNull(seeVar.getUnmergedConfig$ui_release(), yee.a.getRole());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int roleFakeNodeId(see seeVar) {
        return seeVar.getId() + 1000000000;
    }

    @dza
    public static final see SemanticsNode(@dza qee qeeVar, boolean z, @dza qj8 qj8Var) {
        e.d node = qeeVar.getNode();
        mee collapsedSemantics$ui_release = qj8Var.getCollapsedSemantics$ui_release();
        if (collapsedSemantics$ui_release == null) {
            collapsedSemantics$ui_release = new mee();
        }
        return new see(node, z, qj8Var, collapsedSemantics$ui_release);
    }
}
