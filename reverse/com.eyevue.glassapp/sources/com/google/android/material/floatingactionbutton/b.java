package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import defpackage.cz;
import defpackage.kya;
import defpackage.l1b;
import defpackage.uja;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void addAnimationListener(@kya Animator.AnimatorListener animatorListener);

    AnimatorSet createAnimator();

    uja getCurrentMotionSpec();

    @cz
    int getDefaultMotionSpecResource();

    List<Animator.AnimatorListener> getListeners();

    @l1b
    uja getMotionSpec();

    void onAnimationCancel();

    void onAnimationEnd();

    void onAnimationStart(Animator animator);

    void onChange(@l1b ExtendedFloatingActionButton.l lVar);

    void performNow();

    void removeAnimationListener(@kya Animator.AnimatorListener animatorListener);

    void setMotionSpec(@l1b uja ujaVar);

    boolean shouldCancel();
}
