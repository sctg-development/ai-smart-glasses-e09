package androidx.compose.ui.focus;

import defpackage.ah8;
import defpackage.dza;
import defpackage.ex3;
import defpackage.gm6;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.ocd;
import defpackage.p9f;
import defpackage.pqa;
import defpackage.qxa;
import defpackage.rb6;
import defpackage.t08;
import defpackage.ww3;
import defpackage.xw3;
import defpackage.xy0;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTwoDimensionalFocusSearch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,401:1\n1187#2,2:402\n1187#2,2:407\n1208#2:414\n1187#2,2:415\n1208#2:485\n1187#2,2:486\n359#3:404\n523#3:405\n48#3:424\n48#3:495\n460#3,11:551\n1#4:406\n1#4:412\n1#4:483\n94#5:409\n94#5:480\n297#6:410\n137#6:411\n138#6:413\n139#6,7:417\n146#6,9:425\n432#6,6:434\n442#6,2:441\n444#6,17:446\n461#6,8:466\n155#6,6:474\n297#6:481\n137#6:482\n138#6:484\n139#6,7:488\n146#6,9:496\n432#6,6:505\n442#6,2:512\n444#6,17:517\n461#6,8:537\n155#6,6:545\n264#7:440\n264#7:511\n245#8,3:443\n248#8,3:463\n245#8,3:514\n248#8,3:534\n*S KotlinDebug\n*F\n+ 1 TwoDimensionalFocusSearch.kt\nandroidx/compose/ui/focus/TwoDimensionalFocusSearchKt\n*L\n118#1:402,2\n174#1:407,2\n175#1:414\n175#1:415,2\n205#1:485\n205#1:486,2\n123#1:404\n123#1:405\n175#1:424\n205#1:495\n236#1:551,11\n175#1:412\n205#1:483\n175#1:409\n205#1:480\n175#1:410\n175#1:411\n175#1:413\n175#1:417,7\n175#1:425,9\n175#1:434,6\n175#1:441,2\n175#1:446,17\n175#1:466,8\n175#1:474,6\n205#1:481\n205#1:482\n205#1:484\n205#1:488,7\n205#1:496,9\n205#1:505,6\n205#1:512,2\n205#1:517,17\n205#1:537,8\n205#1:545,6\n175#1:440\n205#1:511\n175#1:443,3\n175#1:463,3\n205#1:514,3\n205#1:534,3\n*E\n"})
public final class t {

    @dza
    public static final String a = "This function should only be used for 2-D focus search";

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
        public final /* synthetic */ ocd b;
        public final /* synthetic */ int c;
        public final /* synthetic */ gm6<FocusTargetNode, Boolean> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(FocusTargetNode focusTargetNode, ocd ocdVar, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
            super(1);
            this.a = focusTargetNode;
            this.b = ocdVar;
            this.c = i;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        @k1b
        public final Boolean invoke(@dza xy0.a aVar) {
            boolean zM528searchChildren4C6V_qg = t.m528searchChildren4C6V_qg(this.a, this.b, this.c, this.d);
            Boolean boolValueOf = Boolean.valueOf(zM528searchChildren4C6V_qg);
            if (zM528searchChildren4C6V_qg || !aVar.getHasMoreContent()) {
                return boolValueOf;
            }
            return null;
        }
    }

    private static final FocusTargetNode activeNode(FocusTargetNode focusTargetNode) {
        if (focusTargetNode.getFocusState() != rb6.ActiveParent) {
            throw new IllegalStateException("Searching for active node in inactive hierarchy");
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode = r.findActiveFocusNode(focusTargetNode);
        if (focusTargetNodeFindActiveFocusNode != null) {
            return focusTargetNodeFindActiveFocusNode;
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }

    /* JADX INFO: renamed from: beamBeats-I7lrPNg, reason: not valid java name */
    private static final boolean m523beamBeatsI7lrPNg(ocd ocdVar, ocd ocdVar2, ocd ocdVar3, int i) {
        if (beamBeats_I7lrPNg$inSourceBeam(ocdVar3, i, ocdVar) || !beamBeats_I7lrPNg$inSourceBeam(ocdVar2, i, ocdVar)) {
            return false;
        }
        if (beamBeats_I7lrPNg$isInDirectionOfSearch(ocdVar3, i, ocdVar)) {
            c.a aVar = c.b;
            if (!c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s()) && !c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s()) && beamBeats_I7lrPNg$majorAxisDistance$6(ocdVar2, i, ocdVar) >= beamBeats_I7lrPNg$majorAxisDistanceToFarEdge(ocdVar3, i, ocdVar)) {
                return false;
            }
        }
        return true;
    }

    private static final boolean beamBeats_I7lrPNg$inSourceBeam(ocd ocdVar, int i, ocd ocdVar2) {
        c.a aVar = c.b;
        if (!(c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s()))) {
            if (!(c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s()))) {
                throw new IllegalStateException(a);
            }
            if (ocdVar.getRight() > ocdVar2.getLeft() && ocdVar.getLeft() < ocdVar2.getRight()) {
                return true;
            }
        } else if (ocdVar.getBottom() > ocdVar2.getTop() && ocdVar.getTop() < ocdVar2.getBottom()) {
            return true;
        }
        return false;
    }

    private static final boolean beamBeats_I7lrPNg$isInDirectionOfSearch(ocd ocdVar, int i, ocd ocdVar2) {
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            if (ocdVar2.getLeft() < ocdVar.getRight()) {
                return false;
            }
        } else if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            if (ocdVar2.getRight() > ocdVar.getLeft()) {
                return false;
            }
        } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            if (ocdVar2.getTop() < ocdVar.getBottom()) {
                return false;
            }
        } else {
            if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                throw new IllegalStateException(a);
            }
            if (ocdVar2.getBottom() > ocdVar.getTop()) {
                return false;
            }
        }
        return true;
    }

    private static final float beamBeats_I7lrPNg$majorAxisDistance$6(ocd ocdVar, int i, ocd ocdVar2) {
        float top;
        float bottom;
        float top2;
        float bottom2;
        float f;
        c.a aVar = c.b;
        if (!c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
                top = ocdVar.getLeft();
                bottom = ocdVar2.getRight();
            } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
                top2 = ocdVar2.getTop();
                bottom2 = ocdVar.getBottom();
            } else {
                if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                    throw new IllegalStateException(a);
                }
                top = ocdVar.getTop();
                bottom = ocdVar2.getBottom();
            }
            f = top - bottom;
            return Math.max(0.0f, f);
        }
        top2 = ocdVar2.getLeft();
        bottom2 = ocdVar.getRight();
        f = top2 - bottom2;
        return Math.max(0.0f, f);
    }

    private static final float beamBeats_I7lrPNg$majorAxisDistanceToFarEdge(ocd ocdVar, int i, ocd ocdVar2) {
        float bottom;
        float bottom2;
        float top;
        float top2;
        float f;
        c.a aVar = c.b;
        if (!c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
                bottom = ocdVar.getRight();
                bottom2 = ocdVar2.getRight();
            } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
                top = ocdVar2.getTop();
                top2 = ocdVar.getTop();
            } else {
                if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                    throw new IllegalStateException(a);
                }
                bottom = ocdVar.getBottom();
                bottom2 = ocdVar2.getBottom();
            }
            f = bottom - bottom2;
            return Math.max(1.0f, f);
        }
        top = ocdVar2.getLeft();
        top2 = ocdVar.getLeft();
        f = top - top2;
        return Math.max(1.0f, f);
    }

    private static final ocd bottomRight(ocd ocdVar) {
        return new ocd(ocdVar.getRight(), ocdVar.getBottom(), ocdVar.getRight(), ocdVar.getBottom());
    }

    private static final void collectAccessibleChildren(ww3 ww3Var, pqa<FocusTargetNode> pqaVar) {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!ww3Var.getNode().isAttached()) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        pqa pqaVar2 = new pqa(new androidx.compose.ui.e.d[16], 0);
        androidx.compose.ui.e.d child$ui_release = ww3Var.getNode().getChild$ui_release();
        if (child$ui_release == null) {
            xw3.addLayoutNodeChildren(pqaVar2, ww3Var.getNode());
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
                                FocusTargetNode focusTargetNode = (FocusTargetNode) dVarPop;
                                if (focusTargetNode.isAttached() && !xw3.requireLayoutNode(focusTargetNode).isDeactivated()) {
                                    if (focusTargetNode.fetchFocusProperties$ui_release().getCanFocus()) {
                                        pqaVar.add(focusTargetNode);
                                    } else {
                                        collectAccessibleChildren(focusTargetNode, pqaVar);
                                    }
                                }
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
    }

    /* JADX INFO: renamed from: findBestCandidate-4WY_MpI, reason: not valid java name */
    private static final FocusTargetNode m524findBestCandidate4WY_MpI(pqa<FocusTargetNode> pqaVar, ocd ocdVar, int i) {
        ocd ocdVarTranslate;
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            ocdVarTranslate = ocdVar.translate(ocdVar.getWidth() + 1, 0.0f);
        } else if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            ocdVarTranslate = ocdVar.translate(-(ocdVar.getWidth() + 1), 0.0f);
        } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            ocdVarTranslate = ocdVar.translate(0.0f, ocdVar.getHeight() + 1);
        } else {
            if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                throw new IllegalStateException(a);
            }
            ocdVarTranslate = ocdVar.translate(0.0f, -(ocdVar.getHeight() + 1));
        }
        int size = pqaVar.getSize();
        FocusTargetNode focusTargetNode = null;
        if (size > 0) {
            FocusTargetNode[] content = pqaVar.getContent();
            int i2 = 0;
            do {
                FocusTargetNode focusTargetNode2 = content[i2];
                if (r.isEligibleForFocusSearch(focusTargetNode2)) {
                    ocd ocdVarFocusRect = r.focusRect(focusTargetNode2);
                    if (m527isBetterCandidateI7lrPNg(ocdVarFocusRect, ocdVarTranslate, ocdVar, i)) {
                        focusTargetNode = focusTargetNode2;
                        ocdVarTranslate = ocdVarFocusRect;
                    }
                }
                i2++;
            } while (i2 < size);
        }
        return focusTargetNode;
    }

    /* JADX INFO: renamed from: findChildCorrespondingToFocusEnter--OM-vw8, reason: not valid java name */
    public static final boolean m525findChildCorrespondingToFocusEnterOMvw8(@dza FocusTargetNode focusTargetNode, int i, @dza gm6<? super FocusTargetNode, Boolean> gm6Var) {
        ocd ocdVarBottomRight;
        pqa pqaVar = new pqa(new FocusTargetNode[16], 0);
        collectAccessibleChildren(focusTargetNode, pqaVar);
        if (pqaVar.getSize() <= 1) {
            FocusTargetNode focusTargetNode2 = (FocusTargetNode) (pqaVar.isEmpty() ? null : pqaVar.getContent()[0]);
            if (focusTargetNode2 != null) {
                return gm6Var.invoke(focusTargetNode2).booleanValue();
            }
            return false;
        }
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m496getEnterdhqQ8s())) {
            i = aVar.m501getRightdhqQ8s();
        }
        if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
            ocdVarBottomRight = topLeft(r.focusRect(focusTargetNode));
        } else {
            if (!(c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s()))) {
                throw new IllegalStateException(a);
            }
            ocdVarBottomRight = bottomRight(r.focusRect(focusTargetNode));
        }
        FocusTargetNode focusTargetNodeM524findBestCandidate4WY_MpI = m524findBestCandidate4WY_MpI(pqaVar, ocdVarBottomRight, i);
        if (focusTargetNodeM524findBestCandidate4WY_MpI != null) {
            return gm6Var.invoke(focusTargetNodeM524findBestCandidate4WY_MpI).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: generateAndSearchChildren-4C6V_qg, reason: not valid java name */
    private static final boolean m526generateAndSearchChildren4C6V_qg(FocusTargetNode focusTargetNode, ocd ocdVar, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        if (m528searchChildren4C6V_qg(focusTargetNode, ocdVar, i, gm6Var)) {
            return true;
        }
        Boolean bool = (Boolean) androidx.compose.ui.focus.a.m485searchBeyondBoundsOMvw8(focusTargetNode, i, new b(focusTargetNode, ocdVar, i, gm6Var));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: isBetterCandidate-I7lrPNg, reason: not valid java name */
    private static final boolean m527isBetterCandidateI7lrPNg(ocd ocdVar, ocd ocdVar2, ocd ocdVar3, int i) {
        if (isBetterCandidate_I7lrPNg$isCandidate(ocdVar, i, ocdVar3)) {
            return !isBetterCandidate_I7lrPNg$isCandidate(ocdVar2, i, ocdVar3) || m523beamBeatsI7lrPNg(ocdVar3, ocdVar, ocdVar2, i) || (!m523beamBeatsI7lrPNg(ocdVar3, ocdVar2, ocdVar, i) && isBetterCandidate_I7lrPNg$weightedDistance(i, ocdVar3, ocdVar) < isBetterCandidate_I7lrPNg$weightedDistance(i, ocdVar3, ocdVar2));
        }
        return false;
    }

    private static final boolean isBetterCandidate_I7lrPNg$isCandidate(ocd ocdVar, int i, ocd ocdVar2) {
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            if ((ocdVar2.getRight() <= ocdVar.getRight() && ocdVar2.getLeft() < ocdVar.getRight()) || ocdVar2.getLeft() <= ocdVar.getLeft()) {
                return false;
            }
        } else if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            if ((ocdVar2.getLeft() >= ocdVar.getLeft() && ocdVar2.getRight() > ocdVar.getLeft()) || ocdVar2.getRight() >= ocdVar.getRight()) {
                return false;
            }
        } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
            if ((ocdVar2.getBottom() <= ocdVar.getBottom() && ocdVar2.getTop() < ocdVar.getBottom()) || ocdVar2.getTop() <= ocdVar.getTop()) {
                return false;
            }
        } else {
            if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                throw new IllegalStateException(a);
            }
            if ((ocdVar2.getTop() >= ocdVar.getTop() && ocdVar2.getBottom() > ocdVar.getTop()) || ocdVar2.getBottom() >= ocdVar.getBottom()) {
                return false;
            }
        }
        return true;
    }

    private static final float isBetterCandidate_I7lrPNg$majorAxisDistance(ocd ocdVar, int i, ocd ocdVar2) {
        float top;
        float bottom;
        float top2;
        float bottom2;
        float f;
        c.a aVar = c.b;
        if (!c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s())) {
            if (c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
                top = ocdVar.getLeft();
                bottom = ocdVar2.getRight();
            } else if (c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s())) {
                top2 = ocdVar2.getTop();
                bottom2 = ocdVar.getBottom();
            } else {
                if (!c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s())) {
                    throw new IllegalStateException(a);
                }
                top = ocdVar.getTop();
                bottom = ocdVar2.getBottom();
            }
            f = top - bottom;
            return Math.max(0.0f, f);
        }
        top2 = ocdVar2.getLeft();
        bottom2 = ocdVar.getRight();
        f = top2 - bottom2;
        return Math.max(0.0f, f);
    }

    private static final float isBetterCandidate_I7lrPNg$minorAxisDistance(ocd ocdVar, int i, ocd ocdVar2) {
        float f;
        float left;
        float left2;
        float width;
        c.a aVar = c.b;
        if (c.m489equalsimpl0(i, aVar.m498getLeftdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m501getRightdhqQ8s())) {
            f = 2;
            left = ocdVar2.getTop() + (ocdVar2.getHeight() / f);
            left2 = ocdVar.getTop();
            width = ocdVar.getHeight();
        } else {
            if (!(c.m489equalsimpl0(i, aVar.m502getUpdhqQ8s()) ? true : c.m489equalsimpl0(i, aVar.m495getDowndhqQ8s()))) {
                throw new IllegalStateException(a);
            }
            f = 2;
            left = ocdVar2.getLeft() + (ocdVar2.getWidth() / f);
            left2 = ocdVar.getLeft();
            width = ocdVar.getWidth();
        }
        return left - (left2 + (width / f));
    }

    private static final long isBetterCandidate_I7lrPNg$weightedDistance(int i, ocd ocdVar, ocd ocdVar2) {
        long jAbs = (long) Math.abs(isBetterCandidate_I7lrPNg$majorAxisDistance(ocdVar2, i, ocdVar));
        long jAbs2 = (long) Math.abs(isBetterCandidate_I7lrPNg$minorAxisDistance(ocdVar2, i, ocdVar));
        return (((long) 13) * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: searchChildren-4C6V_qg, reason: not valid java name */
    public static final boolean m528searchChildren4C6V_qg(FocusTargetNode focusTargetNode, ocd ocdVar, int i, gm6<? super FocusTargetNode, Boolean> gm6Var) {
        FocusTargetNode focusTargetNodeM524findBestCandidate4WY_MpI;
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
                                FocusTargetNode focusTargetNode2 = (FocusTargetNode) dVarPop;
                                if (focusTargetNode2.isAttached()) {
                                    pqaVar.add(focusTargetNode2);
                                }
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
        while (pqaVar.isNotEmpty() && (focusTargetNodeM524findBestCandidate4WY_MpI = m524findBestCandidate4WY_MpI(pqaVar, ocdVar, i)) != null) {
            if (focusTargetNodeM524findBestCandidate4WY_MpI.fetchFocusProperties$ui_release().getCanFocus()) {
                return gm6Var.invoke(focusTargetNodeM524findBestCandidate4WY_MpI).booleanValue();
            }
            if (m526generateAndSearchChildren4C6V_qg(focusTargetNodeM524findBestCandidate4WY_MpI, ocdVar, i, gm6Var)) {
                return true;
            }
            pqaVar.remove(focusTargetNodeM524findBestCandidate4WY_MpI);
        }
        return false;
    }

    private static final ocd topLeft(ocd ocdVar) {
        return new ocd(ocdVar.getLeft(), ocdVar.getTop(), ocdVar.getLeft(), ocdVar.getTop());
    }

    @k1b
    /* JADX INFO: renamed from: twoDimensionalFocusSearch-sMXa3k8, reason: not valid java name */
    public static final Boolean m529twoDimensionalFocusSearchsMXa3k8(@dza FocusTargetNode focusTargetNode, int i, @k1b ocd ocdVar, @dza gm6<? super FocusTargetNode, Boolean> gm6Var) {
        rb6 focusState = focusTargetNode.getFocusState();
        int[] iArr = a.a;
        int i2 = iArr[focusState.ordinal()];
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                return Boolean.valueOf(m525findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, gm6Var));
            }
            if (i2 != 4) {
                throw new ixa();
            }
            if (focusTargetNode.fetchFocusProperties$ui_release().getCanFocus()) {
                return gm6Var.invoke(focusTargetNode);
            }
            return ocdVar == null ? Boolean.valueOf(m525findChildCorrespondingToFocusEnterOMvw8(focusTargetNode, i, gm6Var)) : Boolean.valueOf(m528searchChildren4C6V_qg(focusTargetNode, ocdVar, i, gm6Var));
        }
        FocusTargetNode activeChild = r.getActiveChild(focusTargetNode);
        if (activeChild == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i3 = iArr[activeChild.getFocusState().ordinal()];
        if (i3 == 1) {
            Boolean boolM529twoDimensionalFocusSearchsMXa3k8 = m529twoDimensionalFocusSearchsMXa3k8(activeChild, i, ocdVar, gm6Var);
            if (!t08.areEqual(boolM529twoDimensionalFocusSearchsMXa3k8, Boolean.FALSE)) {
                return boolM529twoDimensionalFocusSearchsMXa3k8;
            }
            if (ocdVar == null) {
                ocdVar = r.focusRect(activeNode(activeChild));
            }
            return Boolean.valueOf(m526generateAndSearchChildren4C6V_qg(focusTargetNode, ocdVar, i, gm6Var));
        }
        if (i3 == 2 || i3 == 3) {
            if (ocdVar == null) {
                ocdVar = r.focusRect(activeChild);
            }
            return Boolean.valueOf(m526generateAndSearchChildren4C6V_qg(focusTargetNode, ocdVar, i, gm6Var));
        }
        if (i3 != 4) {
            throw new ixa();
        }
        throw new IllegalStateException("ActiveParent must have a focusedChild");
    }
}
