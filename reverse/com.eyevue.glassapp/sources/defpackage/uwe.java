package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.R;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* JADX INFO: loaded from: classes4.dex */
public final class uwe extends wp0 {
    @Override // defpackage.wp0
    @dza
    public View getLoadComplete(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_complete_view);
    }

    @Override // defpackage.wp0
    @dza
    public View getLoadEndView(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_end_view);
    }

    @Override // defpackage.wp0
    @dza
    public View getLoadFailView(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_load_fail_view);
    }

    @Override // defpackage.wp0
    @dza
    public View getLoadingView(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "holder");
        return baseViewHolder.getView(R.id.load_more_loading_view);
    }

    @Override // defpackage.wp0
    @dza
    public View getRootView(@dza ViewGroup viewGroup) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        return jh.getItemView(viewGroup, R.layout.brvah_quick_view_load_more);
    }
}
