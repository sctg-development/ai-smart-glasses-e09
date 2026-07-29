package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class n45 {
    public final View a;
    public final View b;
    public final List<AnimatorListenerAdapter> c = new ArrayList();
    public final List<View> d = new ArrayList();

    @l1b
    public ValueAnimator.AnimatorUpdateListener e;
    public long f;
    public int g;
    public int h;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            n45.this.b.setVisibility(0);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            n45.this.b.setVisibility(8);
        }
    }

    public n45(@kya View view, @kya View view2) {
        this.a = view;
        this.b = view2;
    }

    private void addListeners(Animator animator, List<AnimatorListenerAdapter> list) {
        Iterator<AnimatorListenerAdapter> it = list.iterator();
        while (it.hasNext()) {
            animator.addListener(it.next());
        }
    }

    private AnimatorSet getAnimatorSet(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(getExpandCollapseAnimator(z), getExpandedViewChildrenAlphaAnimator(z), getEndAnchoredViewsTranslateAnimator(z));
        return animatorSet;
    }

    private Animator getEndAnchoredViewsTranslateAnimator(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((this.b.getLeft() - this.a.getLeft()) + (this.a.getRight() - this.b.getRight()), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(vma.translationXListener(this.d));
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.setInterpolator(ard.of(z, qy.b));
        return valueAnimatorOfFloat;
    }

    private Animator getExpandCollapseAnimator(boolean z) {
        Rect rectCalculateRectFromBounds = jjh.calculateRectFromBounds(this.a, this.g);
        Rect rectCalculateRectFromBounds2 = jjh.calculateRectFromBounds(this.b, this.h);
        final Rect rect = new Rect(rectCalculateRectFromBounds);
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new qcd(rect), rectCalculateRectFromBounds, rectCalculateRectFromBounds2);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m45
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$getExpandCollapseAnimator$0(rect, valueAnimator);
            }
        });
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.e;
        if (animatorUpdateListener != null) {
            valueAnimatorOfObject.addUpdateListener(animatorUpdateListener);
        }
        valueAnimatorOfObject.setDuration(this.f);
        valueAnimatorOfObject.setInterpolator(ard.of(z, qy.b));
        return valueAnimatorOfObject;
    }

    private Animator getExpandedViewChildrenAlphaAnimator(boolean z) {
        List<View> children = jjh.getChildren(this.b);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(vma.alphaListener(children));
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.setInterpolator(ard.of(z, qy.a));
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getExpandCollapseAnimator$0(Rect rect, ValueAnimator valueAnimator) {
        jjh.setBoundsFromRect(this.b, rect);
    }

    @vn1
    @kya
    public n45 addEndAnchoredViews(@kya View... viewArr) {
        Collections.addAll(this.d, viewArr);
        return this;
    }

    @vn1
    @kya
    public n45 addListener(@kya AnimatorListenerAdapter animatorListenerAdapter) {
        this.c.add(animatorListenerAdapter);
        return this;
    }

    @kya
    public Animator getCollapseAnimator() {
        AnimatorSet animatorSet = getAnimatorSet(false);
        animatorSet.addListener(new b());
        addListeners(animatorSet, this.c);
        return animatorSet;
    }

    @kya
    public Animator getExpandAnimator() {
        AnimatorSet animatorSet = getAnimatorSet(true);
        animatorSet.addListener(new a());
        addListeners(animatorSet, this.c);
        return animatorSet;
    }

    @vn1
    @kya
    public n45 setAdditionalUpdateListener(@l1b ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.e = animatorUpdateListener;
        return this;
    }

    @vn1
    @kya
    public n45 setCollapsedViewOffsetY(int i) {
        this.g = i;
        return this;
    }

    @vn1
    @kya
    public n45 setDuration(long j) {
        this.f = j;
        return this;
    }

    @vn1
    @kya
    public n45 setExpandedViewOffsetY(int i) {
        this.h = i;
        return this;
    }

    @vn1
    @kya
    public n45 addEndAnchoredViews(@kya Collection<View> collection) {
        this.d.addAll(collection);
        return this;
    }
}
