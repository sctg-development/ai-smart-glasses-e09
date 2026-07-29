package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes5.dex */
public interface eed {
    ValueAnimator animSpinner(int i);

    eed finishTwoLevel();

    @kya
    aed getRefreshContent();

    @kya
    fed getRefreshLayout();

    eed moveSpinner(int i, boolean z);

    eed onAutoLoadMoreAnimationEnd(Animator animator, boolean z);

    eed onAutoRefreshAnimationEnd(Animator animator, boolean z);

    eed requestDefaultTranslationContentFor(@kya zdd zddVar, boolean z);

    eed requestDrawBackgroundFor(@kya zdd zddVar, int i);

    eed requestFloorBottomPullUpToCloseRate(float f);

    eed requestFloorDuration(int i);

    eed requestNeedTouchEventFor(@kya zdd zddVar, boolean z);

    eed requestRemeasureHeightFor(@kya zdd zddVar);

    eed setState(@kya ged gedVar);

    eed startTwoLevel(boolean z);
}
