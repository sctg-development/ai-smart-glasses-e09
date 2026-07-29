package defpackage;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public class lnc {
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
                lnc lncVar = lnc.this;
                lncVar.syncPositionFrom(lncVar.a, lnc.this.b);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@kya RecyclerView recyclerView, int dx, int dy) {
            super.onScrolled(recyclerView, dx, dy);
            if (lnc.this.d) {
                lnc lncVar = lnc.this;
                lncVar.syncPositionFrom(lncVar.a, lnc.this.b);
            }
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@kya RecyclerView recyclerView, int newState) {
            if (newState == 0) {
                lnc lncVar = lnc.this;
                lncVar.syncPositionFrom(lncVar.b, lnc.this.a);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@kya RecyclerView recyclerView, int dx, int dy) {
            super.onScrolled(recyclerView, dx, dy);
            if (lnc.this.d) {
                return;
            }
            lnc lncVar = lnc.this;
            lncVar.syncPositionFrom(lncVar.b, lnc.this.a);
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
