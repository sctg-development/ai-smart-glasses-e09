package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.customview.view.AbsSavedState;
import defpackage.fpd;
import defpackage.g6;
import defpackage.ggh;
import defpackage.gx2;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.nrf;
import defpackage.py6;
import defpackage.q7;
import defpackage.ui4;
import defpackage.vfh;
import defpackage.vth;
import defpackage.xob;
import defpackage.yr7;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DrawerLayout extends ViewGroup implements xob {
    public static final String D1 = "DrawerLayout";
    public static final int F1 = 0;
    public static final int G1 = 1;
    public static final int H1 = 2;
    public static final int I1 = 0;
    public static final int J1 = 1;
    public static final int K1 = 2;
    public static final int L1 = 3;
    public static final int M1 = 64;
    public static final int N1 = -1728053248;
    public static final int O1 = 160;
    public static final int P1 = 400;
    public static final boolean Q1 = false;
    public static final boolean R1 = true;
    public static final float S1 = 1.0f;
    public static final boolean U1;
    public static final boolean V1;
    public static final String W1 = "androidx.drawerlayout.widget.DrawerLayout";
    public static boolean X1;
    public Rect A1;
    public Matrix B1;
    public final ggh C;
    public final q7 C1;
    public final h F;
    public final h H;
    public int L;
    public boolean M;
    public boolean N;
    public int Q;
    public final d a;
    public float b;
    public int c;
    public int d;
    public float e;
    public Paint f;
    public int g1;
    public int h1;
    public int i1;
    public boolean j1;

    @l1b
    public e k1;
    public List<e> l1;
    public final ggh m;
    public float m1;
    public float n1;
    public Drawable o1;
    public Drawable p1;
    public Drawable q1;
    public CharSequence r1;
    public CharSequence s1;
    public Object t1;
    public boolean u1;
    public Drawable v1;
    public Drawable w1;
    public Drawable x1;
    public Drawable y1;
    public final ArrayList<View> z1;
    public static final int[] E1 = {R.attr.colorPrimaryDark};
    public static final int[] T1 = {R.attr.layout_gravity};

    public class a implements q7 {
        public a() {
        }

        @Override // defpackage.q7
        public boolean perform(@kya View view, @l1b q7.a aVar) {
            if (!DrawerLayout.this.isDrawerOpen(view) || DrawerLayout.this.getDrawerLockMode(view) == 2) {
                return false;
            }
            DrawerLayout.this.closeDrawer(view);
            return true;
        }
    }

    public class b implements View.OnApplyWindowInsetsListener {
        public b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    public class c extends g6 {
        public final Rect a = new Rect();

        public c() {
        }

        private void addChildrenForAccessibility(i7 i7Var, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m(childAt)) {
                    i7Var.addChild(childAt);
                }
            }
        }

        private void copyNodeInfoNoChildren(i7 i7Var, i7 i7Var2) {
            Rect rect = this.a;
            i7Var2.getBoundsInScreen(rect);
            i7Var.setBoundsInScreen(rect);
            i7Var.setVisibleToUser(i7Var2.isVisibleToUser());
            i7Var.setPackageName(i7Var2.getPackageName());
            i7Var.setClassName(i7Var2.getClassName());
            i7Var.setContentDescription(i7Var2.getContentDescription());
            i7Var.setEnabled(i7Var2.isEnabled());
            i7Var.setFocused(i7Var2.isFocused());
            i7Var.setAccessibilityFocused(i7Var2.isAccessibilityFocused());
            i7Var.setSelected(i7Var2.isSelected());
            i7Var.addAction(i7Var2.getActions());
        }

        @Override // defpackage.g6
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewI = DrawerLayout.this.i();
            if (viewI == null) {
                return true;
            }
            CharSequence drawerTitle = DrawerLayout.this.getDrawerTitle(DrawerLayout.this.j(viewI));
            if (drawerTitle == null) {
                return true;
            }
            text.add(drawerTitle);
            return true;
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.W1);
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            if (DrawerLayout.U1) {
                super.onInitializeAccessibilityNodeInfo(view, i7Var);
            } else {
                i7 i7VarObtain = i7.obtain(i7Var);
                super.onInitializeAccessibilityNodeInfo(view, i7VarObtain);
                i7Var.setSource(view);
                Object parentForAccessibility = vfh.getParentForAccessibility(view);
                if (parentForAccessibility instanceof View) {
                    i7Var.setParent((View) parentForAccessibility);
                }
                copyNodeInfoNoChildren(i7Var, i7VarObtain);
                i7VarObtain.recycle();
                addChildrenForAccessibility(i7Var, (ViewGroup) view);
            }
            i7Var.setClassName(DrawerLayout.W1);
            i7Var.setFocusable(false);
            i7Var.setFocused(false);
            i7Var.removeAction(i7.a.f);
            i7Var.removeAction(i7.a.g);
        }

        @Override // defpackage.g6
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.U1 || DrawerLayout.m(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    public static final class d extends g6 {
        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            if (DrawerLayout.m(view)) {
                return;
            }
            i7Var.setParent(null);
        }
    }

    public interface e {
        void onDrawerClosed(@kya View view);

        void onDrawerOpened(@kya View view);

        void onDrawerSlide(@kya View view, float f);

        void onDrawerStateChanged(int i);
    }

    public static abstract class g implements e {
        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerClosed(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerOpened(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerSlide(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void onDrawerStateChanged(int i) {
        }
    }

    public class h extends ggh.c {
        public final int a;
        public ggh b;
        public final Runnable c = new a();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.a();
            }
        }

        public h(int i) {
            this.a = i;
        }

        private void closeOtherDrawer() {
            View viewG = DrawerLayout.this.g(this.a == 3 ? 5 : 3);
            if (viewG != null) {
                DrawerLayout.this.closeDrawer(viewG);
            }
        }

        public void a() {
            View viewG;
            int width;
            int edgeSize = this.b.getEdgeSize();
            boolean z = this.a == 3;
            if (z) {
                viewG = DrawerLayout.this.g(3);
                width = (viewG != null ? -viewG.getWidth() : 0) + edgeSize;
            } else {
                viewG = DrawerLayout.this.g(5);
                width = DrawerLayout.this.getWidth() - edgeSize;
            }
            if (viewG != null) {
                if (((!z || viewG.getLeft() >= width) && (z || viewG.getLeft() <= width)) || DrawerLayout.this.getDrawerLockMode(viewG) != 0) {
                    return;
                }
                f fVar = (f) viewG.getLayoutParams();
                this.b.smoothSlideViewTo(viewG, width, viewG.getTop());
                fVar.c = true;
                DrawerLayout.this.invalidate();
                closeOtherDrawer();
                DrawerLayout.this.a();
            }
        }

        @Override // ggh.c
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            if (DrawerLayout.this.b(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // ggh.c
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // ggh.c
        public int getViewHorizontalDragRange(View view) {
            if (DrawerLayout.this.o(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // ggh.c
        public void onEdgeDragStarted(int i, int i2) {
            View viewG = (i & 1) == 1 ? DrawerLayout.this.g(3) : DrawerLayout.this.g(5);
            if (viewG == null || DrawerLayout.this.getDrawerLockMode(viewG) != 0) {
                return;
            }
            this.b.captureChildView(viewG, i2);
        }

        @Override // ggh.c
        public boolean onEdgeLock(int i) {
            return false;
        }

        @Override // ggh.c
        public void onEdgeTouched(int i, int i2) {
            DrawerLayout.this.postDelayed(this.c, 160L);
        }

        @Override // ggh.c
        public void onViewCaptured(View view, int i) {
            ((f) view.getLayoutParams()).c = false;
            closeOtherDrawer();
        }

        @Override // ggh.c
        public void onViewDragStateChanged(int i) {
            DrawerLayout.this.r(i, this.b.getCapturedView());
        }

        @Override // ggh.c
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.b(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.q(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // ggh.c
        public void onViewReleased(View view, float f, float f2) {
            int i;
            float fK = DrawerLayout.this.k(view);
            int width = view.getWidth();
            if (DrawerLayout.this.b(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fK > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && fK > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.b.settleCapturedViewAt(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        public void removeCallbacks() {
            DrawerLayout.this.removeCallbacks(this.c);
        }

        public void setDragger(ggh gghVar) {
            this.b = gghVar;
        }

        @Override // ggh.c
        public boolean tryCaptureView(View view, int i) {
            return DrawerLayout.this.o(view) && DrawerLayout.this.b(view, this.a) && DrawerLayout.this.getDrawerLockMode(view) == 0;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        U1 = true;
        V1 = true;
        X1 = i >= 29;
    }

    public DrawerLayout(@kya Context context) {
        this(context, null);
    }

    private boolean dispatchTransformedGenericPointerEvent(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent transformedMotionEvent = getTransformedMotionEvent(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(transformedMotionEvent);
            transformedMotionEvent.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    private MotionEvent getTransformedMotionEvent(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.B1 == null) {
                this.B1 = new Matrix();
            }
            matrix.invert(this.B1);
            motionEventObtain.transform(this.B1);
        }
        return motionEventObtain;
    }

    private static boolean hasOpaqueBackground(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    private boolean hasPeekingDrawer() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((f) getChildAt(i).getLayoutParams()).c) {
                return true;
            }
        }
        return false;
    }

    private boolean hasVisibleDrawer() {
        return i() != null;
    }

    private boolean isInBoundsOfChild(float f2, float f3, View view) {
        if (this.A1 == null) {
            this.A1 = new Rect();
        }
        view.getHitRect(this.A1);
        return this.A1.contains((int) f2, (int) f3);
    }

    public static String l(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    public static boolean m(View view) {
        return (vfh.getImportantForAccessibility(view) == 4 || vfh.getImportantForAccessibility(view) == 2) ? false : true;
    }

    private void mirror(Drawable drawable, int i) {
        if (drawable == null || !mi4.isAutoMirrored(drawable)) {
            return;
        }
        mi4.setLayoutDirection(drawable, i);
    }

    private Drawable resolveLeftShadow() {
        int layoutDirection = vfh.getLayoutDirection(this);
        if (layoutDirection == 0) {
            Drawable drawable = this.v1;
            if (drawable != null) {
                mirror(drawable, layoutDirection);
                return this.v1;
            }
        } else {
            Drawable drawable2 = this.w1;
            if (drawable2 != null) {
                mirror(drawable2, layoutDirection);
                return this.w1;
            }
        }
        return this.x1;
    }

    private Drawable resolveRightShadow() {
        int layoutDirection = vfh.getLayoutDirection(this);
        if (layoutDirection == 0) {
            Drawable drawable = this.w1;
            if (drawable != null) {
                mirror(drawable, layoutDirection);
                return this.w1;
            }
        } else {
            Drawable drawable2 = this.v1;
            if (drawable2 != null) {
                mirror(drawable2, layoutDirection);
                return this.v1;
            }
        }
        return this.y1;
    }

    private void resolveShadowDrawables() {
        if (V1) {
            return;
        }
        this.p1 = resolveLeftShadow();
        this.q1 = resolveRightShadow();
    }

    private void updateChildAccessibilityAction(View view) {
        i7.a aVar = i7.a.z;
        vfh.removeAccessibilityAction(view, aVar.getId());
        if (!isDrawerOpen(view) || getDrawerLockMode(view) == 2) {
            return;
        }
        vfh.replaceAccessibilityAction(view, aVar, null, this.C1);
    }

    private void updateChildrenImportantForAccessibility(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || o(childAt)) && !(z && childAt == view)) {
                vfh.setImportantForAccessibility(childAt, 4);
            } else {
                vfh.setImportantForAccessibility(childAt, 1);
            }
        }
    }

    public void a() {
        if (this.j1) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.j1 = true;
    }

    public void addDrawerListener(@kya e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.l1 == null) {
            this.l1 = new ArrayList();
        }
        this.l1.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (!o(childAt)) {
                this.z1.add(childAt);
            } else if (isDrawerOpen(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
        }
        if (!z) {
            int size = this.z1.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.z1.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.z1.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (h() != null || o(view)) {
            vfh.setImportantForAccessibility(view, 4);
        } else {
            vfh.setImportantForAccessibility(view, 1);
        }
        if (U1) {
            return;
        }
        vfh.setAccessibilityDelegate(view, this.a);
    }

    public boolean b(View view, int i) {
        return (j(view) & i) == i;
    }

    public void c(boolean z) {
        int childCount = getChildCount();
        boolean zSmoothSlideViewTo = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            f fVar = (f) childAt.getLayoutParams();
            if (o(childAt) && (!z || fVar.c)) {
                zSmoothSlideViewTo |= b(childAt, 3) ? this.m.smoothSlideViewTo(childAt, -childAt.getWidth(), childAt.getTop()) : this.C.smoothSlideViewTo(childAt, getWidth(), childAt.getTop());
                fVar.c = false;
            }
        }
        this.F.removeCallbacks();
        this.H.removeCallbacks();
        if (zSmoothSlideViewTo) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // defpackage.xob
    public void close() {
        closeDrawer(8388611);
    }

    public void closeDrawer(@kya View view) {
        closeDrawer(view, true);
    }

    public void closeDrawers() {
        c(false);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((f) getChildAt(i).getLayoutParams()).b);
        }
        this.e = fMax;
        boolean zContinueSettling = this.m.continueSettling(true);
        boolean zContinueSettling2 = this.C.continueSettling(true);
        if (zContinueSettling || zContinueSettling2) {
            vfh.postInvalidateOnAnimation(this);
        }
    }

    public void d(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.d & 1) == 1) {
            fVar.d = 0;
            List<e> list = this.l1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.l1.get(size).onDrawerClosed(view);
                }
            }
            updateChildrenImportantForAccessibility(view, false);
            updateChildAccessibilityAction(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (isInBoundsOfChild(x, y, childAt) && !n(childAt) && dispatchTransformedGenericPointerEvent(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        int height = getHeight();
        boolean zN = n(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i = 0;
        if (zN) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && hasOpaqueBackground(childAt) && o(childAt) && childAt.getHeight() >= height) {
                    if (b(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f2 = this.e;
        if (f2 > 0.0f && zN) {
            int i4 = this.d;
            this.f.setColor((i4 & 16777215) | (((int) ((((-16777216) & i4) >>> 24) * f2)) << 24));
            canvas.drawRect(i, 0.0f, width, getHeight(), this.f);
        } else if (this.p1 != null && b(view, 3)) {
            int intrinsicWidth = this.p1.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.m.getEdgeSize(), 1.0f));
            this.p1.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.p1.setAlpha((int) (fMax * 255.0f));
            this.p1.draw(canvas);
        } else if (this.q1 != null && b(view, 5)) {
            int intrinsicWidth2 = this.q1.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.C.getEdgeSize(), 1.0f));
            this.q1.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.q1.setAlpha((int) (fMax2 * 255.0f));
            this.q1.draw(canvas);
        }
        return zDrawChild;
    }

    public void e(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.d & 1) == 0) {
            fVar.d = 1;
            List<e> list = this.l1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.l1.get(size).onDrawerOpened(view);
                }
            }
            updateChildrenImportantForAccessibility(view, true);
            updateChildAccessibilityAction(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void f(View view, float f2) {
        List<e> list = this.l1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.l1.get(size).onDrawerSlide(view, f2);
            }
        }
    }

    public View g(int i) {
        int absoluteGravity = py6.getAbsoluteGravity(i, vfh.getLayoutDirection(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((j(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (V1) {
            return this.b;
        }
        return 0.0f;
    }

    public int getDrawerLockMode(int i) {
        int layoutDirection = vfh.getLayoutDirection(this);
        if (i == 3) {
            int i2 = this.Q;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.h1 : this.i1;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.g1;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.i1 : this.h1;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.h1;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.Q : this.g1;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.i1;
        if (i8 != 3) {
            return i8;
        }
        int i9 = layoutDirection == 0 ? this.g1 : this.Q;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    @l1b
    public CharSequence getDrawerTitle(int i) {
        int absoluteGravity = py6.getAbsoluteGravity(i, vfh.getLayoutDirection(this));
        if (absoluteGravity == 3) {
            return this.r1;
        }
        if (absoluteGravity == 5) {
            return this.s1;
        }
        return null;
    }

    @l1b
    public Drawable getStatusBarBackgroundDrawable() {
        return this.o1;
    }

    public View h() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((f) childAt.getLayoutParams()).d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    public View i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (o(childAt) && isDrawerVisible(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    public boolean isDrawerOpen(@kya View view) {
        if (o(view)) {
            return (((f) view.getLayoutParams()).d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean isDrawerVisible(@kya View view) {
        if (o(view)) {
            return ((f) view.getLayoutParams()).b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // defpackage.xob
    public boolean isOpen() {
        return isDrawerOpen(8388611);
    }

    public int j(View view) {
        return py6.getAbsoluteGravity(((f) view.getLayoutParams()).a, vfh.getLayoutDirection(this));
    }

    public float k(View view) {
        return ((f) view.getLayoutParams()).b;
    }

    public boolean n(View view) {
        return ((f) view.getLayoutParams()).a == 0;
    }

    public boolean o(View view) {
        int absoluteGravity = py6.getAbsoluteGravity(((f) view.getLayoutParams()).a, vfh.getLayoutDirection(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.N = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.u1 || this.o1 == null) {
            return;
        }
        Object obj = this.t1;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.o1.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.o1.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewFindTopChildUnder;
        int actionMasked = motionEvent.getActionMasked();
        boolean zShouldInterceptTouchEvent = this.m.shouldInterceptTouchEvent(motionEvent) | this.C.shouldInterceptTouchEvent(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                c(true);
                this.j1 = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    c(true);
                    this.j1 = false;
                }
            } else if (this.m.checkTouchSlop(3)) {
                this.F.removeCallbacks();
                this.H.removeCallbacks();
            }
            z = false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.m1 = x;
            this.n1 = y;
            z = this.e > 0.0f && (viewFindTopChildUnder = this.m.findTopChildUnder((int) x, (int) y)) != null && n(viewFindTopChildUnder);
            this.j1 = false;
        }
        return zShouldInterceptTouchEvent || z || hasPeekingDrawer() || this.j1;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !hasVisibleDrawer()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View viewI = i();
        if (viewI != null && getDrawerLockMode(viewI) == 0) {
            closeDrawers();
        }
        return viewI != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f2;
        int i5;
        boolean z2 = true;
        this.M = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (n(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i8, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b(childAt, 3)) {
                        float f3 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (fVar.b * f3));
                        f2 = (measuredWidth + i5) / f3;
                    } else {
                        float f4 = measuredWidth;
                        int i9 = i6 - ((int) (fVar.b * f4));
                        f2 = (i6 - i9) / f4;
                        i5 = i9;
                    }
                    boolean z3 = f2 != fVar.b ? z2 : false;
                    int i10 = fVar.a & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i14 > i11 - i15) {
                                i12 = (i11 - i15) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z3) {
                        q(childAt, f2);
                    }
                    int i18 = fVar.b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (X1 && (rootWindowInsets = getRootWindowInsets()) != null) {
            yr7 systemGestureInsets = vth.toWindowInsetsCompat(rootWindowInsets).getSystemGestureInsets();
            ggh gghVar = this.m;
            gghVar.setEdgeSize(Math.max(gghVar.getDefaultEdgeSize(), systemGestureInsets.a));
            ggh gghVar2 = this.C;
            gghVar2.setEdgeSize(Math.max(gghVar2.getDefaultEdgeSize(), systemGestureInsets.c));
        }
        this.M = false;
        this.N = false;
    }

    @Override // android.view.View
    @nrf({"WrongConstant"})
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z = this.t1 != null && vfh.getFitsSystemWindows(this);
        int layoutDirection = vfh.getLayoutDirection(this);
        int childCount = getChildCount();
        boolean z2 = false;
        boolean z3 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z) {
                    int absoluteGravity = py6.getAbsoluteGravity(fVar.a, layoutDirection);
                    if (vfh.getFitsSystemWindows(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.t1;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.t1;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (n(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!o(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i3 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (V1) {
                        float elevation = vfh.getElevation(childAt);
                        float f2 = this.b;
                        if (elevation != f2) {
                            vfh.setElevation(childAt, f2);
                        }
                    }
                    int iJ = j(childAt) & 7;
                    boolean z4 = iJ == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + l(iJ) + " but this " + D1 + " already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i, this.c + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        View viewG;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i = savedState.a;
        if (i != 0 && (viewG = g(i)) != null) {
            openDrawer(viewG);
        }
        int i2 = savedState.b;
        if (i2 != 3) {
            setDrawerLockMode(i2, 3);
        }
        int i3 = savedState.c;
        if (i3 != 3) {
            setDrawerLockMode(i3, 5);
        }
        int i4 = savedState.d;
        if (i4 != 3) {
            setDrawerLockMode(i4, 8388611);
        }
        int i5 = savedState.e;
        if (i5 != 3) {
            setDrawerLockMode(i5, py6.c);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        resolveShadowDrawables();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            f fVar = (f) getChildAt(i).getLayoutParams();
            int i2 = fVar.d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                savedState.a = fVar.a;
                break;
            }
        }
        savedState.b = this.Q;
        savedState.c = this.g1;
        savedState.d = this.h1;
        savedState.e = this.i1;
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewH;
        this.m.processTouchEvent(motionEvent);
        this.C.processTouchEvent(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.m1 = x;
            this.n1 = y;
            this.j1 = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            View viewFindTopChildUnder = this.m.findTopChildUnder((int) x2, (int) y2);
            if (viewFindTopChildUnder != null && n(viewFindTopChildUnder)) {
                float f2 = x2 - this.m1;
                float f3 = y2 - this.n1;
                int touchSlop = this.m.getTouchSlop();
                z = (f2 * f2) + (f3 * f3) >= ((float) (touchSlop * touchSlop)) || (viewH = h()) == null || getDrawerLockMode(viewH) == 2;
            }
            c(z);
        } else if (action == 3) {
            c(true);
            this.j1 = false;
        }
        return true;
    }

    @Override // defpackage.xob
    public void open() {
        openDrawer(8388611);
    }

    public void openDrawer(@kya View view) {
        openDrawer(view, true);
    }

    public void p(View view, float f2) {
        float fK = k(view);
        float width = view.getWidth();
        int i = ((int) (width * f2)) - ((int) (fK * width));
        if (!b(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        q(view, f2);
    }

    public void q(View view, float f2) {
        f fVar = (f) view.getLayoutParams();
        if (f2 == fVar.b) {
            return;
        }
        fVar.b = f2;
        f(view, f2);
    }

    public void r(int i, View view) {
        int i2;
        int viewDragState = this.m.getViewDragState();
        int viewDragState2 = this.C.getViewDragState();
        if (viewDragState == 1 || viewDragState2 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (viewDragState != 2 && viewDragState2 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f2 = ((f) view.getLayoutParams()).b;
            if (f2 == 0.0f) {
                d(view);
            } else if (f2 == 1.0f) {
                e(view);
            }
        }
        if (i2 != this.L) {
            this.L = i2;
            List<e> list = this.l1;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.l1.get(size).onDrawerStateChanged(i2);
                }
            }
        }
    }

    public void removeDrawerListener(@kya e eVar) {
        List<e> list;
        if (eVar == null || (list = this.l1) == null) {
            return;
        }
        list.remove(eVar);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.M) {
            return;
        }
        super.requestLayout();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setChildInsets(Object obj, boolean z) {
        this.t1 = obj;
        this.u1 = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f2) {
        this.b = f2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (o(childAt)) {
                vfh.setElevation(childAt, this.b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.k1;
        if (eVar2 != null) {
            removeDrawerListener(eVar2);
        }
        if (eVar != null) {
            addDrawerListener(eVar);
        }
        this.k1 = eVar;
    }

    public void setDrawerLockMode(int i) {
        setDrawerLockMode(i, 3);
        setDrawerLockMode(i, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i) {
        if (V1) {
            return;
        }
        if ((i & 8388611) == 8388611) {
            this.v1 = drawable;
        } else if ((i & py6.c) == 8388613) {
            this.w1 = drawable;
        } else if ((i & 3) == 3) {
            this.x1 = drawable;
        } else if ((i & 5) != 5) {
            return;
        } else {
            this.y1 = drawable;
        }
        resolveShadowDrawables();
        invalidate();
    }

    public void setDrawerTitle(int i, @l1b CharSequence charSequence) {
        int absoluteGravity = py6.getAbsoluteGravity(i, vfh.getLayoutDirection(this));
        if (absoluteGravity == 3) {
            this.r1 = charSequence;
        } else if (absoluteGravity == 5) {
            this.s1 = charSequence;
        }
    }

    public void setScrimColor(@m92 int i) {
        this.d = i;
        invalidate();
    }

    public void setStatusBarBackground(@l1b Drawable drawable) {
        this.o1 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@m92 int i) {
        this.o1 = new ColorDrawable(i);
        invalidate();
    }

    public DrawerLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, androidx.drawerlayout.R.attr.drawerLayoutStyle);
    }

    public void closeDrawer(@kya View view, boolean z) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.N) {
            fVar.b = 0.0f;
            fVar.d = 0;
        } else if (z) {
            fVar.d |= 4;
            if (b(view, 3)) {
                this.m.smoothSlideViewTo(view, -view.getWidth(), view.getTop());
            } else {
                this.C.smoothSlideViewTo(view, getWidth(), view.getTop());
            }
        } else {
            p(view, 0.0f);
            r(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public void openDrawer(@kya View view, boolean z) {
        if (!o(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.N) {
            fVar.b = 1.0f;
            fVar.d = 1;
            updateChildrenImportantForAccessibility(view, true);
            updateChildAccessibilityAction(view);
        } else if (z) {
            fVar.d |= 2;
            if (b(view, 3)) {
                this.m.smoothSlideViewTo(view, 0, view.getTop());
            } else {
                this.C.smoothSlideViewTo(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            p(view, 1.0f);
            r(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public DrawerLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new d();
        this.d = N1;
        this.f = new Paint();
        this.N = true;
        this.Q = 3;
        this.g1 = 3;
        this.h1 = 3;
        this.i1 = 3;
        this.v1 = null;
        this.w1 = null;
        this.x1 = null;
        this.y1 = null;
        this.C1 = new a();
        setDescendantFocusability(262144);
        float f2 = getResources().getDisplayMetrics().density;
        this.c = (int) ((64.0f * f2) + 0.5f);
        float f3 = f2 * 400.0f;
        h hVar = new h(3);
        this.F = hVar;
        h hVar2 = new h(5);
        this.H = hVar2;
        ggh gghVarCreate = ggh.create(this, 1.0f, hVar);
        this.m = gghVarCreate;
        gghVarCreate.setEdgeTrackingEnabled(1);
        gghVarCreate.setMinVelocity(f3);
        hVar.setDragger(gghVarCreate);
        ggh gghVarCreate2 = ggh.create(this, 1.0f, hVar2);
        this.C = gghVarCreate2;
        gghVarCreate2.setEdgeTrackingEnabled(2);
        gghVarCreate2.setMinVelocity(f3);
        hVar2.setDragger(gghVarCreate2);
        setFocusableInTouchMode(true);
        vfh.setImportantForAccessibility(this, 1);
        vfh.setAccessibilityDelegate(this, new c());
        setMotionEventSplittingEnabled(false);
        if (vfh.getFitsSystemWindows(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(E1);
            try {
                this.o1 = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.drawerlayout.R.styleable.DrawerLayout, i, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(androidx.drawerlayout.R.styleable.DrawerLayout_elevation)) {
                this.b = typedArrayObtainStyledAttributes2.getDimension(androidx.drawerlayout.R.styleable.DrawerLayout_elevation, 0.0f);
            } else {
                this.b = getResources().getDimension(androidx.drawerlayout.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.z1 = new ArrayList<>();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setDrawerLockMode(int i, int i2) {
        View viewG;
        int absoluteGravity = py6.getAbsoluteGravity(i2, vfh.getLayoutDirection(this));
        if (i2 == 3) {
            this.Q = i;
        } else if (i2 == 5) {
            this.g1 = i;
        } else if (i2 == 8388611) {
            this.h1 = i;
        } else if (i2 == 8388613) {
            this.i1 = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.m : this.C).cancel();
        }
        if (i != 1) {
            if (i == 2 && (viewG = g(absoluteGravity)) != null) {
                openDrawer(viewG);
                return;
            }
            return;
        }
        View viewG2 = g(absoluteGravity);
        if (viewG2 != null) {
            closeDrawer(viewG2);
        }
    }

    public void setStatusBarBackground(int i) {
        this.o1 = i != 0 ? gx2.getDrawable(getContext(), i) : null;
        invalidate();
    }

    public boolean isDrawerVisible(int i) {
        View viewG = g(i);
        if (viewG != null) {
            return isDrawerVisible(viewG);
        }
        return false;
    }

    public static class f extends ViewGroup.MarginLayoutParams {
        public static final int e = 1;
        public static final int f = 2;
        public static final int g = 4;
        public int a;
        public float b;
        public boolean c;
        public int d;

        public f(@kya Context context, @l1b AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.T1);
            this.a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i, int i2) {
            super(i, i2);
            this.a = 0;
        }

        public f(int i, int i2, int i3) {
            this(i, i2);
            this.a = i3;
        }

        public f(@kya f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.a = 0;
            this.a = fVar.a;
        }

        public f(@kya ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0;
        }

        public f(@kya ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0;
        }
    }

    public boolean isDrawerOpen(int i) {
        View viewG = g(i);
        if (viewG != null) {
            return isDrawerOpen(viewG);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@kya Parcel parcel, @l1b ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = 0;
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
        }

        public SavedState(@kya Parcelable parcelable) {
            super(parcelable);
            this.a = 0;
        }
    }

    public void setDrawerShadow(@ui4 int i, int i2) {
        setDrawerShadow(gx2.getDrawable(getContext(), i), i2);
    }

    public int getDrawerLockMode(@kya View view) {
        if (o(view)) {
            return getDrawerLockMode(((f) view.getLayoutParams()).a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void setDrawerLockMode(int i, @kya View view) {
        if (o(view)) {
            setDrawerLockMode(i, ((f) view.getLayoutParams()).a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    public void closeDrawer(int i) {
        closeDrawer(i, true);
    }

    public void closeDrawer(int i, boolean z) {
        View viewG = g(i);
        if (viewG != null) {
            closeDrawer(viewG, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + l(i));
    }

    public void openDrawer(int i) {
        openDrawer(i, true);
    }

    public void openDrawer(int i, boolean z) {
        View viewG = g(i);
        if (viewG != null) {
            openDrawer(viewG, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + l(i));
    }
}
