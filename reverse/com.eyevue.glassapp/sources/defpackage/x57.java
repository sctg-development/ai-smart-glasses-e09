package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x57<V extends View> extends whh<V> {
    public static final int p = -1;

    @l1b
    public Runnable i;
    public OverScroller j;
    public boolean k;
    public int l;
    public int m;
    public int n;

    @l1b
    public VelocityTracker o;

    public class a implements Runnable {
        public final CoordinatorLayout a;
        public final V b;

        public a(CoordinatorLayout coordinatorLayout, V v) {
            this.a = coordinatorLayout;
            this.b = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.b == null || (overScroller = x57.this.j) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                x57.this.g(this.a, this.b);
                return;
            }
            x57 x57Var = x57.this;
            x57Var.i(this.a, this.b, x57Var.j.getCurrY());
            vfh.postOnAnimation(this.b, this);
        }
    }

    public x57() {
        this.l = -1;
        this.n = -1;
    }

    private void ensureVelocityTracker() {
        if (this.o == null) {
            this.o = VelocityTracker.obtain();
        }
    }

    public boolean b(V v) {
        return false;
    }

    public final boolean c(CoordinatorLayout coordinatorLayout, @kya V v, int i, int i2, float f) {
        Runnable runnable = this.i;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.i = null;
        }
        if (this.j == null) {
            this.j = new OverScroller(v.getContext());
        }
        this.j.fling(0, getTopAndBottomOffset(), 0, Math.round(f), 0, 0, i, i2);
        if (!this.j.computeScrollOffset()) {
            g(coordinatorLayout, v);
            return false;
        }
        a aVar = new a(coordinatorLayout, v);
        this.i = aVar;
        vfh.postOnAnimation(v, aVar);
        return true;
    }

    public int d(@kya V v) {
        return -v.getHeight();
    }

    public int e(@kya V v) {
        return v.getHeight();
    }

    public int f() {
        return getTopAndBottomOffset();
    }

    public void g(CoordinatorLayout coordinatorLayout, V v) {
    }

    public final int h(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return j(coordinatorLayout, v, f() - i, i2, i3);
    }

    public int i(CoordinatorLayout coordinatorLayout, V v, int i) {
        return j(coordinatorLayout, v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int j(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int iClamp;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i2 == 0 || topAndBottomOffset < i2 || topAndBottomOffset > i3 || topAndBottomOffset == (iClamp = hq9.clamp(i, i2, i3))) {
            return 0;
        }
        setTopAndBottomOffset(iClamp);
        return topAndBottomOffset - iClamp;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.n < 0) {
            this.n = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.k) {
            int i = this.l;
            if (i == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i)) == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y - this.m) > this.n) {
                this.m = y;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.l = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            boolean z = b(v) && coordinatorLayout.isPointInChildBounds(v, x, y2);
            this.k = z;
            if (z) {
                this.m = y2;
                this.l = motionEvent.getPointerId(0);
                ensureVelocityTracker();
                OverScroller overScroller = this.j;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.j.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.o;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        boolean z;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.o;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.o.computeCurrentVelocity(1000);
                c(coordinatorLayout, v, -e(v), 0, this.o.getYVelocity(this.l));
                z = true;
            }
            this.k = false;
            this.l = -1;
            velocityTracker = this.o;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.o = null;
            }
            velocityTracker2 = this.o;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.k) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.l);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int i = this.m - y;
            this.m = y;
            h(coordinatorLayout, v, i, d(v), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i2 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.l = motionEvent.getPointerId(i2);
                this.m = (int) (motionEvent.getY(i2) + 0.5f);
            }
        }
        z = false;
        velocityTracker2 = this.o;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.k || z;
        z = false;
        this.k = false;
        this.l = -1;
        velocityTracker = this.o;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.o = null;
        }
        velocityTracker2 = this.o;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.k) {
            return true;
        }
    }

    public x57(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = -1;
        this.n = -1;
    }
}
