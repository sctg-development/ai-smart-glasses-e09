package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.dz;
import defpackage.em1;
import defpackage.f50;
import defpackage.jq9;
import defpackage.ki4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mnc;
import defpackage.pxf;
import defpackage.qy;
import defpackage.uja;
import defpackage.vfh;
import defpackage.vja;
import defpackage.ww1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect k;
    public final RectF l;
    public final RectF m;
    public final int[] n;
    public float o;
    public float p;

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(boolean z, View view, View view2) {
            this.a = z;
            this.b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            this.b.setVisibility(4);
            this.c.setAlpha(1.0f);
            this.c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.a) {
                this.b.setVisibility(0);
                this.c.setAlpha(0.0f);
                this.c.setVisibility(4);
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.a.invalidate();
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.circularreveal.c a;
        public final /* synthetic */ Drawable b;

        public c(com.google.android.material.circularreveal.c cVar, Drawable drawable) {
            this.a = cVar;
            this.b = drawable;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.a.setCircularRevealOverlayDrawable(this.b);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public final /* synthetic */ com.google.android.material.circularreveal.c a;

        public d(com.google.android.material.circularreveal.c cVar) {
            this.a = cVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            com.google.android.material.circularreveal.c.e revealInfo = this.a.getRevealInfo();
            revealInfo.c = Float.MAX_VALUE;
            this.a.setRevealInfo(revealInfo);
        }
    }

    public static class e {

        @l1b
        public uja a;
        public mnc b;
    }

    public FabTransformationBehavior() {
        this.k = new Rect();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new int[2];
    }

    @l1b
    private ViewGroup calculateChildContentContainer(@kya View view) {
        View viewFindViewById = view.findViewById(R.id.mtrl_child_content_container);
        if (viewFindViewById != null) {
            return toViewGroupOrNull(viewFindViewById);
        }
        return ((view instanceof TransformationChildLayout) || (view instanceof TransformationChildCard)) ? toViewGroupOrNull(((ViewGroup) view).getChildAt(0)) : toViewGroupOrNull(view);
    }

    private void calculateChildVisibleBoundsAtEndOfExpansion(@kya View view, @kya e eVar, @kya vja vjaVar, @kya vja vjaVar2, float f, float f2, float f3, float f4, @kya RectF rectF) {
        float fCalculateValueOfAnimationAtEndOfExpansion = calculateValueOfAnimationAtEndOfExpansion(eVar, vjaVar, f, f3);
        float fCalculateValueOfAnimationAtEndOfExpansion2 = calculateValueOfAnimationAtEndOfExpansion(eVar, vjaVar2, f2, f4);
        Rect rect = this.k;
        view.getWindowVisibleDisplayFrame(rect);
        RectF rectF2 = this.l;
        rectF2.set(rect);
        RectF rectF3 = this.m;
        calculateWindowBounds(view, rectF3);
        rectF3.offset(fCalculateValueOfAnimationAtEndOfExpansion, fCalculateValueOfAnimationAtEndOfExpansion2);
        rectF3.intersect(rectF2);
        rectF.set(rectF3);
    }

    private void calculateDependencyWindowBounds(@kya View view, @kya RectF rectF) {
        calculateWindowBounds(view, rectF);
        rectF.offset(this.o, this.p);
    }

    @kya
    private Pair<vja, vja> calculateMotionTiming(float f, float f2, boolean z, @kya e eVar) {
        vja timing;
        vja timing2;
        if (f == 0.0f || f2 == 0.0f) {
            timing = eVar.a.getTiming("translationXLinear");
            timing2 = eVar.a.getTiming("translationYLinear");
        } else if ((!z || f2 >= 0.0f) && (z || f2 <= 0.0f)) {
            timing = eVar.a.getTiming("translationXCurveDownwards");
            timing2 = eVar.a.getTiming("translationYCurveDownwards");
        } else {
            timing = eVar.a.getTiming("translationXCurveUpwards");
            timing2 = eVar.a.getTiming("translationYCurveUpwards");
        }
        return new Pair<>(timing, timing2);
    }

    private float calculateRevealCenterX(@kya View view, @kya View view2, @kya mnc mncVar) {
        RectF rectF = this.l;
        RectF rectF2 = this.m;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        rectF2.offset(-calculateTranslationX(view, view2, mncVar), 0.0f);
        return rectF.centerX() - rectF2.left;
    }

    private float calculateRevealCenterY(@kya View view, @kya View view2, @kya mnc mncVar) {
        RectF rectF = this.l;
        RectF rectF2 = this.m;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        rectF2.offset(0.0f, -calculateTranslationY(view, view2, mncVar));
        return rectF.centerY() - rectF2.top;
    }

    private float calculateTranslationX(@kya View view, @kya View view2, @kya mnc mncVar) {
        float fCenterX;
        float fCenterX2;
        float f;
        RectF rectF = this.l;
        RectF rectF2 = this.m;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        int i = mncVar.a & 7;
        if (i == 1) {
            fCenterX = rectF2.centerX();
            fCenterX2 = rectF.centerX();
        } else {
            if (i != 3) {
                if (i != 5) {
                    f = 0.0f;
                } else {
                    fCenterX = rectF2.right;
                    fCenterX2 = rectF.right;
                }
                return f + mncVar.b;
            }
            fCenterX = rectF2.left;
            fCenterX2 = rectF.left;
        }
        f = fCenterX - fCenterX2;
        return f + mncVar.b;
    }

    private float calculateTranslationY(@kya View view, @kya View view2, @kya mnc mncVar) {
        float fCenterY;
        float fCenterY2;
        float f;
        RectF rectF = this.l;
        RectF rectF2 = this.m;
        calculateDependencyWindowBounds(view, rectF);
        calculateWindowBounds(view2, rectF2);
        int i = mncVar.a & 112;
        if (i == 16) {
            fCenterY = rectF2.centerY();
            fCenterY2 = rectF.centerY();
        } else {
            if (i != 48) {
                if (i != 80) {
                    f = 0.0f;
                } else {
                    fCenterY = rectF2.bottom;
                    fCenterY2 = rectF.bottom;
                }
                return f + mncVar.c;
            }
            fCenterY = rectF2.top;
            fCenterY2 = rectF.top;
        }
        f = fCenterY - fCenterY2;
        return f + mncVar.c;
    }

    private float calculateValueOfAnimationAtEndOfExpansion(@kya e eVar, @kya vja vjaVar, float f, float f2) {
        long delay = vjaVar.getDelay();
        long duration = vjaVar.getDuration();
        vja timing = eVar.a.getTiming("expansion");
        return qy.lerp(f, f2, vjaVar.getInterpolator().getInterpolation((((timing.getDelay() + timing.getDuration()) + 17) - delay) / duration));
    }

    private void calculateWindowBounds(@kya View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.n;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    private void createChildrenFadeAnimation(View view, View view2, boolean z, boolean z2, @kya e eVar, @kya List<Animator> list, List<Animator.AnimatorListener> list2) {
        ViewGroup viewGroupCalculateChildContentContainer;
        ObjectAnimator objectAnimatorOfFloat;
        if (view2 instanceof ViewGroup) {
            if (((view2 instanceof com.google.android.material.circularreveal.c) && com.google.android.material.circularreveal.b.o == 0) || (viewGroupCalculateChildContentContainer = calculateChildContentContainer(view2)) == null) {
                return;
            }
            if (z) {
                if (!z2) {
                    ww1.a.set(viewGroupCalculateChildContentContainer, Float.valueOf(0.0f));
                }
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupCalculateChildContentContainer, ww1.a, 1.0f);
            } else {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroupCalculateChildContentContainer, ww1.a, 0.0f);
            }
            eVar.a.getTiming("contentFade").apply(objectAnimatorOfFloat);
            list.add(objectAnimatorOfFloat);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createColorAnimation(@kya View view, View view2, boolean z, boolean z2, @kya e eVar, @kya List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            int backgroundTint = getBackgroundTint(view);
            int i = 16777215 & backgroundTint;
            if (z) {
                if (!z2) {
                    cVar.setCircularRevealScrimColor(backgroundTint);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, com.google.android.material.circularreveal.c.d.a, i);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(cVar, com.google.android.material.circularreveal.c.d.a, backgroundTint);
            }
            objectAnimatorOfInt.setEvaluator(f50.getInstance());
            eVar.a.getTiming("color").apply(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
        }
    }

    private void createDependencyTranslationAnimation(@kya View view, @kya View view2, boolean z, @kya e eVar, @kya List<Animator> list) {
        float fCalculateTranslationX = calculateTranslationX(view, view2, eVar.b);
        float fCalculateTranslationY = calculateTranslationY(view, view2, eVar.b);
        Pair<vja, vja> pairCalculateMotionTiming = calculateMotionTiming(fCalculateTranslationX, fCalculateTranslationY, z, eVar);
        vja vjaVar = (vja) pairCalculateMotionTiming.first;
        vja vjaVar2 = (vja) pairCalculateMotionTiming.second;
        Property property = View.TRANSLATION_X;
        if (!z) {
            fCalculateTranslationX = this.o;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fCalculateTranslationX);
        Property property2 = View.TRANSLATION_Y;
        if (!z) {
            fCalculateTranslationY = this.p;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fCalculateTranslationY);
        vjaVar.apply(objectAnimatorOfFloat);
        vjaVar2.apply(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    @pxf(21)
    private void createElevationAnimation(View view, @kya View view2, boolean z, boolean z2, @kya e eVar, @kya List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        float elevation = vfh.getElevation(view2) - vfh.getElevation(view);
        if (z) {
            if (!z2) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -elevation);
        }
        eVar.a.getTiming("elevation").apply(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createExpansionAnimation(@kya View view, View view2, boolean z, boolean z2, @kya e eVar, float f, float f2, @kya List<Animator> list, @kya List<Animator.AnimatorListener> list2) {
        Animator animatorCreateCircularReveal;
        if (view2 instanceof com.google.android.material.circularreveal.c) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            float fCalculateRevealCenterX = calculateRevealCenterX(view, view2, eVar.b);
            float fCalculateRevealCenterY = calculateRevealCenterY(view, view2, eVar.b);
            ((FloatingActionButton) view).getContentRect(this.k);
            float fWidth = this.k.width() / 2.0f;
            vja timing = eVar.a.getTiming("expansion");
            if (z) {
                if (!z2) {
                    cVar.setRevealInfo(new com.google.android.material.circularreveal.c.e(fCalculateRevealCenterX, fCalculateRevealCenterY, fWidth));
                }
                if (z2) {
                    fWidth = cVar.getRevealInfo().c;
                }
                animatorCreateCircularReveal = com.google.android.material.circularreveal.a.createCircularReveal(cVar, fCalculateRevealCenterX, fCalculateRevealCenterY, jq9.distanceToFurthestCorner(fCalculateRevealCenterX, fCalculateRevealCenterY, 0.0f, 0.0f, f, f2));
                animatorCreateCircularReveal.addListener(new d(cVar));
                createPreFillRadialExpansion(view2, timing.getDelay(), (int) fCalculateRevealCenterX, (int) fCalculateRevealCenterY, fWidth, list);
            } else {
                float f3 = cVar.getRevealInfo().c;
                Animator animatorCreateCircularReveal2 = com.google.android.material.circularreveal.a.createCircularReveal(cVar, fCalculateRevealCenterX, fCalculateRevealCenterY, fWidth);
                int i = (int) fCalculateRevealCenterX;
                int i2 = (int) fCalculateRevealCenterY;
                createPreFillRadialExpansion(view2, timing.getDelay(), i, i2, f3, list);
                createPostFillRadialExpansion(view2, timing.getDelay(), timing.getDuration(), eVar.a.getTotalDuration(), i, i2, fWidth, list);
                animatorCreateCircularReveal = animatorCreateCircularReveal2;
            }
            timing.apply(animatorCreateCircularReveal);
            list.add(animatorCreateCircularReveal);
            list2.add(com.google.android.material.circularreveal.a.createCircularRevealListener(cVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createIconFadeAnimation(View view, View view2, boolean z, boolean z2, @kya e eVar, @kya List<Animator> list, @kya List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfInt;
        if ((view2 instanceof com.google.android.material.circularreveal.c) && (view instanceof ImageView)) {
            com.google.android.material.circularreveal.c cVar = (com.google.android.material.circularreveal.c) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                return;
            }
            drawable.mutate();
            if (z) {
                if (!z2) {
                    drawable.setAlpha(255);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, ki4.b, 0);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, ki4.b, 255);
            }
            objectAnimatorOfInt.addUpdateListener(new b(view2));
            eVar.a.getTiming("iconFade").apply(objectAnimatorOfInt);
            list.add(objectAnimatorOfInt);
            list2.add(new c(cVar, drawable));
        }
    }

    private void createPostFillRadialExpansion(View view, long j, long j2, long j3, int i, int i2, float f, @kya List<Animator> list) {
        long j4 = j + j2;
        if (j4 < j3) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            animatorCreateCircularReveal.setStartDelay(j4);
            animatorCreateCircularReveal.setDuration(j3 - j4);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void createPreFillRadialExpansion(View view, long j, int i, int i2, float f, @kya List<Animator> list) {
        if (j > 0) {
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, i, i2, f, f);
            animatorCreateCircularReveal.setStartDelay(0L);
            animatorCreateCircularReveal.setDuration(j);
            list.add(animatorCreateCircularReveal);
        }
    }

    private void createTranslationAnimation(@kya View view, @kya View view2, boolean z, boolean z2, @kya e eVar, @kya List<Animator> list, List<Animator.AnimatorListener> list2, @kya RectF rectF) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        float fCalculateTranslationX = calculateTranslationX(view, view2, eVar.b);
        float fCalculateTranslationY = calculateTranslationY(view, view2, eVar.b);
        Pair<vja, vja> pairCalculateMotionTiming = calculateMotionTiming(fCalculateTranslationX, fCalculateTranslationY, z, eVar);
        vja vjaVar = (vja) pairCalculateMotionTiming.first;
        vja vjaVar2 = (vja) pairCalculateMotionTiming.second;
        if (z) {
            if (!z2) {
                view2.setTranslationX(-fCalculateTranslationX);
                view2.setTranslationY(-fCalculateTranslationY);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            calculateChildVisibleBoundsAtEndOfExpansion(view2, eVar, vjaVar, vjaVar2, -fCalculateTranslationX, -fCalculateTranslationY, 0.0f, 0.0f, rectF);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fCalculateTranslationX);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fCalculateTranslationY);
        }
        vjaVar.apply(objectAnimatorOfFloat);
        vjaVar2.apply(objectAnimatorOfFloat2);
        list.add(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat2);
    }

    private int getBackgroundTint(@kya View view) {
        ColorStateList backgroundTintList = vfh.getBackgroundTintList(view);
        if (backgroundTintList != null) {
            return backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor());
        }
        return 0;
    }

    @l1b
    private ViewGroup toViewGroupOrNull(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @kya
    public AnimatorSet e(@kya View view, @kya View view2, boolean z, boolean z2) {
        e eVarF = f(view2.getContext(), z);
        if (z) {
            this.o = view.getTranslationX();
            this.p = view.getTranslationY();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        createElevationAnimation(view, view2, z, z2, eVarF, arrayList, arrayList2);
        RectF rectF = this.l;
        createTranslationAnimation(view, view2, z, z2, eVarF, arrayList, arrayList2, rectF);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        createDependencyTranslationAnimation(view, view2, z, eVarF, arrayList);
        createIconFadeAnimation(view, view2, z, z2, eVarF, arrayList, arrayList2);
        createExpansionAnimation(view, view2, z, z2, eVarF, fWidth, fHeight, arrayList, arrayList2);
        createColorAnimation(view, view2, z, z2, eVarF, arrayList, arrayList2);
        createChildrenFadeAnimation(view, view2, z, z2, eVarF, arrayList, arrayList2);
        AnimatorSet animatorSet = new AnimatorSet();
        dz.playTogether(animatorSet, arrayList);
        animatorSet.addListener(new a(z, view2, view));
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            animatorSet.addListener(arrayList2.get(i));
        }
        return animatorSet;
    }

    public abstract e f(Context context, boolean z);

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @em1
    public boolean layoutDependsOn(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @em1
    public void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
        if (gVar.h == 0) {
            gVar.h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new Rect();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new int[2];
    }
}
