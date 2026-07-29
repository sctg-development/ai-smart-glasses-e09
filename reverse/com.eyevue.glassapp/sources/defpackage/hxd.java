package defpackage;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes4.dex */
public class hxd extends RecyclerView.ItemDecoration {
    public SparseArray<b> a;

    public static class a {
        public SparseArray<b> a = new SparseArray<>();

        public SparseArray<b> a() {
            return this.a;
        }

        public hxd build() {
            return new hxd(this.a);
        }

        public c type(int type) {
            return new c(type, this);
        }
    }

    public static class b {
        public int a;
        public int b;
        public boolean c;
        public boolean d;

        public b() {
        }

        public boolean a() {
            return this.c;
        }

        public boolean b() {
            return this.d;
        }

        public int c() {
            return this.a;
        }

        public int d() {
            return this.b;
        }

        public void e(boolean hasLeftRightEdge) {
            this.c = hasLeftRightEdge;
        }

        public void f(boolean hasTopBottomEdge) {
            this.d = hasTopBottomEdge;
        }

        public void g(int leftRightSpace) {
            this.a = leftRightSpace;
        }

        public void h(int topBottomSpace) {
            this.b = topBottomSpace;
        }

        public b(int topBottomSpace, int leftRightSpace, boolean hasTopBottomEdge, boolean hasLeftRightEdge) {
            this.a = leftRightSpace;
            this.b = topBottomSpace;
            this.d = hasTopBottomEdge;
            this.c = hasLeftRightEdge;
        }
    }

    public static class c {
        public int a;
        public b b = new b();
        public a c;

        public c(int type, a builder) {
            this.a = type;
            this.c = builder;
        }

        public a buildType() {
            this.c.a().put(this.a, this.b);
            return this.c;
        }

        public c hasLeftRightEdge(boolean hasEdge) {
            this.b.e(hasEdge);
            return this;
        }

        public c hasTopBottomEdge(boolean hasEdge) {
            this.b.f(hasEdge);
            return this;
        }

        public c leftRightSpace(int space) {
            this.b.g(space);
            return this;
        }

        public c prop(int leftRightSpace, int topBottomSpace, boolean hasLeftRightEdge, boolean hasTopBottomEdge) {
            this.b.g(leftRightSpace);
            this.b.h(topBottomSpace);
            this.b.e(hasLeftRightEdge);
            this.b.f(hasTopBottomEdge);
            return this;
        }

        public c topBottomSpace(int space) {
            this.b.h(space);
            return this;
        }
    }

    public hxd(SparseArray<b> propMap) {
        this.a = propMap;
    }

    public static a builder() {
        return new a();
    }

    public SparseArray<b> a() {
        return this.a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@kya Rect outRect, @kya View view, @kya RecyclerView parent, @kya RecyclerView.State state) {
        b bVar;
        int spanIndex;
        int spanSize;
        int orientation;
        int spanCount;
        int iD;
        int iD2;
        int iD3;
        int iC;
        int iC2;
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter == null) {
            return;
        }
        int itemViewType = adapter.getItemViewType(childAdapterPosition);
        SparseArray<b> sparseArray = this.a;
        if (sparseArray == null || (bVar = sparseArray.get(itemViewType)) == null) {
            return;
        }
        int iC3 = 0;
        if (parent.getLayoutManager() instanceof GridLayoutManager) {
            GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
            spanIndex = layoutParams.getSpanIndex();
            spanSize = layoutParams.getSpanSize();
            GridLayoutManager gridLayoutManager = (GridLayoutManager) parent.getLayoutManager();
            spanCount = gridLayoutManager.getSpanCount();
            orientation = gridLayoutManager.getOrientation();
        } else if (parent.getLayoutManager() instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) view.getLayoutParams();
            spanIndex = layoutParams2.getSpanIndex();
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) parent.getLayoutManager();
            spanCount = staggeredGridLayoutManager.getSpanCount();
            spanSize = layoutParams2.isFullSpan() ? spanCount : 1;
            orientation = staggeredGridLayoutManager.getOrientation();
        } else {
            spanIndex = 0;
            spanSize = 1;
            orientation = 1;
            spanCount = 1;
        }
        int i = childAdapterPosition > 0 ? childAdapterPosition - 1 : -1;
        int i2 = childAdapterPosition < adapter.getItemCount() - 1 ? childAdapterPosition + 1 : -1;
        int i3 = childAdapterPosition > spanIndex ? childAdapterPosition - (spanIndex + 1) : -1;
        int i4 = spanCount - spanIndex;
        int i5 = childAdapterPosition < adapter.getItemCount() - i4 ? ((childAdapterPosition + i4) - spanSize) + 1 : -1;
        boolean z = childAdapterPosition == 0 || i == -1 || itemViewType != adapter.getItemViewType(i) || i3 == -1 || itemViewType != adapter.getItemViewType(i3);
        boolean z2 = childAdapterPosition == adapter.getItemCount() - 1 || i2 == -1 || itemViewType != adapter.getItemViewType(i2) || i5 == -1 || itemViewType != adapter.getItemViewType(i5);
        if (orientation == 1) {
            if (bVar.a()) {
                iC = (bVar.c() * i4) / spanCount;
                iC2 = (bVar.c() * ((spanIndex + (spanSize - 1)) + 1)) / spanCount;
            } else {
                iC = (bVar.c() * spanIndex) / spanCount;
                iC2 = (bVar.c() * ((spanCount - ((spanIndex + spanSize) - 1)) - 1)) / spanCount;
            }
            iD3 = (z && bVar.b()) ? bVar.d() : 0;
            if (!z2 || bVar.b()) {
                iC3 = bVar.d();
            }
            int i6 = iC3;
            iC3 = iC2;
            iD2 = i6;
        } else {
            if (bVar.b()) {
                iD = (bVar.d() * i4) / spanCount;
                iD2 = (bVar.d() * ((spanIndex + (spanSize - 1)) + 1)) / spanCount;
            } else {
                iD = (bVar.d() * spanIndex) / spanCount;
                iD2 = (bVar.d() * ((spanCount - ((spanIndex + spanSize) - 1)) - 1)) / spanCount;
            }
            iD3 = iD;
            iC = (z && bVar.a()) ? bVar.c() : 0;
            if (!z2 || bVar.a()) {
                iC3 = bVar.c();
            }
        }
        outRect.set(iC, iD3, iC3, iD2);
    }
}
