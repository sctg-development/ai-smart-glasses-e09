package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import defpackage.lr0;

/* JADX INFO: loaded from: classes4.dex */
public final class dn7<S extends lr0> extends ij4 {
    public nj4<S> g1;
    public cn7<ObjectAnimator> h1;

    public dn7(@kya Context context, @kya lr0 lr0Var, @kya nj4<S> nj4Var, @kya cn7<ObjectAnimator> cn7Var) {
        super(context, lr0Var);
        n(nj4Var);
        m(cn7Var);
    }

    @kya
    public static dn7<CircularProgressIndicatorSpec> createCircularDrawable(@kya Context context, @kya CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new dn7<>(context, circularProgressIndicatorSpec, new xx1(circularProgressIndicatorSpec), new yx1(circularProgressIndicatorSpec));
    }

    @kya
    public static dn7<LinearProgressIndicatorSpec> createLinearDrawable(@kya Context context, @kya LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new dn7<>(context, linearProgressIndicatorSpec, new rt8(linearProgressIndicatorSpec), linearProgressIndicatorSpec.g == 0 ? new ut8(linearProgressIndicatorSpec) : new vt8(context, linearProgressIndicatorSpec));
    }

    @Override // defpackage.ij4, defpackage.sw
    public /* bridge */ /* synthetic */ void clearAnimationCallbacks() {
        super.clearAnimationCallbacks();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.g1.c(canvas, getBounds(), d());
        this.g1.a(canvas, this.N);
        int i = 0;
        while (true) {
            cn7<ObjectAnimator> cn7Var = this.h1;
            int[] iArr = cn7Var.c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            nj4<S> nj4Var = this.g1;
            Paint paint = this.N;
            float[] fArr = cn7Var.b;
            int i2 = i * 2;
            nj4Var.fillIndicator(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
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
        if (!isRunning()) {
            this.h1.cancelAnimatorImmediately();
        }
        this.c.getSystemAnimatorDurationScale(this.a.getContentResolver());
        if (z && z3) {
            this.h1.startAnimator();
        }
        return zJ;
    }

    @kya
    public cn7<ObjectAnimator> k() {
        return this.h1;
    }

    @kya
    public nj4<S> l() {
        return this.g1;
    }

    public void m(@kya cn7<ObjectAnimator> cn7Var) {
        this.h1 = cn7Var;
        cn7Var.b(this);
    }

    public void n(@kya nj4<S> nj4Var) {
        this.g1 = nj4Var;
        nj4Var.b(this);
    }

    @Override // defpackage.ij4, defpackage.sw
    public /* bridge */ /* synthetic */ void registerAnimationCallback(@kya sw.a aVar) {
        super.registerAnimationCallback(aVar);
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
