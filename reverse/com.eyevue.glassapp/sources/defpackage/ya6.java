package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.c;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.focus.i;
import androidx.compose.ui.focus.l;
import androidx.compose.ui.focus.q;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 FocusTransactionManager.kt\nandroidx/compose/ui/focus/FocusTransactionManager\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,240:1\n1#2:241\n1#2:325\n94#3:242\n240#4:243\n193#4,12:244\n205#4,6:263\n241#4:269\n432#4,6:270\n442#4,2:277\n444#4,8:282\n452#4,9:293\n461#4,8:305\n242#4:313\n212#4,3:314\n197#4:317\n42#5,7:256\n264#6:276\n245#7,3:279\n248#7,3:302\n1208#8:290\n1187#8,2:291\n40#9,7:318\n47#9,4:328\n728#10,2:326\n*S KotlinDebug\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n*L\n151#1:325\n125#1:242\n125#1:243\n125#1:244,12\n125#1:263,6\n125#1:269\n125#1:270,6\n125#1:277,2\n125#1:282,8\n125#1:293,9\n125#1:305,8\n125#1:313\n125#1:314,3\n125#1:317\n125#1:256,7\n125#1:276\n125#1:279,3\n125#1:302,3\n125#1:290\n125#1:291,2\n151#1:318,7\n151#1:328,4\n151#1:326,2\n*E\n"})
public final class ya6 extends e.d implements ib6, ViewTreeObserver.OnGlobalFocusChangeListener, View.OnAttachStateChangeListener {

    @k1b
    public View X;

    public /* synthetic */ class a extends eo6 implements gm6<c, l> {
        public a(Object obj) {
            super(1, obj, ya6.class, "onEnter", "onEnter-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m5392invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m5392invoke3ESFkO8(int i) {
            return ((ya6) this.receiver).m5390onEnter3ESFkO8(i);
        }
    }

    public /* synthetic */ class b extends eo6 implements gm6<c, l> {
        public b(Object obj) {
            super(1, obj, ya6.class, "onExit", "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ l invoke(c cVar) {
            return m5393invoke3ESFkO8(cVar.m492unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-3ESFkO8, reason: not valid java name */
        public final l m5393invoke3ESFkO8(int i) {
            return ((ya6) this.receiver).m5391onExit3ESFkO8(i);
        }
    }

    private final FocusTargetNode getFocusTargetOfEmbeddedViewWrapper() {
        int iM4014constructorimpl = qxa.m4014constructorimpl(1024);
        if (!getNode().isAttached()) {
            op7.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        e.d node = getNode();
        if ((node.getAggregateChildKindSet$ui_release() & iM4014constructorimpl) != 0) {
            boolean z = false;
            for (e.d child$ui_release = node.getChild$ui_release(); child$ui_release != null; child$ui_release = child$ui_release.getChild$ui_release()) {
                if ((child$ui_release.getKindSet$ui_release() & iM4014constructorimpl) != 0) {
                    e.d dVarPop = child$ui_release;
                    pqa pqaVar = null;
                    while (dVarPop != null) {
                        if (dVarPop instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) dVarPop;
                            if (z) {
                                return focusTargetNode;
                            }
                            z = true;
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
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // defpackage.ib6
    public void applyFocusProperties(@dza i iVar) {
        iVar.setCanFocus(false);
        iVar.setEnter(new a(this));
        iVar.setExit(new b(this));
    }

    @k1b
    public final View getFocusedChild() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        super.onAttach();
        androidx.compose.ui.viewinterop.b.getView(this).addOnAttachStateChangeListener(this);
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        androidx.compose.ui.viewinterop.b.getView(this).removeOnAttachStateChangeListener(this);
        this.X = null;
        super.onDetach();
    }

    @dza
    /* JADX INFO: renamed from: onEnter-3ESFkO8, reason: not valid java name */
    public final l m5390onEnter3ESFkO8(int i) {
        View view = androidx.compose.ui.viewinterop.b.getView(this);
        if (view.isFocused() || view.hasFocus()) {
            return l.b.getDefault();
        }
        hb6 focusOwner = xw3.requireOwner(this).getFocusOwner();
        Object objRequireOwner = xw3.requireOwner(this);
        t08.checkNotNull(objRequireOwner, "null cannot be cast to non-null type android.view.View");
        return f.requestInteropFocus(view, f.m503toAndroidFocusDirection3ESFkO8(i), androidx.compose.ui.viewinterop.b.getCurrentlyFocusedRect(focusOwner, (View) objRequireOwner, view)) ? l.b.getDefault() : l.b.getCancel();
    }

    @dza
    /* JADX INFO: renamed from: onExit-3ESFkO8, reason: not valid java name */
    public final l m5391onExit3ESFkO8(int i) {
        View view = androidx.compose.ui.viewinterop.b.getView(this);
        if (!view.hasFocus()) {
            return l.b.getDefault();
        }
        hb6 focusOwner = xw3.requireOwner(this).getFocusOwner();
        Object objRequireOwner = xw3.requireOwner(this);
        t08.checkNotNull(objRequireOwner, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) objRequireOwner;
        if (!(view instanceof ViewGroup)) {
            if (view2.requestFocus()) {
                return l.b.getDefault();
            }
            throw new IllegalStateException("host view did not take focus");
        }
        Rect currentlyFocusedRect = androidx.compose.ui.viewinterop.b.getCurrentlyFocusedRect(focusOwner, view2, view);
        Integer numM503toAndroidFocusDirection3ESFkO8 = f.m503toAndroidFocusDirection3ESFkO8(i);
        int iIntValue = numM503toAndroidFocusDirection3ESFkO8 != null ? numM503toAndroidFocusDirection3ESFkO8.intValue() : 130;
        FocusFinder focusFinder = FocusFinder.getInstance();
        View view3 = this.X;
        View viewFindNextFocus = view3 != null ? focusFinder.findNextFocus((ViewGroup) view2, view3, iIntValue) : focusFinder.findNextFocusFromRect((ViewGroup) view2, currentlyFocusedRect, iIntValue);
        if (viewFindNextFocus != null && androidx.compose.ui.viewinterop.b.containsDescendant(view, viewFindNextFocus)) {
            viewFindNextFocus.requestFocus(iIntValue, currentlyFocusedRect);
            return l.b.getCancel();
        }
        if (view2.requestFocus()) {
            return l.b.getDefault();
        }
        throw new IllegalStateException("host view did not take focus");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(@k1b View view, @k1b View view2) {
        if (xw3.requireLayoutNode(this).getOwner$ui_release() == null) {
            return;
        }
        View view3 = androidx.compose.ui.viewinterop.b.getView(this);
        hb6 focusOwner = xw3.requireOwner(this).getFocusOwner();
        gtb gtbVarRequireOwner = xw3.requireOwner(this);
        boolean z = (view == null || t08.areEqual(view, gtbVarRequireOwner) || !androidx.compose.ui.viewinterop.b.containsDescendant(view3, view)) ? false : true;
        boolean z2 = (view2 == null || t08.areEqual(view2, gtbVarRequireOwner) || !androidx.compose.ui.viewinterop.b.containsDescendant(view3, view2)) ? false : true;
        if (z && z2) {
            this.X = view2;
            return;
        }
        if (!z2) {
            if (!z) {
                this.X = null;
                return;
            }
            this.X = null;
            if (getFocusTargetOfEmbeddedViewWrapper().getFocusState().isFocused()) {
                focusOwner.mo476clearFocusI7lrPNg(false, true, false, c.b.m497getExitdhqQ8s());
                return;
            }
            return;
        }
        this.X = view2;
        FocusTargetNode focusTargetOfEmbeddedViewWrapper = getFocusTargetOfEmbeddedViewWrapper();
        if (focusTargetOfEmbeddedViewWrapper.getFocusState().getHasFocus()) {
            return;
        }
        xb6 focusTransactionManager = focusOwner.getFocusTransactionManager();
        try {
            if (focusTransactionManager.c) {
                focusTransactionManager.cancelTransaction();
            }
            focusTransactionManager.beginTransaction();
            q.performRequestFocus(focusTargetOfEmbeddedViewWrapper);
        } finally {
            focusTransactionManager.commitTransaction();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@dza View view) {
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@dza View view) {
        view.getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final void setFocusedChild(@k1b View view) {
        this.X = view;
    }
}
