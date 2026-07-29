package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class vma implements ValueAnimator.AnimatorUpdateListener {
    public final a a;
    public final View[] b;

    public interface a {
        void onAnimationUpdate(@kya ValueAnimator valueAnimator, @kya View view);
    }

    @nrf({"LambdaLast"})
    public vma(@kya a aVar, @kya View... viewArr) {
        this.a = aVar;
        this.b = viewArr;
    }

    @kya
    public static vma alphaListener(@kya View... viewArr) {
        return new vma(new uma(), viewArr);
    }

    @kya
    public static vma scaleListener(@kya View... viewArr) {
        return new vma(new sma(), viewArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setAlpha(@kya ValueAnimator valueAnimator, @kya View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setScale(@kya ValueAnimator valueAnimator, @kya View view) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f.floatValue());
        view.setScaleY(f.floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTranslationX(@kya ValueAnimator valueAnimator, @kya View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTranslationY(@kya ValueAnimator valueAnimator, @kya View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @kya
    public static vma translationXListener(@kya View... viewArr) {
        return new vma(new rma(), viewArr);
    }

    @kya
    public static vma translationYListener(@kya View... viewArr) {
        return new vma(new tma(), viewArr);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
        for (View view : this.b) {
            this.a.onAnimationUpdate(valueAnimator, view);
        }
    }

    @kya
    public static vma alphaListener(@kya Collection<View> collection) {
        return new vma(new uma(), collection);
    }

    @kya
    public static vma scaleListener(@kya Collection<View> collection) {
        return new vma(new sma(), collection);
    }

    @kya
    public static vma translationXListener(@kya Collection<View> collection) {
        return new vma(new rma(), collection);
    }

    @kya
    public static vma translationYListener(@kya Collection<View> collection) {
        return new vma(new tma(), collection);
    }

    @nrf({"LambdaLast"})
    public vma(@kya a aVar, @kya Collection<View> collection) {
        this.a = aVar;
        this.b = (View[]) collection.toArray(new View[0]);
    }
}
