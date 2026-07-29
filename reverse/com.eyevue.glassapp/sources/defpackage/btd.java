package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class btd {
    public ImageView a;
    public ValueAnimator b;
    public float c;
    public long d;

    public btd(ImageView imageView) {
        this.c = 0.0f;
        this.d = 2000L;
        this.a = imageView;
        initAnimator();
    }

    private void initAnimator() {
        float f = this.c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 360.0f + f);
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.d);
        this.b.setInterpolator(new LinearInterpolator());
        this.b.setRepeatCount(-1);
        this.b.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: atd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$initAnimator$0(valueAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimator$0(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.c = fFloatValue;
        this.a.setRotation(fFloatValue);
    }

    public void pause() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.b.pause();
    }

    public void release() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.b = null;
        }
        this.a = null;
    }

    public void reset() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c = 0.0f;
            this.a.setRotation(0.0f);
            initAnimator();
        }
    }

    public void resume() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null || !valueAnimator.isPaused()) {
            return;
        }
        this.b.resume();
    }

    public void start() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null && valueAnimator.isPaused()) {
            this.b.resume();
            return;
        }
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 == null || valueAnimator2.isRunning()) {
            return;
        }
        this.b.start();
    }

    public btd(ImageView imageView, long duration) {
        this.c = 0.0f;
        this.a = imageView;
        this.d = duration;
        initAnimator();
    }
}
