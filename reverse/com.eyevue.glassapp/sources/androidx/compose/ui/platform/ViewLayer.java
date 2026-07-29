package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import defpackage.ah8;
import defpackage.aq;
import defpackage.aqa;
import defpackage.ci8;
import defpackage.cp1;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dx6;
import defpackage.dza;
import defpackage.ehh;
import defpackage.ftb;
import defpackage.gu7;
import defpackage.gx6;
import defpackage.hhh;
import defpackage.ih5;
import defpackage.k1b;
import defpackage.kib;
import defpackage.la4;
import defpackage.lb8;
import defpackage.nq9;
import defpackage.nrf;
import defpackage.oo3;
import defpackage.p92;
import defpackage.p9f;
import defpackage.smd;
import defpackage.t08;
import defpackage.u1h;
import defpackage.w1c;
import defpackage.wm6;
import defpackage.wp1;
import defpackage.xrb;
import defpackage.xu7;
import defpackage.zcd;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer\n+ 2 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n*L\n1#1,495:1\n47#2,5:496\n*S KotlinDebug\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer\n*L\n310#1:496,5\n*E\n"})
public final class ViewLayer extends View implements ftb, dx6 {

    @dza
    public static final c h1 = new c(null);
    public static final int i1 = 8;

    @dza
    public static final wm6<View, Matrix, u1h> j1 = b.a;

    @dza
    public static final ViewOutlineProvider k1 = new a();

    @k1b
    public static Method l1;

    @k1b
    public static Field m1;
    public static boolean n1;
    public static boolean o1;
    public boolean C;
    public boolean F;

    @dza
    public final wp1 H;

    @dza
    public final ci8<View> L;
    public long M;
    public boolean N;
    public final long Q;

    @dza
    public final AndroidComposeView a;

    @dza
    public final DrawChildContainer b;

    @k1b
    public wm6<? super cp1, ? super gx6, u1h> c;

    @k1b
    public dm6<u1h> d;

    @dza
    public final xrb e;
    public boolean f;
    public int g1;

    @k1b
    public Rect m;

    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(@dza View view, @dza Outline outline) {
            t08.checkNotNull(view, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            Outline androidOutline = ((ViewLayer) view).e.getAndroidOutline();
            t08.checkNotNull(androidOutline);
            outline.set(androidOutline);
        }
    }

    public static final class b extends ah8 implements wm6<View, Matrix, u1h> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(View view, Matrix matrix) {
            invoke2(view, matrix);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza View view, @dza Matrix matrix) {
            matrix.set(view.getMatrix());
        }
    }

    @p9f({"SMAP\nViewLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer$Companion\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,495:1\n26#2:496\n*S KotlinDebug\n*F\n+ 1 ViewLayer.android.kt\nandroidx/compose/ui/platform/ViewLayer$Companion\n*L\n450#1:496\n*E\n"})
    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        public final boolean getHasRetrievedMethod() {
            return ViewLayer.n1;
        }

        @dza
        public final ViewOutlineProvider getOutlineProvider() {
            return ViewLayer.k1;
        }

        public final boolean getShouldUseDispatchDraw() {
            return ViewLayer.o1;
        }

        public final void setShouldUseDispatchDraw$ui_release(boolean z) {
            ViewLayer.o1 = z;
        }

        @nrf({"BanUncheckedReflection"})
        public final void updateDisplayList(@dza View view) {
            try {
                if (!getHasRetrievedMethod()) {
                    ViewLayer.n1 = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        ViewLayer.l1 = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                        ViewLayer.m1 = View.class.getDeclaredField("mRecreateDisplayList");
                    } else {
                        ViewLayer.l1 = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                        ViewLayer.m1 = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                    }
                    Method method = ViewLayer.l1;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                    Field field = ViewLayer.m1;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                }
                Field field2 = ViewLayer.m1;
                if (field2 != null) {
                    field2.setBoolean(view, true);
                }
                Method method2 = ViewLayer.l1;
                if (method2 != null) {
                    method2.invoke(view, null);
                }
            } catch (Throwable unused) {
                setShouldUseDispatchDraw$ui_release(true);
            }
        }

        private c() {
        }
    }

    @smd(29)
    public static final class d {

        @dza
        public static final d a = new d();

        private d() {
        }

        @lb8
        @la4
        public static final long getUniqueDrawingId(@dza View view) {
            return view.getUniqueDrawingId();
        }
    }

    public ViewLayer(@dza AndroidComposeView androidComposeView, @dza DrawChildContainer drawChildContainer, @dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        super(androidComposeView.getContext());
        this.a = androidComposeView;
        this.b = drawChildContainer;
        this.c = wm6Var;
        this.d = dm6Var;
        this.e = new xrb();
        this.H = new wp1();
        this.L = new ci8<>(j1);
        this.M = androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ();
        this.N = true;
        setWillNotDraw(false);
        drawChildContainer.addView(this);
        this.Q = View.generateViewId();
    }

    private final w1c getManualClipPath() {
        if (!getClipToOutline() || this.e.getOutlineClipSupported()) {
            return null;
        }
        return this.e.getClipPath();
    }

    private final void resetClipBounds() {
        Rect rect;
        if (this.f) {
            Rect rect2 = this.m;
            if (rect2 == null) {
                this.m = new Rect(0, 0, getWidth(), getHeight());
            } else {
                t08.checkNotNull(rect2);
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.m;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    private final void setInvalidated(boolean z) {
        if (z != this.C) {
            this.C = z;
            this.a.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    private final void updateOutlineResolver() {
        setOutlineProvider(this.e.getAndroidOutline() != null ? k1 : null);
    }

    @Override // defpackage.ftb
    public void destroy() {
        setInvalidated(false);
        this.a.requestClearInvalidObservations();
        this.c = null;
        this.d = null;
        this.a.recycle$ui_release(this);
        this.b.removeViewInLayout(this);
    }

    @Override // android.view.View
    public void dispatchDraw(@dza Canvas canvas) {
        boolean z;
        wp1 wp1Var = this.H;
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas(canvas);
        aq androidCanvas = wp1Var.getAndroidCanvas();
        if (getManualClipPath() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            androidCanvas.save();
            this.e.clipToOutline(androidCanvas);
            z = true;
        }
        wm6<? super cp1, ? super gx6, u1h> wm6Var = this.c;
        if (wm6Var != null) {
            wm6Var.invoke(androidCanvas, null);
        }
        if (z) {
            androidCanvas.restore();
        }
        wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
        setInvalidated(false);
    }

    @Override // defpackage.ftb
    public void drawLayer(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        boolean z = getElevation() > 0.0f;
        this.F = z;
        if (z) {
            cp1Var.enableZ();
        }
        this.b.drawChild$ui_release(cp1Var, this, getDrawingTime());
        if (this.F) {
            cp1Var.disableZ();
        }
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    public final float getCameraDistancePx() {
        return getCameraDistance() / getResources().getDisplayMetrics().densityDpi;
    }

    @dza
    public final DrawChildContainer getContainer() {
        return this.b;
    }

    @Override // defpackage.dx6
    public long getLayerId() {
        return this.Q;
    }

    @dza
    public final AndroidComposeView getOwnerView() {
        return this.a;
    }

    @Override // defpackage.dx6
    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.getUniqueDrawingId(this.a);
        }
        return -1L;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.N;
    }

    @Override // android.view.View, defpackage.ftb
    public void invalidate() {
        if (this.C) {
            return;
        }
        setInvalidated(true);
        super.invalidate();
        this.a.invalidate();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: inverseTransform-58bKbWc */
    public void mo166inverseTransform58bKbWc(@dza float[] fArr) {
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.L.m1040calculateInverseMatrixbWbORWo(this);
        if (fArrM1040calculateInverseMatrixbWbORWo != null) {
            nq9.m3456timesAssign58bKbWc(fArr, fArrM1040calculateInverseMatrixbWbORWo);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: isInLayer-k-4lQ0M */
    public boolean mo167isInLayerk4lQ0M(long j) {
        float fM2899getXimpl = kib.m2899getXimpl(j);
        float fM2900getYimpl = kib.m2900getYimpl(j);
        if (this.f) {
            return 0.0f <= fM2899getXimpl && fM2899getXimpl < ((float) getWidth()) && 0.0f <= fM2900getYimpl && fM2900getYimpl < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.e.m5234isInOutlinek4lQ0M(j);
        }
        return true;
    }

    public final boolean isInvalidated() {
        return this.C;
    }

    @Override // defpackage.ftb
    public void mapBounds(@dza aqa aqaVar, boolean z) {
        if (!z) {
            nq9.m3447mapimpl(this.L.m1041calculateMatrixGrdbGEg(this), aqaVar);
            return;
        }
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.L.m1040calculateInverseMatrixbWbORWo(this);
        if (fArrM1040calculateInverseMatrixbWbORWo != null) {
            nq9.m3447mapimpl(fArrM1040calculateInverseMatrixbWbORWo, aqaVar);
        } else {
            aqaVar.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: mapOffset-8S9VItk */
    public long mo168mapOffset8S9VItk(long j, boolean z) {
        if (!z) {
            return nq9.m3445mapMKHz9U(this.L.m1041calculateMatrixGrdbGEg(this), j);
        }
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.L.m1040calculateInverseMatrixbWbORWo(this);
        return fArrM1040calculateInverseMatrixbWbORWo != null ? nq9.m3445mapMKHz9U(fArrM1040calculateInverseMatrixbWbORWo, j) : kib.b.m2913getInfiniteF1C5BW0();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: move--gyyYBs */
    public void mo169movegyyYBs(long j) {
        int iM2079getXimpl = gu7.m2079getXimpl(j);
        if (iM2079getXimpl != getLeft()) {
            offsetLeftAndRight(iM2079getXimpl - getLeft());
            this.L.invalidate();
        }
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (iM2080getYimpl != getTop()) {
            offsetTopAndBottom(iM2080getYimpl - getTop());
            this.L.invalidate();
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: resize-ozmzZPI */
    public void mo170resizeozmzZPI(long j) {
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(j);
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(j);
        if (iM5248getWidthimpl == getWidth() && iM5247getHeightimpl == getHeight()) {
            return;
        }
        setPivotX(androidx.compose.ui.graphics.f.m622getPivotFractionXimpl(this.M) * iM5248getWidthimpl);
        setPivotY(androidx.compose.ui.graphics.f.m623getPivotFractionYimpl(this.M) * iM5247getHeightimpl);
        updateOutlineResolver();
        layout(getLeft(), getTop(), getLeft() + iM5248getWidthimpl, getTop() + iM5247getHeightimpl);
        resetClipBounds();
        this.L.invalidate();
    }

    @Override // defpackage.ftb
    public void reuseLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        this.b.addView(this);
        this.f = false;
        this.F = false;
        this.M = androidx.compose.ui.graphics.f.b.m627getCenterSzJe1aQ();
        this.c = wm6Var;
        this.d = dm6Var;
    }

    public final void setCameraDistancePx(float f) {
        setCameraDistance(f * getResources().getDisplayMetrics().densityDpi);
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: transform-58bKbWc */
    public void mo171transform58bKbWc(@dza float[] fArr) {
        nq9.m3456timesAssign58bKbWc(fArr, this.L.m1041calculateMatrixGrdbGEg(this));
    }

    @Override // defpackage.ftb
    public void updateDisplayList() {
        if (!this.C || o1) {
            return;
        }
        h1.updateDisplayList(this);
        setInvalidated(false);
    }

    @Override // defpackage.ftb
    public void updateLayerProperties(@dza androidx.compose.ui.graphics.d dVar) {
        dm6<u1h> dm6Var;
        int mutatedFields$ui_release = dVar.getMutatedFields$ui_release() | this.g1;
        if ((mutatedFields$ui_release & 4096) != 0) {
            long jMo581getTransformOriginSzJe1aQ = dVar.mo581getTransformOriginSzJe1aQ();
            this.M = jMo581getTransformOriginSzJe1aQ;
            setPivotX(androidx.compose.ui.graphics.f.m622getPivotFractionXimpl(jMo581getTransformOriginSzJe1aQ) * getWidth());
            setPivotY(androidx.compose.ui.graphics.f.m623getPivotFractionYimpl(this.M) * getHeight());
        }
        if ((mutatedFields$ui_release & 1) != 0) {
            setScaleX(dVar.getScaleX());
        }
        if ((mutatedFields$ui_release & 2) != 0) {
            setScaleY(dVar.getScaleY());
        }
        if ((mutatedFields$ui_release & 4) != 0) {
            setAlpha(dVar.getAlpha());
        }
        if ((mutatedFields$ui_release & 8) != 0) {
            setTranslationX(dVar.getTranslationX());
        }
        if ((mutatedFields$ui_release & 16) != 0) {
            setTranslationY(dVar.getTranslationY());
        }
        if ((mutatedFields$ui_release & 32) != 0) {
            setElevation(dVar.getShadowElevation());
        }
        if ((mutatedFields$ui_release & 1024) != 0) {
            setRotation(dVar.getRotationZ());
        }
        if ((mutatedFields$ui_release & 256) != 0) {
            setRotationX(dVar.getRotationX());
        }
        if ((mutatedFields$ui_release & 512) != 0) {
            setRotationY(dVar.getRotationY());
        }
        if ((mutatedFields$ui_release & 2048) != 0) {
            setCameraDistancePx(dVar.getCameraDistance());
        }
        boolean z = false;
        boolean z2 = getManualClipPath() != null;
        boolean z3 = dVar.getClip() && dVar.getShape() != zcd.getRectangleShape();
        if ((mutatedFields$ui_release & CpioConstants.C_ISBLK) != 0) {
            this.f = dVar.getClip() && dVar.getShape() == zcd.getRectangleShape();
            resetClipBounds();
            setClipToOutline(z3);
        }
        boolean zM5235updateS_szKao = this.e.m5235updateS_szKao(dVar.getOutline$ui_release(), dVar.getAlpha(), z3, dVar.getShadowElevation(), dVar.mo579getSizeNHjbRc());
        if (this.e.getCacheIsDirty$ui_release()) {
            updateOutlineResolver();
        }
        boolean z4 = getManualClipPath() != null;
        if (z2 != z4 || (z4 && zM5235updateS_szKao)) {
            invalidate();
        }
        if (!this.F && getElevation() > 0.0f && (dm6Var = this.d) != null) {
            dm6Var.invoke();
        }
        if ((mutatedFields$ui_release & ih5.s) != 0) {
            this.L.invalidate();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            if ((mutatedFields$ui_release & 64) != 0) {
                ehh.a.setOutlineAmbientShadowColor(this, p92.m3839toArgb8_81llA(dVar.mo577getAmbientShadowColor0d7_KjU()));
            }
            if ((mutatedFields$ui_release & 128) != 0) {
                ehh.a.setOutlineSpotShadowColor(this, p92.m3839toArgb8_81llA(dVar.mo580getSpotShadowColor0d7_KjU()));
            }
        }
        if (i >= 31 && (131072 & mutatedFields$ui_release) != 0) {
            hhh.a.setRenderEffect(this, dVar.getRenderEffect());
        }
        if ((mutatedFields$ui_release & 32768) != 0) {
            int iMo578getCompositingStrategyNrFUSI = dVar.mo578getCompositingStrategyNrFUSI();
            androidx.compose.ui.graphics.a.C0099a c0099a = androidx.compose.ui.graphics.a.b;
            if (androidx.compose.ui.graphics.a.m543equalsimpl0(iMo578getCompositingStrategyNrFUSI, c0099a.m549getOffscreenNrFUSI())) {
                setLayerType(2, null);
            } else {
                if (androidx.compose.ui.graphics.a.m543equalsimpl0(iMo578getCompositingStrategyNrFUSI, c0099a.m548getModulateAlphaNrFUSI())) {
                    setLayerType(0, null);
                } else {
                    setLayerType(0, null);
                }
                this.N = z;
            }
            z = true;
            this.N = z;
        }
        this.g1 = dVar.getMutatedFields$ui_release();
    }
}
