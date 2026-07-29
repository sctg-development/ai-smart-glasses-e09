package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tma implements vma.a {
    @Override // vma.a
    public final void onAnimationUpdate(ValueAnimator valueAnimator, View view) {
        vma.setTranslationY(valueAnimator, view);
    }
}
