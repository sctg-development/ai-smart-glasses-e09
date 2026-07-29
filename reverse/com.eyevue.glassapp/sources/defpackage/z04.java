package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import defpackage.lr0;

/* JADX INFO: loaded from: classes4.dex */
public final class z04<S extends lr0> extends ij4 {
    public static final int l1 = 10000;
    public static final float m1 = 50.0f;
    public static final ht5<z04> n1 = new a("indicatorLevel");
    public nj4<S> g1;
    public final mcf h1;
    public final kcf i1;
    public float j1;
    public boolean k1;

    public class a extends ht5<z04> {
        public a(String str) {
            super(str);
        }

        @Override // defpackage.ht5
        public float getValue(z04 z04Var) {
            return z04Var.getIndicatorFraction() * 10000.0f;
        }

        @Override // defpackage.ht5
        public void setValue(z04 z04Var, float f) {
            z04Var.setIndicatorFraction(f / 10000.0f);
        }
    }

    public z04(@kya Context context, @kya lr0 lr0Var, @kya nj4<S> nj4Var) {
        super(context, lr0Var);
        this.k1 = false;
        n(nj4Var);
        mcf mcfVar = new mcf();
        this.h1 = mcfVar;
        mcfVar.setDampingRatio(1.0f);
        mcfVar.setStiffness(50.0f);
        kcf kcfVar = new kcf(this, n1);
        this.i1 = kcfVar;
        kcfVar.setSpring(mcfVar);
        f(1.0f);
    }

    @kya
    public static z04<CircularProgressIndicatorSpec> createCircularDrawable(@kya Context context, @kya CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new z04<>(context, circularProgressIndicatorSpec, new xx1(circularProgressIndicatorSpec));
    }

    @kya
    public static z04<LinearProgressIndicatorSpec> createLinearDrawable(@kya Context context, @kya LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new z04<>(context, linearProgressIndicatorSpec, new rt8(linearProgressIndicatorSpec));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getIndicatorFraction() {
        return this.j1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndicatorFraction(float f) {
        this.j1 = f;
        invalidateSelf();
    }

    public void addSpringAnimationEndListener(@kya vl4.q qVar) {
        this.i1.addEndListener(qVar);
    }

    @Override // defpackage.ij4, defpackage.sw
    public /* bridge */ /* synthetic */ void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.g1.c(canvas, getBounds(), d());
            this.g1.a(canvas, this.N);
            this.g1.fillIndicator(canvas, this.N, 0.0f, getIndicatorFraction(), ej9.compositeARGBWithAlpha(this.b.c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // defpackage.ij4, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.g1.getPreferredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.g1.getPreferredWidth();
    }

    @Override // defpackage.ij4, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // defpackage.ij4
    public /* bridge */ /* synthetic */ boolean hideNow() {
        return super.hideNow();
    }

    @Override // defpackage.ij4
    public /* bridge */ /* synthetic */ boolean isHiding() {
        return super.isHiding();
    }

    @Override // defpackage.ij4, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // defpackage.ij4
    public /* bridge */ /* synthetic */ boolean isShowing() {
        return super.isShowing();
    }

    @Override // defpackage.ij4
    public boolean j(boolean z, boolean z2, boolean z3) {
        boolean zJ = super.j(z, z2, z3);
        float systemAnimatorDurationScale = this.c.getSystemAnimatorDurationScale(this.a.getContentResolver());
        if (systemAnimatorDurationScale == 0.0f) {
            this.k1 = true;
        } else {
            this.k1 = false;
            this.h1.setStiffness(50.0f / systemAnimatorDurationScale);
        }
        return zJ;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.i1.skipToEnd();
        setIndicatorFraction(getLevel() / 10000.0f);
    }

    @kya
    public nj4<S> m() {
        return this.g1;
    }

    public void n(@kya nj4<S> nj4Var) {
        this.g1 = nj4Var;
        nj4Var.b(this);
    }

    public void o(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.k1) {
            this.i1.skipToEnd();
            setIndicatorFraction(i / 10000.0f);
            return true;
        }
        this.i1.setStartValue(getIndicatorFraction() * 10000.0f);
        this.i1.animateToFinalPosition(i);
        return true;
    }

    @Override // defpackage.ij4, defpackage.sw
    public /* bridge */ /* synthetic */ void registerAnimationCallback(@kya sw.a aVar) {
        super.registerAnimationCallback(aVar);
    }

    public void removeSpringAnimationEndListener(@kya vl4.q qVar) {
        this.i1.removeEndListener(qVar);
    }

    @Override // defpackage.ij4, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // defpackage.ij4, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@l1b ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // defpackage.ij4, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // defpackage.ij4, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // defpackage.ij4, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // defpackage.ij4, defpackage.sw
    public /* bridge */ /* synthetic */ boolean unregisterAnimationCallback(@kya sw.a aVar) {
        return super.unregisterAnimationCallback(aVar);
    }

    @Override // defpackage.ij4
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2, boolean z3) {
        return super.setVisible(z, z2, z3);
    }
}
