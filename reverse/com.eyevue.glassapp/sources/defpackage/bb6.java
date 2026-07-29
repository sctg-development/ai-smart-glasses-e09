package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.focus.FocusTargetNode;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFocusInvalidationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,154:1\n267#2,4:155\n237#2,7:159\n248#2,3:167\n251#2,2:171\n272#2:173\n273#2:284\n254#2,6:285\n274#2:291\n267#2,4:292\n237#2,7:296\n248#2,3:304\n251#2,2:308\n272#2:310\n273#2:421\n254#2,6:422\n274#2:428\n267#2,4:429\n237#2,7:433\n248#2,3:441\n251#2,2:445\n272#2,2:447\n254#2,6:449\n274#2:455\n1810#3:166\n1672#3:170\n1810#3:303\n1672#3:307\n1810#3:440\n1672#3:444\n94#4:174\n94#4:311\n303#5:175\n432#5,6:176\n442#5,2:183\n444#5,8:188\n452#5,9:199\n461#5,8:211\n304#5:219\n137#5:220\n138#5,8:222\n146#5,9:231\n432#5,37:240\n155#5,6:277\n305#5:283\n303#5:312\n432#5,6:313\n442#5,2:320\n444#5,8:325\n452#5,9:336\n461#5,8:348\n304#5:356\n137#5:357\n138#5,8:359\n146#5,9:368\n432#5,37:377\n155#5,6:414\n305#5:420\n264#6:182\n264#6:319\n245#7,3:185\n248#7,3:208\n245#7,3:322\n248#7,3:345\n1208#8:196\n1187#8,2:197\n1208#8:333\n1187#8,2:334\n1#9:221\n1#9:358\n48#10:230\n48#10:367\n42#11,7:456\n42#11,7:463\n42#11,7:470\n*S KotlinDebug\n*F\n+ 1 FocusInvalidationManager.kt\nandroidx/compose/ui/focus/FocusInvalidationManager\n*L\n70#1:155,4\n70#1:159,7\n70#1:167,3\n70#1:171,2\n70#1:173\n70#1:284\n70#1:285,6\n70#1:291\n82#1:292,4\n82#1:296,7\n82#1:304,3\n82#1:308,2\n82#1:310\n82#1:421\n82#1:422,6\n82#1:428\n130#1:429,4\n130#1:433,7\n130#1:441,3\n130#1:445,2\n130#1:447,2\n130#1:449,6\n130#1:455\n70#1:166\n70#1:170\n82#1:303\n82#1:307\n130#1:440\n130#1:444\n75#1:174\n96#1:311\n75#1:175\n75#1:176,6\n75#1:183,2\n75#1:188,8\n75#1:199,9\n75#1:211,8\n75#1:219\n75#1:220\n75#1:222,8\n75#1:231,9\n75#1:240,37\n75#1:277,6\n75#1:283\n96#1:312\n96#1:313,6\n96#1:320,2\n96#1:325,8\n96#1:336,9\n96#1:348,8\n96#1:356\n96#1:357\n96#1:359,8\n96#1:368,9\n96#1:377,37\n96#1:414,6\n96#1:420\n75#1:182\n96#1:319\n75#1:185,3\n75#1:208,3\n96#1:322,3\n96#1:345,3\n75#1:196\n75#1:197,2\n96#1:333\n96#1:334,2\n75#1:221\n96#1:358\n75#1:230\n96#1:367\n149#1:456,7\n150#1:463,7\n151#1:470,7\n*E\n"})
public final class bb6 {
    public static final int g = 8;

    @dza
    public final gm6<dm6<u1h>, u1h> a;

    @dza
    public final dm6<u1h> b;

    @dza
    public final eqa<FocusTargetNode> c = p5e.mutableScatterSetOf();

    @dza
    public final eqa<va6> d = p5e.mutableScatterSetOf();

    @dza
    public final eqa<ib6> e = p5e.mutableScatterSetOf();

    @dza
    public final eqa<FocusTargetNode> f = p5e.mutableScatterSetOf();

    public /* synthetic */ class a extends eo6 implements dm6<u1h> {
        public a(Object obj) {
            super(0, obj, bb6.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((bb6) this.receiver).invalidateNodes();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bb6(@dza gm6<? super dm6<u1h>, u1h> gm6Var, @dza dm6<u1h> dm6Var) {
        this.a = gm6Var;
        this.b = dm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidateNodes() {
        int i;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        qb6 focusState;
        int i2;
        int i3;
        long[] jArr3;
        Object[] objArr3;
        boolean z;
        Object[] objArr4;
        long[] jArr4;
        long[] jArr5;
        int i4;
        long[] jArr6;
        eqa<ib6> eqaVar = this.e;
        Object[] objArr5 = eqaVar.b;
        long[] jArr7 = eqaVar.a;
        int length = jArr7.length - 2;
        char c = 7;
        long j = -9187201950435737472L;
        int i5 = 8;
        int i6 = 1;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j2 = jArr7[i7];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j2 & 255) < 128) {
                            ib6 ib6Var = (ib6) objArr5[(i7 << 3) + i9];
                            if (ib6Var.getNode().isAttached()) {
                                int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
                                e.d node = ib6Var.getNode();
                                pqa pqaVar = null;
                                while (node != null) {
                                    if (node instanceof FocusTargetNode) {
                                        this.c.add((FocusTargetNode) node);
                                    } else {
                                        if ((node.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (node instanceof ex3)) {
                                            e.d delegate$ui_release = ((ex3) node).getDelegate$ui_release();
                                            int i10 = 0;
                                            while (delegate$ui_release != null) {
                                                if ((delegate$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                                    i10++;
                                                    if (i10 == i6) {
                                                        jArr7 = jArr7;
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
                                                } else {
                                                    jArr7 = jArr7;
                                                }
                                                delegate$ui_release = delegate$ui_release.getChild$ui_release();
                                                jArr7 = jArr7;
                                                i6 = 1;
                                            }
                                            jArr6 = jArr7;
                                            int i11 = i6;
                                            if (i10 == i11) {
                                                i6 = i11;
                                                jArr7 = jArr6;
                                            }
                                        }
                                        node = xw3.pop(pqaVar);
                                        jArr7 = jArr6;
                                        i6 = 1;
                                    }
                                    jArr6 = jArr7;
                                    node = xw3.pop(pqaVar);
                                    jArr7 = jArr6;
                                    i6 = 1;
                                }
                                jArr5 = jArr7;
                                if (!ib6Var.getNode().isAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                pqa pqaVar2 = new pqa(new e.d[16], 0);
                                e.d child$ui_release = ib6Var.getNode().getChild$ui_release();
                                if (child$ui_release == null) {
                                    xw3.addLayoutNodeChildren(pqaVar2, ib6Var.getNode());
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
                                                        this.c.add((FocusTargetNode) dVarPop);
                                                    } else if ((dVarPop.getKindSet$ui_release() & iM4014constructorimpl) != 0 && (dVarPop instanceof ex3)) {
                                                        int i12 = 0;
                                                        for (e.d delegate$ui_release2 = ((ex3) dVarPop).getDelegate$ui_release(); delegate$ui_release2 != null; delegate$ui_release2 = delegate$ui_release2.getChild$ui_release()) {
                                                            if ((delegate$ui_release2.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                                                                i12++;
                                                                if (i12 == 1) {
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
                                                        if (i12 == 1) {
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
                            } else {
                                jArr5 = jArr7;
                            }
                            i4 = 8;
                        } else {
                            jArr5 = jArr7;
                            i4 = i5;
                        }
                        j2 >>= i4;
                        i9++;
                        i5 = i4;
                        jArr7 = jArr5;
                        i6 = 1;
                    }
                    jArr4 = jArr7;
                    if (i8 != i5) {
                        break;
                    }
                } else {
                    jArr4 = jArr7;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                jArr7 = jArr4;
                c = 7;
                j = -9187201950435737472L;
                i6 = 1;
                i5 = 8;
            }
        }
        this.e.clear();
        eqa<va6> eqaVar2 = this.d;
        Object[] objArr6 = eqaVar2.b;
        long[] jArr8 = eqaVar2.a;
        int length2 = jArr8.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j3 = jArr8[i13];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j3 & 255) < 128) {
                            va6 va6Var = (va6) objArr6[(i13 << 3) + i15];
                            if (va6Var.getNode().isAttached()) {
                                int iM4014constructorimpl2 = qxa.m4014constructorimpl(1024);
                                e.d node2 = va6Var.getNode();
                                boolean z2 = false;
                                boolean z3 = true;
                                FocusTargetNode focusTargetNode = null;
                                pqa pqaVar4 = null;
                                while (node2 != null) {
                                    if (node2 instanceof FocusTargetNode) {
                                        FocusTargetNode focusTargetNode2 = (FocusTargetNode) node2;
                                        if (focusTargetNode != null) {
                                            z2 = true;
                                        }
                                        if (this.c.contains(focusTargetNode2)) {
                                            this.f.add(focusTargetNode2);
                                            z3 = false;
                                        }
                                        jArr3 = jArr8;
                                        objArr3 = objArr6;
                                        focusTargetNode = focusTargetNode2;
                                    } else {
                                        if ((node2.getKindSet$ui_release() & iM4014constructorimpl2) == 0 || !(node2 instanceof ex3)) {
                                            jArr3 = jArr8;
                                            objArr3 = objArr6;
                                            z = z2;
                                        } else {
                                            e.d delegate$ui_release3 = ((ex3) node2).getDelegate$ui_release();
                                            jArr3 = jArr8;
                                            int i16 = 0;
                                            while (delegate$ui_release3 != null) {
                                                if ((delegate$ui_release3.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                                                    i16++;
                                                    objArr4 = objArr6;
                                                    if (i16 == 1) {
                                                        node2 = delegate$ui_release3;
                                                    } else {
                                                        pqa pqaVar5 = pqaVar4 == null ? new pqa(new e.d[16], 0) : pqaVar4;
                                                        if (node2 != null) {
                                                            pqaVar5.add(node2);
                                                            node2 = null;
                                                        }
                                                        pqaVar5.add(delegate$ui_release3);
                                                        pqaVar4 = pqaVar5;
                                                        i16 = i16;
                                                    }
                                                    delegate$ui_release3 = delegate$ui_release3.getChild$ui_release();
                                                    objArr6 = objArr4;
                                                    z2 = z2;
                                                } else {
                                                    objArr4 = objArr6;
                                                }
                                                z2 = z2;
                                                delegate$ui_release3 = delegate$ui_release3.getChild$ui_release();
                                                objArr6 = objArr4;
                                                z2 = z2;
                                            }
                                            objArr3 = objArr6;
                                            z = z2;
                                            if (i16 == 1) {
                                                jArr8 = jArr3;
                                                objArr6 = objArr3;
                                                z2 = z;
                                            }
                                        }
                                        z2 = z;
                                    }
                                    node2 = xw3.pop(pqaVar4);
                                    jArr8 = jArr3;
                                    objArr6 = objArr3;
                                }
                                jArr2 = jArr8;
                                objArr2 = objArr6;
                                boolean z4 = z2;
                                if (!va6Var.getNode().isAttached()) {
                                    throw new IllegalStateException("visitChildren called on an unattached node");
                                }
                                pqa pqaVar6 = new pqa(new e.d[16], 0);
                                e.d child$ui_release2 = va6Var.getNode().getChild$ui_release();
                                if (child$ui_release2 == null) {
                                    xw3.addLayoutNodeChildren(pqaVar6, va6Var.getNode());
                                } else {
                                    pqaVar6.add(child$ui_release2);
                                }
                                boolean z5 = z4;
                                while (pqaVar6.isNotEmpty()) {
                                    e.d dVarPop2 = (e.d) pqaVar6.removeAt(pqaVar6.getSize() - 1);
                                    if ((dVarPop2.getAggregateChildKindSet$ui_release() & iM4014constructorimpl2) == 0) {
                                        xw3.addLayoutNodeChildren(pqaVar6, dVarPop2);
                                    } else {
                                        while (true) {
                                            if (dVarPop2 != null) {
                                                if ((dVarPop2.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                                                    pqa pqaVar7 = null;
                                                    while (dVarPop2 != null) {
                                                        if (dVarPop2 instanceof FocusTargetNode) {
                                                            FocusTargetNode focusTargetNode3 = (FocusTargetNode) dVarPop2;
                                                            if (focusTargetNode != null) {
                                                                z5 = true;
                                                            }
                                                            if (this.c.contains(focusTargetNode3)) {
                                                                this.f.add(focusTargetNode3);
                                                                z3 = false;
                                                            }
                                                            focusTargetNode = focusTargetNode3;
                                                        } else {
                                                            if ((dVarPop2.getKindSet$ui_release() & iM4014constructorimpl2) != 0 && (dVarPop2 instanceof ex3)) {
                                                                e.d delegate$ui_release4 = ((ex3) dVarPop2).getDelegate$ui_release();
                                                                pqaVar6 = pqaVar6;
                                                                int i17 = 0;
                                                                while (delegate$ui_release4 != null) {
                                                                    if ((delegate$ui_release4.getKindSet$ui_release() & iM4014constructorimpl2) != 0) {
                                                                        i17++;
                                                                        i3 = iM4014constructorimpl2;
                                                                        if (i17 == 1) {
                                                                            dVarPop2 = delegate$ui_release4;
                                                                        } else {
                                                                            if (pqaVar7 == null) {
                                                                                pqaVar7 = new pqa(new e.d[16], 0);
                                                                            }
                                                                            if (dVarPop2 != null) {
                                                                                pqaVar7.add(dVarPop2);
                                                                                dVarPop2 = null;
                                                                            }
                                                                            pqaVar7.add(delegate$ui_release4);
                                                                            i17 = i17;
                                                                        }
                                                                        delegate$ui_release4 = delegate$ui_release4.getChild$ui_release();
                                                                        iM4014constructorimpl2 = i3;
                                                                    } else {
                                                                        i3 = iM4014constructorimpl2;
                                                                    }
                                                                    delegate$ui_release4 = delegate$ui_release4.getChild$ui_release();
                                                                    iM4014constructorimpl2 = i3;
                                                                }
                                                                i2 = iM4014constructorimpl2;
                                                                if (i17 != 1) {
                                                                    dVarPop2 = xw3.pop(pqaVar7);
                                                                }
                                                            }
                                                            pqaVar6 = pqaVar6;
                                                            iM4014constructorimpl2 = i2;
                                                        }
                                                        i2 = iM4014constructorimpl2;
                                                        dVarPop2 = xw3.pop(pqaVar7);
                                                        pqaVar6 = pqaVar6;
                                                        iM4014constructorimpl2 = i2;
                                                    }
                                                } else {
                                                    dVarPop2 = dVarPop2.getChild$ui_release();
                                                    iM4014constructorimpl2 = iM4014constructorimpl2;
                                                }
                                            }
                                        }
                                    }
                                    pqaVar6 = pqaVar6;
                                    iM4014constructorimpl2 = iM4014constructorimpl2;
                                }
                                if (z3) {
                                    if (z5) {
                                        focusState = wa6.getFocusState(va6Var);
                                    } else if (focusTargetNode == null || (focusState = focusTargetNode.getFocusState()) == null) {
                                        focusState = rb6.Inactive;
                                    }
                                    va6Var.onFocusEvent(focusState);
                                }
                            } else {
                                va6Var.onFocusEvent(rb6.Inactive);
                                jArr2 = jArr8;
                                objArr2 = objArr6;
                            }
                        } else {
                            jArr2 = jArr8;
                            objArr2 = objArr6;
                        }
                        j3 >>= 8;
                        i15++;
                        jArr8 = jArr2;
                        objArr6 = objArr2;
                    }
                    jArr = jArr8;
                    objArr = objArr6;
                    i = 0;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr8;
                    objArr = objArr6;
                    i = 0;
                }
                if (i13 == length2) {
                    break;
                }
                i13++;
                jArr8 = jArr;
                objArr6 = objArr;
            }
        } else {
            i = 0;
        }
        this.d.clear();
        eqa<FocusTargetNode> eqaVar3 = this.c;
        Object[] objArr7 = eqaVar3.b;
        long[] jArr9 = eqaVar3.a;
        int length3 = jArr9.length - 2;
        if (length3 >= 0) {
            int i18 = i;
            while (true) {
                long j4 = jArr9[i18];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i19 = 8 - ((~(i18 - length3)) >>> 31);
                    for (int i20 = i; i20 < i19; i20++) {
                        if ((j4 & 255) < 128) {
                            FocusTargetNode focusTargetNode4 = (FocusTargetNode) objArr7[(i18 << 3) + i20];
                            if (focusTargetNode4.isAttached()) {
                                rb6 focusState2 = focusTargetNode4.getFocusState();
                                focusTargetNode4.invalidateFocus$ui_release();
                                if (focusState2 != focusTargetNode4.getFocusState() || this.f.contains(focusTargetNode4)) {
                                    wa6.refreshFocusEventNodes(focusTargetNode4);
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i19 != 8) {
                        break;
                    }
                }
                if (i18 == length3) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        this.c.clear();
        this.f.clear();
        this.b.invoke();
        if (!this.e.isEmpty()) {
            op7.throwIllegalStateException("Unprocessed FocusProperties nodes");
        }
        if (!this.d.isEmpty()) {
            op7.throwIllegalStateException("Unprocessed FocusEvent nodes");
        }
        if (this.c.isEmpty()) {
            return;
        }
        op7.throwIllegalStateException("Unprocessed FocusTarget nodes");
    }

    public final boolean hasPendingInvalidation() {
        return this.c.isNotEmpty() || this.e.isNotEmpty() || this.d.isNotEmpty();
    }

    public final void scheduleInvalidation(@dza FocusTargetNode focusTargetNode) {
        scheduleInvalidation(this.c, focusTargetNode);
    }

    public final void scheduleInvalidation(@dza va6 va6Var) {
        scheduleInvalidation(this.d, va6Var);
    }

    public final void scheduleInvalidation(@dza ib6 ib6Var) {
        scheduleInvalidation(this.e, ib6Var);
    }

    private final <T> void scheduleInvalidation(eqa<T> eqaVar, T t) {
        if (eqaVar.add(t) && this.c.getSize() + this.d.getSize() + this.e.getSize() == 1) {
            this.a.invoke(new a(this));
        }
    }
}
