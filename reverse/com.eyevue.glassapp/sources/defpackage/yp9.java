package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ikh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public abstract class yp9<P extends ikh> extends Visibility {
    public final P a;

    @l1b
    public ikh b;
    public final List<ikh> c = new ArrayList();

    public yp9(P p, @l1b ikh ikhVar) {
        this.a = p;
        this.b = ikhVar;
    }

    private static void addAnimatorIfNeeded(List<Animator> list, @l1b ikh ikhVar, ViewGroup viewGroup, View view, boolean z) {
        if (ikhVar == null) {
            return;
        }
        Animator animatorCreateAppear = z ? ikhVar.createAppear(viewGroup, view) : ikhVar.createDisappear(viewGroup, view);
        if (animatorCreateAppear != null) {
            list.add(animatorCreateAppear);
        }
    }

    private Animator createAnimator(@kya ViewGroup viewGroup, @kya View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        addAnimatorIfNeeded(arrayList, this.a, viewGroup, view, z);
        addAnimatorIfNeeded(arrayList, this.b, viewGroup, view, z);
        Iterator<ikh> it = this.c.iterator();
        while (it.hasNext()) {
            addAnimatorIfNeeded(arrayList, it.next(), viewGroup, view, z);
        }
        maybeApplyThemeValues(viewGroup.getContext(), z);
        dz.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    private void maybeApplyThemeValues(@kya Context context, boolean z) {
        zog.q(this, context, b(z));
        zog.r(this, context, c(z), a(z));
    }

    @kya
    public TimeInterpolator a(boolean z) {
        return qy.b;
    }

    public void addAdditionalAnimatorProvider(@kya ikh ikhVar) {
        this.c.add(ikhVar);
    }

    @qb0
    public int b(boolean z) {
        return 0;
    }

    @qb0
    public int c(boolean z) {
        return 0;
    }

    public void clearAdditionalAnimatorProvider() {
        this.c.clear();
    }

    @kya
    public P getPrimaryAnimatorProvider() {
        return this.a;
    }

    @l1b
    public ikh getSecondaryAnimatorProvider() {
        return this.b;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimator(viewGroup, view, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return createAnimator(viewGroup, view, false);
    }

    public boolean removeAdditionalAnimatorProvider(@kya ikh ikhVar) {
        return this.c.remove(ikhVar);
    }

    public void setSecondaryAnimatorProvider(@l1b ikh ikhVar) {
        this.b = ikhVar;
    }
}
