package defpackage;

import androidx.recyclerview.widget.ListUpdateCallback;

/* JADX INFO: loaded from: classes4.dex */
public final class wc1 implements ListUpdateCallback {
    public final nr0<?, ?> a;

    public wc1(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "mAdapter");
        this.a = nr0Var;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onChanged(int i, int i2, @k1b Object obj) {
        nr0<?, ?> nr0Var = this.a;
        nr0Var.notifyItemRangeChanged(i + nr0Var.getHeaderLayoutCount(), i2, obj);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onInserted(int i, int i2) {
        nr0<?, ?> nr0Var = this.a;
        nr0Var.notifyItemRangeInserted(i + nr0Var.getHeaderLayoutCount(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onMoved(int i, int i2) {
        nr0<?, ?> nr0Var = this.a;
        nr0Var.notifyItemMoved(i + nr0Var.getHeaderLayoutCount(), i2 + this.a.getHeaderLayoutCount());
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public void onRemoved(int i, int i2) {
        up0 mLoadMoreModule$com_github_CymChad_brvah = this.a.getMLoadMoreModule$com_github_CymChad_brvah();
        if (mLoadMoreModule$com_github_CymChad_brvah != null && mLoadMoreModule$com_github_CymChad_brvah.hasLoadMoreView() && this.a.getItemCount() == 0) {
            nr0<?, ?> nr0Var = this.a;
            nr0Var.notifyItemRangeRemoved(i + nr0Var.getHeaderLayoutCount(), i2 + 1);
        } else {
            nr0<?, ?> nr0Var2 = this.a;
            nr0Var2.notifyItemRangeRemoved(i + nr0Var2.getHeaderLayoutCount(), i2);
        }
    }
}
