package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import com.scwang.smart.refresh.layout.kernel.R;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;
import defpackage.aed;
import defpackage.ba2;
import defpackage.bed;
import defpackage.ced;
import defpackage.cua;
import defpackage.d64;
import defpackage.ded;
import defpackage.dua;
import defpackage.eed;
import defpackage.fed;
import defpackage.ged;
import defpackage.gx2;
import defpackage.ij1;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.nnb;
import defpackage.nrf;
import defpackage.ns3;
import defpackage.obf;
import defpackage.onb;
import defpackage.os3;
import defpackage.p5f;
import defpackage.ps3;
import defpackage.q8e;
import defpackage.qmb;
import defpackage.vfh;
import defpackage.wmb;
import defpackage.zdd;
import defpackage.zta;

/* JADX INFO: loaded from: classes5.dex */
@nrf({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements fed, cua {
    public static ns3 D2;
    public static os3 E2;
    public static ps3 F2;
    public static ViewGroup.MarginLayoutParams G2 = new ViewGroup.MarginLayoutParams(-1, -1);
    public boolean A1;
    public MotionEvent A2;
    public boolean B1;
    public Runnable B2;
    public float C;
    public boolean C1;
    public ValueAnimator C2;
    public boolean D1;
    public boolean E1;
    public float F;
    public boolean F1;
    public boolean G1;
    public float H;
    public boolean H1;
    public boolean I1;
    public boolean J1;
    public boolean K1;
    public float L;
    public boolean L1;
    public float M;
    public boolean M1;
    public char N;
    public boolean N1;
    public boolean O1;
    public boolean P1;
    public boolean Q;
    public nnb Q1;
    public qmb R1;
    public wmb S1;
    public q8e T1;
    public int U1;
    public boolean V1;
    public int[] W1;
    public zta X1;
    public dua Y1;
    public int Z1;
    public int a;
    public d64 a2;
    public int b;
    public int b2;
    public int c;
    public d64 c2;
    public int d;
    public int d2;
    public int e;
    public int e2;
    public int f;
    public float f2;
    public boolean g1;
    public float g2;
    public boolean h1;
    public float h2;
    public int i1;
    public float i2;
    public int j1;
    public float j2;
    public int k1;
    public zdd k2;
    public int l1;
    public zdd l2;
    public int m;
    public int m1;
    public aed m2;
    public int n1;
    public Paint n2;
    public int o1;
    public Handler o2;
    public Scroller p1;
    public eed p2;
    public VelocityTracker q1;
    public ged q2;
    public Interpolator r1;
    public ged r2;
    public int[] s1;
    public long s2;
    public boolean t1;
    public int t2;
    public boolean u1;
    public int u2;
    public boolean v1;
    public boolean v2;
    public boolean w1;
    public boolean w2;
    public boolean x1;
    public boolean x2;
    public boolean y1;
    public boolean y2;
    public boolean z1;
    public boolean z2;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ged.values().length];
            a = iArr;
            try {
                iArr[ged.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ged.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ged.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ged.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ged.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ged.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ged.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ged.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ged.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[ged.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ged.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ged.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.a);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.s2 = System.currentTimeMillis();
                SmartRefreshLayout.this.m(ged.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                nnb nnbVar = smartRefreshLayout.Q1;
                if (nnbVar != null) {
                    if (this.a) {
                        nnbVar.onRefresh(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.S1 == null) {
                    smartRefreshLayout.finishRefresh(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                zdd zddVar = smartRefreshLayout2.k2;
                if (zddVar != null) {
                    float f = smartRefreshLayout2.f2;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.Z1;
                    }
                    zddVar.onStartAnimator(smartRefreshLayout2, smartRefreshLayout2.Z1, (int) f);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                wmb wmbVar = smartRefreshLayout3.S1;
                if (wmbVar == null || !(smartRefreshLayout3.k2 instanceof ded)) {
                    return;
                }
                if (this.a) {
                    wmbVar.onRefresh(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f2 = smartRefreshLayout4.f2;
                if (f2 < 10.0f) {
                    f2 *= smartRefreshLayout4.Z1;
                }
                smartRefreshLayout4.S1.onHeaderStartAnimator((ded) smartRefreshLayout4.k2, smartRefreshLayout4.Z1, (int) f2);
            }
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ged gedVar;
            ged gedVar2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.C2 = null;
                if (smartRefreshLayout.b == 0 && (gedVar = smartRefreshLayout.q2) != (gedVar2 = ged.None) && !gedVar.e && !gedVar.d) {
                    smartRefreshLayout.m(gedVar2);
                    return;
                }
                ged gedVar3 = smartRefreshLayout.q2;
                if (gedVar3 != smartRefreshLayout.r2) {
                    smartRefreshLayout.setViceState(gedVar3);
                }
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.p2.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            qmb qmbVar = smartRefreshLayout.R1;
            if (qmbVar != null) {
                qmbVar.onLoadMore(smartRefreshLayout);
            } else if (smartRefreshLayout.S1 == null) {
                smartRefreshLayout.finishLoadMore(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            wmb wmbVar = smartRefreshLayout2.S1;
            if (wmbVar != null) {
                wmbVar.onLoadMore(smartRefreshLayout2);
            }
        }
    }

    public class g implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ boolean d;

        public g(int i, Boolean bool, boolean z) {
            this.b = i;
            this.c = bool;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                ged gedVar = smartRefreshLayout.q2;
                ged gedVar2 = ged.None;
                if (gedVar == gedVar2 && smartRefreshLayout.r2 == ged.Refreshing) {
                    smartRefreshLayout.r2 = gedVar2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.C2;
                    if (valueAnimator != null && gedVar.a && (gedVar.d || gedVar == ged.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.C2.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.C2 = null;
                        if (smartRefreshLayout2.p2.animSpinner(0) == null) {
                            SmartRefreshLayout.this.m(gedVar2);
                        } else {
                            SmartRefreshLayout.this.m(ged.PullDownCanceled);
                        }
                    } else if (gedVar == ged.Refreshing && smartRefreshLayout.k2 != null && smartRefreshLayout.m2 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.o2.postDelayed(this, this.b);
                        SmartRefreshLayout.this.m(ged.RefreshFinish);
                        if (this.c == Boolean.FALSE) {
                            SmartRefreshLayout.this.setNoMoreData(false);
                        }
                    }
                }
                if (this.c == Boolean.TRUE) {
                    SmartRefreshLayout.this.setNoMoreData(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iOnFinish = smartRefreshLayout3.k2.onFinish(smartRefreshLayout3, this.d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            wmb wmbVar = smartRefreshLayout4.S1;
            if (wmbVar != null) {
                zdd zddVar = smartRefreshLayout4.k2;
                if (zddVar instanceof ded) {
                    wmbVar.onHeaderFinish((ded) zddVar, this.d);
                }
            }
            if (iOnFinish < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.Q || smartRefreshLayout5.V1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.Q) {
                        float f = smartRefreshLayout6.L;
                        smartRefreshLayout6.F = f;
                        smartRefreshLayout6.d = 0;
                        smartRefreshLayout6.Q = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout6.H, (f + smartRefreshLayout6.b) - (smartRefreshLayout6.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout7.H, smartRefreshLayout7.L + smartRefreshLayout7.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.V1) {
                        smartRefreshLayout8.U1 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout8.H, smartRefreshLayout8.L, 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        smartRefreshLayout9.V1 = false;
                        smartRefreshLayout9.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout10.b;
                if (i2 <= 0) {
                    if (i2 < 0) {
                        smartRefreshLayout10.g(0, iOnFinish, smartRefreshLayout10.r1, smartRefreshLayout10.f);
                        return;
                    } else {
                        smartRefreshLayout10.p2.moveSpinner(0, false);
                        SmartRefreshLayout.this.p2.setState(ged.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorG = smartRefreshLayout10.g(0, iOnFinish, smartRefreshLayout10.r1, smartRefreshLayout10.f);
                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerScrollContentWhenFinished = smartRefreshLayout11.G1 ? smartRefreshLayout11.m2.scrollContentWhenFinished(smartRefreshLayout11.b) : null;
                if (valueAnimatorG == null || animatorUpdateListenerScrollContentWhenFinished == null) {
                    return;
                }
                valueAnimatorG.addUpdateListener(animatorUpdateListenerScrollContentWhenFinished);
            }
        }
    }

    public class h implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        public class a implements Runnable {
            public final /* synthetic */ int a;

            /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            public class C0277a extends AnimatorListenerAdapter {
                public C0277a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.y2 = false;
                        if (hVar.c) {
                            smartRefreshLayout.setNoMoreData(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.q2 == ged.LoadFinish) {
                            smartRefreshLayout2.m(ged.None);
                        }
                    }
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerScrollContentWhenFinished;
                ValueAnimator valueAnimatorAnimSpinner;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.F1 || this.a >= 0) {
                    animatorUpdateListenerScrollContentWhenFinished = null;
                } else {
                    animatorUpdateListenerScrollContentWhenFinished = smartRefreshLayout.m2.scrollContentWhenFinished(smartRefreshLayout.b);
                    if (animatorUpdateListenerScrollContentWhenFinished != null) {
                        animatorUpdateListenerScrollContentWhenFinished.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0277a c0277a = new C0277a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.b;
                if (i > 0) {
                    valueAnimatorAnimSpinner = smartRefreshLayout2.p2.animSpinner(0);
                } else {
                    if (animatorUpdateListenerScrollContentWhenFinished != null || i == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout2.C2;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.C2.cancel();
                            SmartRefreshLayout.this.C2 = null;
                        }
                        SmartRefreshLayout.this.p2.moveSpinner(0, false);
                        SmartRefreshLayout.this.p2.setState(ged.None);
                    } else if (hVar.c && smartRefreshLayout2.z1) {
                        int i2 = smartRefreshLayout2.b2;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.m(ged.None);
                        } else {
                            valueAnimatorAnimSpinner = smartRefreshLayout2.p2.animSpinner(-i2);
                        }
                    } else {
                        valueAnimatorAnimSpinner = smartRefreshLayout2.p2.animSpinner(0);
                    }
                    valueAnimatorAnimSpinner = null;
                }
                if (valueAnimatorAnimSpinner != null) {
                    valueAnimatorAnimSpinner.addListener(c0277a);
                } else {
                    c0277a.onAnimationEnd(null);
                }
            }
        }

        public h(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00b3  */
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                ged gedVar = smartRefreshLayout.q2;
                ged gedVar2 = ged.None;
                if (gedVar == gedVar2 && smartRefreshLayout.r2 == ged.Loading) {
                    smartRefreshLayout.r2 = gedVar2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.C2;
                    if (valueAnimator != null && ((gedVar.d || gedVar == ged.LoadReleased) && gedVar.b)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.C2.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.C2 = null;
                        if (smartRefreshLayout2.p2.animSpinner(0) == null) {
                            SmartRefreshLayout.this.m(gedVar2);
                        } else {
                            SmartRefreshLayout.this.m(ged.PullUpCanceled);
                        }
                    } else if (gedVar == ged.Loading && smartRefreshLayout.l2 != null && smartRefreshLayout.m2 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.o2.postDelayed(this, this.b);
                        SmartRefreshLayout.this.m(ged.LoadFinish);
                        return;
                    }
                }
                if (this.c) {
                    SmartRefreshLayout.this.setNoMoreData(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iOnFinish = smartRefreshLayout3.l2.onFinish(smartRefreshLayout3, this.d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            wmb wmbVar = smartRefreshLayout4.S1;
            if (wmbVar != null) {
                zdd zddVar = smartRefreshLayout4.l2;
                if (zddVar instanceof ced) {
                    wmbVar.onFooterFinish((ced) zddVar, this.d);
                }
            }
            if (iOnFinish < Integer.MAX_VALUE) {
                if (this.c) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    z = smartRefreshLayout5.z1 && smartRefreshLayout5.b < 0 && smartRefreshLayout5.m2.canLoadMore();
                }
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout6.b;
                int iMax = i2 - (z ? Math.max(i2, -smartRefreshLayout6.b2) : 0);
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.Q || smartRefreshLayout7.V1) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.Q) {
                        float f = smartRefreshLayout8.L;
                        smartRefreshLayout8.F = f;
                        smartRefreshLayout8.d = smartRefreshLayout8.b - iMax;
                        smartRefreshLayout8.Q = false;
                        float f2 = smartRefreshLayout8.y1 ? iMax : 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout8.H, f + f2 + (smartRefreshLayout8.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout9.H, smartRefreshLayout9.L + f2, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.V1) {
                        smartRefreshLayout10.U1 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout10.H, smartRefreshLayout10.L, 0));
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        smartRefreshLayout11.V1 = false;
                        smartRefreshLayout11.d = 0;
                    }
                }
                SmartRefreshLayout.this.o2.postDelayed(new a(iMax), SmartRefreshLayout.this.b < 0 ? iOnFinish : 0L);
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ float b;
        public final /* synthetic */ boolean c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.C2 == null || smartRefreshLayout.k2 == null) {
                    return;
                }
                smartRefreshLayout.p2.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                i iVar = i.this;
                SmartRefreshLayout.this.p2.onAutoRefreshAnimationEnd(animator, iVar.c);
            }
        }

        public i(int i, float f, boolean z) {
            this.a = i;
            this.b = f;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.r2 != ged.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.C2;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.C2.cancel();
                SmartRefreshLayout.this.C2 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.H = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.p2.setState(ged.PullDownToRefresh);
            zdd zddVar = SmartRefreshLayout.this.k2;
            if (zddVar == null || !zddVar.autoOpen(this.a, this.b, this.c)) {
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i = smartRefreshLayout3.Z1;
                float f = i == 0 ? smartRefreshLayout3.h2 : i;
                float f2 = this.b;
                if (f2 < 10.0f) {
                    f2 *= f;
                }
                smartRefreshLayout3.C2 = ValueAnimator.ofInt(smartRefreshLayout3.b, (int) f2);
                SmartRefreshLayout.this.C2.setDuration(this.a);
                SmartRefreshLayout.this.C2.setInterpolator(new p5f(p5f.b));
                SmartRefreshLayout.this.C2.addUpdateListener(new a());
                SmartRefreshLayout.this.C2.addListener(new b());
                SmartRefreshLayout.this.C2.start();
            }
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ float b;
        public final /* synthetic */ boolean c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.C2 == null || smartRefreshLayout.l2 == null) {
                    return;
                }
                smartRefreshLayout.p2.moveSpinner(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                j jVar = j.this;
                SmartRefreshLayout.this.p2.onAutoLoadMoreAnimationEnd(animator, jVar.c);
            }
        }

        public j(int i, float f, boolean z) {
            this.a = i;
            this.b = f;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.r2 != ged.Loading) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.C2;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.C2.cancel();
                SmartRefreshLayout.this.C2 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.H = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.p2.setState(ged.PullUpToLoad);
            zdd zddVar = SmartRefreshLayout.this.l2;
            if (zddVar == null || !zddVar.autoOpen(this.a, this.b, this.c)) {
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                int i = smartRefreshLayout3.b2;
                float f = i == 0 ? smartRefreshLayout3.i2 : i;
                float f2 = this.b;
                if (f2 < 10.0f) {
                    f2 *= f;
                }
                smartRefreshLayout3.C2 = ValueAnimator.ofInt(smartRefreshLayout3.b, -((int) f2));
                SmartRefreshLayout.this.C2.setDuration(this.a);
                SmartRefreshLayout.this.C2.setInterpolator(new p5f(p5f.b));
                SmartRefreshLayout.this.C2.addUpdateListener(new a());
                SmartRefreshLayout.this.C2.addListener(new b());
                SmartRefreshLayout.this.C2.start();
            }
        }
    }

    public class k implements Runnable {
        public int c;
        public float f;
        public int a = 0;
        public int b = 10;
        public float e = 0.0f;
        public long d = AnimationUtils.currentAnimationTimeMillis();

        public k(float f, int i) {
            this.f = f;
            this.c = i;
            SmartRefreshLayout.this.o2.postDelayed(this, this.b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.p2.setState(ged.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.p2.setState(ged.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.B2 != this || smartRefreshLayout.q2.f) {
                return;
            }
            if (Math.abs(smartRefreshLayout.b) < Math.abs(this.c)) {
                double d = this.f;
                int i = this.a + 1;
                this.a = i;
                this.f = (float) (d * Math.pow(0.949999988079071d, i * 2));
            } else if (this.c != 0) {
                double d2 = this.f;
                int i2 = this.a + 1;
                this.a = i2;
                this.f = (float) (d2 * Math.pow(0.44999998807907104d, i2 * 2));
            } else {
                double d3 = this.f;
                int i3 = this.a + 1;
                this.a = i3;
                this.f = (float) (d3 * Math.pow(0.8500000238418579d, i3 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * (((jCurrentAnimationTimeMillis - this.d) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = jCurrentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                SmartRefreshLayout.this.l(f2);
                SmartRefreshLayout.this.o2.postDelayed(this, this.b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            ged gedVar = smartRefreshLayout2.r2;
            boolean z = gedVar.d;
            if (z && gedVar.a) {
                smartRefreshLayout2.p2.setState(ged.PullDownCanceled);
            } else if (z && gedVar.b) {
                smartRefreshLayout2.p2.setState(ged.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.B2 = null;
            if (Math.abs(smartRefreshLayout3.b) >= Math.abs(this.c)) {
                int iMin = Math.min(Math.max((int) p5f.px2dp(Math.abs(SmartRefreshLayout.this.b - this.c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.g(this.c, 0, smartRefreshLayout4.r1, iMin);
            }
        }
    }

    public class l implements Runnable {
        public int a;
        public float d;
        public int b = 0;
        public int c = 10;
        public float e = 0.98f;
        public long f = 0;
        public long m = AnimationUtils.currentAnimationTimeMillis();

        public l(float f) {
            this.d = f;
            this.a = SmartRefreshLayout.this.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.B2 != this || smartRefreshLayout.q2.f) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.m;
            float fPow = (float) (((double) this.d) * Math.pow(this.e, (jCurrentAnimationTimeMillis - this.f) / (1000.0f / this.c)));
            this.d = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.B2 = null;
                return;
            }
            this.m = jCurrentAnimationTimeMillis;
            int i = (int) (this.a + f);
            this.a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.b * i > 0) {
                smartRefreshLayout2.p2.moveSpinner(i, true);
                SmartRefreshLayout.this.o2.postDelayed(this, this.c);
                return;
            }
            smartRefreshLayout2.B2 = null;
            smartRefreshLayout2.p2.moveSpinner(0, true);
            p5f.fling(SmartRefreshLayout.this.m2.getScrollableView(), (int) (-this.d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.y2 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.y2 = false;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x004b  */
        /* JADX WARN: Code duplicated, block: B:33:0x0059  */
        /* JADX WARN: Code duplicated, block: B:36:0x0065  */
        /* JADX WARN: Code duplicated, block: B:40:0x0093  */
        /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[LOOP:0: B:34:0x0061->B:48:0x00a3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:52:0x008b A[SYNTHETIC] */
        public Runnable start() {
            SmartRefreshLayout smartRefreshLayout;
            int i;
            float fPow;
            int i2;
            int i3;
            float f;
            ged gedVar;
            ged gedVar2;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            ged gedVar3 = smartRefreshLayout2.q2;
            if (gedVar3.f) {
                return null;
            }
            if (smartRefreshLayout2.b != 0) {
                if (gedVar3.e || (smartRefreshLayout2.L1 && smartRefreshLayout2.z1 && smartRefreshLayout2.M1 && smartRefreshLayout2.j(smartRefreshLayout2.u1))) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.q2 == ged.Loading || (smartRefreshLayout3.L1 && smartRefreshLayout3.z1 && smartRefreshLayout3.M1 && smartRefreshLayout3.j(smartRefreshLayout3.u1))) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (smartRefreshLayout4.b >= (-smartRefreshLayout4.b2)) {
                            smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.q2 == ged.Refreshing && smartRefreshLayout.b > smartRefreshLayout.Z1) {
                                i = SmartRefreshLayout.this.b;
                                fPow = this.d;
                                i2 = 0;
                                i3 = i;
                                while (i * i3 > 0) {
                                    i2++;
                                    fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i2) / 10.0f));
                                    f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                    if (Math.abs(f) < 1.0f) {
                                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                                        gedVar = smartRefreshLayout5.q2;
                                        if (!gedVar.e && ((gedVar != (gedVar2 = ged.Refreshing) || i3 <= smartRefreshLayout5.Z1) && (gedVar == gedVar2 || i3 >= (-smartRefreshLayout5.b2)))) {
                                            break;
                                            break;
                                        }
                                        return null;
                                    }
                                    i3 = (int) (i3 + f);
                                }
                            }
                        } else {
                            i = SmartRefreshLayout.this.b;
                            fPow = this.d;
                            i2 = 0;
                            i3 = i;
                            while (i * i3 > 0) {
                                i2++;
                                fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i2) / 10.0f));
                                f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                                    gedVar = smartRefreshLayout6.q2;
                                    if (!gedVar.e) {
                                    }
                                    return null;
                                }
                                i3 = (int) (i3 + f);
                            }
                        }
                    } else {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.q2 == ged.Refreshing) {
                            i = SmartRefreshLayout.this.b;
                            fPow = this.d;
                            i2 = 0;
                            i3 = i;
                            while (i * i3 > 0) {
                                i2++;
                                fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i2) / 10.0f));
                                f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    gedVar = smartRefreshLayout7.q2;
                                    if (!gedVar.e) {
                                    }
                                    return null;
                                }
                                i3 = (int) (i3 + f);
                            }
                        }
                    }
                } else {
                    i = SmartRefreshLayout.this.b;
                    fPow = this.d;
                    i2 = 0;
                    i3 = i;
                    while (i * i3 > 0) {
                        i2++;
                        fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i2) / 10.0f));
                        f = ((this.c * 1.0f) / 1000.0f) * fPow;
                        if (Math.abs(f) < 1.0f) {
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            gedVar = smartRefreshLayout8.q2;
                            if (!gedVar.e) {
                            }
                            return null;
                        }
                        i3 = (int) (i3 + f);
                    }
                }
            }
            this.f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.o2.postDelayed(this, this.c);
            return this;
        }
    }

    public class n implements eed {

        public class a extends AnimatorListenerAdapter {
            public a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout.this.p2.setState(ged.TwoLevel);
                }
            }
        }

        public n() {
        }

        @Override // defpackage.eed
        public ValueAnimator animSpinner(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.g(i, 0, smartRefreshLayout.r1, smartRefreshLayout.f);
        }

        @Override // defpackage.eed
        public eed finishTwoLevel() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.q2 == ged.TwoLevel) {
                smartRefreshLayout.p2.setState(ged.TwoLevelFinish);
                if (SmartRefreshLayout.this.b == 0) {
                    moveSpinner(0, false);
                    SmartRefreshLayout.this.m(ged.None);
                } else {
                    animSpinner(0).setDuration(SmartRefreshLayout.this.e);
                }
            }
            return this;
        }

        @Override // defpackage.eed
        @kya
        public aed getRefreshContent() {
            return SmartRefreshLayout.this.m2;
        }

        @Override // defpackage.eed
        @kya
        public fed getRefreshLayout() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x009f  */
        @Override // defpackage.eed
        public eed moveSpinner(int i, boolean z) {
            int i2;
            wmb wmbVar;
            wmb wmbVar2;
            int i3;
            boolean z2;
            zdd zddVar;
            zdd zddVar2;
            zdd zddVar3;
            zdd zddVar4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.b == i && (((zddVar3 = smartRefreshLayout.k2) == null || !zddVar3.isSupportHorizontalDrag()) && ((zddVar4 = SmartRefreshLayout.this.l2) == null || !zddVar4.isSupportHorizontalDrag()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i4 = smartRefreshLayout2.b;
            smartRefreshLayout2.b = i;
            if (z) {
                ged gedVar = smartRefreshLayout2.r2;
                if (gedVar.d || gedVar.e) {
                    float f = i;
                    float f2 = smartRefreshLayout2.h2;
                    if (f2 < 10.0f) {
                        f2 *= smartRefreshLayout2.Z1;
                    }
                    if (f <= f2) {
                        float f3 = -i;
                        float f4 = smartRefreshLayout2.i2;
                        if (f4 < 10.0f) {
                            f4 *= smartRefreshLayout2.b2;
                        }
                        if (f3 > f4 && !smartRefreshLayout2.L1) {
                            smartRefreshLayout2.p2.setState(ged.ReleaseToLoad);
                        } else if (i < 0 && !smartRefreshLayout2.L1) {
                            smartRefreshLayout2.p2.setState(ged.PullUpToLoad);
                        } else if (i > 0) {
                            smartRefreshLayout2.p2.setState(ged.PullDownToRefresh);
                        }
                    } else if (smartRefreshLayout2.q2 != ged.ReleaseToTwoLevel) {
                        smartRefreshLayout2.p2.setState(ged.ReleaseToRefresh);
                    }
                }
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (smartRefreshLayout3.m2 != null) {
                if (i < 0) {
                    i3 = 0;
                    z2 = false;
                } else {
                    if (smartRefreshLayout3.k(smartRefreshLayout3.x1, smartRefreshLayout3.k2)) {
                        i3 = i;
                    } else if (i4 < 0) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        z2 = false;
                    }
                    z2 = true;
                }
                if (i <= 0) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.k(smartRefreshLayout4.y1, smartRefreshLayout4.l2)) {
                        i3 = i;
                    } else if (i4 > 0) {
                        i3 = 0;
                    }
                    z2 = true;
                }
                if (z2) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.m2.moveSpinner(i3, smartRefreshLayout5.k1, smartRefreshLayout5.l1);
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.L1 && smartRefreshLayout6.M1 && smartRefreshLayout6.z1) {
                        zdd zddVar5 = smartRefreshLayout6.l2;
                        if ((zddVar5 instanceof ced) && zddVar5.getSpinnerStyle() == obf.d) {
                            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                            if (smartRefreshLayout7.j(smartRefreshLayout7.u1)) {
                                SmartRefreshLayout.this.l2.getView().setTranslationY(Math.max(0, i3));
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    boolean z3 = (smartRefreshLayout8.v1 && (zddVar2 = smartRefreshLayout8.k2) != null && zddVar2.getSpinnerStyle() == obf.f) || SmartRefreshLayout.this.t2 != 0;
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    boolean z4 = (smartRefreshLayout9.w1 && (zddVar = smartRefreshLayout9.l2) != null && zddVar.getSpinnerStyle() == obf.f) || SmartRefreshLayout.this.u2 != 0;
                    if ((z3 && (i3 >= 0 || i4 > 0)) || (z4 && (i3 <= 0 || i4 < 0))) {
                        smartRefreshLayout2.invalidate();
                    }
                }
            }
            if ((i >= 0 || i4 > 0) && SmartRefreshLayout.this.k2 != null) {
                int iMax = Math.max(i, 0);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout10.Z1;
                float f5 = smartRefreshLayout10.f2;
                if (f5 < 10.0f) {
                    f5 *= i5;
                }
                int i6 = (int) f5;
                float f6 = iMax * 1.0f;
                float f7 = smartRefreshLayout10.h2;
                if (f7 < 10.0f) {
                    f7 *= i5;
                }
                float f8 = f6 / f7;
                if (smartRefreshLayout10.j(smartRefreshLayout10.t1) || (SmartRefreshLayout.this.q2 == ged.RefreshFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout11.b) {
                        if (smartRefreshLayout11.k2.getSpinnerStyle() == obf.d) {
                            SmartRefreshLayout.this.k2.getView().setTranslationY(SmartRefreshLayout.this.b);
                            SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                            if (smartRefreshLayout12.t2 != 0 && smartRefreshLayout12.n2 != null && !smartRefreshLayout12.k(smartRefreshLayout12.x1, smartRefreshLayout12.k2)) {
                                smartRefreshLayout2.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.k2.getSpinnerStyle().c) {
                            View view = SmartRefreshLayout.this.k2.getView();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.G2;
                            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                            int i7 = marginLayoutParams.leftMargin;
                            int i8 = marginLayoutParams.topMargin + SmartRefreshLayout.this.d2;
                            view.layout(i7, i8, view.getMeasuredWidth() + i7, view.getMeasuredHeight() + i8);
                        }
                        i2 = i6;
                        SmartRefreshLayout.this.k2.onMoving(z, f8, iMax, i5, i2);
                    } else {
                        i2 = i6;
                    }
                    if (z && SmartRefreshLayout.this.k2.isSupportHorizontalDrag()) {
                        int i9 = (int) SmartRefreshLayout.this.H;
                        int width = smartRefreshLayout2.getWidth();
                        SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                        smartRefreshLayout13.k2.onHorizontalDrag(smartRefreshLayout13.H / (width == 0 ? 1 : width), i9, width);
                    }
                } else {
                    i2 = i6;
                    i5 = i5;
                }
                SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                if (i4 != smartRefreshLayout14.b && (wmbVar = smartRefreshLayout14.S1) != null) {
                    zdd zddVar6 = smartRefreshLayout14.k2;
                    if (zddVar6 instanceof ded) {
                        wmbVar.onHeaderMoving((ded) zddVar6, z, f8, iMax, i5, i2);
                    }
                }
            }
            if ((i <= 0 || i4 < 0) && SmartRefreshLayout.this.l2 != null) {
                int i10 = -Math.min(i, 0);
                SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout15.b2;
                float f9 = smartRefreshLayout15.g2;
                if (f9 < 10.0f) {
                    f9 *= i11;
                }
                int i12 = (int) f9;
                float f10 = i10 * 1.0f;
                float f11 = smartRefreshLayout15.i2;
                if (f11 < 10.0f) {
                    f11 *= i11;
                }
                float f12 = f10 / f11;
                if (smartRefreshLayout15.j(smartRefreshLayout15.u1) || (SmartRefreshLayout.this.q2 == ged.LoadFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout16.b) {
                        if (smartRefreshLayout16.l2.getSpinnerStyle() == obf.d) {
                            SmartRefreshLayout.this.l2.getView().setTranslationY(SmartRefreshLayout.this.b);
                            SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                            if (smartRefreshLayout17.u2 != 0 && smartRefreshLayout17.n2 != null && !smartRefreshLayout17.k(smartRefreshLayout17.y1, smartRefreshLayout17.l2)) {
                                smartRefreshLayout2.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.l2.getSpinnerStyle().c) {
                            View view2 = SmartRefreshLayout.this.l2.getView();
                            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.G2;
                            view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                            int i13 = marginLayoutParams2.leftMargin;
                            int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.e2;
                            view2.layout(i13, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i13, measuredHeight);
                        }
                        SmartRefreshLayout.this.l2.onMoving(z, f12, i10, i11, i12);
                    }
                    if (z && SmartRefreshLayout.this.l2.isSupportHorizontalDrag()) {
                        int i14 = (int) SmartRefreshLayout.this.H;
                        int width2 = smartRefreshLayout2.getWidth();
                        SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                        smartRefreshLayout18.l2.onHorizontalDrag(smartRefreshLayout18.H / (width2 == 0 ? 1 : width2), i14, width2);
                    }
                }
                SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                if (i4 != smartRefreshLayout19.b && (wmbVar2 = smartRefreshLayout19.S1) != null) {
                    zdd zddVar7 = smartRefreshLayout19.l2;
                    if (zddVar7 instanceof ced) {
                        wmbVar2.onFooterMoving((ced) zddVar7, z, f12, i10, i11, i12);
                    }
                }
            }
            return this;
        }

        @Override // defpackage.eed
        public eed onAutoLoadMoreAnimationEnd(Animator animator, boolean z) {
            if (animator != null && animator.getDuration() == 0) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.C2 = null;
            if (smartRefreshLayout.l2 != null) {
                ged gedVar = smartRefreshLayout.q2;
                ged gedVar2 = ged.ReleaseToLoad;
                if (gedVar != gedVar2) {
                    setState(gedVar2);
                }
                SmartRefreshLayout.this.setStateLoading(!z);
            } else {
                setState(ged.None);
            }
            return this;
        }

        @Override // defpackage.eed
        public eed onAutoRefreshAnimationEnd(Animator animator, boolean z) {
            if (animator != null && animator.getDuration() == 0) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            smartRefreshLayout.C2 = null;
            if (smartRefreshLayout.k2 != null) {
                ged gedVar = smartRefreshLayout.q2;
                ged gedVar2 = ged.ReleaseToRefresh;
                if (gedVar != gedVar2) {
                    setState(gedVar2);
                }
                SmartRefreshLayout.this.setStateRefreshing(!z);
            } else {
                setState(ged.None);
            }
            return this;
        }

        @Override // defpackage.eed
        public eed requestDefaultTranslationContentFor(@kya zdd zddVar, boolean z) {
            if (zddVar.equals(SmartRefreshLayout.this.k2)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.O1) {
                    smartRefreshLayout.O1 = true;
                    smartRefreshLayout.x1 = z;
                }
            } else if (zddVar.equals(SmartRefreshLayout.this.l2)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.P1) {
                    smartRefreshLayout2.P1 = true;
                    smartRefreshLayout2.y1 = z;
                }
            }
            return this;
        }

        @Override // defpackage.eed
        public eed requestDrawBackgroundFor(@kya zdd zddVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.n2 == null && i != 0) {
                smartRefreshLayout.n2 = new Paint();
            }
            if (zddVar.equals(SmartRefreshLayout.this.k2)) {
                SmartRefreshLayout.this.t2 = i;
            } else if (zddVar.equals(SmartRefreshLayout.this.l2)) {
                SmartRefreshLayout.this.u2 = i;
            }
            return this;
        }

        @Override // defpackage.eed
        public eed requestFloorBottomPullUpToCloseRate(float f) {
            SmartRefreshLayout.this.j2 = f;
            return this;
        }

        @Override // defpackage.eed
        public eed requestFloorDuration(int i) {
            SmartRefreshLayout.this.e = i;
            return this;
        }

        @Override // defpackage.eed
        public eed requestNeedTouchEventFor(@kya zdd zddVar, boolean z) {
            if (zddVar.equals(SmartRefreshLayout.this.k2)) {
                SmartRefreshLayout.this.v2 = z;
            } else if (zddVar.equals(SmartRefreshLayout.this.l2)) {
                SmartRefreshLayout.this.w2 = z;
            }
            return this;
        }

        @Override // defpackage.eed
        public eed requestRemeasureHeightFor(@kya zdd zddVar) {
            if (zddVar.equals(SmartRefreshLayout.this.k2)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                d64 d64Var = smartRefreshLayout.a2;
                if (d64Var.b) {
                    smartRefreshLayout.a2 = d64Var.unNotify();
                }
            } else if (zddVar.equals(SmartRefreshLayout.this.l2)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                d64 d64Var2 = smartRefreshLayout2.c2;
                if (d64Var2.b) {
                    smartRefreshLayout2.c2 = d64Var2.unNotify();
                }
            }
            return this;
        }

        @Override // defpackage.eed
        public eed setState(@kya ged gedVar) {
            switch (a.a[gedVar.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    ged gedVar2 = smartRefreshLayout.q2;
                    ged gedVar3 = ged.None;
                    if (gedVar2 != gedVar3 && smartRefreshLayout.b == 0) {
                        smartRefreshLayout.m(gedVar3);
                    } else if (smartRefreshLayout.b != 0) {
                        animSpinner(0);
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.q2.e && smartRefreshLayout2.j(smartRefreshLayout2.t1)) {
                        SmartRefreshLayout.this.m(ged.PullDownToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.PullDownToRefresh);
                    }
                    break;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.j(smartRefreshLayout3.u1)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        ged gedVar4 = smartRefreshLayout4.q2;
                        if (!gedVar4.e && !gedVar4.f && (!smartRefreshLayout4.L1 || !smartRefreshLayout4.z1 || !smartRefreshLayout4.M1)) {
                            smartRefreshLayout4.m(ged.PullUpToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ged.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.q2.e && smartRefreshLayout5.j(smartRefreshLayout5.t1)) {
                        SmartRefreshLayout.this.m(ged.PullDownCanceled);
                        setState(ged.None);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.PullDownCanceled);
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.j(smartRefreshLayout6.u1)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.q2.e && (!smartRefreshLayout7.L1 || !smartRefreshLayout7.z1 || !smartRefreshLayout7.M1)) {
                            smartRefreshLayout7.m(ged.PullUpCanceled);
                            setState(ged.None);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ged.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.q2.e && smartRefreshLayout8.j(smartRefreshLayout8.t1)) {
                        SmartRefreshLayout.this.m(ged.ReleaseToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.ReleaseToRefresh);
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.j(smartRefreshLayout9.u1)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        ged gedVar5 = smartRefreshLayout10.q2;
                        if (!gedVar5.e && !gedVar5.f && (!smartRefreshLayout10.L1 || !smartRefreshLayout10.z1 || !smartRefreshLayout10.M1)) {
                            smartRefreshLayout10.m(ged.ReleaseToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(ged.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.q2.e && smartRefreshLayout11.j(smartRefreshLayout11.t1)) {
                        SmartRefreshLayout.this.m(ged.ReleaseToTwoLevel);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.ReleaseToTwoLevel);
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.q2.e && smartRefreshLayout12.j(smartRefreshLayout12.t1)) {
                        SmartRefreshLayout.this.m(ged.RefreshReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.RefreshReleased);
                    }
                    break;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.q2.e && smartRefreshLayout13.j(smartRefreshLayout13.u1)) {
                        SmartRefreshLayout.this.m(ged.LoadReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(ged.LoadReleased);
                    }
                    break;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.m(gedVar);
                    break;
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0023  */
        @Override // defpackage.eed
        public eed startTwoLevel(boolean z) {
            if (z) {
                a aVar = new a();
                ValueAnimator valueAnimatorAnimSpinner = animSpinner(SmartRefreshLayout.this.getMeasuredHeight());
                if (valueAnimatorAnimSpinner != null) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    if (valueAnimatorAnimSpinner == smartRefreshLayout.C2) {
                        valueAnimatorAnimSpinner.setDuration(smartRefreshLayout.e);
                        valueAnimatorAnimSpinner.addListener(aVar);
                    } else {
                        aVar.onAnimationEnd(null);
                    }
                } else {
                    aVar.onAnimationEnd(null);
                }
            } else if (animSpinner(0) == null) {
                SmartRefreshLayout.this.m(ged.None);
            }
            return this;
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@kya ns3 ns3Var) {
        D2 = ns3Var;
    }

    public static void setDefaultRefreshHeaderCreator(@kya os3 os3Var) {
        E2 = os3Var;
    }

    public static void setDefaultRefreshInitializer(@kya ps3 ps3Var) {
        F2 = ps3Var;
    }

    @Override // defpackage.fed
    public boolean autoLoadMore() {
        return autoLoadMore(0, this.f, (this.g2 + this.i2) / 2.0f, false);
    }

    @Override // defpackage.fed
    public boolean autoLoadMoreAnimationOnly() {
        return autoLoadMore(0, this.f, (this.g2 + this.i2) / 2.0f, true);
    }

    @Override // defpackage.fed
    public boolean autoRefresh() {
        return autoRefresh(this.x2 ? 0 : 400, this.f, (this.f2 + this.h2) / 2.0f, false);
    }

    @Override // defpackage.fed
    public boolean autoRefreshAnimationOnly() {
        return autoRefresh(this.x2 ? 0 : 400, this.f, (this.f2 + this.h2) / 2.0f, true);
    }

    @Override // defpackage.fed
    public fed closeHeaderOrFooter() {
        ged gedVar;
        ged gedVar2 = this.q2;
        ged gedVar3 = ged.None;
        if (gedVar2 == gedVar3 && ((gedVar = this.r2) == ged.Refreshing || gedVar == ged.Loading)) {
            this.r2 = gedVar3;
        }
        if (gedVar2 == ged.Refreshing) {
            finishRefresh();
        } else if (gedVar2 == ged.Loading) {
            finishLoadMore();
        } else if (this.p2.animSpinner(0) == null) {
            m(gedVar3);
        } else if (this.q2.a) {
            m(ged.PullDownCanceled);
        } else {
            m(ged.PullUpCanceled);
        }
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.p1.getCurrY();
        if (this.p1.computeScrollOffset()) {
            int finalY = this.p1.getFinalY();
            if ((finalY >= 0 || !((this.t1 || this.C1) && this.m2.canRefresh())) && (finalY <= 0 || !((this.u1 || this.C1) && this.m2.canLoadMore()))) {
                this.z2 = true;
                invalidate();
            } else {
                if (this.z2) {
                    h(finalY > 0 ? -this.p1.getCurrVelocity() : this.p1.getCurrVelocity());
                }
                this.p1.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x0169  */
    /* JADX WARN: Code duplicated, block: B:132:0x0187  */
    /* JADX WARN: Code duplicated, block: B:134:0x018b  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01de  */
    /* JADX WARN: Code duplicated, block: B:165:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:177:0x020b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0240  */
    /* JADX WARN: Code duplicated, block: B:186:0x024f  */
    /* JADX WARN: Code duplicated, block: B:193:0x026d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:194:0x026f  */
    /* JADX WARN: Code duplicated, block: B:201:0x028d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x0296  */
    /* JADX WARN: Code duplicated, block: B:210:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:214:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:228:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:231:0x0311  */
    /* JADX WARN: Code duplicated, block: B:235:0x0319  */
    /* JADX WARN: Code duplicated, block: B:243:0x0359  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:93:0x0102  */
    /* JADX WARN: Code duplicated, block: B:95:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x010c  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dc, code lost:
    
        if (r2.b != false) goto L246;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        aed aedVar = this.m2;
        View view2 = aedVar != null ? aedVar.getView() : null;
        zdd zddVar = this.k2;
        if (zddVar != null && zddVar.getView() == view) {
            if (!j(this.t1) || (!this.A1 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i2 = this.t2;
                if (i2 != 0 && (paint2 = this.n2) != null) {
                    paint2.setColor(i2);
                    if (this.k2.getSpinnerStyle().c) {
                        iMax = view.getBottom();
                    } else if (this.k2.getSpinnerStyle() == obf.d) {
                        iMax = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.n2);
                }
                if ((this.v1 && this.k2.getSpinnerStyle() == obf.f) || this.k2.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        zdd zddVar2 = this.l2;
        if (zddVar2 != null && zddVar2.getView() == view) {
            if (!j(this.u1) || (!this.A1 && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i3 = this.u2;
                if (i3 != 0 && (paint = this.n2) != null) {
                    paint.setColor(i3);
                    if (this.l2.getSpinnerStyle().c) {
                        iMin = view.getTop();
                    } else if (this.l2.getSpinnerStyle() == obf.d) {
                        iMin = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.n2);
                }
                if ((this.w1 && this.l2.getSpinnerStyle() == obf.f) || this.l2.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // defpackage.fed
    public fed finishLoadMore() {
        return finishLoadMore(true);
    }

    @Override // defpackage.fed
    public fed finishLoadMoreWithNoMoreData() {
        return finishLoadMore(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.s2))), 300) << 16, true, true);
    }

    @Override // defpackage.fed
    public fed finishRefresh() {
        return finishRefresh(true);
    }

    @Override // defpackage.fed
    public fed finishRefreshWithNoMoreData() {
        return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.s2))), 300) << 16, true, Boolean.TRUE);
    }

    public ValueAnimator g(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.C2.cancel();
            this.C2 = null;
        }
        this.B2 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i2);
        this.C2 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i4);
        this.C2.setInterpolator(interpolator);
        this.C2.addListener(new d());
        this.C2.addUpdateListener(new e());
        this.C2.setStartDelay(i3);
        this.C2.start();
        return this.C2;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new m(getContext(), attributeSet);
    }

    @Override // defpackage.fed
    @kya
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup, defpackage.cua
    public int getNestedScrollAxes() {
        return this.Y1.getNestedScrollAxes();
    }

    @Override // defpackage.fed
    @l1b
    public ced getRefreshFooter() {
        zdd zddVar = this.l2;
        if (zddVar instanceof ced) {
            return (ced) zddVar;
        }
        return null;
    }

    @Override // defpackage.fed
    @l1b
    public ded getRefreshHeader() {
        zdd zddVar = this.k2;
        if (zddVar instanceof ded) {
            return (ded) zddVar;
        }
        return null;
    }

    @Override // defpackage.fed
    @kya
    public ged getState() {
        return this.q2;
    }

    public void h(float f2) {
        ged gedVar;
        if (this.C2 == null) {
            if (f2 > 0.0f && ((gedVar = this.q2) == ged.Refreshing || gedVar == ged.TwoLevel)) {
                this.B2 = new k(f2, this.Z1);
                return;
            }
            if (f2 < 0.0f && (this.q2 == ged.Loading || ((this.z1 && this.L1 && this.M1 && j(this.u1)) || (this.D1 && !this.L1 && j(this.u1) && this.q2 != ged.Refreshing)))) {
                this.B2 = new k(f2, -this.b2);
            } else if (this.b == 0 && this.B1) {
                this.B2 = new k(f2, 0);
            }
        }
    }

    public boolean i(int i2) {
        if (i2 == 0) {
            if (this.C2 != null) {
                ged gedVar = this.q2;
                if (gedVar.f || gedVar == ged.TwoLevelReleased || gedVar == ged.RefreshReleased || gedVar == ged.LoadReleased) {
                    return true;
                }
                if (gedVar == ged.PullDownCanceled) {
                    this.p2.setState(ged.PullDownToRefresh);
                } else if (gedVar == ged.PullUpCanceled) {
                    this.p2.setState(ged.PullUpToLoad);
                }
                this.C2.setDuration(0L);
                this.C2.cancel();
                this.C2 = null;
            }
            this.B2 = null;
        }
        return this.C2 != null;
    }

    @Override // defpackage.fed
    public boolean isLoading() {
        return this.q2 == ged.Loading;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.I1 && (this.C1 || this.t1 || this.u1);
    }

    @Override // defpackage.fed
    public boolean isRefreshing() {
        return this.q2 == ged.Refreshing;
    }

    public boolean j(boolean z) {
        return z && !this.E1;
    }

    public boolean k(boolean z, @l1b zdd zddVar) {
        return z || this.E1 || zddVar == null || zddVar.getSpinnerStyle() == obf.f;
    }

    public void l(float f2) {
        ged gedVar;
        float f3 = (!this.V1 || this.H1 || f2 >= 0.0f || this.m2.canLoadMore()) ? f2 : 0.0f;
        if (f3 > this.m * 5 && getTag() == null && getTag(R.id.srl_tag) == null) {
            float f4 = this.L;
            int i2 = this.m;
            if (f4 < i2 / 6.0f && this.H < i2 / 16.0f) {
                Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                setTag(R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
            }
        }
        ged gedVar2 = this.q2;
        if (gedVar2 == ged.TwoLevel && f3 > 0.0f) {
            this.p2.moveSpinner(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (gedVar2 == ged.Refreshing && f3 >= 0.0f) {
            int i3 = this.Z1;
            if (f3 < i3) {
                this.p2.moveSpinner((int) f3, true);
            } else {
                float f5 = this.f2;
                if (f5 < 10.0f) {
                    f5 *= i3;
                }
                double d2 = f5 - i3;
                int iMax = Math.max((this.m * 4) / 3, getHeight());
                int i4 = this.Z1;
                double d3 = iMax - i4;
                double dMax = Math.max(0.0f, (f3 - i4) * this.M);
                double d4 = -dMax;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.p2.moveSpinner(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), dMax)) + this.Z1, true);
            }
        } else if (f3 < 0.0f && (gedVar2 == ged.Loading || ((this.z1 && this.L1 && this.M1 && j(this.u1)) || (this.D1 && !this.L1 && j(this.u1))))) {
            int i5 = this.b2;
            if (f3 > (-i5)) {
                this.p2.moveSpinner((int) f3, true);
            } else {
                float f6 = this.g2;
                if (f6 < 10.0f) {
                    f6 *= i5;
                }
                double d5 = f6 - i5;
                int iMax2 = Math.max((this.m * 4) / 3, getHeight());
                int i6 = this.b2;
                double d6 = iMax2 - i6;
                double d7 = -Math.min(0.0f, (i6 + f3) * this.M);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.p2.moveSpinner(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.b2, true);
            }
        } else if (f3 >= 0.0f) {
            float f7 = this.f2;
            double d9 = f7 < 10.0f ? this.Z1 * f7 : f7;
            double dMax2 = Math.max(this.m / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.M * f3);
            double d10 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.p2.moveSpinner((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / dMax2)), dMax3), true);
        } else {
            float f8 = this.g2;
            double d11 = f8 < 10.0f ? this.b2 * f8 : f8;
            double dMax4 = Math.max(this.m / 2, getHeight());
            double d12 = -Math.min(0.0f, this.M * f3);
            this.p2.moveSpinner((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, (-d12) / (dMax4 == 0.0d ? 1.0d : dMax4))), d12)), true);
        }
        if (!this.D1 || this.L1 || !j(this.u1) || f3 >= 0.0f || (gedVar = this.q2) == ged.Refreshing || gedVar == ged.Loading || gedVar == ged.LoadFinish) {
            return;
        }
        if (this.K1) {
            this.B2 = null;
            this.p2.animSpinner(-this.b2);
        }
        setStateDirectLoading(false);
        this.o2.postDelayed(new f(), this.f);
    }

    public void m(ged gedVar) {
        ged gedVar2 = this.q2;
        if (gedVar2 == gedVar) {
            if (this.r2 != gedVar2) {
                this.r2 = gedVar2;
                return;
            }
            return;
        }
        this.q2 = gedVar;
        this.r2 = gedVar;
        zdd zddVar = this.k2;
        zdd zddVar2 = this.l2;
        wmb wmbVar = this.S1;
        if (zddVar != null) {
            zddVar.onStateChanged(this, gedVar2, gedVar);
        }
        if (zddVar2 != null) {
            zddVar2.onStateChanged(this, gedVar2, gedVar);
        }
        if (wmbVar != null) {
            wmbVar.onStateChanged(this, gedVar2, gedVar);
        }
        if (gedVar == ged.LoadFinish) {
            this.y2 = false;
        }
    }

    public void n() {
        ged gedVar = this.q2;
        if (gedVar == ged.TwoLevel) {
            if (this.o1 <= -1000 || this.b <= getHeight() / 2) {
                if (this.Q) {
                    this.p2.finishTwoLevel();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorAnimSpinner = this.p2.animSpinner(getHeight());
                if (valueAnimatorAnimSpinner != null) {
                    valueAnimatorAnimSpinner.setDuration(this.e);
                    return;
                }
                return;
            }
        }
        ged gedVar2 = ged.Loading;
        if (gedVar == gedVar2 || (this.z1 && this.L1 && this.M1 && this.b < 0 && j(this.u1))) {
            int i2 = this.b;
            int i3 = this.b2;
            if (i2 < (-i3)) {
                this.p2.animSpinner(-i3);
                return;
            } else {
                if (i2 > 0) {
                    this.p2.animSpinner(0);
                    return;
                }
                return;
            }
        }
        ged gedVar3 = this.q2;
        ged gedVar4 = ged.Refreshing;
        if (gedVar3 == gedVar4) {
            int i4 = this.b;
            int i5 = this.Z1;
            if (i4 > i5) {
                this.p2.animSpinner(i5);
                return;
            } else {
                if (i4 < 0) {
                    this.p2.animSpinner(0);
                    return;
                }
                return;
            }
        }
        if (gedVar3 == ged.PullDownToRefresh) {
            this.p2.setState(ged.PullDownCanceled);
            return;
        }
        if (gedVar3 == ged.PullUpToLoad) {
            this.p2.setState(ged.PullUpCanceled);
            return;
        }
        if (gedVar3 == ged.ReleaseToRefresh) {
            this.p2.setState(gedVar4);
            return;
        }
        if (gedVar3 == ged.ReleaseToLoad) {
            this.p2.setState(gedVar2);
            return;
        }
        if (gedVar3 == ged.ReleaseToTwoLevel) {
            this.p2.setState(ged.TwoLevelReleased);
            return;
        }
        if (gedVar3 == ged.RefreshReleased) {
            if (this.C2 == null) {
                this.p2.animSpinner(this.Z1);
            }
        } else if (gedVar3 == ged.LoadReleased) {
            if (this.C2 == null) {
                this.p2.animSpinner(-this.b2);
            }
        } else {
            if (gedVar3 == ged.LoadFinish || this.b == 0) {
                return;
            }
            this.p2.animSpinner(0);
        }
    }

    public boolean o(float f2) {
        if (f2 == 0.0f) {
            f2 = this.o1;
        }
        if (Math.abs(f2) > this.m1) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                ged gedVar = this.q2;
                if (gedVar == ged.Refreshing || gedVar == ged.Loading || (i2 < 0 && this.L1)) {
                    this.B2 = new l(f2).start();
                    return true;
                }
                if (gedVar.m) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.B1 && (this.u1 || this.C1)) || ((this.q2 == ged.Loading && i2 >= 0) || (this.D1 && j(this.u1))))) || (f2 > 0.0f && ((this.B1 && this.t1) || this.C1 || (this.q2 == ged.Refreshing && this.b <= 0)))) {
                this.z2 = false;
                this.p1.fling(0, 0, 0, (int) (-f2), 0, 0, ij1.f, Integer.MAX_VALUE);
                this.p1.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        zdd zddVar;
        os3 os3Var;
        super.onAttachedToWindow();
        boolean z = true;
        this.x2 = true;
        if (!isInEditMode()) {
            if (this.k2 == null && (os3Var = E2) != null) {
                ded dedVarCreateRefreshHeader = os3Var.createRefreshHeader(getContext(), this);
                if (dedVarCreateRefreshHeader == null) {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
                setRefreshHeader(dedVarCreateRefreshHeader);
            }
            if (this.l2 == null) {
                ns3 ns3Var = D2;
                if (ns3Var != null) {
                    ced cedVarCreateRefreshFooter = ns3Var.createRefreshFooter(getContext(), this);
                    if (cedVarCreateRefreshFooter == null) {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                    setRefreshFooter(cedVarCreateRefreshFooter);
                }
            } else {
                if (!this.u1 && this.N1) {
                    z = false;
                }
                this.u1 = z;
            }
            if (this.m2 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    zdd zddVar2 = this.k2;
                    if ((zddVar2 == null || childAt != zddVar2.getView()) && ((zddVar = this.l2) == null || childAt != zddVar.getView())) {
                        this.m2 = new bed(childAt);
                    }
                }
            }
            if (this.m2 == null) {
                int iDp2px = p5f.dp2px(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, 0, new m(-1, -1));
                bed bedVar = new bed(textView);
                this.m2 = bedVar;
                bedVar.getView().setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
            }
            View viewFindViewById = findViewById(this.i1);
            View viewFindViewById2 = findViewById(this.j1);
            this.m2.setScrollBoundaryDecider(this.T1);
            this.m2.setEnableLoadMoreWhenContentNotFull(this.H1);
            this.m2.setUpComponent(this.p2, viewFindViewById, viewFindViewById2);
            if (this.b != 0) {
                m(ged.None);
                aed aedVar = this.m2;
                this.b = 0;
                aedVar.moveSpinner(0, this.k1, this.l1);
            }
        }
        int[] iArr = this.s1;
        if (iArr != null) {
            zdd zddVar3 = this.k2;
            if (zddVar3 != null) {
                zddVar3.setPrimaryColors(iArr);
            }
            zdd zddVar4 = this.l2;
            if (zddVar4 != null) {
                zddVar4.setPrimaryColors(this.s1);
            }
        }
        aed aedVar2 = this.m2;
        if (aedVar2 != null) {
            super.bringChildToFront(aedVar2.getView());
        }
        zdd zddVar5 = this.k2;
        if (zddVar5 != null && zddVar5.getSpinnerStyle().b) {
            super.bringChildToFront(this.k2.getView());
        }
        zdd zddVar6 = this.l2;
        if (zddVar6 == null || !zddVar6.getSpinnerStyle().b) {
            return;
        }
        super.bringChildToFront(this.l2.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x2 = false;
        this.N1 = true;
        this.B2 = null;
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.C2.removeAllUpdateListeners();
            this.C2.setDuration(0L);
            this.C2.cancel();
            this.C2 = null;
        }
        zdd zddVar = this.k2;
        if (zddVar != null && this.q2 == ged.Refreshing) {
            zddVar.onFinish(this, false);
        }
        zdd zddVar2 = this.l2;
        if (zddVar2 != null && this.q2 == ged.Loading) {
            zddVar2.onFinish(this, false);
        }
        if (this.b != 0) {
            this.p2.moveSpinner(0, true);
        }
        ged gedVar = this.q2;
        ged gedVar2 = ged.None;
        if (gedVar != gedVar2) {
            m(gedVar2);
        }
        Handler handler = this.o2;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.y2 = false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        int i2;
        int i3;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount > 3) {
            throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
        }
        int i4 = -1;
        int i5 = 0;
        char c2 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt = super.getChildAt(i5);
            if (p5f.isContentView(childAt) && (c2 < 2 || i5 == 1)) {
                i4 = i5;
                c2 = 2;
            } else if (!(childAt instanceof zdd) && c2 < 1) {
                c2 = i5 > 0 ? (char) 1 : (char) 0;
                i4 = i5;
            }
            i5++;
        }
        if (i4 >= 0) {
            this.m2 = new bed(super.getChildAt(i4));
            if (i4 == 1) {
                i3 = childCount != 3 ? -1 : 2;
                i2 = 0;
            } else if (childCount == 2) {
                i2 = -1;
                i3 = 1;
            } else {
                i2 = -1;
                i3 = -1;
            }
        } else {
            i2 = -1;
            i3 = -1;
        }
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt2 = super.getChildAt(i6);
            if (i6 == i2 || (i6 != i3 && i2 == -1 && this.k2 == null && (childAt2 instanceof ded))) {
                this.k2 = childAt2 instanceof ded ? (ded) childAt2 : new RefreshHeaderWrapper(childAt2);
            } else if (i6 == i3 || (i3 == -1 && (childAt2 instanceof ced))) {
                this.u1 = this.u1 || !this.N1;
                this.l2 = childAt2 instanceof ced ? (ced) childAt2 : new RefreshFooterWrapper(childAt2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int iMax;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                aed aedVar = this.m2;
                if (aedVar != null && aedVar.getView() == childAt) {
                    boolean z2 = isInEditMode() && this.A1 && j(this.t1) && this.k2 != null;
                    View view = this.m2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : G2;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i7;
                    int measuredHeight = view.getMeasuredHeight() + i8;
                    if (z2 && k(this.x1, this.k2)) {
                        int i9 = this.Z1;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    view.layout(i7, i8, measuredWidth, measuredHeight);
                }
                zdd zddVar = this.k2;
                if (zddVar != null && zddVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.A1 && j(this.t1);
                    View view2 = this.k2.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : G2;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.d2;
                    int measuredWidth2 = view2.getMeasuredWidth() + i10;
                    int measuredHeight2 = view2.getMeasuredHeight() + i11;
                    if (!z3 && this.k2.getSpinnerStyle() == obf.d) {
                        int i12 = this.Z1;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view2.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                zdd zddVar2 = this.l2;
                if (zddVar2 != null && zddVar2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.A1 && j(this.u1);
                    View view3 = this.l2.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : G2;
                    obf spinnerStyle = this.l2.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.e2;
                    if (this.L1 && this.M1 && this.z1 && this.m2 != null && this.l2.getSpinnerStyle() == obf.d && j(this.u1)) {
                        View view4 = this.m2.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == obf.h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.e2;
                    } else {
                        if (z4 || spinnerStyle == obf.g || spinnerStyle == obf.f) {
                            iMax = this.b2;
                        } else if (spinnerStyle.c && this.b < 0) {
                            iMax = Math.max(j(this.u1) ? -this.b : 0, 0);
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i13, measuredHeight3, view3.getMeasuredWidth() + i13, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x022b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x024c  */
    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int iMax;
        d64 d64Var;
        float f2;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.A1;
        int childCount = super.getChildCount();
        int i8 = 0;
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R.id.srl_tag))) {
                i4 = childCount;
            } else {
                zdd zddVar = this.k2;
                if (zddVar == null || zddVar.getView() != childAt) {
                    i4 = childCount;
                } else {
                    View view = this.k2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : G2;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax2 = this.Z1;
                    d64 d64Var2 = this.a2;
                    i4 = childCount;
                    if (d64Var2.a < d64.i.a) {
                        int i9 = layoutParams.height;
                        if (i9 > 0) {
                            int i10 = i9 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            d64 d64Var3 = d64.g;
                            if (d64Var2.canReplaceWith(d64Var3)) {
                                this.Z1 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.a2 = d64Var3;
                            }
                            iMax2 = i10;
                        } else if (i9 == -2 && (this.k2.getSpinnerStyle() != obf.h || !this.a2.b)) {
                            int iMax3 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax3, Integer.MIN_VALUE));
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax3) {
                                    d64 d64Var4 = this.a2;
                                    d64 d64Var5 = d64.e;
                                    if (d64Var4.canReplaceWith(d64Var5)) {
                                        this.Z1 = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.a2 = d64Var5;
                                    }
                                }
                                iMax2 = -1;
                            }
                        }
                    }
                    if (this.k2.getSpinnerStyle() == obf.h) {
                        iMax2 = View.MeasureSpec.getSize(i3);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.k2.getSpinnerStyle().c || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            iMax2 = Math.max(0, j(this.t1) ? this.b : 0);
                        }
                        i7 = -1;
                    }
                    if (iMax2 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax2 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), 1073741824));
                    }
                    d64 d64Var6 = this.a2;
                    if (!d64Var6.b) {
                        float f3 = this.f2;
                        if (f3 < 10.0f) {
                            f3 *= this.Z1;
                        }
                        this.a2 = d64Var6.notified();
                        this.k2.onInitialized(this.p2, this.Z1, (int) f3);
                    }
                    if (z && j(this.t1)) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                zdd zddVar2 = this.l2;
                if (zddVar2 == null || zddVar2.getView() != childAt) {
                    i5 = 0;
                } else {
                    View view2 = this.l2.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : G2;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i11 = this.b2;
                    d64 d64Var7 = this.c2;
                    if (d64Var7.a >= d64.i.a) {
                        iMax = i11;
                    } else {
                        int i12 = layoutParams2.height;
                        if (i12 > 0) {
                            i11 = marginLayoutParams2.bottomMargin + i12 + marginLayoutParams2.topMargin;
                            d64 d64Var8 = d64.g;
                            if (d64Var7.canReplaceWith(d64Var8)) {
                                this.b2 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.c2 = d64Var8;
                            }
                        } else if (i12 == -2 && (this.l2.getSpinnerStyle() != obf.h || !this.c2.b)) {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4) {
                                    d64 d64Var9 = this.c2;
                                    d64 d64Var10 = d64.e;
                                    if (d64Var9.canReplaceWith(d64Var10)) {
                                        this.b2 = measuredHeight3 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.c2 = d64Var10;
                                    }
                                }
                                iMax = -1;
                            }
                        }
                        iMax = i11;
                    }
                    if (this.l2.getSpinnerStyle() == obf.h) {
                        iMax = View.MeasureSpec.getSize(i3);
                    } else {
                        if (this.l2.getSpinnerStyle().c && !z) {
                            i5 = 0;
                            iMax = Math.max(0, j(this.u1) ? -this.b : 0);
                        }
                        if (iMax != -1) {
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                        }
                        d64Var = this.c2;
                        if (!d64Var.b) {
                            f2 = this.g2;
                            if (f2 < 10.0f) {
                                f2 *= this.b2;
                            }
                            this.c2 = d64Var.notified();
                            this.l2.onInitialized(this.p2, this.b2, (int) f2);
                        }
                        if (z && j(this.u1)) {
                            measuredWidth += view2.getMeasuredWidth();
                            measuredHeight += view2.getMeasuredHeight();
                        }
                    }
                    i5 = 0;
                    if (iMax != -1) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                    }
                    d64Var = this.c2;
                    if (!d64Var.b) {
                        f2 = this.g2;
                        if (f2 < 10.0f) {
                            f2 *= this.b2;
                        }
                        this.c2 = d64Var.notified();
                        this.l2.onInitialized(this.p2, this.b2, (int) f2);
                    }
                    if (z) {
                        measuredWidth += view2.getMeasuredWidth();
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                aed aedVar = this.m2;
                if (aedVar != null && aedVar.getView() == childAt) {
                    View view3 = this.m2.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : G2;
                    view3.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || ((this.k2 == null || !j(this.t1) || !k(this.x1, this.k2)) ? i5 : 1) == 0) ? i5 : this.Z1) + ((!z || ((this.l2 == null || !j(this.u1) || !k(this.y1, this.l2)) ? i5 : 1) == 0) ? i5 : this.b2), layoutParams3.height));
                    measuredWidth += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    measuredHeight += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i4;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i2), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i3));
        this.H = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedFling(@kya View view, float f2, float f3, boolean z) {
        return this.X1.dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedPreFling(@kya View view, float f2, float f3) {
        return (this.y2 && f3 > 0.0f) || o(-f3) || this.X1.dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedPreScroll(@kya View view, int i2, int i3, @kya int[] iArr) {
        int i4 = this.U1;
        int i5 = 0;
        if (i3 * i4 > 0) {
            if (Math.abs(i3) > Math.abs(this.U1)) {
                int i6 = this.U1;
                this.U1 = 0;
                i5 = i6;
            } else {
                this.U1 -= i3;
                i5 = i3;
            }
            l(this.U1);
        } else if (i3 > 0 && this.y2) {
            int i7 = i4 - i3;
            this.U1 = i7;
            l(i7);
            i5 = i3;
        }
        this.X1.dispatchNestedPreScroll(i2, i3 - i5, iArr, null);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScroll(@kya View view, int i2, int i3, int i4, int i5) {
        q8e q8eVar;
        ViewParent parent;
        q8e q8eVar2;
        boolean zDispatchNestedScroll = this.X1.dispatchNestedScroll(i2, i3, i4, i5, this.W1);
        int i6 = i5 + this.W1[1];
        if ((i6 < 0 && ((this.t1 || this.C1) && (this.U1 != 0 || (q8eVar2 = this.T1) == null || q8eVar2.canRefresh(this.m2.getView())))) || (i6 > 0 && ((this.u1 || this.C1) && (this.U1 != 0 || (q8eVar = this.T1) == null || q8eVar.canLoadMore(this.m2.getView()))))) {
            ged gedVar = this.r2;
            if (gedVar == ged.None || gedVar.e) {
                this.p2.setState(i6 > 0 ? ged.PullUpToLoad : ged.PullDownToRefresh);
                if (!zDispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.U1 - i6;
            this.U1 = i7;
            l(i7);
        }
        if (!this.y2 || i3 >= 0) {
            return;
        }
        this.y2 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScrollAccepted(@kya View view, @kya View view2, int i2) {
        this.Y1.onNestedScrollAccepted(view, view2, i2);
        this.X1.startNestedScroll(i2 & 2);
        this.U1 = this.b;
        this.V1 = true;
        i(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onStartNestedScroll(@kya View view, @kya View view2, int i2) {
        return isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0 && (this.C1 || this.t1 || this.u1);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onStopNestedScroll(@kya View view) {
        this.Y1.onStopNestedScroll(view);
        this.V1 = false;
        this.U1 = 0;
        n();
        this.X1.stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (vfh.isNestedScrollingEnabled(this.m2.getScrollableView())) {
            this.h1 = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // defpackage.fed
    public fed resetNoMoreData() {
        return setNoMoreData(false);
    }

    @Override // defpackage.fed
    public fed setDisableContentWhenLoading(boolean z) {
        this.K1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setDisableContentWhenRefresh(boolean z) {
        this.J1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setDragRate(float f2) {
        this.M = f2;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableAutoLoadMore(boolean z) {
        this.D1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableClipFooterWhenFixedBehind(boolean z) {
        this.w1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableClipHeaderWhenFixedBehind(boolean z) {
        this.v1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableFooterFollowWhenNoMoreData(boolean z) {
        this.z1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableFooterTranslationContent(boolean z) {
        this.y1 = z;
        this.P1 = true;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableHeaderTranslationContent(boolean z) {
        this.x1 = z;
        this.O1 = true;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableLoadMore(boolean z) {
        this.N1 = true;
        this.u1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.H1 = z;
        aed aedVar = this.m2;
        if (aedVar != null) {
            aedVar.setEnableLoadMoreWhenContentNotFull(z);
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableNestedScroll(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableOverScrollBounce(boolean z) {
        this.B1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableOverScrollDrag(boolean z) {
        this.C1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnablePureScrollMode(boolean z) {
        this.E1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableRefresh(boolean z) {
        this.t1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableScrollContentWhenLoaded(boolean z) {
        this.F1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setEnableScrollContentWhenRefreshed(boolean z) {
        this.G1 = z;
        return this;
    }

    @Override // defpackage.fed
    public fed setFixedFooterViewId(int i2) {
        this.j1 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setFixedHeaderViewId(int i2) {
        this.i1 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterHeight(float f2) {
        return setFooterHeightPx(p5f.dp2px(f2));
    }

    @Override // defpackage.fed
    public fed setFooterHeightPx(int i2) {
        if (i2 == this.b2) {
            return this;
        }
        d64 d64Var = this.c2;
        d64 d64Var2 = d64.l;
        if (d64Var.canReplaceWith(d64Var2)) {
            this.b2 = i2;
            zdd zddVar = this.l2;
            if (zddVar != null && this.x2 && this.c2.b) {
                obf spinnerStyle = zddVar.getSpinnerStyle();
                if (spinnerStyle != obf.h && !spinnerStyle.c) {
                    View view = this.l2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : G2;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.b2 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i3 = marginLayoutParams.leftMargin;
                    int measuredHeight = ((marginLayoutParams.topMargin + getMeasuredHeight()) - this.e2) - (spinnerStyle != obf.d ? this.b2 : 0);
                    view.layout(i3, measuredHeight, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + measuredHeight);
                }
                float f2 = this.g2;
                if (f2 < 10.0f) {
                    f2 *= this.b2;
                }
                this.c2 = d64Var2;
                this.l2.onInitialized(this.p2, this.b2, (int) f2);
            } else {
                this.c2 = d64.k;
            }
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterInsetStart(float f2) {
        this.e2 = p5f.dp2px(f2);
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterInsetStartPx(int i2) {
        this.e2 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterMaxDragRate(float f2) {
        this.g2 = f2;
        zdd zddVar = this.l2;
        if (zddVar == null || !this.x2) {
            this.c2 = this.c2.unNotify();
        } else {
            if (f2 < 10.0f) {
                f2 *= this.b2;
            }
            zddVar.onInitialized(this.p2, this.b2, (int) f2);
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterTranslationViewId(int i2) {
        this.l1 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setFooterTriggerRate(float f2) {
        this.i2 = f2;
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderHeight(float f2) {
        return setHeaderHeightPx(p5f.dp2px(f2));
    }

    @Override // defpackage.fed
    public fed setHeaderHeightPx(int i2) {
        if (i2 == this.Z1) {
            return this;
        }
        d64 d64Var = this.a2;
        d64 d64Var2 = d64.l;
        if (d64Var.canReplaceWith(d64Var2)) {
            this.Z1 = i2;
            zdd zddVar = this.k2;
            if (zddVar != null && this.x2 && this.a2.b) {
                obf spinnerStyle = zddVar.getSpinnerStyle();
                if (spinnerStyle != obf.h && !spinnerStyle.c) {
                    View view = this.k2.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : G2;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.Z1 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i3 = marginLayoutParams.leftMargin;
                    int i4 = (marginLayoutParams.topMargin + this.d2) - (spinnerStyle == obf.d ? this.Z1 : 0);
                    view.layout(i3, i4, view.getMeasuredWidth() + i3, view.getMeasuredHeight() + i4);
                }
                float f2 = this.f2;
                if (f2 < 10.0f) {
                    f2 *= this.Z1;
                }
                this.a2 = d64Var2;
                this.k2.onInitialized(this.p2, this.Z1, (int) f2);
            } else {
                this.a2 = d64.k;
            }
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderInsetStart(float f2) {
        this.d2 = p5f.dp2px(f2);
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderInsetStartPx(int i2) {
        this.d2 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderMaxDragRate(float f2) {
        this.f2 = f2;
        zdd zddVar = this.k2;
        if (zddVar == null || !this.x2) {
            this.a2 = this.a2.unNotify();
        } else {
            if (f2 < 10.0f) {
                f2 *= this.Z1;
            }
            zddVar.onInitialized(this.p2, this.Z1, (int) f2);
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderTranslationViewId(int i2) {
        this.k1 = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setHeaderTriggerRate(float f2) {
        this.h2 = f2;
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.I1 = z;
        this.X1.setNestedScrollingEnabled(z);
    }

    @Override // defpackage.fed
    public fed setNoMoreData(boolean z) {
        ged gedVar = this.q2;
        if (gedVar == ged.Refreshing && z) {
            finishRefreshWithNoMoreData();
        } else if (gedVar == ged.Loading && z) {
            finishLoadMoreWithNoMoreData();
        } else if (this.L1 != z) {
            this.L1 = z;
            zdd zddVar = this.l2;
            if (zddVar instanceof ced) {
                if (((ced) zddVar).setNoMoreData(z)) {
                    this.M1 = true;
                    if (this.L1 && this.z1 && this.b > 0 && this.l2.getSpinnerStyle() == obf.d && j(this.u1) && k(this.t1, this.k2)) {
                        this.l2.getView().setTranslationY(this.b);
                    }
                } else {
                    this.M1 = false;
                    new RuntimeException("Footer:" + this.l2 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setOnLoadMoreListener(qmb qmbVar) {
        this.R1 = qmbVar;
        this.u1 = this.u1 || !(this.N1 || qmbVar == null);
        return this;
    }

    @Override // defpackage.fed
    public fed setOnMultiListener(wmb wmbVar) {
        this.S1 = wmbVar;
        return this;
    }

    @Override // defpackage.fed
    public fed setOnRefreshListener(nnb nnbVar) {
        this.Q1 = nnbVar;
        return this;
    }

    @Override // defpackage.fed
    public fed setOnRefreshLoadMoreListener(onb onbVar) {
        this.Q1 = onbVar;
        this.R1 = onbVar;
        this.u1 = this.u1 || !(this.N1 || onbVar == null);
        return this;
    }

    @Override // defpackage.fed
    public fed setPrimaryColors(@m92 int... iArr) {
        zdd zddVar = this.k2;
        if (zddVar != null) {
            zddVar.setPrimaryColors(iArr);
        }
        zdd zddVar2 = this.l2;
        if (zddVar2 != null) {
            zddVar2.setPrimaryColors(iArr);
        }
        this.s1 = iArr;
        return this;
    }

    @Override // defpackage.fed
    public fed setPrimaryColorsId(@ba2 int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = gx2.getColor(getContext(), iArr[i2]);
        }
        setPrimaryColors(iArr2);
        return this;
    }

    @Override // defpackage.fed
    public fed setReboundDuration(int i2) {
        this.f = i2;
        return this;
    }

    @Override // defpackage.fed
    public fed setReboundInterpolator(@kya Interpolator interpolator) {
        this.r1 = interpolator;
        return this;
    }

    @Override // defpackage.fed
    public fed setRefreshContent(@kya View view) {
        return setRefreshContent(view, 0, 0);
    }

    @Override // defpackage.fed
    public fed setRefreshFooter(@kya ced cedVar) {
        return setRefreshFooter(cedVar, 0, 0);
    }

    @Override // defpackage.fed
    public fed setRefreshHeader(@kya ded dedVar) {
        return setRefreshHeader(dedVar, 0, 0);
    }

    @Override // defpackage.fed
    public fed setScrollBoundaryDecider(q8e q8eVar) {
        this.T1 = q8eVar;
        aed aedVar = this.m2;
        if (aedVar != null) {
            aedVar.setScrollBoundaryDecider(q8eVar);
        }
        return this;
    }

    public void setStateDirectLoading(boolean z) {
        ged gedVar = this.q2;
        ged gedVar2 = ged.Loading;
        if (gedVar != gedVar2) {
            this.s2 = System.currentTimeMillis();
            this.y2 = true;
            m(gedVar2);
            qmb qmbVar = this.R1;
            if (qmbVar != null) {
                if (z) {
                    qmbVar.onLoadMore(this);
                }
            } else if (this.S1 == null) {
                finishLoadMore(2000);
            }
            zdd zddVar = this.l2;
            if (zddVar != null) {
                float f2 = this.g2;
                if (f2 < 10.0f) {
                    f2 *= this.b2;
                }
                zddVar.onStartAnimator(this, this.b2, (int) f2);
            }
            wmb wmbVar = this.S1;
            if (wmbVar == null || !(this.l2 instanceof ced)) {
                return;
            }
            if (z) {
                wmbVar.onLoadMore(this);
            }
            float f3 = this.g2;
            if (f3 < 10.0f) {
                f3 *= this.b2;
            }
            this.S1.onFooterStartAnimator((ced) this.l2, this.b2, (int) f3);
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        m(ged.LoadReleased);
        ValueAnimator valueAnimatorAnimSpinner = this.p2.animSpinner(-this.b2);
        if (valueAnimatorAnimSpinner != null) {
            valueAnimatorAnimSpinner.addListener(bVar);
        }
        zdd zddVar = this.l2;
        if (zddVar != null) {
            float f2 = this.g2;
            if (f2 < 10.0f) {
                f2 *= this.b2;
            }
            zddVar.onReleased(this, this.b2, (int) f2);
        }
        wmb wmbVar = this.S1;
        if (wmbVar != null) {
            zdd zddVar2 = this.l2;
            if (zddVar2 instanceof ced) {
                float f3 = this.g2;
                if (f3 < 10.0f) {
                    f3 *= this.b2;
                }
                wmbVar.onFooterReleased((ced) zddVar2, this.b2, (int) f3);
            }
        }
        if (valueAnimatorAnimSpinner == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        m(ged.RefreshReleased);
        ValueAnimator valueAnimatorAnimSpinner = this.p2.animSpinner(this.Z1);
        if (valueAnimatorAnimSpinner != null) {
            valueAnimatorAnimSpinner.addListener(cVar);
        }
        zdd zddVar = this.k2;
        if (zddVar != null) {
            float f2 = this.f2;
            if (f2 < 10.0f) {
                f2 *= this.Z1;
            }
            zddVar.onReleased(this, this.Z1, (int) f2);
        }
        wmb wmbVar = this.S1;
        if (wmbVar != null) {
            zdd zddVar2 = this.k2;
            if (zddVar2 instanceof ded) {
                float f3 = this.f2;
                if (f3 < 10.0f) {
                    f3 *= this.Z1;
                }
                wmbVar.onHeaderReleased((ded) zddVar2, this.Z1, (int) f3);
            }
        }
        if (valueAnimatorAnimSpinner == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(ged gedVar) {
        ged gedVar2 = this.q2;
        if (gedVar2.d && gedVar2.a != gedVar.a) {
            m(ged.None);
        }
        if (this.r2 != gedVar) {
            this.r2 = gedVar;
        }
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 300;
        this.f = 300;
        this.M = 0.5f;
        this.N = 'n';
        this.i1 = -1;
        this.j1 = -1;
        this.k1 = -1;
        this.l1 = -1;
        this.t1 = true;
        this.u1 = false;
        this.v1 = true;
        this.w1 = true;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = true;
        this.B1 = true;
        this.C1 = false;
        this.D1 = true;
        this.E1 = false;
        this.F1 = true;
        this.G1 = true;
        this.H1 = true;
        this.I1 = true;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = false;
        this.N1 = false;
        this.O1 = false;
        this.P1 = false;
        this.W1 = new int[2];
        this.X1 = new zta(this);
        this.Y1 = new dua(this);
        d64 d64Var = d64.c;
        this.a2 = d64Var;
        this.c2 = d64Var;
        this.f2 = 2.5f;
        this.g2 = 2.5f;
        this.h2 = 1.0f;
        this.i2 = 1.0f;
        this.j2 = 0.16666667f;
        this.p2 = new n();
        ged gedVar = ged.None;
        this.q2 = gedVar;
        this.r2 = gedVar;
        this.s2 = 0L;
        this.t2 = 0;
        this.u2 = 0;
        this.y2 = false;
        this.z2 = false;
        this.A2 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o2 = new Handler(Looper.getMainLooper());
        this.p1 = new Scroller(context);
        this.q1 = VelocityTracker.obtain();
        this.m = context.getResources().getDisplayMetrics().heightPixels;
        this.r1 = new p5f(p5f.b);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.m1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.n1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.b2 = p5f.dp2px(60.0f);
        this.Z1 = p5f.dp2px(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        ps3 ps3Var = F2;
        if (ps3Var != null) {
            ps3Var.initialize(context, this);
        }
        this.M = typedArrayObtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlDragRate, this.M);
        this.f2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.f2);
        this.g2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.g2);
        this.h2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.h2);
        this.i2 = typedArrayObtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.i2);
        this.t1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableRefresh, this.t1);
        this.f = typedArrayObtainStyledAttributes.getInt(R.styleable.SmartRefreshLayout_srlReboundDuration, this.f);
        this.u1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.u1);
        this.Z1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderHeight, this.Z1);
        this.b2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterHeight, this.b2);
        this.d2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.d2);
        this.e2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.e2);
        this.J1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.J1);
        this.K1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.K1);
        this.x1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.x1);
        this.y1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.y1);
        this.A1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.A1);
        this.D1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.D1);
        this.B1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.B1);
        this.E1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.E1);
        this.F1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.F1);
        this.G1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.G1);
        this.H1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.H1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.z1);
        this.z1 = z;
        this.z1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.v1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.v1);
        this.w1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.w1);
        this.C1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.C1);
        this.i1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.i1);
        this.j1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.j1);
        this.k1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.k1);
        this.l1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.l1);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.I1);
        this.I1 = z2;
        this.X1.setNestedScrollingEnabled(z2);
        this.N1 = this.N1 || typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableLoadMore);
        this.O1 = this.O1 || typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent);
        this.P1 = this.P1 || typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent);
        this.a2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight) ? d64.i : this.a2;
        this.c2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight) ? d64.i : this.c2;
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.s1 = new int[]{color2, color};
            } else {
                this.s1 = new int[]{color2};
            }
        } else if (color != 0) {
            this.s1 = new int[]{0, color};
        }
        if (this.E1 && !this.N1 && !this.u1) {
            this.u1 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // defpackage.fed
    public boolean autoLoadMore(int i2) {
        return autoLoadMore(i2, this.f, (this.g2 + this.i2) / 2.0f, false);
    }

    @Override // defpackage.fed
    public boolean autoRefresh(int i2) {
        return autoRefresh(i2, this.f, (this.f2 + this.h2) / 2.0f, false);
    }

    @Override // defpackage.fed
    public fed finishLoadMore(int i2) {
        return finishLoadMore(i2, true, false);
    }

    @Override // defpackage.fed
    public fed finishRefresh(int i2) {
        return finishRefresh(i2, true, Boolean.FALSE);
    }

    @Override // defpackage.fed
    public fed setRefreshContent(@kya View view, int i2, int i3) {
        aed aedVar = this.m2;
        if (aedVar != null) {
            super.removeView(aedVar.getView());
        }
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -1;
        }
        m mVar = new m(i2, i3);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof m) {
            mVar = (m) layoutParams;
        }
        super.addView(view, getChildCount(), mVar);
        this.m2 = new bed(view);
        if (this.x2) {
            View viewFindViewById = findViewById(this.i1);
            View viewFindViewById2 = findViewById(this.j1);
            this.m2.setScrollBoundaryDecider(this.T1);
            this.m2.setEnableLoadMoreWhenContentNotFull(this.H1);
            this.m2.setUpComponent(this.p2, viewFindViewById, viewFindViewById2);
        }
        zdd zddVar = this.k2;
        if (zddVar != null && zddVar.getSpinnerStyle().b) {
            super.bringChildToFront(this.k2.getView());
        }
        zdd zddVar2 = this.l2;
        if (zddVar2 != null && zddVar2.getSpinnerStyle().b) {
            super.bringChildToFront(this.l2.getView());
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setRefreshFooter(@kya ced cedVar, int i2, int i3) {
        zdd zddVar;
        zdd zddVar2 = this.l2;
        if (zddVar2 != null) {
            super.removeView(zddVar2.getView());
        }
        this.l2 = cedVar;
        this.y2 = false;
        this.u2 = 0;
        this.M1 = false;
        this.w2 = false;
        this.c2 = d64.c;
        this.u1 = !this.N1 || this.u1;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        m mVar = new m(i2, i3);
        ViewGroup.LayoutParams layoutParams = cedVar.getView().getLayoutParams();
        if (layoutParams instanceof m) {
            mVar = (m) layoutParams;
        }
        if (this.l2.getSpinnerStyle().b) {
            super.addView(this.l2.getView(), getChildCount(), mVar);
        } else {
            super.addView(this.l2.getView(), 0, mVar);
        }
        int[] iArr = this.s1;
        if (iArr != null && (zddVar = this.l2) != null) {
            zddVar.setPrimaryColors(iArr);
        }
        return this;
    }

    @Override // defpackage.fed
    public fed setRefreshHeader(@kya ded dedVar, int i2, int i3) {
        zdd zddVar;
        zdd zddVar2 = this.k2;
        if (zddVar2 != null) {
            super.removeView(zddVar2.getView());
        }
        this.k2 = dedVar;
        this.t2 = 0;
        this.v2 = false;
        this.a2 = d64.c;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        m mVar = new m(i2, i3);
        ViewGroup.LayoutParams layoutParams = dedVar.getView().getLayoutParams();
        if (layoutParams instanceof m) {
            mVar = (m) layoutParams;
        }
        if (this.k2.getSpinnerStyle().b) {
            super.addView(this.k2.getView(), getChildCount(), mVar);
        } else {
            super.addView(this.k2.getView(), 0, mVar);
        }
        int[] iArr = this.s1;
        if (iArr != null && (zddVar = this.k2) != null) {
            zddVar.setPrimaryColors(iArr);
        }
        return this;
    }

    @Override // defpackage.fed
    public boolean autoLoadMore(int i2, int i3, float f2, boolean z) {
        if (this.q2 != ged.None || !j(this.u1) || this.L1) {
            return false;
        }
        j jVar = new j(i3, f2, z);
        setViceState(ged.Loading);
        if (i2 > 0) {
            this.o2.postDelayed(jVar, i2);
            return true;
        }
        jVar.run();
        return true;
    }

    @Override // defpackage.fed
    public boolean autoRefresh(int i2, int i3, float f2, boolean z) {
        if (this.q2 != ged.None || !j(this.t1)) {
            return false;
        }
        i iVar = new i(i3, f2, z);
        setViceState(ged.Refreshing);
        if (i2 > 0) {
            this.o2.postDelayed(iVar, i2);
            return true;
        }
        iVar.run();
        return true;
    }

    @Override // defpackage.fed
    public fed finishLoadMore(boolean z) {
        return finishLoadMore(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.s2))), 300) << 16 : 0, z, false);
    }

    @Override // defpackage.fed
    public fed finishRefresh(boolean z) {
        if (z) {
            return finishRefresh(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.s2))), 300) << 16, true, Boolean.FALSE);
        }
        return finishRefresh(0, false, null);
    }

    @Override // defpackage.fed
    public fed finishLoadMore(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.o2.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    @Override // defpackage.fed
    public fed finishRefresh(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.o2.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public static class m extends ViewGroup.MarginLayoutParams {
        public int a;
        public obf b;

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.a);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
                this.b = obf.i[typedArrayObtainStyledAttributes.getInt(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, obf.d.a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public m(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }
}
