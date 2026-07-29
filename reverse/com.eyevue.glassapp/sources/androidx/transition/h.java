package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import defpackage.bpg;
import defpackage.by1;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
public class h extends a0 {
    public static final TimeInterpolator T1 = new DecelerateInterpolator();
    public static final TimeInterpolator U1 = new AccelerateInterpolator();
    public static final String V1 = "android:explode:screenBounds";
    public int[] S1;

    public h() {
        this.S1 = new int[2];
        setPropagation(new by1());
    }

    private static float calculateDistance(float f, float f2) {
        return (float) Math.sqrt((f * f) + (f2 * f2));
    }

    private static float calculateMaxDistance(View view, int i, int i2) {
        return calculateDistance(Math.max(i, view.getWidth() - i), Math.max(i2, view.getHeight() - i2));
    }

    private void calculateOut(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.S1);
        int[] iArr2 = this.S1;
        int i = iArr2[0];
        int i2 = iArr2[1];
        Rect epicenter = getEpicenter();
        if (epicenter == null) {
            width = (view.getWidth() / 2) + i + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i2 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = epicenter.centerX();
            iCenterY = epicenter.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fCalculateDistance = calculateDistance(fCenterX, fCenterY);
        float fCalculateMaxDistance = calculateMaxDistance(view, width - i, iCenterY - i2);
        iArr[0] = Math.round((fCenterX / fCalculateDistance) * fCalculateMaxDistance);
        iArr[1] = Math.round(fCalculateMaxDistance * (fCenterY / fCalculateDistance));
    }

    private void captureValues(bpg bpgVar) {
        View view = bpgVar.b;
        view.getLocationOnScreen(this.S1);
        int[] iArr = this.S1;
        int i = iArr[0];
        int i2 = iArr[1];
        bpgVar.a.put(V1, new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2));
    }

    @Override // androidx.transition.a0, androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        super.captureEndValues(bpgVar);
        captureValues(bpgVar);
    }

    @Override // androidx.transition.a0, androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        super.captureStartValues(bpgVar);
        captureValues(bpgVar);
    }

    @Override // androidx.transition.a0
    public Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        if (bpgVar2 == null) {
            return null;
        }
        Rect rect = (Rect) bpgVar2.a.get(V1);
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        calculateOut(viewGroup, rect, this.S1);
        int[] iArr = this.S1;
        return x.a(view, bpgVar2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, T1, this);
    }

    @Override // androidx.transition.a0
    public Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        float f;
        float f2;
        if (bpgVar == null) {
            return null;
        }
        Rect rect = (Rect) bpgVar.a.get(V1);
        int i = rect.left;
        int i2 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) bpgVar.b.getTag(R.id.transition_position);
        if (iArr != null) {
            int i3 = iArr[0];
            f = (i3 - rect.left) + translationX;
            int i4 = iArr[1];
            f2 = (i4 - rect.top) + translationY;
            rect.offsetTo(i3, i4);
        } else {
            f = translationX;
            f2 = translationY;
        }
        calculateOut(viewGroup, rect, this.S1);
        int[] iArr2 = this.S1;
        return x.a(view, bpgVar, i, i2, translationX, translationY, f + iArr2[0], f2 + iArr2[1], U1, this);
    }

    public h(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.S1 = new int[2];
        setPropagation(new by1());
    }
}
