package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.R;
import com.google.android.material.internal.ParcelableSparseArray;
import defpackage.g6;
import defpackage.i7;
import defpackage.j55;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mkh;
import defpackage.ueg;
import defpackage.vfh;

/* JADX INFO: loaded from: classes4.dex */
@j55
public class b {
    public static final boolean a = false;
    public static final String b = "BadgeUtils";

    public class a implements Runnable {
        public final /* synthetic */ Toolbar a;
        public final /* synthetic */ int b;
        public final /* synthetic */ com.google.android.material.badge.a c;
        public final /* synthetic */ FrameLayout d;

        public a(Toolbar toolbar, int i, com.google.android.material.badge.a aVar, FrameLayout frameLayout) {
            this.a = toolbar;
            this.b = i;
            this.c = aVar;
            this.d = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuItemView actionMenuItemView = ueg.getActionMenuItemView(this.a, this.b);
            if (actionMenuItemView != null) {
                b.c(this.c, this.a.getResources());
                b.attachBadgeDrawable(this.c, actionMenuItemView, this.d);
                b.attachBadgeContentDescription(this.c, actionMenuItemView);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.badge.b$b, reason: collision with other inner class name */
    public class C0244b extends g6 {
        public final /* synthetic */ com.google.android.material.badge.a a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0244b(View.AccessibilityDelegate accessibilityDelegate, com.google.android.material.badge.a aVar) {
            super(accessibilityDelegate);
            this.a = aVar;
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(this.a.getContentDescription());
        }
    }

    public class c extends g6 {
        public final /* synthetic */ com.google.android.material.badge.a a;

        public c(com.google.android.material.badge.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(this.a.getContentDescription());
        }
    }

    public class d extends g6 {
        public d(View.AccessibilityDelegate accessibilityDelegate) {
            super(accessibilityDelegate);
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(null);
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void attachBadgeContentDescription(@kya com.google.android.material.badge.a aVar, @kya View view) {
        if (Build.VERSION.SDK_INT < 29 || !vfh.hasAccessibilityDelegate(view)) {
            vfh.setAccessibilityDelegate(view, new c(aVar));
        } else {
            vfh.setAccessibilityDelegate(view, new C0244b(view.getAccessibilityDelegate(), aVar));
        }
    }

    public static void attachBadgeDrawable(@kya com.google.android.material.badge.a aVar, @kya View view) {
        attachBadgeDrawable(aVar, view, (FrameLayout) null);
    }

    @mkh
    public static void b(com.google.android.material.badge.a aVar) {
        aVar.e(0);
        aVar.f(0);
    }

    @mkh
    public static void c(com.google.android.material.badge.a aVar, Resources resources) {
        aVar.e(resources.getDimensionPixelOffset(R.dimen.mtrl_badge_toolbar_action_menu_item_horizontal_offset));
        aVar.f(resources.getDimensionPixelOffset(R.dimen.mtrl_badge_toolbar_action_menu_item_vertical_offset));
    }

    @kya
    public static SparseArray<com.google.android.material.badge.a> createBadgeDrawablesFromSavedStates(Context context, @kya ParcelableSparseArray parcelableSparseArray) {
        SparseArray<com.google.android.material.badge.a> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        for (int i = 0; i < parcelableSparseArray.size(); i++) {
            int iKeyAt = parcelableSparseArray.keyAt(i);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i);
            if (state == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            sparseArray.put(iKeyAt, com.google.android.material.badge.a.a(context, state));
        }
        return sparseArray;
    }

    @kya
    public static ParcelableSparseArray createParcelableBadgeStates(@kya SparseArray<com.google.android.material.badge.a> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            int iKeyAt = sparseArray.keyAt(i);
            com.google.android.material.badge.a aVarValueAt = sparseArray.valueAt(i);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            parcelableSparseArray.put(iKeyAt, aVarValueAt.d());
        }
        return parcelableSparseArray;
    }

    private static void detachBadgeContentDescription(@kya View view) {
        if (Build.VERSION.SDK_INT < 29 || !vfh.hasAccessibilityDelegate(view)) {
            vfh.setAccessibilityDelegate(view, null);
        } else {
            vfh.setAccessibilityDelegate(view, new d(view.getAccessibilityDelegate()));
        }
    }

    public static void detachBadgeDrawable(@l1b com.google.android.material.badge.a aVar, @kya View view) {
        if (aVar == null) {
            return;
        }
        if (a || aVar.getCustomBadgeParent() != null) {
            aVar.getCustomBadgeParent().setForeground(null);
        } else {
            view.getOverlay().remove(aVar);
        }
    }

    public static void setBadgeDrawableBounds(@kya com.google.android.material.badge.a aVar, @kya View view, @l1b FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.updateBadgeCoordinates(view, frameLayout);
    }

    public static void updateBadgeBounds(@kya Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }

    public static void attachBadgeDrawable(@kya com.google.android.material.badge.a aVar, @kya View view, @l1b FrameLayout frameLayout) {
        setBadgeDrawableBounds(aVar, view, frameLayout);
        if (aVar.getCustomBadgeParent() != null) {
            aVar.getCustomBadgeParent().setForeground(aVar);
        } else {
            if (a) {
                throw new IllegalArgumentException("Trying to reference null customBadgeParent");
            }
            view.getOverlay().add(aVar);
        }
    }

    public static void detachBadgeDrawable(@l1b com.google.android.material.badge.a aVar, @kya Toolbar toolbar, @me7 int i) {
        if (aVar == null) {
            return;
        }
        ActionMenuItemView actionMenuItemView = ueg.getActionMenuItemView(toolbar, i);
        if (actionMenuItemView != null) {
            b(aVar);
            detachBadgeDrawable(aVar, actionMenuItemView);
            detachBadgeContentDescription(actionMenuItemView);
        } else {
            Log.w(b, "Trying to remove badge from a null menuItemView: " + i);
        }
    }

    public static void attachBadgeDrawable(@kya com.google.android.material.badge.a aVar, @kya Toolbar toolbar, @me7 int i) {
        attachBadgeDrawable(aVar, toolbar, i, null);
    }

    public static void attachBadgeDrawable(@kya com.google.android.material.badge.a aVar, @kya Toolbar toolbar, @me7 int i, @l1b FrameLayout frameLayout) {
        toolbar.post(new a(toolbar, i, aVar, frameLayout));
    }
}
