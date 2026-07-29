package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.graphics.f;
import androidx.compose.ui.platform.AndroidComposeView;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRenderNodeLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderNodeLayer.android.kt\nandroidx/compose/ui/platform/RenderNodeLayer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,410:1\n1#2:411\n*E\n"})
@smd(23)
@ddf(parameters = 0)
public final class ajd implements ftb, dx6 {

    @dza
    public static final b Q = new b(null);
    public static final int X = 8;

    @dza
    public static final wm6<j24, Matrix, u1h> Y = a.a;

    @k1b
    public pvb C;

    @dza
    public final j24 M;
    public int N;

    @dza
    public final AndroidComposeView a;

    @k1b
    public wm6<? super cp1, ? super gx6, u1h> b;

    @k1b
    public dm6<u1h> c;
    public boolean d;
    public boolean f;
    public boolean m;

    @dza
    public final xrb e = new xrb();

    @dza
    public final ci8<j24> F = new ci8<>(Y);

    @dza
    public final wp1 H = new wp1();
    public long L = f.b.m627getCenterSzJe1aQ();

    public static final class a extends ah8 implements wm6<j24, Matrix, u1h> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(j24 j24Var, Matrix matrix) {
            invoke2(j24Var, matrix);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza j24 j24Var, @dza Matrix matrix) {
            j24Var.getMatrix(matrix);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    @smd(29)
    public static final class c {

        @dza
        public static final c a = new c();

        private c() {
        }

        @lb8
        @la4
        public static final long getUniqueDrawingId(@dza View view) {
            return view.getUniqueDrawingId();
        }
    }

    public static final class d extends ah8 implements gm6<cp1, u1h> {
        public final /* synthetic */ wm6<cp1, gx6, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(wm6<? super cp1, ? super gx6, u1h> wm6Var) {
            super(1);
            this.a = wm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(cp1 cp1Var) {
            invoke2(cp1Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza cp1 cp1Var) {
            this.a.invoke(cp1Var, null);
        }
    }

    public ajd(@dza AndroidComposeView androidComposeView, @dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        this.a = androidComposeView;
        this.b = wm6Var;
        this.c = dm6Var;
        j24 yidVar = Build.VERSION.SDK_INT >= 29 ? new yid(androidComposeView) : new whd(androidComposeView);
        yidVar.setHasOverlappingRendering(true);
        yidVar.setClipToBounds(false);
        this.M = yidVar;
    }

    private final void clipRenderNode(cp1 cp1Var) {
        if (this.M.getClipToOutline() || this.M.getClipToBounds()) {
            this.e.clipToOutline(cp1Var);
        }
    }

    private final void setDirty(boolean z) {
        if (z != this.d) {
            this.d = z;
            this.a.notifyLayerIsDirty$ui_release(this, z);
        }
    }

    private final void triggerRepaint() {
        lyh.a.onDescendantInvalidated(this.a);
    }

    @Override // defpackage.ftb
    public void destroy() {
        if (this.M.getHasDisplayList()) {
            this.M.discardDisplayList();
        }
        this.b = null;
        this.c = null;
        this.f = true;
        setDirty(false);
        this.a.requestClearInvalidObservations();
        this.a.recycle$ui_release(this);
    }

    @Override // defpackage.ftb
    public void drawLayer(@dza cp1 cp1Var, @k1b gx6 gx6Var) {
        Canvas nativeCanvas = bq.getNativeCanvas(cp1Var);
        if (nativeCanvas.isHardwareAccelerated()) {
            updateDisplayList();
            boolean z = this.M.getElevation() > 0.0f;
            this.m = z;
            if (z) {
                cp1Var.enableZ();
            }
            this.M.drawInto(nativeCanvas);
            if (this.m) {
                cp1Var.disableZ();
                return;
            }
            return;
        }
        float left = this.M.getLeft();
        float top = this.M.getTop();
        float right = this.M.getRight();
        float bottom = this.M.getBottom();
        if (this.M.getAlpha() < 1.0f) {
            pvb pvbVarPaint = this.C;
            if (pvbVarPaint == null) {
                pvbVarPaint = tt.Paint();
                this.C = pvbVarPaint;
            }
            pvbVarPaint.setAlpha(this.M.getAlpha());
            nativeCanvas.saveLayer(left, top, right, bottom, pvbVarPaint.asFrameworkPaint());
        } else {
            cp1Var.save();
        }
        cp1Var.translate(left, top);
        cp1Var.mo753concat58bKbWc(this.F.m1041calculateMatrixGrdbGEg(this.M));
        clipRenderNode(cp1Var);
        wm6<? super cp1, ? super gx6, u1h> wm6Var = this.b;
        if (wm6Var != null) {
            wm6Var.invoke(cp1Var, null);
        }
        cp1Var.restore();
        setDirty(false);
    }

    @Override // defpackage.dx6
    public long getLayerId() {
        return this.M.getUniqueId();
    }

    @dza
    public final AndroidComposeView getOwnerView() {
        return this.a;
    }

    @Override // defpackage.dx6
    public long getOwnerViewId() {
        if (Build.VERSION.SDK_INT >= 29) {
            return c.getUniqueDrawingId(this.a);
        }
        return -1L;
    }

    @Override // defpackage.ftb
    public void invalidate() {
        if (this.d || this.f) {
            return;
        }
        this.a.invalidate();
        setDirty(true);
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: inverseTransform-58bKbWc, reason: not valid java name */
    public void mo166inverseTransform58bKbWc(@dza float[] fArr) {
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.F.m1040calculateInverseMatrixbWbORWo(this.M);
        if (fArrM1040calculateInverseMatrixbWbORWo != null) {
            nq9.m3456timesAssign58bKbWc(fArr, fArrM1040calculateInverseMatrixbWbORWo);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: isInLayer-k-4lQ0M, reason: not valid java name */
    public boolean mo167isInLayerk4lQ0M(long j) {
        float fM2899getXimpl = kib.m2899getXimpl(j);
        float fM2900getYimpl = kib.m2900getYimpl(j);
        if (this.M.getClipToBounds()) {
            return 0.0f <= fM2899getXimpl && fM2899getXimpl < ((float) this.M.getWidth()) && 0.0f <= fM2900getYimpl && fM2900getYimpl < ((float) this.M.getHeight());
        }
        if (this.M.getClipToOutline()) {
            return this.e.m5234isInOutlinek4lQ0M(j);
        }
        return true;
    }

    @Override // defpackage.ftb
    public void mapBounds(@dza aqa aqaVar, boolean z) {
        if (!z) {
            nq9.m3447mapimpl(this.F.m1041calculateMatrixGrdbGEg(this.M), aqaVar);
            return;
        }
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.F.m1040calculateInverseMatrixbWbORWo(this.M);
        if (fArrM1040calculateInverseMatrixbWbORWo == null) {
            aqaVar.set(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            nq9.m3447mapimpl(fArrM1040calculateInverseMatrixbWbORWo, aqaVar);
        }
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: mapOffset-8S9VItk, reason: not valid java name */
    public long mo168mapOffset8S9VItk(long j, boolean z) {
        if (!z) {
            return nq9.m3445mapMKHz9U(this.F.m1041calculateMatrixGrdbGEg(this.M), j);
        }
        float[] fArrM1040calculateInverseMatrixbWbORWo = this.F.m1040calculateInverseMatrixbWbORWo(this.M);
        return fArrM1040calculateInverseMatrixbWbORWo != null ? nq9.m3445mapMKHz9U(fArrM1040calculateInverseMatrixbWbORWo, j) : kib.b.m2913getInfiniteF1C5BW0();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: move--gyyYBs, reason: not valid java name */
    public void mo169movegyyYBs(long j) {
        int left = this.M.getLeft();
        int top = this.M.getTop();
        int iM2079getXimpl = gu7.m2079getXimpl(j);
        int iM2080getYimpl = gu7.m2080getYimpl(j);
        if (left == iM2079getXimpl && top == iM2080getYimpl) {
            return;
        }
        if (left != iM2079getXimpl) {
            this.M.offsetLeftAndRight(iM2079getXimpl - left);
        }
        if (top != iM2080getYimpl) {
            this.M.offsetTopAndBottom(iM2080getYimpl - top);
        }
        triggerRepaint();
        this.F.invalidate();
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: resize-ozmzZPI, reason: not valid java name */
    public void mo170resizeozmzZPI(long j) {
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(j);
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(j);
        this.M.setPivotX(f.m622getPivotFractionXimpl(this.L) * iM5248getWidthimpl);
        this.M.setPivotY(f.m623getPivotFractionYimpl(this.L) * iM5247getHeightimpl);
        j24 j24Var = this.M;
        if (j24Var.setPosition(j24Var.getLeft(), this.M.getTop(), this.M.getLeft() + iM5248getWidthimpl, this.M.getTop() + iM5247getHeightimpl)) {
            this.M.setOutline(this.e.getAndroidOutline());
            invalidate();
            this.F.invalidate();
        }
    }

    @Override // defpackage.ftb
    public void reuseLayer(@dza wm6<? super cp1, ? super gx6, u1h> wm6Var, @dza dm6<u1h> dm6Var) {
        setDirty(false);
        this.f = false;
        this.m = false;
        this.L = f.b.m627getCenterSzJe1aQ();
        this.b = wm6Var;
        this.c = dm6Var;
    }

    @Override // defpackage.ftb
    /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
    public void mo171transform58bKbWc(@dza float[] fArr) {
        nq9.m3456timesAssign58bKbWc(fArr, this.F.m1041calculateMatrixGrdbGEg(this.M));
    }

    @Override // defpackage.ftb
    public void updateDisplayList() {
        if (this.d || !this.M.getHasDisplayList()) {
            w1c clipPath = (!this.M.getClipToOutline() || this.e.getOutlineClipSupported()) ? null : this.e.getClipPath();
            wm6<? super cp1, ? super gx6, u1h> wm6Var = this.b;
            if (wm6Var != null) {
                this.M.record(this.H, clipPath, new d(wm6Var));
            }
            setDirty(false);
        }
    }

    @Override // defpackage.ftb
    public void updateLayerProperties(@dza androidx.compose.ui.graphics.d dVar) {
        dm6<u1h> dm6Var;
        int mutatedFields$ui_release = dVar.getMutatedFields$ui_release() | this.N;
        int i = mutatedFields$ui_release & 4096;
        if (i != 0) {
            this.L = dVar.mo581getTransformOriginSzJe1aQ();
        }
        boolean z = false;
        boolean z2 = this.M.getClipToOutline() && !this.e.getOutlineClipSupported();
        if ((mutatedFields$ui_release & 1) != 0) {
            this.M.setScaleX(dVar.getScaleX());
        }
        if ((mutatedFields$ui_release & 2) != 0) {
            this.M.setScaleY(dVar.getScaleY());
        }
        if ((mutatedFields$ui_release & 4) != 0) {
            this.M.setAlpha(dVar.getAlpha());
        }
        if ((mutatedFields$ui_release & 8) != 0) {
            this.M.setTranslationX(dVar.getTranslationX());
        }
        if ((mutatedFields$ui_release & 16) != 0) {
            this.M.setTranslationY(dVar.getTranslationY());
        }
        if ((mutatedFields$ui_release & 32) != 0) {
            this.M.setElevation(dVar.getShadowElevation());
        }
        if ((mutatedFields$ui_release & 64) != 0) {
            this.M.setAmbientShadowColor(p92.m3839toArgb8_81llA(dVar.mo577getAmbientShadowColor0d7_KjU()));
        }
        if ((mutatedFields$ui_release & 128) != 0) {
            this.M.setSpotShadowColor(p92.m3839toArgb8_81llA(dVar.mo580getSpotShadowColor0d7_KjU()));
        }
        if ((mutatedFields$ui_release & 1024) != 0) {
            this.M.setRotationZ(dVar.getRotationZ());
        }
        if ((mutatedFields$ui_release & 256) != 0) {
            this.M.setRotationX(dVar.getRotationX());
        }
        if ((mutatedFields$ui_release & 512) != 0) {
            this.M.setRotationY(dVar.getRotationY());
        }
        if ((mutatedFields$ui_release & 2048) != 0) {
            this.M.setCameraDistance(dVar.getCameraDistance());
        }
        if (i != 0) {
            this.M.setPivotX(f.m622getPivotFractionXimpl(this.L) * this.M.getWidth());
            this.M.setPivotY(f.m623getPivotFractionYimpl(this.L) * this.M.getHeight());
        }
        boolean z3 = dVar.getClip() && dVar.getShape() != zcd.getRectangleShape();
        if ((mutatedFields$ui_release & CpioConstants.C_ISBLK) != 0) {
            this.M.setClipToOutline(z3);
            this.M.setClipToBounds(dVar.getClip() && dVar.getShape() == zcd.getRectangleShape());
        }
        if ((131072 & mutatedFields$ui_release) != 0) {
            this.M.setRenderEffect(dVar.getRenderEffect());
        }
        if ((32768 & mutatedFields$ui_release) != 0) {
            this.M.mo2411setCompositingStrategyaDBOjCE(dVar.mo578getCompositingStrategyNrFUSI());
        }
        boolean zM5235updateS_szKao = this.e.m5235updateS_szKao(dVar.getOutline$ui_release(), dVar.getAlpha(), z3, dVar.getShadowElevation(), dVar.mo579getSizeNHjbRc());
        if (this.e.getCacheIsDirty$ui_release()) {
            this.M.setOutline(this.e.getAndroidOutline());
        }
        if (z3 && !this.e.getOutlineClipSupported()) {
            z = true;
        }
        if (z2 != z || (z && zM5235updateS_szKao)) {
            invalidate();
        } else {
            triggerRepaint();
        }
        if (!this.m && this.M.getElevation() > 0.0f && (dm6Var = this.c) != null) {
            dm6Var.invoke();
        }
        if ((mutatedFields$ui_release & ih5.s) != 0) {
            this.F.invalidate();
        }
        this.N = dVar.getMutatedFields$ui_release();
    }
}
