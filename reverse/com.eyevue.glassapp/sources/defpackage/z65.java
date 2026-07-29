package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z65 extends g6 {
    public static final int k = Integer.MIN_VALUE;
    public static final int l = -1;
    public static final String m = "android.view.View";
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final sb6.a<i7> o = new a();
    public static final sb6.b<taf<i7>, i7> p = new b();
    public final AccessibilityManager e;
    public final View f;
    public c g;
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final int[] d = new int[2];
    public int h = Integer.MIN_VALUE;
    public int i = Integer.MIN_VALUE;
    public int j = Integer.MIN_VALUE;

    public class a implements sb6.a<i7> {
        @Override // sb6.a
        public void obtainBounds(i7 i7Var, Rect rect) {
            i7Var.getBoundsInParent(rect);
        }
    }

    public class b implements sb6.b<taf<i7>, i7> {
        @Override // sb6.b
        public i7 get(taf<i7> tafVar, int i) {
            return tafVar.valueAt(i);
        }

        @Override // sb6.b
        public int size(taf<i7> tafVar) {
            return tafVar.size();
        }
    }

    public class c extends n7 {
        public c() {
        }

        @Override // defpackage.n7
        public i7 createAccessibilityNodeInfo(int i) {
            return i7.obtain(z65.this.c(i));
        }

        @Override // defpackage.n7
        public i7 findFocus(int i) {
            int i2 = i == 2 ? z65.this.h : z65.this.i;
            if (i2 == Integer.MIN_VALUE) {
                return null;
            }
            return createAccessibilityNodeInfo(i2);
        }

        @Override // defpackage.n7
        public boolean performAction(int i, int i2, Bundle bundle) {
            return z65.this.j(i, i2, bundle);
        }
    }

    public z65(@kya View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f = view;
        this.e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (vfh.getImportantForAccessibility(view) == 0) {
            vfh.setImportantForAccessibility(view, 1);
        }
    }

    private boolean clearAccessibilityFocus(int i) {
        if (this.h != i) {
            return false;
        }
        this.h = Integer.MIN_VALUE;
        this.f.invalidate();
        sendEventForVirtualView(i, 65536);
        return true;
    }

    private boolean clickKeyboardFocusedVirtualView() {
        int i = this.i;
        return i != Integer.MIN_VALUE && d(i, 16, null);
    }

    private AccessibilityEvent createEvent(int i, int i2) {
        return i != -1 ? createEventForChild(i, i2) : createEventForHost(i2);
    }

    private AccessibilityEvent createEventForChild(int i, int i2) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        i7 i7VarC = c(i);
        accessibilityEventObtain.getText().add(i7VarC.getText());
        accessibilityEventObtain.setContentDescription(i7VarC.getContentDescription());
        accessibilityEventObtain.setScrollable(i7VarC.isScrollable());
        accessibilityEventObtain.setPassword(i7VarC.isPassword());
        accessibilityEventObtain.setEnabled(i7VarC.isEnabled());
        accessibilityEventObtain.setChecked(i7VarC.isChecked());
        f(i, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(i7VarC.getClassName());
        o7.setSource(accessibilityEventObtain, this.f, i);
        accessibilityEventObtain.setPackageName(this.f.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent createEventForHost(int i) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i);
        this.f.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @kya
    private i7 createNodeForChild(int i) {
        i7 i7VarObtain = i7.obtain();
        i7VarObtain.setEnabled(true);
        i7VarObtain.setFocusable(true);
        i7VarObtain.setClassName("android.view.View");
        Rect rect = n;
        i7VarObtain.setBoundsInParent(rect);
        i7VarObtain.setBoundsInScreen(rect);
        i7VarObtain.setParent(this.f);
        h(i, i7VarObtain);
        if (i7VarObtain.getText() == null && i7VarObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        i7VarObtain.getBoundsInParent(this.b);
        if (this.b.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = i7VarObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        i7VarObtain.setPackageName(this.f.getContext().getPackageName());
        i7VarObtain.setSource(this.f, i);
        if (this.h == i) {
            i7VarObtain.setAccessibilityFocused(true);
            i7VarObtain.addAction(128);
        } else {
            i7VarObtain.setAccessibilityFocused(false);
            i7VarObtain.addAction(64);
        }
        boolean z = this.i == i;
        if (z) {
            i7VarObtain.addAction(2);
        } else if (i7VarObtain.isFocusable()) {
            i7VarObtain.addAction(1);
        }
        i7VarObtain.setFocused(z);
        this.f.getLocationOnScreen(this.d);
        i7VarObtain.getBoundsInScreen(this.a);
        if (this.a.equals(rect)) {
            i7VarObtain.getBoundsInParent(this.a);
            if (i7VarObtain.b != -1) {
                i7 i7VarObtain2 = i7.obtain();
                for (int i2 = i7VarObtain.b; i2 != -1; i2 = i7VarObtain2.b) {
                    i7VarObtain2.setParent(this.f, -1);
                    i7VarObtain2.setBoundsInParent(n);
                    h(i2, i7VarObtain2);
                    i7VarObtain2.getBoundsInParent(this.b);
                    Rect rect2 = this.a;
                    Rect rect3 = this.b;
                    rect2.offset(rect3.left, rect3.top);
                }
                i7VarObtain2.recycle();
            }
            this.a.offset(this.d[0] - this.f.getScrollX(), this.d[1] - this.f.getScrollY());
        }
        if (this.f.getLocalVisibleRect(this.c)) {
            this.c.offset(this.d[0] - this.f.getScrollX(), this.d[1] - this.f.getScrollY());
            if (this.a.intersect(this.c)) {
                i7VarObtain.setBoundsInScreen(this.a);
                if (isVisibleToUser(this.a)) {
                    i7VarObtain.setVisibleToUser(true);
                }
            }
        }
        return i7VarObtain;
    }

    @kya
    private i7 createNodeForHost() {
        i7 i7VarObtain = i7.obtain(this.f);
        vfh.onInitializeAccessibilityNodeInfo(this.f, i7VarObtain);
        ArrayList arrayList = new ArrayList();
        b(arrayList);
        if (i7VarObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            i7VarObtain.addChild(this.f, ((Integer) arrayList.get(i)).intValue());
        }
        return i7VarObtain;
    }

    private taf<i7> getAllNodes() {
        ArrayList arrayList = new ArrayList();
        b(arrayList);
        taf<i7> tafVar = new taf<>();
        for (int i = 0; i < arrayList.size(); i++) {
            tafVar.put(arrayList.get(i).intValue(), createNodeForChild(arrayList.get(i).intValue()));
        }
        return tafVar;
    }

    private void getBoundsInParent(int i, Rect rect) {
        c(i).getBoundsInParent(rect);
    }

    private static Rect guessPreviouslyFocusedRect(@kya View view, int i, @kya Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i == 17) {
            rect.set(width, 0, width, height);
        } else if (i == 33) {
            rect.set(0, height, width, height);
        } else if (i == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean isVisibleToUser(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int keyToDirection(int i) {
        if (i == 19) {
            return 33;
        }
        if (i != 21) {
            return i != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean moveFocus(int i, @l1b Rect rect) {
        i7 i7Var;
        taf<i7> allNodes = getAllNodes();
        int i2 = this.i;
        i7 i7Var2 = i2 == Integer.MIN_VALUE ? null : allNodes.get(i2);
        if (i == 1 || i == 2) {
            i7Var = (i7) sb6.findNextFocusInRelativeDirection(allNodes, p, o, i7Var2, i, vfh.getLayoutDirection(this.f) == 1, false);
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i3 = this.i;
            if (i3 != Integer.MIN_VALUE) {
                getBoundsInParent(i3, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                guessPreviouslyFocusedRect(this.f, i, rect2);
            }
            i7Var = (i7) sb6.findNextFocusInAbsoluteDirection(allNodes, p, o, i7Var2, rect2, i);
        }
        return requestKeyboardFocusForVirtualView(i7Var != null ? allNodes.keyAt(allNodes.indexOfValue(i7Var)) : Integer.MIN_VALUE);
    }

    private boolean performActionForChild(int i, int i2, Bundle bundle) {
        if (i2 == 1) {
            return requestKeyboardFocusForVirtualView(i);
        }
        if (i2 == 2) {
            return clearKeyboardFocusForVirtualView(i);
        }
        if (i2 != 64) {
            return i2 != 128 ? d(i, i2, bundle) : clearAccessibilityFocus(i);
        }
        return requestAccessibilityFocus(i);
    }

    private boolean performActionForHost(int i, Bundle bundle) {
        return vfh.performAccessibilityAction(this.f, i, bundle);
    }

    private boolean requestAccessibilityFocus(int i) {
        int i2;
        if (!this.e.isEnabled() || !this.e.isTouchExplorationEnabled() || (i2 = this.h) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            clearAccessibilityFocus(i2);
        }
        this.h = i;
        this.f.invalidate();
        sendEventForVirtualView(i, 32768);
        return true;
    }

    private void updateHoveredVirtualView(int i) {
        int i2 = this.j;
        if (i2 == i) {
            return;
        }
        this.j = i;
        sendEventForVirtualView(i, 128);
        sendEventForVirtualView(i2, 256);
    }

    public abstract int a(float f, float f2);

    public abstract void b(List<Integer> list);

    @kya
    public i7 c(int i) {
        return i == -1 ? createNodeForHost() : createNodeForChild(i);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i) {
        if (this.i != i) {
            return false;
        }
        this.i = Integer.MIN_VALUE;
        i(i, false);
        sendEventForVirtualView(i, 8);
        return true;
    }

    public abstract boolean d(int i, int i2, @l1b Bundle bundle);

    public final boolean dispatchHoverEvent(@kya MotionEvent motionEvent) {
        if (!this.e.isEnabled() || !this.e.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iA = a(motionEvent.getX(), motionEvent.getY());
            updateHoveredVirtualView(iA);
            return iA != Integer.MIN_VALUE;
        }
        if (action != 10 || this.j == Integer.MIN_VALUE) {
            return false;
        }
        updateHoveredVirtualView(Integer.MIN_VALUE);
        return true;
    }

    public final boolean dispatchKeyEvent(@kya KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return moveFocus(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return moveFocus(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iKeyToDirection = keyToDirection(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z = false;
                    while (i < repeatCount && moveFocus(iKeyToDirection, null)) {
                        i++;
                        z = true;
                    }
                    return z;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        clickKeyboardFocusedVirtualView();
        return true;
    }

    public void e(@kya AccessibilityEvent accessibilityEvent) {
    }

    public void f(int i, @kya AccessibilityEvent accessibilityEvent) {
    }

    public void g(@kya i7 i7Var) {
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.h;
    }

    @Override // defpackage.g6
    public n7 getAccessibilityNodeProvider(View view) {
        if (this.g == null) {
            this.g = new c();
        }
        return this.g;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.i;
    }

    public abstract void h(int i, @kya i7 i7Var);

    public void i(int i, boolean z) {
    }

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i) {
        invalidateVirtualView(i, 0);
    }

    public boolean j(int i, int i2, Bundle bundle) {
        return i != -1 ? performActionForChild(i, i2, bundle) : performActionForHost(i2, bundle);
    }

    public final void onFocusChanged(boolean z, int i, @l1b Rect rect) {
        int i2 = this.i;
        if (i2 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i2);
        }
        if (z) {
            moveFocus(i, rect);
        }
    }

    @Override // defpackage.g6
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        e(accessibilityEvent);
    }

    @Override // defpackage.g6
    public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
        super.onInitializeAccessibilityNodeInfo(view, i7Var);
        g(i7Var);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i) {
        int i2;
        if ((!this.f.isFocused() && !this.f.requestFocus()) || (i2 = this.i) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.i = i;
        i(i, true);
        sendEventForVirtualView(i, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.e.isEnabled() || (parent = this.f.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f, createEvent(i, i2));
    }

    public final void invalidateVirtualView(int i, int i2) {
        ViewParent parent;
        if (i == Integer.MIN_VALUE || !this.e.isEnabled() || (parent = this.f.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i, 2048);
        h6.setContentChangeTypes(accessibilityEventCreateEvent, i2);
        parent.requestSendAccessibilityEvent(this.f, accessibilityEventCreateEvent);
    }
}
