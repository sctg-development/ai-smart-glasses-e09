package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.yanzhenjie.recyclerview.widget.DefaultLoadMoreView;
import defpackage.gmb;
import defpackage.jmb;
import defpackage.lh;
import defpackage.lmb;
import defpackage.mmb;
import defpackage.nmb;
import defpackage.nsf;
import defpackage.omb;
import defpackage.osf;
import defpackage.qq3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeRecyclerView extends RecyclerView {
    public static final int r1 = 1;
    public static final int s1 = -1;
    public static final int t1 = -1;
    public osf C;
    public lmb F;
    public gmb H;
    public jmb L;
    public lh M;
    public boolean N;
    public List<Integer> Q;
    public int a;
    public SwipeMenuLayout b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public RecyclerView.AdapterDataObserver g1;
    public List<View> h1;
    public List<View> i1;
    public int j1;
    public boolean k1;
    public boolean l1;
    public qq3 m;
    public boolean m1;
    public boolean n1;
    public boolean o1;
    public h p1;
    public g q1;

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ GridLayoutManager a;
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup b;

        public a(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.a = gridLayoutManager;
            this.b = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (SwipeRecyclerView.this.M.isHeader(i) || SwipeRecyclerView.this.M.isFooter(i)) {
                return this.a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i - SwipeRecyclerView.this.getHeaderCount());
            }
            return 1;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static class d implements gmb {
        public SwipeRecyclerView a;
        public gmb b;

        public d(SwipeRecyclerView swipeRecyclerView, gmb gmbVar) {
            this.a = swipeRecyclerView;
            this.b = gmbVar;
        }

        @Override // defpackage.gmb
        public void onItemClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(view, headerCount);
            }
        }
    }

    public static class e implements jmb {
        public SwipeRecyclerView a;
        public jmb b;

        public e(SwipeRecyclerView swipeRecyclerView, jmb jmbVar) {
            this.a = swipeRecyclerView;
            this.b = jmbVar;
        }

        @Override // defpackage.jmb
        public void onItemLongClick(View view, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemLongClick(view, headerCount);
            }
        }
    }

    public static class f implements lmb {
        public SwipeRecyclerView a;
        public lmb b;

        public f(SwipeRecyclerView swipeRecyclerView, lmb lmbVar) {
            this.a = swipeRecyclerView;
            this.b = lmbVar;
        }

        @Override // defpackage.lmb
        public void onItemClick(nsf nsfVar, int i) {
            int headerCount = i - this.a.getHeaderCount();
            if (headerCount >= 0) {
                this.b.onItemClick(nsfVar, headerCount);
            }
        }
    }

    public interface g {
        void onLoadMore();
    }

    public interface h {
        void onLoadError(int i, String str);

        void onLoadFinish(boolean z, boolean z2);

        void onLoading();

        void onWaitToLoadMore(g gVar);
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    private void checkAdapterExist(String str) {
        if (this.M != null) {
            throw new IllegalStateException(str);
        }
    }

    private void dispatchLoadMore() {
        if (this.m1) {
            return;
        }
        if (!this.l1) {
            h hVar = this.p1;
            if (hVar != null) {
                hVar.onWaitToLoadMore(this.q1);
                return;
            }
            return;
        }
        if (this.k1 || this.n1 || !this.o1) {
            return;
        }
        this.k1 = true;
        h hVar2 = this.p1;
        if (hVar2 != null) {
            hVar2.onLoading();
        }
        g gVar = this.q1;
        if (gVar != null) {
            gVar.onLoadMore();
        }
    }

    private View getSwipeMenuView(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return view;
    }

    private boolean handleUnDown(int i, int i2, boolean z) {
        int i3 = this.d - i;
        int i4 = this.e - i2;
        if (Math.abs(i3) > this.a && Math.abs(i3) > Math.abs(i4)) {
            return false;
        }
        if (Math.abs(i4) >= this.a || Math.abs(i3) >= this.a) {
            return z;
        }
        return false;
    }

    private void initializeItemTouchHelper() {
        if (this.m == null) {
            qq3 qq3Var = new qq3();
            this.m = qq3Var;
            qq3Var.attachToRecyclerView(this);
        }
    }

    public void addFooterView(View view) {
        this.i1.add(view);
        lh lhVar = this.M;
        if (lhVar != null) {
            lhVar.addFooterViewAndNotify(view);
        }
    }

    public void addHeaderView(View view) {
        this.h1.add(view);
        lh lhVar = this.M;
        if (lhVar != null) {
            lhVar.addHeaderViewAndNotify(view);
        }
    }

    public int getFooterCount() {
        lh lhVar = this.M;
        if (lhVar == null) {
            return 0;
        }
        return lhVar.getFooterCount();
    }

    public int getHeaderCount() {
        lh lhVar = this.M;
        if (lhVar == null) {
            return 0;
        }
        return lhVar.getHeaderCount();
    }

    public int getItemViewType(int i) {
        lh lhVar = this.M;
        if (lhVar == null) {
            return 0;
        }
        return lhVar.getItemViewType(i);
    }

    public RecyclerView.Adapter getOriginAdapter() {
        lh lhVar = this.M;
        if (lhVar == null) {
            return null;
        }
        return lhVar.getOriginAdapter();
    }

    public boolean isItemViewSwipeEnabled() {
        initializeItemTouchHelper();
        return this.m.isItemViewSwipeEnabled();
    }

    public boolean isLongPressDragEnabled() {
        initializeItemTouchHelper();
        return this.m.isLongPressDragEnabled();
    }

    public boolean isSwipeItemMenuEnabled() {
        return this.N;
    }

    public void loadMoreError(int i, String str) {
        this.k1 = false;
        this.m1 = true;
        h hVar = this.p1;
        if (hVar != null) {
            hVar.onLoadError(i, str);
        }
    }

    public final void loadMoreFinish(boolean z, boolean z2) {
        this.k1 = false;
        this.m1 = false;
        this.n1 = z;
        this.o1 = z2;
        h hVar = this.p1;
        if (hVar != null) {
            hVar.onLoadFinish(z, z2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0042  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        boolean z;
        SwipeMenuLayout swipeMenuLayout2;
        ViewParent parent;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (this.f || this.C == null) {
            return zOnInterceptTouchEvent;
        }
        boolean z2 = true;
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int childAdapterPosition = getChildAdapterPosition(findChildViewUnder(x, y));
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View swipeMenuView = getSwipeMenuView(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (swipeMenuView instanceof SwipeMenuLayout) {
                swipeMenuLayout = (SwipeMenuLayout) swipeMenuView;
            } else {
                swipeMenuLayout = null;
            }
        } else {
            swipeMenuLayout = null;
        }
        boolean z3 = this.N && !this.Q.contains(Integer.valueOf(childAdapterPosition));
        if (swipeMenuLayout != null) {
            swipeMenuLayout.setSwipeEnable(z3);
        }
        if (!z3) {
            return zOnInterceptTouchEvent;
        }
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    zOnInterceptTouchEvent = handleUnDown(x, y, zOnInterceptTouchEvent);
                    if (this.b == null || (parent = getParent()) == null) {
                        return zOnInterceptTouchEvent;
                    }
                    int i = this.d - x;
                    boolean z4 = i > 0 && (this.b.hasRightMenu() || this.b.isLeftCompleteOpen());
                    boolean z5 = i < 0 && (this.b.hasLeftMenu() || this.b.isRightCompleteOpen());
                    if (!z4 && !z5) {
                        z2 = false;
                    }
                    parent.requestDisallowInterceptTouchEvent(z2);
                } else if (action != 3) {
                    return zOnInterceptTouchEvent;
                }
            }
            return handleUnDown(x, y, zOnInterceptTouchEvent);
        }
        this.d = x;
        this.e = y;
        if (childAdapterPosition == this.c || (swipeMenuLayout2 = this.b) == null || !swipeMenuLayout2.isMenuOpen()) {
            z = false;
        } else {
            this.b.smoothCloseMenu();
            z = true;
        }
        if (z) {
            this.b = null;
            this.c = -1;
            return z;
        }
        if (swipeMenuLayout == null) {
            return z;
        }
        this.b = swipeMenuLayout;
        this.c = childAdapterPosition;
        return z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        this.j1 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrolled(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int itemCount = layoutManager.getItemCount();
            if (itemCount > 0 && itemCount == linearLayoutManager.findLastVisibleItemPosition() + 1) {
                int i3 = this.j1;
                if (i3 == 1 || i3 == 2) {
                    dispatchLoadMore();
                    return;
                }
                return;
            }
            return;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int itemCount2 = layoutManager.getItemCount();
            if (itemCount2 <= 0) {
                return;
            }
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            if (itemCount2 == iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1] + 1) {
                int i4 = this.j1;
                if (i4 == 1 || i4 == 2) {
                    dispatchLoadMore();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        if (motionEvent.getAction() == 2 && (swipeMenuLayout = this.b) != null && swipeMenuLayout.isMenuOpen()) {
            this.b.smoothCloseMenu();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeFooterView(View view) {
        this.i1.remove(view);
        lh lhVar = this.M;
        if (lhVar != null) {
            lhVar.removeFooterViewAndNotify(view);
        }
    }

    public void removeHeaderView(View view) {
        this.h1.remove(view);
        lh lhVar = this.M;
        if (lhVar != null) {
            lhVar.removeHeaderViewAndNotify(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        lh lhVar = this.M;
        if (lhVar != null) {
            lhVar.getOriginAdapter().unregisterAdapterDataObserver(this.g1);
        }
        if (adapter == null) {
            this.M = null;
        } else {
            adapter.registerAdapterDataObserver(this.g1);
            lh lhVar2 = new lh(getContext(), adapter);
            this.M = lhVar2;
            lhVar2.setOnItemClickListener(this.H);
            this.M.setOnItemLongClickListener(this.L);
            this.M.c(this.C);
            this.M.setOnItemMenuClickListener(this.F);
            if (this.h1.size() > 0) {
                Iterator<View> it = this.h1.iterator();
                while (it.hasNext()) {
                    this.M.addHeaderView(it.next());
                }
            }
            if (this.i1.size() > 0) {
                Iterator<View> it2 = this.i1.iterator();
                while (it2.hasNext()) {
                    this.M.addFooterView(it2.next());
                }
            }
        }
        super.setAdapter(this.M);
    }

    public void setAutoLoadMore(boolean z) {
        this.l1 = z;
    }

    public void setItemViewSwipeEnabled(boolean z) {
        initializeItemTouchHelper();
        this.f = z;
        this.m.setItemViewSwipeEnabled(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
        super.setLayoutManager(layoutManager);
    }

    public void setLoadMoreListener(g gVar) {
        this.q1 = gVar;
    }

    public void setLoadMoreView(h hVar) {
        this.p1 = hVar;
    }

    public void setLongPressDragEnabled(boolean z) {
        initializeItemTouchHelper();
        this.m.setLongPressDragEnabled(z);
    }

    public void setOnItemClickListener(gmb gmbVar) {
        if (gmbVar == null) {
            return;
        }
        checkAdapterExist("Cannot set item click listener, setAdapter has already been called.");
        this.H = new d(this, gmbVar);
    }

    public void setOnItemLongClickListener(jmb jmbVar) {
        if (jmbVar == null) {
            return;
        }
        checkAdapterExist("Cannot set item long click listener, setAdapter has already been called.");
        this.L = new e(this, jmbVar);
    }

    public void setOnItemMenuClickListener(lmb lmbVar) {
        if (lmbVar == null) {
            return;
        }
        checkAdapterExist("Cannot set menu item click listener, setAdapter has already been called.");
        this.F = new f(this, lmbVar);
    }

    public void setOnItemMoveListener(mmb mmbVar) {
        initializeItemTouchHelper();
        this.m.setOnItemMoveListener(mmbVar);
    }

    public void setOnItemMovementListener(nmb nmbVar) {
        initializeItemTouchHelper();
        this.m.setOnItemMovementListener(nmbVar);
    }

    public void setOnItemStateChangedListener(omb ombVar) {
        initializeItemTouchHelper();
        this.m.setOnItemStateChangedListener(ombVar);
    }

    public void setSwipeItemMenuEnabled(boolean z) {
        this.N = z;
    }

    public void setSwipeMenuCreator(osf osfVar) {
        if (osfVar == null) {
            return;
        }
        checkAdapterExist("Cannot set menu creator, setAdapter has already been called.");
        this.C = osfVar;
    }

    public void smoothCloseMenu() {
        SwipeMenuLayout swipeMenuLayout = this.b;
        if (swipeMenuLayout == null || !swipeMenuLayout.isMenuOpen()) {
            return;
        }
        this.b.smoothCloseMenu();
    }

    public void smoothOpenLeftMenu(int i) {
        smoothOpenMenu(i, 1, 200);
    }

    public void smoothOpenMenu(int i, int i2, int i3) {
        SwipeMenuLayout swipeMenuLayout = this.b;
        if (swipeMenuLayout != null && swipeMenuLayout.isMenuOpen()) {
            this.b.smoothCloseMenu();
        }
        int headerCount = i + getHeaderCount();
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(headerCount);
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            View swipeMenuView = getSwipeMenuView(viewHolderFindViewHolderForAdapterPosition.itemView);
            if (swipeMenuView instanceof SwipeMenuLayout) {
                SwipeMenuLayout swipeMenuLayout2 = (SwipeMenuLayout) swipeMenuView;
                this.b = swipeMenuLayout2;
                if (i2 == -1) {
                    this.c = headerCount;
                    swipeMenuLayout2.smoothOpenRightMenu(i3);
                } else if (i2 == 1) {
                    this.c = headerCount;
                    swipeMenuLayout2.smoothOpenLeftMenu(i3);
                }
            }
        }
    }

    public void smoothOpenRightMenu(int i) {
        smoothOpenMenu(i, -1, 200);
    }

    public void startDrag(RecyclerView.ViewHolder viewHolder) {
        initializeItemTouchHelper();
        this.m.startDrag(viewHolder);
    }

    public void startSwipe(RecyclerView.ViewHolder viewHolder) {
        initializeItemTouchHelper();
        this.m.startSwipe(viewHolder);
    }

    public void useDefaultLoadMore() {
        DefaultLoadMoreView defaultLoadMoreView = new DefaultLoadMoreView(getContext());
        addFooterView(defaultLoadMoreView);
        setLoadMoreView(defaultLoadMoreView);
    }

    public class b extends RecyclerView.AdapterDataObserver {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            SwipeRecyclerView.this.M.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            SwipeRecyclerView.this.M.notifyItemRangeChanged(i + SwipeRecyclerView.this.getHeaderCount(), i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            SwipeRecyclerView.this.M.notifyItemRangeInserted(i + SwipeRecyclerView.this.getHeaderCount(), i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            SwipeRecyclerView.this.M.notifyItemMoved(i + SwipeRecyclerView.this.getHeaderCount(), i2 + SwipeRecyclerView.this.getHeaderCount());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            SwipeRecyclerView.this.M.notifyItemRangeRemoved(i + SwipeRecyclerView.this.getHeaderCount(), i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            SwipeRecyclerView.this.M.notifyItemRangeChanged(i + SwipeRecyclerView.this.getHeaderCount(), i2, obj);
        }
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean isSwipeItemMenuEnabled(int i) {
        return !this.Q.contains(Integer.valueOf(i));
    }

    public void setSwipeItemMenuEnabled(int i, boolean z) {
        if (z) {
            if (this.Q.contains(Integer.valueOf(i))) {
                this.Q.remove(Integer.valueOf(i));
            }
        } else {
            if (this.Q.contains(Integer.valueOf(i))) {
                return;
            }
            this.Q.add(Integer.valueOf(i));
        }
    }

    public void smoothOpenLeftMenu(int i, int i2) {
        smoothOpenMenu(i, 1, i2);
    }

    public void smoothOpenRightMenu(int i, int i2) {
        smoothOpenMenu(i, -1, i2);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = -1;
        this.N = true;
        this.Q = new ArrayList();
        this.g1 = new b();
        this.h1 = new ArrayList();
        this.i1 = new ArrayList();
        this.j1 = -1;
        this.k1 = false;
        this.l1 = true;
        this.m1 = false;
        this.n1 = true;
        this.o1 = false;
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
