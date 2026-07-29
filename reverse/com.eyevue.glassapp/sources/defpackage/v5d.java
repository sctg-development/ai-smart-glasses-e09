package defpackage;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.d;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v5d<T> extends lp0<T, BaseViewHolder> {
    @zj8
    public abstract int getLayoutId();

    @Override // defpackage.lp0
    @dza
    public BaseViewHolder onCreateViewHolder(@dza ViewGroup viewGroup, int i) {
        t08.checkParameterIsNotNull(viewGroup, d.V1);
        return new BaseViewHolder(jh.getItemView(viewGroup, getLayoutId()));
    }
}
