package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;

/* JADX INFO: loaded from: classes4.dex */
public class up0 implements gz8 {
    public rmb a;
    public boolean b;

    @dza
    public jz8 c;
    public boolean d;

    @dza
    public wp0 e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public boolean j;
    public final nr0<?, ?> k;

    public static final class a implements Runnable {
        public final /* synthetic */ RecyclerView.LayoutManager b;

        public a(RecyclerView.LayoutManager layoutManager) {
            this.b = layoutManager;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (up0.this.isFullScreen((LinearLayoutManager) this.b)) {
                up0.this.b = true;
            }
        }
    }

    public static final class b implements Runnable {
        public final /* synthetic */ RecyclerView.LayoutManager b;

        public b(RecyclerView.LayoutManager layoutManager) {
            this.b = layoutManager;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] iArr = new int[((StaggeredGridLayoutManager) this.b).getSpanCount()];
            ((StaggeredGridLayoutManager) this.b).findLastCompletelyVisibleItemPositions(iArr);
            if (up0.this.getTheBiggestNumber(iArr) + 1 != up0.this.k.getItemCount()) {
                up0.this.b = true;
            }
        }
    }

    public static final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            rmb rmbVar = up0.this.a;
            if (rmbVar != null) {
                rmbVar.onLoadMore();
            }
        }
    }

    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (up0.this.getLoadMoreStatus() == jz8.Fail) {
                up0.this.loadMoreToLoading();
                return;
            }
            if (up0.this.getLoadMoreStatus() == jz8.Complete) {
                up0.this.loadMoreToLoading();
            } else if (up0.this.getEnableLoadMoreEndClick() && up0.this.getLoadMoreStatus() == jz8.End) {
                up0.this.loadMoreToLoading();
            }
        }
    }

    public up0(@dza nr0<?, ?> nr0Var) {
        t08.checkParameterIsNotNull(nr0Var, "baseQuickAdapter");
        this.k = nr0Var;
        this.b = true;
        this.c = jz8.Complete;
        this.e = iz8.getDefLoadMoreView();
        this.g = true;
        this.h = true;
        this.i = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getTheBiggestNumber(int[] iArr) {
        int i = -1;
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 > i) {
                    i = i2;
                }
            }
        }
        return i;
    }

    private final void invokeLoadMoreListener() {
        this.c = jz8.Loading;
        RecyclerView mRecyclerView$com_github_CymChad_brvah = this.k.getMRecyclerView$com_github_CymChad_brvah();
        if (mRecyclerView$com_github_CymChad_brvah != null) {
            mRecyclerView$com_github_CymChad_brvah.post(new c());
            return;
        }
        rmb rmbVar = this.a;
        if (rmbVar != null) {
            rmbVar.onLoadMore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFullScreen(LinearLayoutManager linearLayoutManager) {
        return (linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 == this.k.getItemCount() && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) ? false : true;
    }

    public static /* synthetic */ void loadMoreEnd$default(up0 up0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadMoreEnd");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        up0Var.loadMoreEnd(z);
    }

    public final void autoLoadMore$com_github_CymChad_brvah(int i) {
        jz8 jz8Var;
        if (this.g && hasLoadMoreView() && i >= this.k.getItemCount() - this.i && (jz8Var = this.c) == jz8.Complete && jz8Var != jz8.Loading && this.b) {
            invokeLoadMoreListener();
        }
    }

    public final void checkDisableLoadMoreIfNotFullPage() {
        RecyclerView.LayoutManager layoutManager;
        if (this.h) {
            return;
        }
        this.b = false;
        RecyclerView mRecyclerView$com_github_CymChad_brvah = this.k.getMRecyclerView$com_github_CymChad_brvah();
        if (mRecyclerView$com_github_CymChad_brvah == null || (layoutManager = mRecyclerView$com_github_CymChad_brvah.getLayoutManager()) == null) {
            return;
        }
        t08.checkExpressionValueIsNotNull(layoutManager, "recyclerView.layoutManager ?: return");
        if (layoutManager instanceof LinearLayoutManager) {
            mRecyclerView$com_github_CymChad_brvah.postDelayed(new a(layoutManager), 50L);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            mRecyclerView$com_github_CymChad_brvah.postDelayed(new b(layoutManager), 50L);
        }
    }

    public final boolean getEnableLoadMoreEndClick() {
        return this.f;
    }

    @dza
    public final jz8 getLoadMoreStatus() {
        return this.c;
    }

    @dza
    public final wp0 getLoadMoreView() {
        return this.e;
    }

    public final int getLoadMoreViewPosition() {
        if (this.k.hasEmptyView()) {
            return -1;
        }
        nr0<?, ?> nr0Var = this.k;
        return nr0Var.getHeaderLayoutCount() + nr0Var.getData().size() + nr0Var.getFooterLayoutCount();
    }

    public final int getPreLoadNumber() {
        return this.i;
    }

    public final boolean hasLoadMoreView() {
        if (this.a == null || !this.j) {
            return false;
        }
        if (this.c == jz8.End && this.d) {
            return false;
        }
        return !this.k.getData().isEmpty();
    }

    public final boolean isAutoLoadMore() {
        return this.g;
    }

    public final boolean isEnableLoadMore() {
        return this.j;
    }

    public final boolean isEnableLoadMoreIfNotFullPage() {
        return this.h;
    }

    public final boolean isLoadEndMoreGone() {
        return this.d;
    }

    public final boolean isLoading() {
        return this.c == jz8.Loading;
    }

    public final void loadMoreComplete() {
        if (hasLoadMoreView()) {
            this.c = jz8.Complete;
            this.k.notifyItemChanged(getLoadMoreViewPosition());
            checkDisableLoadMoreIfNotFullPage();
        }
    }

    @gb8
    public final void loadMoreEnd() {
        loadMoreEnd$default(this, false, 1, null);
    }

    public final void loadMoreFail() {
        if (hasLoadMoreView()) {
            this.c = jz8.Fail;
            this.k.notifyItemChanged(getLoadMoreViewPosition());
        }
    }

    public final void loadMoreToLoading() {
        jz8 jz8Var = this.c;
        jz8 jz8Var2 = jz8.Loading;
        if (jz8Var == jz8Var2) {
            return;
        }
        this.c = jz8Var2;
        this.k.notifyItemChanged(getLoadMoreViewPosition());
        invokeLoadMoreListener();
    }

    public final void reset$com_github_CymChad_brvah() {
        if (this.a != null) {
            setEnableLoadMore(true);
            this.c = jz8.Complete;
        }
    }

    public final void setAutoLoadMore(boolean z) {
        this.g = z;
    }

    public final void setEnableLoadMore(boolean z) {
        boolean zHasLoadMoreView = hasLoadMoreView();
        this.j = z;
        boolean zHasLoadMoreView2 = hasLoadMoreView();
        if (zHasLoadMoreView) {
            if (zHasLoadMoreView2) {
                return;
            }
            this.k.notifyItemRemoved(getLoadMoreViewPosition());
        } else if (zHasLoadMoreView2) {
            this.c = jz8.Complete;
            this.k.notifyItemInserted(getLoadMoreViewPosition());
        }
    }

    public final void setEnableLoadMoreEndClick(boolean z) {
        this.f = z;
    }

    public final void setEnableLoadMoreIfNotFullPage(boolean z) {
        this.h = z;
    }

    public final void setLoadMoreView(@dza wp0 wp0Var) {
        t08.checkParameterIsNotNull(wp0Var, "<set-?>");
        this.e = wp0Var;
    }

    @Override // defpackage.gz8
    public void setOnLoadMoreListener(@k1b rmb rmbVar) {
        this.a = rmbVar;
        setEnableLoadMore(true);
    }

    public final void setPreLoadNumber(int i) {
        if (i > 1) {
            this.i = i;
        }
    }

    public final void setupViewHolder$com_github_CymChad_brvah(@dza BaseViewHolder baseViewHolder) {
        t08.checkParameterIsNotNull(baseViewHolder, "viewHolder");
        baseViewHolder.itemView.setOnClickListener(new d());
    }

    @gb8
    public final void loadMoreEnd(boolean z) {
        if (hasLoadMoreView()) {
            this.d = z;
            this.c = jz8.End;
            if (z) {
                this.k.notifyItemRemoved(getLoadMoreViewPosition());
            } else {
                this.k.notifyItemChanged(getLoadMoreViewPosition());
            }
        }
    }
}
