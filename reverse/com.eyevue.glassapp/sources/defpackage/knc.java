package defpackage;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class knc {
    public RecyclerView a;
    public RecyclerView b;
    public boolean c = false;
    public boolean d;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int newState) {
            Log.i("aa", "newState=" + newState);
            if (newState == 0) {
                knc kncVar = knc.this;
                kncVar.syncPositionFrom(kncVar.a, knc.this.b);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@kya RecyclerView recyclerView, int dx, int dy) {
            super.onScrolled(recyclerView, dx, dy);
            if (knc.this.d) {
                knc kncVar = knc.this;
                kncVar.syncPositionFrom(kncVar.a, knc.this.b);
            }
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int newState) {
            if (newState == 0) {
                knc kncVar = knc.this;
                kncVar.syncPositionFrom(kncVar.b, knc.this.a);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@kya RecyclerView recyclerView, int dx, int dy) {
            super.onScrolled(recyclerView, dx, dy);
            if (knc.this.d) {
                return;
            }
            knc kncVar = knc.this;
            kncVar.syncPositionFrom(kncVar.b, knc.this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncPositionFrom(RecyclerView source, RecyclerView target) {
        this.c = true;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) source.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        ((LinearLayoutManager) target.getLayoutManager()).scrollToPositionWithOffset(iFindFirstVisibleItemPosition, viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0);
        this.c = false;
    }

    public boolean isTopView() {
        return this.d;
    }

    public void setTopView(boolean topView) {
        this.d = topView;
    }

    public void syncPositions(RecyclerView rv1, RecyclerView rv2) {
        this.a = rv1;
        this.b = rv2;
        rv1.addOnScrollListener(new a());
        this.b.addOnScrollListener(new b());
    }
}
