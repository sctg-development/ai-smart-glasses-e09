package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import defpackage.ay1;
import defpackage.ba2;
import defpackage.cua;
import defpackage.dua;
import defpackage.ex8;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mkh;
import defpackage.rx1;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.yta;
import defpackage.zta;

/* JADX INFO: loaded from: classes3.dex */
public class SwipeRefreshLayout extends ViewGroup implements cua, yta {
    public static final int G1 = 0;
    public static final int H1 = 1;
    public static final int I1 = -1;

    @mkh
    public static final int J1 = 40;

    @mkh
    public static final int K1 = 56;
    public static final String L1 = "SwipeRefreshLayout";
    public static final int M1 = 255;
    public static final int N1 = 76;
    public static final float O1 = 2.0f;
    public static final int P1 = -1;
    public static final float Q1 = 0.5f;
    public static final float R1 = 0.8f;
    public static final int S1 = 150;
    public static final int T1 = 300;
    public static final int U1 = 200;
    public static final int V1 = 200;
    public static final int W1 = -328966;
    public static final int X1 = 64;
    public static final int[] Y1 = {R.attr.enabled};
    public int A1;
    public boolean B1;
    public final zta C;
    public i C1;
    public Animation.AnimationListener D1;
    public final Animation E1;
    public final int[] F;
    public final Animation F1;
    public final int[] H;
    public boolean L;
    public int M;
    public int N;
    public float Q;
    public View a;
    public j b;
    public boolean c;
    public int d;
    public float e;
    public float f;
    public float g1;
    public boolean h1;
    public int i1;
    public boolean j1;
    public boolean k1;
    public final DecelerateInterpolator l1;
    public final dua m;
    public rx1 m1;
    public int n1;
    public int o1;
    public float p1;
    public int q1;
    public int r1;
    public int s1;
    public ay1 t1;
    public Animation u1;
    public Animation v1;
    public Animation w1;
    public Animation x1;
    public Animation y1;
    public boolean z1;

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.c) {
                swipeRefreshLayout.b();
                return;
            }
            swipeRefreshLayout.t1.setAlpha(255);
            SwipeRefreshLayout.this.t1.start();
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            if (swipeRefreshLayout2.z1 && (jVar = swipeRefreshLayout2.b) != null) {
                jVar.onRefresh();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
            swipeRefreshLayout3.N = swipeRefreshLayout3.m1.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class b extends Animation {
        public b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f);
        }
    }

    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
        }
    }

    public class d extends Animation {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        public d(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            ay1 ay1Var = SwipeRefreshLayout.this.t1;
            int i = this.a;
            ay1Var.setAlpha((int) (i + ((this.b - i) * f)));
        }
    }

    public class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.j1) {
                return;
            }
            swipeRefreshLayout.c(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public class f extends Animation {
        public f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            int iAbs = !swipeRefreshLayout.B1 ? swipeRefreshLayout.r1 - Math.abs(swipeRefreshLayout.q1) : swipeRefreshLayout.r1;
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i = swipeRefreshLayout2.o1;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i + ((int) ((iAbs - i) * f))) - swipeRefreshLayout2.m1.getTop());
            SwipeRefreshLayout.this.t1.setArrowScale(1.0f - f);
        }
    }

    public class g extends Animation {
        public g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout.this.a(f);
        }
    }

    public class h extends Animation {
        public h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f2 = swipeRefreshLayout.p1;
            swipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
            SwipeRefreshLayout.this.a(f);
        }
    }

    public interface i {
        boolean canChildScrollUp(@kya SwipeRefreshLayout swipeRefreshLayout, @l1b View view);
    }

    public interface j {
        void onRefresh();
    }

    public SwipeRefreshLayout(@kya Context context) {
        this(context, null);
    }

    private void animateOffsetToCorrectPosition(int i2, Animation.AnimationListener animationListener) {
        this.o1 = i2;
        this.E1.reset();
        this.E1.setDuration(200L);
        this.E1.setInterpolator(this.l1);
        if (animationListener != null) {
            this.m1.setAnimationListener(animationListener);
        }
        this.m1.clearAnimation();
        this.m1.startAnimation(this.E1);
    }

    private void animateOffsetToStartPosition(int i2, Animation.AnimationListener animationListener) {
        if (this.j1) {
            startScaleDownReturnToStartAnimation(i2, animationListener);
            return;
        }
        this.o1 = i2;
        this.F1.reset();
        this.F1.setDuration(200L);
        this.F1.setInterpolator(this.l1);
        if (animationListener != null) {
            this.m1.setAnimationListener(animationListener);
        }
        this.m1.clearAnimation();
        this.m1.startAnimation(this.F1);
    }

    private void createProgressView() {
        this.m1 = new rx1(getContext(), -328966);
        ay1 ay1Var = new ay1(getContext());
        this.t1 = ay1Var;
        ay1Var.setStyle(1);
        this.m1.setImageDrawable(this.t1);
        this.m1.setVisibility(8);
        addView(this.m1);
    }

    private void ensureTarget() {
        if (this.a == null) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (!childAt.equals(this.m1)) {
                    this.a = childAt;
                    return;
                }
            }
        }
    }

    private void finishSpinner(float f2) {
        if (f2 > this.e) {
            setRefreshing(true, true);
            return;
        }
        this.c = false;
        this.t1.setStartEndTrim(0.0f, 0.0f);
        animateOffsetToStartPosition(this.N, !this.j1 ? new e() : null);
        this.t1.setArrowEnabled(false);
    }

    private boolean isAnimationRunning(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void moveSpinner(float f2) {
        this.t1.setArrowEnabled(true);
        float fMin = Math.min(1.0f, Math.abs(f2 / this.e));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f2) - this.e;
        int i2 = this.s1;
        if (i2 <= 0) {
            i2 = this.B1 ? this.r1 - this.q1 : this.r1;
        }
        float f3 = i2;
        double dMax = Math.max(0.0f, Math.min(fAbs, f3 * 2.0f) / f3) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i3 = this.q1 + ((int) ((f3 * fMin) + (f3 * fPow * 2.0f)));
        if (this.m1.getVisibility() != 0) {
            this.m1.setVisibility(0);
        }
        if (!this.j1) {
            this.m1.setScaleX(1.0f);
            this.m1.setScaleY(1.0f);
        }
        if (this.j1) {
            setAnimationProgress(Math.min(1.0f, f2 / this.e));
        }
        if (f2 < this.e) {
            if (this.t1.getAlpha() > 76 && !isAnimationRunning(this.w1)) {
                startProgressAlphaStartAnimation();
            }
        } else if (this.t1.getAlpha() < 255 && !isAnimationRunning(this.x1)) {
            startProgressAlphaMaxAnimation();
        }
        this.t1.setStartEndTrim(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.t1.setArrowScale(Math.min(1.0f, fMax));
        this.t1.setProgressRotation((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i3 - this.N);
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.i1) {
            this.i1 = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void setColorViewAlpha(int i2) {
        this.m1.getBackground().setAlpha(i2);
        this.t1.setAlpha(i2);
    }

    private Animation startAlphaAnimation(int i2, int i3) {
        d dVar = new d(i2, i3);
        dVar.setDuration(300L);
        this.m1.setAnimationListener(null);
        this.m1.clearAnimation();
        this.m1.startAnimation(dVar);
        return dVar;
    }

    private void startDragging(float f2) {
        float f3 = this.g1;
        float f4 = f2 - f3;
        int i2 = this.d;
        if (f4 <= i2 || this.h1) {
            return;
        }
        this.Q = f3 + i2;
        this.h1 = true;
        this.t1.setAlpha(76);
    }

    private void startProgressAlphaMaxAnimation() {
        this.x1 = startAlphaAnimation(this.t1.getAlpha(), 255);
    }

    private void startProgressAlphaStartAnimation() {
        this.w1 = startAlphaAnimation(this.t1.getAlpha(), 76);
    }

    private void startScaleDownReturnToStartAnimation(int i2, Animation.AnimationListener animationListener) {
        this.o1 = i2;
        this.p1 = this.m1.getScaleX();
        h hVar = new h();
        this.y1 = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.m1.setAnimationListener(animationListener);
        }
        this.m1.clearAnimation();
        this.m1.startAnimation(this.y1);
    }

    private void startScaleUpAnimation(Animation.AnimationListener animationListener) {
        this.m1.setVisibility(0);
        this.t1.setAlpha(255);
        b bVar = new b();
        this.u1 = bVar;
        bVar.setDuration(this.M);
        if (animationListener != null) {
            this.m1.setAnimationListener(animationListener);
        }
        this.m1.clearAnimation();
        this.m1.startAnimation(this.u1);
    }

    public void a(float f2) {
        int i2 = this.o1;
        setTargetOffsetTopAndBottom((i2 + ((int) ((this.q1 - i2) * f2))) - this.m1.getTop());
    }

    public void b() {
        this.m1.clearAnimation();
        this.t1.stop();
        this.m1.setVisibility(8);
        setColorViewAlpha(255);
        if (this.j1) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.q1 - this.N);
        }
        this.N = this.m1.getTop();
    }

    public void c(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.v1 = cVar;
        cVar.setDuration(150L);
        this.m1.setAnimationListener(animationListener);
        this.m1.clearAnimation();
        this.m1.startAnimation(this.v1);
    }

    public boolean canChildScrollUp() {
        i iVar = this.C1;
        if (iVar != null) {
            return iVar.canChildScrollUp(this, this.a);
        }
        View view = this.a;
        return view instanceof ListView ? ex8.canScrollList((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View, defpackage.yta
    public boolean dispatchNestedFling(float f2, float f3, boolean z) {
        return this.C.dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.View, defpackage.yta
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return this.C.dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.View, defpackage.yta
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.C.dispatchNestedPreScroll(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View, defpackage.yta
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.C.dispatchNestedScroll(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i2, int i3) {
        int i4 = this.n1;
        if (i4 < 0) {
            return i3;
        }
        if (i3 == i2 - 1) {
            return i4;
        }
        return i3 >= i4 ? i3 + 1 : i3;
    }

    @Override // android.view.ViewGroup, defpackage.cua
    public int getNestedScrollAxes() {
        return this.m.getNestedScrollAxes();
    }

    public int getProgressCircleDiameter() {
        return this.A1;
    }

    public int getProgressViewEndOffset() {
        return this.r1;
    }

    public int getProgressViewStartOffset() {
        return this.q1;
    }

    @Override // android.view.View, defpackage.yta
    public boolean hasNestedScrollingParent() {
        return this.C.hasNestedScrollingParent();
    }

    @Override // android.view.View, defpackage.yta
    public boolean isNestedScrollingEnabled() {
        return this.C.isNestedScrollingEnabled();
    }

    public boolean isRefreshing() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ensureTarget();
        int actionMasked = motionEvent.getActionMasked();
        if (this.k1 && actionMasked == 0) {
            this.k1 = false;
        }
        if (!isEnabled() || this.k1 || canChildScrollUp() || this.c || this.L) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.q1 - this.m1.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.i1 = pointerId;
            this.h1 = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.g1 = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.h1 = false;
            this.i1 = -1;
        } else if (actionMasked == 2) {
            int i2 = this.i1;
            if (i2 == -1) {
                Log.e(L1, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i2);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            startDragging(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.h1 = false;
            this.i1 = -1;
        } else if (actionMasked == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        return this.h1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.a == null) {
            ensureTarget();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.m1.getMeasuredWidth();
        int measuredHeight2 = this.m1.getMeasuredHeight();
        int i6 = measuredWidth / 2;
        int i7 = measuredWidth2 / 2;
        int i8 = this.N;
        this.m1.layout(i6 - i7, i8, i6 + i7, measuredHeight2 + i8);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.a == null) {
            ensureTarget();
        }
        View view = this.a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.m1.measure(View.MeasureSpec.makeMeasureSpec(this.A1, 1073741824), View.MeasureSpec.makeMeasureSpec(this.A1, 1073741824));
        this.n1 = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.m1) {
                this.n1 = i4;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        if (i3 > 0) {
            float f2 = this.f;
            if (f2 > 0.0f) {
                float f3 = i3;
                if (f3 > f2) {
                    iArr[1] = i3 - ((int) f2);
                    this.f = 0.0f;
                } else {
                    this.f = f2 - f3;
                    iArr[1] = i3;
                }
                moveSpinner(this.f);
            }
        }
        if (this.B1 && i3 > 0 && this.f == 0.0f && Math.abs(i3 - iArr[1]) > 0) {
            this.m1.setVisibility(8);
        }
        int[] iArr2 = this.F;
        if (dispatchNestedPreScroll(i2 - iArr[0], i3 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        dispatchNestedScroll(i2, i3, i4, i5, this.H);
        int i6 = i5 + this.H[1];
        if (i6 >= 0 || canChildScrollUp()) {
            return;
        }
        float fAbs = this.f + Math.abs(i6);
        this.f = fAbs;
        moveSpinner(fAbs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScrollAccepted(View view, View view2, int i2) {
        this.m.onNestedScrollAccepted(view, view2, i2);
        startNestedScroll(i2 & 2);
        this.f = 0.0f;
        this.L = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return (!isEnabled() || this.k1 || this.c || (i2 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onStopNestedScroll(View view) {
        this.m.onStopNestedScroll(view);
        this.L = false;
        float f2 = this.f;
        if (f2 > 0.0f) {
            finishSpinner(f2);
            this.f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.k1 && actionMasked == 0) {
            this.k1 = false;
        }
        if (!isEnabled() || this.k1 || canChildScrollUp() || this.c || this.L) {
            return false;
        }
        if (actionMasked == 0) {
            this.i1 = motionEvent.getPointerId(0);
            this.h1 = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.i1);
                if (iFindPointerIndex < 0) {
                    Log.e(L1, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.h1) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.Q) * 0.5f;
                    this.h1 = false;
                    finishSpinner(y);
                }
                this.i1 = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.i1);
                if (iFindPointerIndex2 < 0) {
                    Log.e(L1, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                startDragging(y2);
                if (this.h1) {
                    float f2 = (y2 - this.Q) * 0.5f;
                    if (f2 <= 0.0f) {
                        return false;
                    }
                    moveSpinner(f2);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(L1, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.i1 = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    onSecondaryPointerUp(motionEvent);
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.a;
        if (view == null || vfh.isNestedScrollingEnabled(view)) {
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAnimationProgress(float f2) {
        this.m1.setScaleX(f2);
        this.m1.setScaleY(f2);
    }

    @Deprecated
    public void setColorScheme(@ba2 int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@m92 int... iArr) {
        ensureTarget();
        this.t1.setColorSchemeColors(iArr);
    }

    public void setColorSchemeResources(@ba2 int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = gx2.getColor(context, iArr[i2]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i2) {
        this.e = i2;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        b();
    }

    @Override // android.view.View, defpackage.yta
    public void setNestedScrollingEnabled(boolean z) {
        this.C.setNestedScrollingEnabled(z);
    }

    public void setOnChildScrollUpCallback(@l1b i iVar) {
        this.C1 = iVar;
    }

    public void setOnRefreshListener(@l1b j jVar) {
        this.b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i2) {
        setProgressBackgroundColorSchemeResource(i2);
    }

    public void setProgressBackgroundColorSchemeColor(@m92 int i2) {
        this.m1.setBackgroundColor(i2);
    }

    public void setProgressBackgroundColorSchemeResource(@ba2 int i2) {
        setProgressBackgroundColorSchemeColor(gx2.getColor(getContext(), i2));
    }

    public void setProgressViewEndTarget(boolean z, int i2) {
        this.r1 = i2;
        this.j1 = z;
        this.m1.invalidate();
    }

    public void setProgressViewOffset(boolean z, int i2, int i3) {
        this.j1 = z;
        this.q1 = i2;
        this.r1 = i3;
        this.B1 = true;
        b();
        this.c = false;
    }

    public void setRefreshing(boolean z) {
        if (!z || this.c == z) {
            setRefreshing(z, false);
            return;
        }
        this.c = z;
        setTargetOffsetTopAndBottom((!this.B1 ? this.r1 + this.q1 : this.r1) - this.N);
        this.z1 = false;
        startScaleUpAnimation(this.D1);
    }

    public void setSize(int i2) {
        if (i2 == 0 || i2 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i2 == 0) {
                this.A1 = (int) (displayMetrics.density * 56.0f);
            } else {
                this.A1 = (int) (displayMetrics.density * 40.0f);
            }
            this.m1.setImageDrawable(null);
            this.t1.setStyle(i2);
            this.m1.setImageDrawable(this.t1);
        }
    }

    public void setSlingshotDistance(@v1d int i2) {
        this.s1 = i2;
    }

    public void setTargetOffsetTopAndBottom(int i2) {
        this.m1.bringToFront();
        vfh.offsetTopAndBottom(this.m1, i2);
        this.N = this.m1.getTop();
    }

    @Override // android.view.View, defpackage.yta
    public boolean startNestedScroll(int i2) {
        return this.C.startNestedScroll(i2);
    }

    @Override // android.view.View, defpackage.yta
    public void stopNestedScroll() {
        this.C.stopNestedScroll();
    }

    public SwipeRefreshLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.e = -1.0f;
        this.F = new int[2];
        this.H = new int[2];
        this.i1 = -1;
        this.n1 = -1;
        this.D1 = new a();
        this.E1 = new f();
        this.F1 = new g();
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.M = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.l1 = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.A1 = (int) (displayMetrics.density * 40.0f);
        createProgressView();
        setChildrenDrawingOrderEnabled(true);
        int i2 = (int) (displayMetrics.density * 64.0f);
        this.r1 = i2;
        this.e = i2;
        this.m = new dua(this);
        this.C = new zta(this);
        setNestedScrollingEnabled(true);
        int i3 = -this.A1;
        this.N = i3;
        this.q1 = i3;
        a(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Y1);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setRefreshing(boolean z, boolean z2) {
        if (this.c != z) {
            this.z1 = z2;
            ensureTarget();
            this.c = z;
            if (z) {
                animateOffsetToCorrectPosition(this.N, this.D1);
            } else {
                c(this.D1);
            }
        }
    }
}
