package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.g6;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.q7;
import defpackage.vfh;
import defpackage.wp9;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    public static final int L = R.style.Widget_Material3_BottomSheet_DragHandle;
    public final String C;
    public final String F;
    public final BottomSheetBehavior.f H;

    @l1b
    public final AccessibilityManager a;

    @l1b
    public BottomSheetBehavior<?> b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final String f;

    public class a extends BottomSheetBehavior.f {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onSlide(@kya View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onStateChanged(@kya View view, int i) {
            BottomSheetDragHandleView.this.onBottomSheetStateChanged(i);
        }
    }

    public class b extends g6 {
        public b() {
        }

        @Override // defpackage.g6
        public void onPopulateAccessibilityEvent(View view, @kya AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.expandOrCollapseBottomSheetIfPossible();
            }
        }
    }

    public BottomSheetDragHandleView(@kya Context context) {
        this(context, null);
    }

    private void announceAccessibilityEvent(String str) {
        if (this.a == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        this.a.sendAccessibilityEvent(accessibilityEventObtain);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean expandOrCollapseBottomSheetIfPossible() {
        boolean z = false;
        if (!this.d) {
            return false;
        }
        announceAccessibilityEvent(this.F);
        if (!this.b.isFitToContents() && !this.b.shouldSkipHalfExpandedStateWhenDragging()) {
            z = true;
        }
        int state = this.b.getState();
        int i = 6;
        int i2 = 3;
        if (state == 4) {
            if (!z) {
                i = i2;
            }
        } else if (state != 3) {
            if (!this.e) {
                i2 = 4;
            }
            i = i2;
        } else if (!z) {
            i = 4;
        }
        this.b.setState(i);
        return true;
    }

    @l1b
    private BottomSheetBehavior<?> findParentBottomSheetBehavior() {
        View parentView = this;
        while (true) {
            parentView = getParentView(parentView);
            if (parentView == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = parentView.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.g) {
                CoordinatorLayout.c behavior = ((CoordinatorLayout.g) layoutParams).getBehavior();
                if (behavior instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) behavior;
                }
            }
        }
    }

    @l1b
    private static View getParentView(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onBottomSheetStateChanged$0(View view, q7.a aVar) {
        return expandOrCollapseBottomSheetIfPossible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBottomSheetStateChanged(int i) {
        if (i == 4) {
            this.e = true;
        } else if (i == 3) {
            this.e = false;
        }
        vfh.replaceAccessibilityAction(this, i7.a.j, this.e ? this.f : this.C, new q7() { // from class: ka1
            @Override // defpackage.q7
            public final boolean perform(View view, q7.a aVar) {
                return this.a.lambda$onBottomSheetStateChanged$0(view, aVar);
            }
        });
    }

    private void setBottomSheetBehavior(@l1b BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.b;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.removeBottomSheetCallback(this.H);
            this.b.x(null);
        }
        this.b = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.x(this);
            onBottomSheetStateChanged(this.b.getState());
            this.b.addBottomSheetCallback(this.H);
        }
        updateInteractableState();
    }

    private void updateInteractableState() {
        this.d = this.c && this.b != null;
        vfh.setImportantForAccessibility(this, this.b == null ? 2 : 1);
        setClickable(this.d);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z) {
        this.c = z;
        updateInteractableState();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(findParentBottomSheetBehavior());
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.a.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }

    public BottomSheetDragHandleView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomSheetDragHandleStyle);
    }

    public BottomSheetDragHandleView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(wp9.wrap(context, attributeSet, i, L), attributeSet, i);
        this.f = getResources().getString(R.string.bottomsheet_action_expand);
        this.C = getResources().getString(R.string.bottomsheet_action_collapse);
        this.F = getResources().getString(R.string.bottomsheet_drag_handle_clicked);
        this.H = new a();
        this.a = (AccessibilityManager) getContext().getSystemService("accessibility");
        updateInteractableState();
        vfh.setAccessibilityDelegate(this, new b());
    }
}
