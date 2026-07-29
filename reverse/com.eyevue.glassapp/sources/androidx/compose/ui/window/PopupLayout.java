package androidx.compose.ui.window;

import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AbstractComposeView;
import defpackage.ah8;
import defpackage.anc;
import defpackage.bff;
import defpackage.bnc;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.el2;
import defpackage.enc;
import defpackage.fnc;
import defpackage.gdd;
import defpackage.gjh;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.hu7;
import defpackage.i8e;
import defpackage.ijh;
import defpackage.ixa;
import defpackage.j7f;
import defpackage.jm2;
import defpackage.jn2;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.kib;
import defpackage.mkh;
import defpackage.mu;
import defpackage.nrf;
import defpackage.o7f;
import defpackage.oad;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.ri8;
import defpackage.rih;
import defpackage.rk2;
import defpackage.ru7;
import defpackage.rzg;
import defpackage.s00;
import defpackage.si8;
import defpackage.su7;
import defpackage.t08;
import defpackage.t7f;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.xu7;
import defpackage.yf4;
import defpackage.yu7;
import defpackage.zmc;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,980:1\n148#2:981\n1#3:982\n81#4:983\n107#4,2:984\n81#4:986\n107#4,2:987\n81#4:989\n81#4:990\n107#4,2:991\n26#5:993\n26#5:994\n26#5:995\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n*L\n510#1:981\n499#1:983\n499#1:984,2\n500#1:986\n500#1:987,2\n504#1:989\n556#1:990\n556#1:991,2\n619#1:993\n625#1:994\n743#1:995\n*E\n"})
@ddf(parameters = 0)
@nrf({"ViewConstructor"})
public final class PopupLayout extends AbstractComposeView implements rih {

    @dza
    public static final c v1 = new c(null);
    public static final int w1 = 8;

    @dza
    public static final gm6<PopupLayout, u1h> x1 = b.a;

    @k1b
    public dm6<u1h> H;

    @dza
    public fnc L;

    @dza
    public String M;

    @dza
    public final View N;

    @dza
    public final zmc Q;

    @dza
    public final WindowManager g1;

    @dza
    public final WindowManager.LayoutParams h1;

    @dza
    public enc i1;

    @dza
    public ti8 j1;

    @dza
    public final jqa k1;

    @dza
    public final jqa l1;

    @k1b
    public ru7 m1;

    @dza
    public final bff n1;
    public final float o1;

    @dza
    public final Rect p1;

    @dza
    public final t7f q1;

    @k1b
    public Object r1;

    @dza
    public final jqa s1;
    public boolean t1;

    @dza
    public final int[] u1;

    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@dza View view, @dza Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    public static final class b extends ah8 implements gm6<PopupLayout, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(PopupLayout popupLayout) {
            invoke2(popupLayout);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.updatePosition();
            }
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        private c() {
        }
    }

    public static final class d extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(2);
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            PopupLayout.this.Content(jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @p9f({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout$canCalculatePosition$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,980:1\n1#2:981\n*E\n"})
    public static final class f extends ah8 implements dm6<Boolean> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            ri8 parentLayoutCoordinates = PopupLayout.this.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.isAttached()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || PopupLayout.this.m728getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    public static final class g extends ah8 implements gm6<dm6<? extends u1h>, u1h> {
        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dm6<? extends u1h> dm6Var) {
            invoke2((dm6<u1h>) dm6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza final dm6<u1h> dm6Var) {
            Handler handler = PopupLayout.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                dm6Var.invoke();
                return;
            }
            Handler handler2 = PopupLayout.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: ymc
                    @Override // java.lang.Runnable
                    public final void run() {
                        dm6Var.invoke();
                    }
                });
            }
        }
    }

    public static final class h extends ah8 implements dm6<u1h> {
        public final /* synthetic */ gdd.g a;
        public final /* synthetic */ PopupLayout b;
        public final /* synthetic */ ru7 c;
        public final /* synthetic */ long d;
        public final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(gdd.g gVar, PopupLayout popupLayout, ru7 ru7Var, long j, long j2) {
            super(0);
            this.a = gVar;
            this.b = popupLayout;
            this.c = ru7Var;
            this.d = j;
            this.e = j2;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.a = this.b.getPositionProvider().mo1716calculatePositionllwVHH4(this.c, this.d, this.b.getParentLayoutDirection(), this.e);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PopupLayout(dm6 dm6Var, fnc fncVar, String str, View view, cz3 cz3Var, enc encVar, UUID uuid, zmc zmcVar, int i, oo3 oo3Var) {
        zmc ancVar;
        if ((i & 128) != 0) {
            ancVar = Build.VERSION.SDK_INT >= 29 ? new anc() : new bnc();
        } else {
            ancVar = zmcVar;
        }
        this(dm6Var, fncVar, str, view, cz3Var, encVar, uuid, ancVar);
    }

    private final WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = mu.flagsWithSecureFlagInherited(this.L, mu.isFlagSecureEnabled(this.N));
        layoutParams.type = 1002;
        layoutParams.token = this.N.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.N.getContext().getResources().getString(R.string.default_popup_window_title));
        return layoutParams;
    }

    private final wm6<jm2, Integer, u1h> getContent() {
        return (wm6) this.s1.getValue();
    }

    private final int getDisplayHeight() {
        return Math.round(getContext().getResources().getConfiguration().screenHeightDp * getContext().getResources().getDisplayMetrics().density);
    }

    private final int getDisplayWidth() {
        return Math.round(getContext().getResources().getConfiguration().screenWidthDp * getContext().getResources().getDisplayMetrics().density);
    }

    @mkh
    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ri8 getParentLayoutCoordinates() {
        return (ri8) this.l1.getValue();
    }

    private final void maybeRegisterBackCallback() {
        if (!this.L.getDismissOnBackPress() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.r1 == null) {
            this.r1 = s00.createBackCallback(this.H);
        }
        s00.maybeRegisterBackCallback(this, this.r1);
    }

    private final void maybeUnregisterBackCallback() {
        if (Build.VERSION.SDK_INT >= 33) {
            s00.maybeUnregisterBackCallback(this, this.r1);
        }
        this.r1 = null;
    }

    private final void setContent(wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.s1.setValue(wm6Var);
    }

    private final void setParentLayoutCoordinates(ri8 ri8Var) {
        this.l1.setValue(ri8Var);
    }

    private final void superSetLayoutDirection(ti8 ti8Var) {
        int i = e.a[ti8Var.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new ixa();
        }
        super.setLayoutDirection(i2);
    }

    private final void updatePopupProperties(fnc fncVar) {
        if (t08.areEqual(this.L, fncVar)) {
            return;
        }
        if (fncVar.getUsePlatformDefaultWidth() && !this.L.getUsePlatformDefaultWidth()) {
            WindowManager.LayoutParams layoutParams = this.h1;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.L = fncVar;
        this.h1.flags = mu.flagsWithSecureFlagInherited(fncVar, mu.isFlagSecureEnabled(this.N));
        this.Q.updateViewLayout(this.g1, this, this.h1);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @rzg
    @rk2
    public void Content(@k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-857613600);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-857613600, i2, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            getContent().invoke(jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new d(i));
        }
    }

    public final void dismiss() {
        gjh.set(this, null);
        this.g1.removeViewImmediate(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@dza KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() == 4 && this.L.getDismissOnBackPress()) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                dm6<u1h> dm6Var = this.H;
                if (dm6Var != null) {
                    dm6Var.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.n1.getValue()).booleanValue();
    }

    @dza
    public final WindowManager.LayoutParams getParams$ui_release() {
        return this.h1;
    }

    @dza
    public final ti8 getParentLayoutDirection() {
        return this.j1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final xu7 m728getPopupContentSizebOM6tXw() {
        return (xu7) this.k1.getValue();
    }

    @dza
    public final enc getPositionProvider() {
        return this.i1;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.t1;
    }

    @Override // defpackage.rih
    @dza
    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    @dza
    public final String getTestTag() {
        return this.M;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnLayout$ui_release(boolean z, int i, int i2, int i3, int i4) {
        View childAt;
        super.internalOnLayout$ui_release(z, i, i2, i3, i4);
        if (this.L.getUsePlatformDefaultWidth() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.h1.width = childAt.getMeasuredWidth();
        this.h1.height = childAt.getMeasuredHeight();
        this.Q.updateViewLayout(this.g1, this, this.h1);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnMeasure$ui_release(int i, int i2) {
        if (this.L.getUsePlatformDefaultWidth()) {
            super.internalOnMeasure$ui_release(i, i2);
        } else {
            super.internalOnMeasure$ui_release(View.MeasureSpec.makeMeasureSpec(getDisplayWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getDisplayHeight(), Integer.MIN_VALUE));
        }
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q1.start();
        maybeRegisterBackCallback();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.q1.stop();
        this.q1.clear();
        maybeUnregisterBackCallback();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@k1b MotionEvent motionEvent) {
        if (!this.L.getDismissOnClickOutside()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            dm6<u1h> dm6Var = this.H;
            if (dm6Var != null) {
                dm6Var.invoke();
            }
            return true;
        }
        if (motionEvent == null || motionEvent.getAction() != 4) {
            return super.onTouchEvent(motionEvent);
        }
        dm6<u1h> dm6Var2 = this.H;
        if (dm6Var2 != null) {
            dm6Var2.invoke();
        }
        return true;
    }

    public final void pollForLocationOnScreenChange() {
        int[] iArr = this.u1;
        int i = iArr[0];
        int i2 = iArr[1];
        this.N.getLocationOnScreen(iArr);
        int[] iArr2 = this.u1;
        if (i == iArr2[0] && i2 == iArr2[1]) {
            return;
        }
        updateParentBounds$ui_release();
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public final void setParentLayoutDirection(@dza ti8 ti8Var) {
        this.j1 = ti8Var;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m729setPopupContentSizefhxjrPA(@k1b xu7 xu7Var) {
        this.k1.setValue(xu7Var);
    }

    public final void setPositionProvider(@dza enc encVar) {
        this.i1 = encVar;
    }

    public final void setTestTag(@dza String str) {
        this.M = str;
    }

    public final void show() {
        this.g1.addView(this, this.h1);
    }

    public final void updateParameters(@k1b dm6<u1h> dm6Var, @dza fnc fncVar, @dza String str, @dza ti8 ti8Var) {
        this.H = dm6Var;
        this.M = str;
        updatePopupProperties(fncVar);
        superSetLayoutDirection(ti8Var);
    }

    @mkh
    public final void updateParentBounds$ui_release() {
        ri8 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.isAttached()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jMo1626getSizeYbymL2g = parentLayoutCoordinates.mo1626getSizeYbymL2g();
            long jPositionInWindow = si8.positionInWindow(parentLayoutCoordinates);
            ru7 ru7VarM4429IntRectVbeCjmY = su7.m4429IntRectVbeCjmY(hu7.IntOffset(Math.round(kib.m2899getXimpl(jPositionInWindow)), Math.round(kib.m2900getYimpl(jPositionInWindow))), jMo1626getSizeYbymL2g);
            if (t08.areEqual(ru7VarM4429IntRectVbeCjmY, this.m1)) {
                return;
            }
            this.m1 = ru7VarM4429IntRectVbeCjmY;
            updatePosition();
        }
    }

    public final void updateParentLayoutCoordinates(@dza ri8 ri8Var) {
        setParentLayoutCoordinates(ri8Var);
        updateParentBounds$ui_release();
    }

    public final void updatePosition() {
        xu7 xu7VarM728getPopupContentSizebOM6tXw;
        ru7 ru7Var = this.m1;
        if (ru7Var == null || (xu7VarM728getPopupContentSizebOM6tXw = m728getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long jM5252unboximpl = xu7VarM728getPopupContentSizebOM6tXw.m5252unboximpl();
        Rect rect = this.p1;
        this.Q.getWindowVisibleDisplayFrame(this.N, rect);
        ru7 intBounds = mu.toIntBounds(rect);
        long jIntSize = yu7.IntSize(intBounds.getWidth(), intBounds.getHeight());
        gdd.g gVar = new gdd.g();
        gVar.a = gu7.b.m2089getZeronOccac();
        this.q1.observeReads(this, x1, new h(gVar, this, ru7Var, jIntSize, jM5252unboximpl));
        this.h1.x = gu7.m2079getXimpl(gVar.a);
        this.h1.y = gu7.m2080getYimpl(gVar.a);
        if (this.L.getExcludeFromSystemGesture()) {
            this.Q.setGestureExclusionRects(this, xu7.m5248getWidthimpl(jIntSize), xu7.m5247getHeightimpl(jIntSize));
        }
        this.Q.updateViewLayout(this.g1, this, this.h1);
    }

    public final void setContent(@dza jn2 jn2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        setParentCompositionContext(jn2Var);
        setContent(wm6Var);
        this.t1 = true;
    }

    public PopupLayout(@k1b dm6<u1h> dm6Var, @dza fnc fncVar, @dza String str, @dza View view, @dza cz3 cz3Var, @dza enc encVar, @dza UUID uuid, @dza zmc zmcVar) {
        super(view.getContext(), null, 0, 6, null);
        this.H = dm6Var;
        this.L = fncVar;
        this.M = str;
        this.N = view;
        this.Q = zmcVar;
        Object systemService = view.getContext().getSystemService("window");
        t08.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.g1 = (WindowManager) systemService;
        this.h1 = createLayoutParams();
        this.i1 = encVar;
        this.j1 = ti8.Ltr;
        this.k1 = o7f.mutableStateOf$default(null, null, 2, null);
        this.l1 = o7f.mutableStateOf$default(null, null, 2, null);
        this.n1 = j7f.derivedStateOf(new f());
        float fM5426constructorimpl = yf4.m5426constructorimpl(8);
        this.o1 = fM5426constructorimpl;
        this.p1 = new Rect();
        this.q1 = new t7f(new g());
        setId(android.R.id.content);
        gjh.set(this, gjh.get(view));
        ijh.set(this, ijh.get(view));
        androidx.savedstate.a.set(this, androidx.savedstate.a.get(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(cz3Var.mo648toPx0680j_4(fM5426constructorimpl));
        setOutlineProvider(new a());
        this.s1 = o7f.mutableStateOf$default(el2.a.m1697getLambda1$ui_release(), null, 2, null);
        this.u1 = new int[2];
    }
}
