package defpackage;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public interface aed {
    boolean canLoadMore();

    boolean canRefresh();

    @kya
    View getScrollableView();

    @kya
    View getView();

    void moveSpinner(int i, int i2, int i3);

    void onActionDown(MotionEvent motionEvent);

    ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i);

    void setEnableLoadMoreWhenContentNotFull(boolean z);

    void setScrollBoundaryDecider(q8e q8eVar);

    void setUpComponent(eed eedVar, View view, View view2);
}
