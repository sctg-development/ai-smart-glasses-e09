package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes5.dex */
public interface fed {
    boolean autoLoadMore();

    boolean autoLoadMore(int i);

    boolean autoLoadMore(int i, int i2, float f, boolean z);

    boolean autoLoadMoreAnimationOnly();

    boolean autoRefresh();

    boolean autoRefresh(int i);

    boolean autoRefresh(int i, int i2, float f, boolean z);

    boolean autoRefreshAnimationOnly();

    fed closeHeaderOrFooter();

    fed finishLoadMore();

    fed finishLoadMore(int i);

    fed finishLoadMore(int i, boolean z, boolean z2);

    fed finishLoadMore(boolean z);

    fed finishLoadMoreWithNoMoreData();

    fed finishRefresh();

    fed finishRefresh(int i);

    fed finishRefresh(int i, boolean z, Boolean bool);

    fed finishRefresh(boolean z);

    fed finishRefreshWithNoMoreData();

    @kya
    ViewGroup getLayout();

    @l1b
    ced getRefreshFooter();

    @l1b
    ded getRefreshHeader();

    @kya
    ged getState();

    boolean isLoading();

    boolean isRefreshing();

    fed resetNoMoreData();

    fed setDisableContentWhenLoading(boolean z);

    fed setDisableContentWhenRefresh(boolean z);

    fed setDragRate(@it5(from = 0.0d, to = 1.0d) float f);

    fed setEnableAutoLoadMore(boolean z);

    fed setEnableClipFooterWhenFixedBehind(boolean z);

    fed setEnableClipHeaderWhenFixedBehind(boolean z);

    fed setEnableFooterFollowWhenNoMoreData(boolean z);

    fed setEnableFooterTranslationContent(boolean z);

    fed setEnableHeaderTranslationContent(boolean z);

    fed setEnableLoadMore(boolean z);

    fed setEnableLoadMoreWhenContentNotFull(boolean z);

    fed setEnableNestedScroll(boolean z);

    fed setEnableOverScrollBounce(boolean z);

    fed setEnableOverScrollDrag(boolean z);

    fed setEnablePureScrollMode(boolean z);

    fed setEnableRefresh(boolean z);

    fed setEnableScrollContentWhenLoaded(boolean z);

    fed setEnableScrollContentWhenRefreshed(boolean z);

    fed setFixedFooterViewId(@me7 int i);

    fed setFixedHeaderViewId(@me7 int i);

    fed setFooterHeight(float f);

    fed setFooterHeightPx(int i);

    fed setFooterInsetStart(float f);

    fed setFooterInsetStartPx(int i);

    fed setFooterMaxDragRate(@it5(from = 1.0d, to = 10.0d) float f);

    fed setFooterTranslationViewId(@me7 int i);

    fed setFooterTriggerRate(@it5(from = 0.0d, to = 1.0d) float f);

    fed setHeaderHeight(float f);

    fed setHeaderHeightPx(int i);

    fed setHeaderInsetStart(float f);

    fed setHeaderInsetStartPx(int i);

    fed setHeaderMaxDragRate(@it5(from = 1.0d, to = 10.0d) float f);

    fed setHeaderTranslationViewId(@me7 int i);

    fed setHeaderTriggerRate(@it5(from = 0.0d, to = 1.0d) float f);

    fed setNoMoreData(boolean z);

    fed setOnLoadMoreListener(qmb qmbVar);

    fed setOnMultiListener(wmb wmbVar);

    fed setOnRefreshListener(nnb nnbVar);

    fed setOnRefreshLoadMoreListener(onb onbVar);

    fed setPrimaryColors(@m92 int... iArr);

    fed setPrimaryColorsId(@ba2 int... iArr);

    fed setReboundDuration(int i);

    fed setReboundInterpolator(@kya Interpolator interpolator);

    fed setRefreshContent(@kya View view);

    fed setRefreshContent(@kya View view, int i, int i2);

    fed setRefreshFooter(@kya ced cedVar);

    fed setRefreshFooter(@kya ced cedVar, int i, int i2);

    fed setRefreshHeader(@kya ded dedVar);

    fed setRefreshHeader(@kya ded dedVar, int i, int i2);

    fed setScrollBoundaryDecider(q8e q8eVar);
}
