package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.ggh;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.q7;
import defpackage.vfh;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public static final int q = 0;
    public static final int r = 1;
    public static final int s = 2;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final float w = 0.5f;
    public static final float x = 0.0f;
    public static final float y = 0.5f;
    public ggh f;
    public c g;
    public boolean h;
    public boolean i;
    public boolean k;
    public float j = 0.0f;
    public int l = 2;
    public float m = 0.5f;
    public float n = 0.0f;
    public float o = 0.5f;
    public final ggh.c p = new a();

    public class a extends ggh.c {
        public static final int d = -1;
        public int a;
        public int b = -1;

        public a() {
        }

        private boolean shouldDismiss(@kya View view, float f) {
            if (f == 0.0f) {
                return Math.abs(view.getLeft() - this.a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.m);
            }
            boolean z = vfh.getLayoutDirection(view) == 1;
            int i = SwipeDismissBehavior.this.l;
            if (i == 2) {
                return true;
            }
            if (i == 0) {
                if (z) {
                    if (f >= 0.0f) {
                        return false;
                    }
                } else if (f <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i != 1) {
                return false;
            }
            if (z) {
                if (f <= 0.0f) {
                    return false;
                }
            } else if (f >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // ggh.c
        public int clampViewPositionHorizontal(@kya View view, int i, int i2) {
            int width;
            int width2;
            int width3;
            boolean z = vfh.getLayoutDirection(view) == 1;
            int i3 = SwipeDismissBehavior.this.l;
            if (i3 == 0) {
                if (z) {
                    width = this.a - view.getWidth();
                    width2 = this.a;
                } else {
                    width = this.a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i3 != 1) {
                width = this.a - view.getWidth();
                width2 = view.getWidth() + this.a;
            } else if (z) {
                width = this.a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.a - view.getWidth();
                width2 = this.a;
            }
            return SwipeDismissBehavior.c(width, i, width2);
        }

        @Override // ggh.c
        public int clampViewPositionVertical(@kya View view, int i, int i2) {
            return view.getTop();
        }

        @Override // ggh.c
        public int getViewHorizontalDragRange(@kya View view) {
            return view.getWidth();
        }

        @Override // ggh.c
        public void onViewCaptured(@kya View view, int i) {
            this.b = i;
            this.a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.i = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.i = false;
            }
        }

        @Override // ggh.c
        public void onViewDragStateChanged(int i) {
            c cVar = SwipeDismissBehavior.this.g;
            if (cVar != null) {
                cVar.onDragStateChanged(i);
            }
        }

        @Override // ggh.c
        public void onViewPositionChanged(@kya View view, int i, int i2, int i3, int i4) {
            float width = view.getWidth() * SwipeDismissBehavior.this.n;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.o;
            float fAbs = Math.abs(i - this.a);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.b(0.0f, 1.0f - SwipeDismissBehavior.d(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001d  */
        @Override // ggh.c
        public void onViewReleased(@kya View view, float f, float f2) {
            int i;
            boolean z;
            c cVar;
            this.b = -1;
            int width = view.getWidth();
            if (shouldDismiss(view, f)) {
                if (f >= 0.0f) {
                    int left = view.getLeft();
                    int i2 = this.a;
                    if (left < i2) {
                        i = this.a - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.a - width;
                }
                z = true;
            } else {
                i = this.a;
                z = false;
            }
            if (SwipeDismissBehavior.this.f.settleCapturedViewAt(i, view.getTop())) {
                vfh.postOnAnimation(view, new d(view, z));
            } else {
                if (!z || (cVar = SwipeDismissBehavior.this.g) == null) {
                    return;
                }
                cVar.onDismiss(view);
            }
        }

        @Override // ggh.c
        public boolean tryCaptureView(View view, int i) {
            int i2 = this.b;
            return (i2 == -1 || i2 == i) && SwipeDismissBehavior.this.canSwipeDismissView(view);
        }
    }

    public class b implements q7 {
        public b() {
        }

        @Override // defpackage.q7
        public boolean perform(@kya View view, @l1b q7.a aVar) {
            if (!SwipeDismissBehavior.this.canSwipeDismissView(view)) {
                return false;
            }
            boolean z = vfh.getLayoutDirection(view) == 1;
            int i = SwipeDismissBehavior.this.l;
            vfh.offsetLeftAndRight(view, (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.g;
            if (cVar != null) {
                cVar.onDismiss(view);
            }
            return true;
        }
    }

    public interface c {
        void onDismiss(View view);

        void onDragStateChanged(int i);
    }

    public class d implements Runnable {
        public final View a;
        public final boolean b;

        public d(View view, boolean z) {
            this.a = view;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            ggh gghVar = SwipeDismissBehavior.this.f;
            if (gghVar != null && gghVar.continueSettling(true)) {
                vfh.postOnAnimation(this.a, this);
            } else {
                if (!this.b || (cVar = SwipeDismissBehavior.this.g) == null) {
                    return;
                }
                cVar.onDismiss(this.a);
            }
        }
    }

    public static float b(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    public static int c(int i, int i2, int i3) {
        return Math.min(Math.max(i, i2), i3);
    }

    public static float d(float f, float f2, float f3) {
        return (f3 - f) / (f2 - f);
    }

    private void ensureViewDragHelper(ViewGroup viewGroup) {
        if (this.f == null) {
            this.f = this.k ? ggh.create(viewGroup, this.j, this.p) : ggh.create(viewGroup, this.p);
        }
    }

    private void updateAccessibilityActions(View view) {
        vfh.removeAccessibilityAction(view, 1048576);
        if (canSwipeDismissView(view)) {
            vfh.replaceAccessibilityAction(view, i7.a.z, null, new b());
        }
    }

    public boolean canSwipeDismissView(@kya View view) {
        return true;
    }

    public int getDragState() {
        ggh gghVar = this.f;
        if (gghVar != null) {
            return gghVar.getViewDragState();
        }
        return 0;
    }

    @l1b
    @mkh
    public c getListener() {
        return this.g;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v2, @kya MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.h;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(v2, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.h = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.h = false;
        }
        if (!zIsPointInChildBounds) {
            return false;
        }
        ensureViewDragHelper(coordinatorLayout);
        return !this.i && this.f.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya V v2, int i) {
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, v2, i);
        if (vfh.getImportantForAccessibility(v2) == 0) {
            vfh.setImportantForAccessibility(v2, 1);
            updateAccessibilityActions(v2);
        }
        return zOnLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v2, MotionEvent motionEvent) {
        if (this.f == null) {
            return false;
        }
        if (this.i && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f.processTouchEvent(motionEvent);
        return true;
    }

    public void setDragDismissDistance(float f) {
        this.m = b(0.0f, f, 1.0f);
    }

    public void setEndAlphaSwipeDistance(float f) {
        this.o = b(0.0f, f, 1.0f);
    }

    public void setListener(@l1b c cVar) {
        this.g = cVar;
    }

    public void setSensitivity(float f) {
        this.j = f;
        this.k = true;
    }

    public void setStartAlphaSwipeDistance(float f) {
        this.n = b(0.0f, f, 1.0f);
    }

    public void setSwipeDirection(int i) {
        this.l = i;
    }
}
