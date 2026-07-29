package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class oj7<Z> extends ajh<ImageView, Z> implements jog.a {

    @l1b
    public Animatable F;

    public oj7(ImageView imageView) {
        super(imageView);
    }

    private void maybeUpdateAnimatable(@l1b Z z) {
        if (!(z instanceof Animatable)) {
            this.F = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.F = animatable;
        animatable.start();
    }

    private void setResourceInternal(@l1b Z z) {
        c(z);
        maybeUpdateAnimatable(z);
    }

    public abstract void c(@l1b Z z);

    @Override // jog.a
    @l1b
    public Drawable getCurrentDrawable() {
        return ((ImageView) this.a).getDrawable();
    }

    @Override // defpackage.ajh, defpackage.gs0, defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
        super.onLoadCleared(drawable);
        Animatable animatable = this.F;
        if (animatable != null) {
            animatable.stop();
        }
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // defpackage.gs0, defpackage.kxf
    public void onLoadFailed(@l1b Drawable drawable) {
        super.onLoadFailed(drawable);
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // defpackage.ajh, defpackage.gs0, defpackage.kxf
    public void onLoadStarted(@l1b Drawable drawable) {
        super.onLoadStarted(drawable);
        setResourceInternal(null);
        setDrawable(drawable);
    }

    @Override // defpackage.kxf
    public void onResourceReady(@kya Z z, @l1b jog<? super Z> jogVar) {
        if (jogVar == null || !jogVar.transition(z, this)) {
            setResourceInternal(z);
        } else {
            maybeUpdateAnimatable(z);
        }
    }

    @Override // defpackage.gs0, defpackage.hs8
    public void onStart() {
        Animatable animatable = this.F;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // defpackage.gs0, defpackage.hs8
    public void onStop() {
        Animatable animatable = this.F;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // jog.a
    public void setDrawable(Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    @Deprecated
    public oj7(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
