package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.a0;
import defpackage.jkh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zp9<P extends jkh> extends a0 {
    public final P S1;

    @l1b
    public jkh T1;
    public final List<jkh> U1 = new ArrayList();

    public zp9(P p, @l1b jkh jkhVar) {
        this.S1 = p;
        this.T1 = jkhVar;
    }

    private static void addAnimatorIfNeeded(List<Animator> list, @l1b jkh jkhVar, ViewGroup viewGroup, View view, boolean z) {
        if (jkhVar == null) {
            return;
        }
        Animator animatorCreateAppear = z ? jkhVar.createAppear(viewGroup, view) : jkhVar.createDisappear(viewGroup, view);
        if (animatorCreateAppear != null) {
            list.add(animatorCreateAppear);
        }
    }

    private Animator createAnimator(@kya ViewGroup viewGroup, @kya View view, boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        addAnimatorIfNeeded(arrayList, this.S1, viewGroup, view, z);
        addAnimatorIfNeeded(arrayList, this.T1, viewGroup, view, z);
        Iterator<jkh> it = this.U1.iterator();
        while (it.hasNext()) {
            addAnimatorIfNeeded(arrayList, it.next(), viewGroup, view, z);
        }
        maybeApplyThemeValues(viewGroup.getContext(), z);
        dz.playTogether(animatorSet, arrayList);
        return animatorSet;
    }

    private void maybeApplyThemeValues(@kya Context context, boolean z) {
        apg.q(this, context, q(z));
        apg.r(this, context, r(z), p(z));
    }

    public void addAdditionalAnimatorProvider(@kya jkh jkhVar) {
        this.U1.add(jkhVar);
    }

    public void clearAdditionalAnimatorProvider() {
        this.U1.clear();
    }

    @kya
    public P getPrimaryAnimatorProvider() {
        return this.S1;
    }

    @l1b
    public jkh getSecondaryAnimatorProvider() {
        return this.T1;
    }

    @Override // androidx.transition.a0
    public Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return createAnimator(viewGroup, view, true);
    }

    @Override // androidx.transition.a0
    public Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return createAnimator(viewGroup, view, false);
    }

    @kya
    public TimeInterpolator p(boolean z) {
        return qy.b;
    }

    @qb0
    public int q(boolean z) {
        return 0;
    }

    @qb0
    public int r(boolean z) {
        return 0;
    }

    public boolean removeAdditionalAnimatorProvider(@kya jkh jkhVar) {
        return this.U1.remove(jkhVar);
    }

    public void setSecondaryAnimatorProvider(@l1b jkh jkhVar) {
        this.T1 = jkhVar;
    }
}
