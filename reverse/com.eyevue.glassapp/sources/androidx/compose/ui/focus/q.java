package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.ahb;
import defpackage.dm6;
import defpackage.dza;
import defpackage.ex3;
import defpackage.fc3;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.lxa;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qj8;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.t08;
import defpackage.u1h;
import defpackage.vb6;
import defpackage.wa6;
import defpackage.xb6;
import defpackage.xw3;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusTransactions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n+ 2 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n1#1,312:1\n43#2,4:313\n47#2,4:320\n40#2,7:393\n47#2,4:403\n40#2,7:407\n47#2,4:417\n1#3:317\n1#3:332\n1#3:400\n1#3:414\n1#3:429\n1#3:498\n1#3:559\n1#3:568\n1#3:629\n728#4,2:318\n728#4,2:401\n728#4,2:415\n94#5:324\n94#5:421\n94#5:490\n94#5:560\n283#6:325\n251#6,5:326\n62#6:331\n63#6,8:333\n432#6,5:341\n284#6:346\n437#6:347\n442#6,2:349\n444#6,8:354\n452#6,9:365\n461#6,8:377\n72#6,7:385\n286#6:392\n283#6:422\n251#6,5:423\n62#6:428\n63#6,8:430\n432#6,5:438\n284#6:443\n437#6:444\n442#6,2:446\n444#6,8:451\n452#6,9:462\n461#6,8:474\n72#6,7:482\n286#6:489\n283#6:491\n251#6,5:492\n62#6:497\n63#6,8:499\n432#6,5:507\n284#6:512\n437#6:513\n442#6,2:515\n444#6,8:520\n452#6,9:531\n461#6,8:543\n72#6,7:551\n286#6:558\n283#6:561\n251#6,5:562\n62#6:567\n63#6,8:569\n432#6,5:577\n284#6:582\n437#6:583\n442#6,2:585\n444#6,8:590\n452#6,9:601\n461#6,8:613\n72#6,7:621\n286#6:628\n264#7:348\n264#7:445\n264#7:514\n264#7:584\n245#8,3:351\n248#8,3:374\n245#8,3:448\n248#8,3:471\n245#8,3:517\n248#8,3:540\n245#8,3:587\n248#8,3:610\n1208#9:362\n1187#9,2:363\n1208#9:459\n1187#9,2:460\n1208#9:528\n1187#9,2:529\n1208#9:598\n1187#9,2:599\n139#10,12:630\n166#10,12:642\n*S KotlinDebug\n*F\n+ 1 FocusTransactions.kt\nandroidx/compose/ui/focus/FocusTransactionsKt\n*L\n46#1:313,4\n46#1:320,4\n94#1:393,7\n94#1:403,4\n113#1:407,7\n113#1:417,4\n46#1:317\n69#1:332\n94#1:400\n113#1:414\n202#1:429\n220#1:498\n268#1:568\n46#1:318,2\n94#1:401,2\n113#1:415,2\n69#1:324\n202#1:421\n220#1:490\n268#1:560\n69#1:325\n69#1:326,5\n69#1:331\n69#1:333,8\n69#1:341,5\n69#1:346\n69#1:347\n69#1:349,2\n69#1:354,8\n69#1:365,9\n69#1:377,8\n69#1:385,7\n69#1:392\n202#1:422\n202#1:423,5\n202#1:428\n202#1:430,8\n202#1:438,5\n202#1:443\n202#1:444\n202#1:446,2\n202#1:451,8\n202#1:462,9\n202#1:474,8\n202#1:482,7\n202#1:489\n220#1:491\n220#1:492,5\n220#1:497\n220#1:499,8\n220#1:507,5\n220#1:512\n220#1:513\n220#1:515,2\n220#1:520,8\n220#1:531,9\n220#1:543,8\n220#1:551,7\n220#1:558\n268#1:561\n268#1:562,5\n268#1:567\n268#1:569,8\n268#1:577,5\n268#1:582\n268#1:583\n268#1:585,2\n268#1:590,8\n268#1:601,9\n268#1:613,8\n268#1:621,7\n268#1:628\n69#1:348\n202#1:445\n220#1:514\n268#1:584\n69#1:351,3\n69#1:374,3\n202#1:448,3\n202#1:471,3\n220#1:517,3\n220#1:540,3\n268#1:587,3\n268#1:610,3\n69#1:362\n69#1:363,2\n202#1:459\n202#1:460,2\n220#1:528\n220#1:529,2\n268#1:598\n268#1:599,2\n295#1:630,12\n306#1:642,12\n*E\n"})
public final class q {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[fc3.values().length];
            try {
                iArr[fc3.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fc3.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[fc3.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[fc3.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[rb6.values().length];
            try {
                iArr2[rb6.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[rb6.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[rb6.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[rb6.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            b = iArr2;
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ FocusTargetNode a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FocusTargetNode focusTargetNode) {
            super(0);
            this.a = focusTargetNode;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.fetchFocusProperties$ui_release();
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ FocusTargetNode a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FocusTargetNode focusTargetNode) {
            super(0);
            this.a = focusTargetNode;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.a.getNode().isAttached()) {
                wa6.refreshFocusEventNodes(this.a);
            }
        }
    }

    public static /* synthetic */ boolean a(FocusTargetNode focusTargetNode, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return clearChildFocus(focusTargetNode, z, z2);
    }

    public static final boolean captureFocus(@dza FocusTargetNode focusTargetNode) {
        xb6 xb6VarRequireTransactionManager = vb6.requireTransactionManager(focusTargetNode);
        try {
            if (xb6VarRequireTransactionManager.c) {
                xb6VarRequireTransactionManager.cancelTransaction();
            }
            xb6VarRequireTransactionManager.beginTransaction();
            int i = a.b[focusTargetNode.getFocusState().ordinal()];
            boolean z = true;
            if (i == 1) {
                focusTargetNode.setFocusState(rb6.Captured);
                wa6.refreshFocusEventNodes(focusTargetNode);
            } else if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new ixa();
                }
                z = false;
            }
            xb6VarRequireTransactionManager.commitTransaction();
            return z;
        } catch (Throwable th) {
            xb6VarRequireTransactionManager.commitTransaction();
            throw th;
        }
    }

    private static final boolean clearChildFocus(FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        FocusTargetNode activeChild = r.getActiveChild(focusTargetNode);
        if (activeChild != null) {
            return clearFocus(activeChild, z, z2);
        }
        return true;
    }

    public static final boolean clearFocus(@dza FocusTargetNode focusTargetNode, boolean z, boolean z2) {
        int i = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i == 1) {
            focusTargetNode.setFocusState(rb6.Inactive);
            if (z2) {
                wa6.refreshFocusEventNodes(focusTargetNode);
            }
        } else {
            if (i == 2) {
                if (!z) {
                    return z;
                }
                focusTargetNode.setFocusState(rb6.Inactive);
                if (!z2) {
                    return z;
                }
                wa6.refreshFocusEventNodes(focusTargetNode);
                return z;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new ixa();
                }
            } else {
                if (!clearChildFocus(focusTargetNode, z, z2)) {
                    return false;
                }
                focusTargetNode.setFocusState(rb6.Inactive);
                if (z2) {
                    wa6.refreshFocusEventNodes(focusTargetNode);
                }
            }
        }
        return true;
    }

    public static /* synthetic */ boolean clearFocus$default(FocusTargetNode focusTargetNode, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return clearFocus(focusTargetNode, z, z2);
    }

    public static final boolean freeFocus(@dza FocusTargetNode focusTargetNode) {
        xb6 xb6VarRequireTransactionManager = vb6.requireTransactionManager(focusTargetNode);
        try {
            if (xb6VarRequireTransactionManager.c) {
                xb6VarRequireTransactionManager.cancelTransaction();
            }
            xb6VarRequireTransactionManager.beginTransaction();
            int i = a.b[focusTargetNode.getFocusState().ordinal()];
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new ixa();
                    }
                    z = false;
                } else {
                    focusTargetNode.setFocusState(rb6.Active);
                    wa6.refreshFocusEventNodes(focusTargetNode);
                }
            }
            xb6VarRequireTransactionManager.commitTransaction();
            return z;
        } catch (Throwable th) {
            xb6VarRequireTransactionManager.commitTransaction();
            throw th;
        }
    }

    private static final boolean grantFocus(FocusTargetNode focusTargetNode) {
        ahb.observeReads(focusTargetNode, new b(focusTargetNode));
        int i = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i != 3 && i != 4) {
            return true;
        }
        focusTargetNode.setFocusState(rb6.Active);
        return true;
    }

    @dza
    /* JADX INFO: renamed from: performCustomClearFocus-Mxy_nc0, reason: not valid java name */
    public static final fc3 m511performCustomClearFocusMxy_nc0(@dza FocusTargetNode focusTargetNode, int i) {
        int i2 = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                return fc3.Cancelled;
            }
            if (i2 == 3) {
                fc3 fc3VarM511performCustomClearFocusMxy_nc0 = m511performCustomClearFocusMxy_nc0(requireActiveChild(focusTargetNode), i);
                if (fc3VarM511performCustomClearFocusMxy_nc0 == fc3.None) {
                    fc3VarM511performCustomClearFocusMxy_nc0 = null;
                }
                return fc3VarM511performCustomClearFocusMxy_nc0 == null ? m513performCustomExitMxy_nc0(focusTargetNode, i) : fc3VarM511performCustomClearFocusMxy_nc0;
            }
            if (i2 != 4) {
                throw new ixa();
            }
        }
        return fc3.None;
    }

    /* JADX INFO: renamed from: performCustomEnter-Mxy_nc0, reason: not valid java name */
    private static final fc3 m512performCustomEnterMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.Y) {
            focusTargetNode.Y = true;
            try {
                l lVarInvoke = focusTargetNode.fetchFocusProperties$ui_release().getEnter().invoke(androidx.compose.ui.focus.c.m486boximpl(i));
                l.a aVar = l.b;
                if (lVarInvoke != aVar.getDefault()) {
                    if (lVarInvoke == aVar.getCancel()) {
                        return fc3.Cancelled;
                    }
                    return lVarInvoke.focus$ui_release() ? fc3.Redirected : fc3.RedirectCancelled;
                }
            } finally {
                focusTargetNode.Y = false;
            }
        }
        return fc3.None;
    }

    /* JADX INFO: renamed from: performCustomExit-Mxy_nc0, reason: not valid java name */
    private static final fc3 m513performCustomExitMxy_nc0(FocusTargetNode focusTargetNode, int i) {
        if (!focusTargetNode.X) {
            focusTargetNode.X = true;
            try {
                l lVarInvoke = focusTargetNode.fetchFocusProperties$ui_release().getExit().invoke(androidx.compose.ui.focus.c.m486boximpl(i));
                l.a aVar = l.b;
                if (lVarInvoke != aVar.getDefault()) {
                    if (lVarInvoke == aVar.getCancel()) {
                        return fc3.Cancelled;
                    }
                    return lVarInvoke.focus$ui_release() ? fc3.Redirected : fc3.RedirectCancelled;
                }
            } finally {
                focusTargetNode.X = false;
            }
        }
        return fc3.None;
    }

    @dza
    /* JADX INFO: renamed from: performCustomRequestFocus-Mxy_nc0, reason: not valid java name */
    public static final fc3 m514performCustomRequestFocusMxy_nc0(@dza FocusTargetNode focusTargetNode, int i) {
        androidx.compose.ui.e.d dVarPop;
        lxa nodes$ui_release;
        int i2 = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i2 == 1 || i2 == 2) {
            return fc3.None;
        }
        if (i2 == 3) {
            return m511performCustomClearFocusMxy_nc0(requireActiveChild(focusTargetNode), i);
        }
        if (i2 != 4) {
            throw new ixa();
        }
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
                                int i3 = 0;
                                for (androidx.compose.ui.e.d delegate$ui_release = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                                    if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                        i3++;
                                        if (i3 == 1) {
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
                                if (i3 == 1) {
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
        if (focusTargetNode2 == null) {
            return fc3.None;
        }
        int i4 = a.b[focusTargetNode2.getFocusState().ordinal()];
        if (i4 == 1) {
            return m512performCustomEnterMxy_nc0(focusTargetNode2, i);
        }
        if (i4 == 2) {
            return fc3.Cancelled;
        }
        if (i4 == 3) {
            return m514performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
        }
        if (i4 != 4) {
            throw new ixa();
        }
        fc3 fc3VarM514performCustomRequestFocusMxy_nc0 = m514performCustomRequestFocusMxy_nc0(focusTargetNode2, i);
        fc3 fc3Var = fc3VarM514performCustomRequestFocusMxy_nc0 != fc3.None ? fc3VarM514performCustomRequestFocusMxy_nc0 : null;
        return fc3Var == null ? m512performCustomEnterMxy_nc0(focusTargetNode2, i) : fc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    public static final boolean performRequestFocus(@dza FocusTargetNode focusTargetNode) {
        lxa nodes$ui_release;
        int i = a.b[focusTargetNode.getFocusState().ordinal()];
        boolean zRequestFocusForChild = true;
        if (i != 1 && i != 2) {
            androidx.compose.ui.e.d dVar = null;
            if (i != 3) {
                if (i != 4) {
                    throw new ixa();
                }
                int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
                if (!focusTargetNode.getNode().isAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.e.d parent$ui_release = focusTargetNode.getNode().getParent$ui_release();
                qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode);
                loop0: while (qj8VarRequireLayoutNode != null) {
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
                FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVar;
                if (focusTargetNode2 != null) {
                    rb6 focusState = focusTargetNode2.getFocusState();
                    zRequestFocusForChild = requestFocusForChild(focusTargetNode2, focusTargetNode);
                    if (zRequestFocusForChild && focusState != focusTargetNode2.getFocusState()) {
                        wa6.refreshFocusEventNodes(focusTargetNode2);
                    }
                } else if (!requestFocusForOwner(focusTargetNode) || !grantFocus(focusTargetNode)) {
                    zRequestFocusForChild = false;
                }
            } else if (!a(focusTargetNode, false, false, 3, null) || !grantFocus(focusTargetNode)) {
                zRequestFocusForChild = false;
            }
        }
        if (zRequestFocusForChild) {
            wa6.refreshFocusEventNodes(focusTargetNode);
        }
        return zRequestFocusForChild;
    }

    public static final boolean requestFocus(@dza FocusTargetNode focusTargetNode) {
        Boolean boolM515requestFocusMxy_nc0 = m515requestFocusMxy_nc0(focusTargetNode, androidx.compose.ui.focus.c.b.m496getEnterdhqQ8s());
        if (boolM515requestFocusMxy_nc0 != null) {
            return boolM515requestFocusMxy_nc0.booleanValue();
        }
        return false;
    }

    @k1b
    /* JADX INFO: renamed from: requestFocus-Mxy_nc0, reason: not valid java name */
    public static final Boolean m515requestFocusMxy_nc0(@dza FocusTargetNode focusTargetNode, int i) {
        Boolean boolValueOf;
        xb6 xb6VarRequireTransactionManager = vb6.requireTransactionManager(focusTargetNode);
        c cVar = new c(focusTargetNode);
        try {
            if (xb6VarRequireTransactionManager.c) {
                xb6VarRequireTransactionManager.cancelTransaction();
            }
            xb6VarRequireTransactionManager.beginTransaction();
            xb6VarRequireTransactionManager.b.add(cVar);
            int i2 = a.a[m514performCustomRequestFocusMxy_nc0(focusTargetNode, i).ordinal()];
            if (i2 == 1) {
                boolValueOf = Boolean.valueOf(performRequestFocus(focusTargetNode));
            } else if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    throw new ixa();
                }
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.TRUE;
            }
            xb6VarRequireTransactionManager.commitTransaction();
            return boolValueOf;
        } catch (Throwable th) {
            xb6VarRequireTransactionManager.commitTransaction();
            throw th;
        }
    }

    private static final boolean requestFocusForChild(FocusTargetNode focusTargetNode, FocusTargetNode focusTargetNode2) {
        androidx.compose.ui.e.d dVar;
        androidx.compose.ui.e.d dVarPop;
        lxa nodes$ui_release;
        lxa nodes$ui_release2;
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!focusTargetNode2.getNode().isAttached()) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.d parent$ui_release = focusTargetNode2.getNode().getParent$ui_release();
        qj8 qj8VarRequireLayoutNode = xw3.requireLayoutNode(focusTargetNode2);
        loop0: while (true) {
            dVar = null;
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
            parent$ui_release = (qj8VarRequireLayoutNode == null || (nodes$ui_release2 = qj8VarRequireLayoutNode.getNodes$ui_release()) == null) ? null : nodes$ui_release2.getTail$ui_release();
        }
        if (!t08.areEqual(dVarPop, focusTargetNode)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int i2 = a.b[focusTargetNode.getFocusState().ordinal()];
        if (i2 == 1) {
            boolean zGrantFocus = grantFocus(focusTargetNode2);
            if (!zGrantFocus) {
                return zGrantFocus;
            }
            focusTargetNode.setFocusState(rb6.ActiveParent);
            return zGrantFocus;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                requireActiveChild(focusTargetNode);
                if (a(focusTargetNode, false, false, 3, null) && grantFocus(focusTargetNode2)) {
                    return true;
                }
            } else {
                if (i2 != 4) {
                    throw new ixa();
                }
                int iM4014constructorimpl2 = qxa.m4014constructorimpl(1024);
                if (!focusTargetNode.getNode().isAttached()) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                androidx.compose.ui.e.d parent$ui_release2 = focusTargetNode.getNode().getParent$ui_release();
                qj8 qj8VarRequireLayoutNode2 = xw3.requireLayoutNode(focusTargetNode);
                loop4: while (qj8VarRequireLayoutNode2 != null) {
                    if ((qj8VarRequireLayoutNode2.getNodes$ui_release().getHead$ui_release().getAggregateChildKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                        while (parent$ui_release2 != null) {
                            if ((parent$ui_release2.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                                androidx.compose.ui.e.d dVarPop2 = parent$ui_release2;
                                pqa pqaVar2 = null;
                                while (dVarPop2 != null) {
                                    if (dVarPop2 instanceof FocusTargetNode) {
                                        dVar = dVarPop2;
                                        break loop4;
                                    }
                                    if ((dVarPop2.getKindSet$ui_release() & iM4014constructorimpl2) != 0 && (dVarPop2 instanceof ex3)) {
                                        int i3 = 0;
                                        for (androidx.compose.ui.e.d delegate$ui_release2 = ((ex3) dVarPop2).getDelegate$ui_release(); delegate$ui_release2 != null; delegate$ui_release2 = delegate$ui_release2.getChild$ui_release()) {
                                            if ((delegate$ui_release2.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    dVarPop2 = delegate$ui_release2;
                                                } else {
                                                    if (pqaVar2 == null) {
                                                        pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
                                                    }
                                                    if (dVarPop2 != null) {
                                                        pqaVar2.add(dVarPop2);
                                                        dVarPop2 = null;
                                                    }
                                                    pqaVar2.add(delegate$ui_release2);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    dVarPop2 = xw3.pop(pqaVar2);
                                }
                            }
                            parent$ui_release2 = parent$ui_release2.getParent$ui_release();
                        }
                    }
                    qj8VarRequireLayoutNode2 = qj8VarRequireLayoutNode2.getParent$ui_release();
                    parent$ui_release2 = (qj8VarRequireLayoutNode2 == null || (nodes$ui_release = qj8VarRequireLayoutNode2.getNodes$ui_release()) == null) ? null : nodes$ui_release.getTail$ui_release();
                }
                FocusTargetNode focusTargetNode3 = (FocusTargetNode) dVar;
                if (focusTargetNode3 == null && requestFocusForOwner(focusTargetNode)) {
                    boolean zGrantFocus2 = grantFocus(focusTargetNode2);
                    if (!zGrantFocus2) {
                        return zGrantFocus2;
                    }
                    focusTargetNode.setFocusState(rb6.ActiveParent);
                    return zGrantFocus2;
                }
                if (focusTargetNode3 != null && requestFocusForChild(focusTargetNode3, focusTargetNode)) {
                    boolean zRequestFocusForChild = requestFocusForChild(focusTargetNode, focusTargetNode2);
                    if (focusTargetNode.getFocusState() != rb6.ActiveParent) {
                        throw new IllegalStateException("Deactivated node is focused");
                    }
                    if (!zRequestFocusForChild) {
                        return zRequestFocusForChild;
                    }
                    wa6.refreshFocusEventNodes(focusTargetNode3);
                    return zRequestFocusForChild;
                }
            }
        }
        return false;
    }

    private static final boolean requestFocusForOwner(FocusTargetNode focusTargetNode) {
        return xw3.requireOwner(focusTargetNode).getFocusOwner().mo481requestFocusForOwner7o62pno(null, null);
    }

    private static final FocusTargetNode requireActiveChild(FocusTargetNode focusTargetNode) {
        FocusTargetNode activeChild = r.getActiveChild(focusTargetNode);
        if (activeChild != null) {
            return activeChild;
        }
        throw new IllegalArgumentException("ActiveParent with no focused child");
    }
}
