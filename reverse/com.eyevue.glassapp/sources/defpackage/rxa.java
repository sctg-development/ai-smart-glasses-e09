package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.layout.b;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nNodeKind.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 10 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,357:1\n56#1:361\n56#1:363\n56#1:365\n56#1:367\n56#1:369\n56#1:371\n56#1:373\n56#1:375\n56#1:377\n56#1:379\n56#1:387\n56#1:389\n56#1:391\n56#1:393\n56#1:395\n56#1:397\n56#1:399\n56#1:401\n56#1:403\n56#1:405\n56#1:407\n56#1:409\n56#1:411\n56#1:413\n56#1:415\n56#1:417\n56#1:419\n59#1:450\n59#1:453\n59#1:455\n59#1:457\n59#1:459\n59#1:461\n59#1:463\n59#1:465\n59#1:467\n88#2:358\n74#2:359\n76#2:360\n78#2:362\n80#2:364\n82#2:366\n84#2:368\n98#2:370\n96#2:372\n90#2:374\n86#2:376\n88#2:378\n74#2:385\n76#2:386\n78#2:388\n80#2:390\n82#2:392\n84#2:394\n86#2:396\n88#2:398\n90#2:400\n92#2:402\n94#2:404\n96#2:406\n98#2:408\n100#2:410\n102#2:412\n105#2:414\n108#2:416\n110#2:418\n76#2:449\n76#2:451\n88#2:452\n90#2:454\n78#2:456\n80#2:458\n86#2:460\n94#2:462\n96#2:464\n98#2:466\n94#2:468\n743#3,5:380\n748#3,2:420\n42#4,7:422\n42#4,7:429\n42#4,7:436\n245#5,6:443\n245#5,3:502\n248#5,3:522\n245#5,6:539\n297#6:469\n137#6:470\n138#6:472\n139#6,7:476\n146#6,9:484\n432#6,6:493\n442#6,2:500\n444#6,17:505\n461#6,8:525\n155#6,6:533\n1#7:471\n1208#8:473\n1187#8,2:474\n48#9:483\n264#10:499\n*S KotlinDebug\n*F\n+ 1 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n117#1:361\n120#1:363\n123#1:365\n126#1:367\n132#1:369\n136#1:371\n140#1:373\n143#1:375\n146#1:377\n152#1:379\n167#1:387\n170#1:389\n173#1:391\n176#1:393\n179#1:395\n182#1:397\n185#1:399\n188#1:401\n191#1:403\n194#1:405\n197#1:407\n200#1:409\n203#1:411\n206#1:413\n209#1:415\n212#1:417\n215#1:419\n264#1:450\n271#1:453\n278#1:455\n285#1:457\n288#1:459\n291#1:461\n294#1:463\n300#1:465\n309#1:467\n66#1:358\n115#1:359\n117#1:360\n120#1:362\n123#1:364\n126#1:366\n132#1:368\n136#1:370\n140#1:372\n143#1:374\n146#1:376\n152#1:378\n165#1:385\n167#1:386\n170#1:388\n173#1:390\n176#1:392\n179#1:394\n182#1:396\n185#1:398\n188#1:400\n191#1:402\n194#1:404\n197#1:406\n200#1:408\n203#1:410\n206#1:412\n209#1:414\n212#1:416\n215#1:418\n264#1:449\n267#1:451\n271#1:452\n278#1:454\n285#1:456\n288#1:458\n291#1:460\n294#1:462\n300#1:464\n309#1:466\n315#1:468\n164#1:380,5\n164#1:420,2\n229#1:422,7\n234#1:429,7\n239#1:436,7\n251#1:443,6\n315#1:502,3\n315#1:522,3\n349#1:539,6\n315#1:469\n315#1:470\n315#1:472\n315#1:476,7\n315#1:484,9\n315#1:493,6\n315#1:500,2\n315#1:505,17\n315#1:525,8\n315#1:533,6\n315#1:471\n315#1:473\n315#1:474,2\n315#1:483\n315#1:499\n*E\n"})
public final class rxa {

    @dza
    public static final opa<Object> a = g3b.mutableObjectIntMapOf();
    public static final int b = 0;
    public static final int c = 1;
    public static final int d = 2;

    public static final void autoInvalidateInsertedNode(@dza e.d dVar) {
        if (!dVar.isAttached()) {
            op7.throwIllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(dVar, -1, 1);
    }

    public static final void autoInvalidateNodeIncludingDelegates(@dza e.d dVar, int i, int i2) {
        if (!(dVar instanceof ex3)) {
            autoInvalidateNodeSelf(dVar, i & dVar.getKindSet$ui_release(), i2);
            return;
        }
        ex3 ex3Var = (ex3) dVar;
        autoInvalidateNodeSelf(dVar, ex3Var.getSelfKindSet$ui_release() & i, i2);
        int i3 = (~ex3Var.getSelfKindSet$ui_release()) & i;
        for (e.d delegate$ui_release = ex3Var.getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            autoInvalidateNodeIncludingDelegates(delegate$ui_release, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void autoInvalidateNodeSelf(e.d dVar, int i, int i2) {
        if (i2 != 0 || dVar.getShouldAutoInvalidate()) {
            if ((qxa.m4014constructorimpl(2) & i) != 0 && (dVar instanceof jj8)) {
                mj8.invalidateMeasurement((jj8) dVar);
                if (i2 == 2) {
                    xw3.m5280requireCoordinator64DMado(dVar, qxa.m4014constructorimpl(2)).onRelease();
                }
            }
            if ((qxa.m4014constructorimpl(128) & i) != 0 && (dVar instanceof ni8) && i2 != 2) {
                xw3.requireLayoutNode(dVar).invalidateMeasurements$ui_release();
            }
            if ((qxa.m4014constructorimpl(256) & i) != 0 && (dVar instanceof cv6) && i2 != 2) {
                xw3.requireLayoutNode(dVar).invalidateOnPositioned$ui_release();
            }
            if ((qxa.m4014constructorimpl(4) & i) != 0 && (dVar instanceof th4)) {
                uh4.invalidateDraw((th4) dVar);
            }
            if ((qxa.m4014constructorimpl(8) & i) != 0 && (dVar instanceof qee)) {
                ree.invalidateSemantics((qee) dVar);
            }
            if ((qxa.m4014constructorimpl(64) & i) != 0 && (dVar instanceof i0c)) {
                j0c.invalidateParentData((i0c) dVar);
            }
            if ((qxa.m4014constructorimpl(1024) & i) != 0 && (dVar instanceof FocusTargetNode) && i2 != 2) {
                vb6.invalidateFocusTarget((FocusTargetNode) dVar);
            }
            if ((qxa.m4014constructorimpl(2048) & i) != 0 && (dVar instanceof ib6)) {
                ib6 ib6Var = (ib6) dVar;
                if (specifiesCanFocusProperty(ib6Var)) {
                    if (i2 == 2) {
                        scheduleInvalidationOfAssociatedFocusTargets(ib6Var);
                    } else {
                        jb6.invalidateFocusProperties(ib6Var);
                    }
                }
            }
            if ((i & qxa.m4014constructorimpl(4096)) == 0 || !(dVar instanceof va6)) {
                return;
            }
            wa6.invalidateFocusEvent((va6) dVar);
        }
    }

    public static final void autoInvalidateRemovedNode(@dza e.d dVar) {
        if (!dVar.isAttached()) {
            op7.throwIllegalStateException("autoInvalidateRemovedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(dVar, -1, 2);
    }

    public static final void autoInvalidateUpdatedNode(@dza e.d dVar) {
        if (!dVar.isAttached()) {
            op7.throwIllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        autoInvalidateNodeIncludingDelegates(dVar, -1, 0);
    }

    public static final int calculateNodeKindSetFrom(@dza e.d dVar) {
        if (dVar.getKindSet$ui_release() != 0) {
            return dVar.getKindSet$ui_release();
        }
        opa<Object> opaVar = a;
        Object objClassKeyForObject = ke.classKeyForObject(dVar);
        int iFindKeyIndex = opaVar.findKeyIndex(objClassKeyForObject);
        if (iFindKeyIndex >= 0) {
            return opaVar.c[iFindKeyIndex];
        }
        int iM4014constructorimpl = qxa.m4014constructorimpl(1);
        if (dVar instanceof jj8) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(2);
        }
        if (dVar instanceof th4) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(4);
        }
        if (dVar instanceof qee) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(8);
        }
        if (dVar instanceof wkc) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(16);
        }
        if (dVar instanceof aha) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(32);
        }
        if (dVar instanceof i0c) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(64);
        }
        if (dVar instanceof ni8) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(128);
        }
        if (dVar instanceof cv6) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(256);
        }
        if (dVar instanceof b) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(512);
        }
        if (dVar instanceof FocusTargetNode) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(1024);
        }
        if (dVar instanceof ib6) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(2048);
        }
        if (dVar instanceof va6) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(4096);
        }
        if (dVar instanceof fe8) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(8192);
        }
        if (dVar instanceof wsd) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(16384);
        }
        if (dVar instanceof sn2) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(32768);
        }
        if (dVar instanceof e8f) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(131072);
        }
        int iM4014constructorimpl2 = dVar instanceof crg ? qxa.m4014constructorimpl(262144) | iM4014constructorimpl : iM4014constructorimpl;
        opaVar.set(objClassKeyForObject, iM4014constructorimpl2);
        return iM4014constructorimpl2;
    }

    public static final int calculateNodeKindSetFromIncludingDelegates(@dza e.d dVar) {
        if (!(dVar instanceof ex3)) {
            return calculateNodeKindSetFrom(dVar);
        }
        ex3 ex3Var = (ex3) dVar;
        int selfKindSet$ui_release = ex3Var.getSelfKindSet$ui_release();
        for (e.d delegate$ui_release = ex3Var.getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
            selfKindSet$ui_release |= calculateNodeKindSetFromIncludingDelegates(delegate$ui_release);
        }
        return selfKindSet$ui_release;
    }

    /* JADX INFO: renamed from: contains-64DMado, reason: not valid java name */
    public static final boolean m4248contains64DMado(int i, int i2) {
        return (i & i2) != 0;
    }

    /* JADX INFO: renamed from: getIncludeSelfInTraversal-H91voCI, reason: not valid java name */
    public static final boolean m4249getIncludeSelfInTraversalH91voCI(int i) {
        return (i & qxa.m4014constructorimpl(128)) != 0;
    }

    private static /* synthetic */ void getInserted$annotations() {
    }

    private static /* synthetic */ void getRemoved$annotations() {
    }

    private static /* synthetic */ void getUpdated$annotations() {
    }

    /* JADX INFO: renamed from: or-64DMado, reason: not valid java name */
    public static final int m4250or64DMado(int i, int i2) {
        return i | i2;
    }

    private static final void scheduleInvalidationOfAssociatedFocusTargets(ib6 ib6Var) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!ib6Var.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar = new pqa(new e.d[16], 0);
        e.d child$ui_release = ib6Var.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar, ib6Var.getNode());
        } else {
            pqaVar.add(child$ui_release);
        }
        while (pqaVar.isNotEmpty()) {
            e.d dVarPop = (e.d) pqaVar.removeAt(pqaVar.getSize() - 1);
            if ((dVarPop.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) == 0) {
                xw3.addLayoutNodeChildren(pqaVar, dVarPop);
            } else {
                while (dVarPop != null) {
                    if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                        pqa pqaVar2 = null;
                        while (dVarPop != null) {
                            if (dVarPop instanceof FocusTargetNode) {
                                vb6.invalidateFocusTarget((FocusTargetNode) dVarPop);
                            } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                int i = 0;
                                for (e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i++;
                                        if (i == 1) {
                                            dVarPop = delegate$ui_release;
                                        } else {
                                            if (pqaVar2 == null) {
                                                pqaVar2 = new pqa(new e.d[16], 0);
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
    }

    private static final boolean specifiesCanFocusProperty(ib6 ib6Var) {
        un1 un1Var = un1.a;
        un1Var.reset();
        ib6Var.applyFocusProperties(un1Var);
        return un1Var.isCanFocusSet();
    }

    public static final int calculateNodeKindSetFrom(@dza e.c cVar) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1);
        if (cVar instanceof hj8) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(2);
        }
        if (cVar instanceof sh4) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(4);
        }
        if (cVar instanceof oee) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(8);
        }
        if (cVar instanceof vkc) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(16);
        }
        if ((cVar instanceof uga) || (cVar instanceof cha)) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(32);
        }
        if (cVar instanceof ua6) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(4096);
        }
        if (cVar instanceof eb6) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(2048);
        }
        if (cVar instanceof zlb) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(256);
        }
        if (cVar instanceof h0c) {
            iM4014constructorimpl |= qxa.m4014constructorimpl(64);
        }
        return ((cVar instanceof fnb) || (cVar instanceof pnb)) ? iM4014constructorimpl | qxa.m4014constructorimpl(128) : iM4014constructorimpl;
    }
}
