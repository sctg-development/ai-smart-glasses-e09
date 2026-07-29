package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class wp0 {
    private final void isVisible(@dza View view, boolean z) {
        view.setVisibility(z ? 0 : 8);
    }

    public void convert(@dza BaseViewHolder baseViewHolder, int i, @dza jz8 jz8Var) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        t08.checkParameterIsNotNull(jz8Var, "loadMoreStatus");
        int i2 = vp0.a[jz8Var.ordinal()];
        if (i2 == 1) {
            isVisible(getLoadingView(baseViewHolder), false);
            isVisible(getLoadComplete(baseViewHolder), true);
            isVisible(getLoadFailView(baseViewHolder), false);
            isVisible(getLoadEndView(baseViewHolder), false);
            return;
        }
        if (i2 == 2) {
            isVisible(getLoadingView(baseViewHolder), true);
            isVisible(getLoadComplete(baseViewHolder), false);
            isVisible(getLoadFailView(baseViewHolder), false);
            isVisible(getLoadEndView(baseViewHolder), false);
            return;
        }
        if (i2 == 3) {
            isVisible(getLoadingView(baseViewHolder), false);
            isVisible(getLoadComplete(baseViewHolder), false);
            isVisible(getLoadFailView(baseViewHolder), true);
            isVisible(getLoadEndView(baseViewHolder), false);
            return;
        }
        if (i2 != 4) {
            return;
        }
        isVisible(getLoadingView(baseViewHolder), false);
        isVisible(getLoadComplete(baseViewHolder), false);
        isVisible(getLoadFailView(baseViewHolder), false);
        isVisible(getLoadEndView(baseViewHolder), true);
    }

    @dza
    public abstract View getLoadComplete(@dza BaseViewHolder baseViewHolder);

    @dza
    public abstract View getLoadEndView(@dza BaseViewHolder baseViewHolder);

    @dza
    public abstract View getLoadFailView(@dza BaseViewHolder baseViewHolder);

    @dza
    public abstract View getLoadingView(@dza BaseViewHolder baseViewHolder);

    @dza
    public abstract View getRootView(@dza ViewGroup viewGroup);
}
