package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import defpackage.g6;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.n7;
import defpackage.nrf;
import defpackage.vfh;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerViewAccessibilityDelegate extends g6 {
    private final ItemDelegate mItemDelegate;
    final RecyclerView mRecyclerView;

    public static class ItemDelegate extends g6 {
        private Map<View, g6> mOriginalItemDelegates = new WeakHashMap();
        final RecyclerViewAccessibilityDelegate mRecyclerViewDelegate;

        public ItemDelegate(@kya RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
            this.mRecyclerViewDelegate = recyclerViewAccessibilityDelegate;
        }

        @Override // defpackage.g6
        public boolean dispatchPopulateAccessibilityEvent(@kya View view, @kya AccessibilityEvent accessibilityEvent) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            return g6Var != null ? g6Var.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // defpackage.g6
        @l1b
        public n7 getAccessibilityNodeProvider(@kya View view) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            return g6Var != null ? g6Var.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        public g6 getAndRemoveOriginalDelegateForItem(View view) {
            return this.mOriginalItemDelegates.remove(view);
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityEvent(@kya View view, @kya AccessibilityEvent accessibilityEvent) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                g6Var.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(@kya @nrf({"InvalidNullabilityOverride"}) View view, @kya @nrf({"InvalidNullabilityOverride"}) i7 i7Var) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                super.onInitializeAccessibilityNodeInfo(view, i7Var);
                return;
            }
            this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, i7Var);
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                g6Var.onInitializeAccessibilityNodeInfo(view, i7Var);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, i7Var);
            }
        }

        @Override // defpackage.g6
        public void onPopulateAccessibilityEvent(@kya View view, @kya AccessibilityEvent accessibilityEvent) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                g6Var.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // defpackage.g6
        public boolean onRequestSendAccessibilityEvent(@kya ViewGroup viewGroup, @kya View view, @kya AccessibilityEvent accessibilityEvent) {
            g6 g6Var = this.mOriginalItemDelegates.get(viewGroup);
            return g6Var != null ? g6Var.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // defpackage.g6
        public boolean performAccessibilityAction(@kya @nrf({"InvalidNullabilityOverride"}) View view, int i, @l1b @nrf({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.mRecyclerViewDelegate.shouldIgnore() || this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager() == null) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                if (g6Var.performAccessibilityAction(view, i, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            return this.mRecyclerViewDelegate.mRecyclerView.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
        }

        public void saveOriginalDelegate(View view) {
            g6 accessibilityDelegate = vfh.getAccessibilityDelegate(view);
            if (accessibilityDelegate == null || accessibilityDelegate == this) {
                return;
            }
            this.mOriginalItemDelegates.put(view, accessibilityDelegate);
        }

        @Override // defpackage.g6
        public void sendAccessibilityEvent(@kya View view, int i) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                g6Var.sendAccessibilityEvent(view, i);
            } else {
                super.sendAccessibilityEvent(view, i);
            }
        }

        @Override // defpackage.g6
        public void sendAccessibilityEventUnchecked(@kya View view, @kya AccessibilityEvent accessibilityEvent) {
            g6 g6Var = this.mOriginalItemDelegates.get(view);
            if (g6Var != null) {
                g6Var.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public RecyclerViewAccessibilityDelegate(@kya RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
        g6 itemDelegate = getItemDelegate();
        if (itemDelegate == null || !(itemDelegate instanceof ItemDelegate)) {
            this.mItemDelegate = new ItemDelegate(this);
        } else {
            this.mItemDelegate = (ItemDelegate) itemDelegate;
        }
    }

    @kya
    public g6 getItemDelegate() {
        return this.mItemDelegate;
    }

    @Override // defpackage.g6
    public void onInitializeAccessibilityEvent(@kya @nrf({"InvalidNullabilityOverride"}) View view, @kya @nrf({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || shouldIgnore()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // defpackage.g6
    public void onInitializeAccessibilityNodeInfo(@kya @nrf({"InvalidNullabilityOverride"}) View view, @kya @nrf({"InvalidNullabilityOverride"}) i7 i7Var) {
        super.onInitializeAccessibilityNodeInfo(view, i7Var);
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return;
        }
        this.mRecyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(i7Var);
    }

    @Override // defpackage.g6
    public boolean performAccessibilityAction(@kya @nrf({"InvalidNullabilityOverride"}) View view, int i, @l1b @nrf({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        if (shouldIgnore() || this.mRecyclerView.getLayoutManager() == null) {
            return false;
        }
        return this.mRecyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
    }

    public boolean shouldIgnore() {
        return this.mRecyclerView.hasPendingAdapterUpdates();
    }
}
