package defpackage;

import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p45.b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p45<VH extends b> extends RecyclerView.Adapter<VH> {
    public static final int c = 1;
    public static final int d = 2;
    public final SparseBooleanArray a = new SparseBooleanArray();
    public final List<Integer> b = new ArrayList();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public final /* synthetic */ GridLayoutManager a;
        public final /* synthetic */ GridLayoutManager.SpanSizeLookup b;

        public a(GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.a = gridLayoutManager;
            this.b = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (p45.this.isParentItem(i)) {
                return this.a.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.b;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i);
            }
            return 1;
        }
    }

    public static abstract class b extends RecyclerView.ViewHolder {
        public p45 a;

        public b(@kya View view, p45 p45Var) {
            super(view);
            this.a = p45Var;
        }

        public final int childItemPosition() {
            if (isParentItem()) {
                throw new IllegalStateException("This item is not a child item.");
            }
            return this.a.childItemPosition(getAdapterPosition());
        }

        public final boolean isParentExpanded() {
            return this.a.isExpanded(parentItemPosition());
        }

        public final boolean isParentItem() {
            return this.a.isParentItem(getAdapterPosition());
        }

        public final int parentItemPosition() {
            return this.a.parentItemPosition(getAdapterPosition());
        }
    }

    private void checkViewType(int i) {
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(String.format(Locale.US, "The value [%d] is reserved, please replace it with other values.", Integer.valueOf(i)));
        }
    }

    private int positionFromChildPosition(int i, int i2) {
        int iParentItemCount = parentItemCount();
        int iChildItemCount = 0;
        for (int i3 = 0; i3 < iParentItemCount; i3++) {
            iChildItemCount++;
            if (i == i3) {
                if (i2 < childItemCount(i)) {
                    return (iChildItemCount + (i2 + 1)) - 1;
                }
                throw new IllegalStateException("The child position is invalid: " + i2);
            }
            if (isExpanded(i3)) {
                iChildItemCount += childItemCount(i3);
            }
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    private int positionFromParentPosition(int i) {
        int iParentItemCount = parentItemCount();
        int i2 = 0;
        for (int i3 = 0; i3 < iParentItemCount; i3++) {
            int iChildItemCount = i2 + 1;
            if (i == i3) {
                return i2;
            }
            if (isExpanded(i3)) {
                iChildItemCount += childItemCount(i3);
            }
            i2 = iChildItemCount;
        }
        throw new IllegalStateException("The parent position is invalid: " + i);
    }

    public abstract void bindChildHolder(@kya VH vh, int i, int i2);

    public void bindChildHolder(@kya VH vh, int i, int i2, @kya List<Object> list) {
        bindChildHolder(vh, i, i2);
    }

    public abstract void bindParentHolder(@kya VH vh, int i);

    public void bindParentHolder(@kya VH vh, int i, @kya List<Object> list) {
        bindParentHolder(vh, i);
    }

    public abstract int childItemCount(int i);

    public final int childItemPosition(int i) {
        int iChildItemCount;
        int iParentItemCount = parentItemCount();
        int iChildItemCount2 = 0;
        for (int i2 = 0; i2 < iParentItemCount; i2++) {
            iChildItemCount2++;
            if (isExpanded(i2) && i < (iChildItemCount2 = iChildItemCount2 + (iChildItemCount = childItemCount(i2)))) {
                return iChildItemCount - (iChildItemCount2 - i);
            }
        }
        throw new IllegalStateException("The adapter position is invalid: " + i);
    }

    public int childItemViewType(int i, int i2) {
        return 2;
    }

    public final void collapseParent(int i) {
        if (isExpanded(i)) {
            this.a.append(i, false);
            notifyItemRangeRemoved(positionFromParentPosition(i) + 1, childItemCount(i));
        }
    }

    public abstract VH createChildHolder(@kya ViewGroup viewGroup, int i);

    public abstract VH createParentHolder(@kya ViewGroup viewGroup, int i);

    public final void expandParent(int i) {
        if (isExpanded(i)) {
            return;
        }
        this.a.append(i, true);
        notifyItemRangeInserted(positionFromParentPosition(i) + 1, childItemCount(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iParentItemCount = parentItemCount();
        for (int i = 0; i < iParentItemCount; i++) {
            if (isExpanded(i)) {
                iParentItemCount += childItemCount(i);
            }
        }
        return iParentItemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int iParentItemPosition = parentItemPosition(i);
        if (!isParentItem(i)) {
            int iChildItemViewType = childItemViewType(iParentItemPosition, childItemPosition(i));
            checkViewType(iChildItemViewType);
            return iChildItemViewType;
        }
        int iParentItemViewType = parentItemViewType(iParentItemPosition);
        checkViewType(iParentItemViewType);
        if (!this.b.contains(Integer.valueOf(iParentItemViewType))) {
            this.b.add(Integer.valueOf(iParentItemViewType));
        }
        return iParentItemViewType;
    }

    public final boolean isExpanded(int i) {
        return this.a.get(i, false);
    }

    public final boolean isParentItem(int i) {
        int iParentItemCount = parentItemCount();
        int iChildItemCount = 0;
        for (int i2 = 0; i2 < iParentItemCount; i2++) {
            if (iChildItemCount == i) {
                return true;
            }
            iChildItemCount++;
            if (isExpanded(i2)) {
                iChildItemCount += childItemCount(i2);
            }
        }
        return false;
    }

    public final void notifyChildChanged(int i, int i2) {
        notifyItemChanged(positionFromChildPosition(i, i2));
    }

    public final void notifyChildInserted(int i, int i2) {
        notifyItemInserted(positionFromChildPosition(i, i2));
    }

    public final void notifyChildRemoved(int i, int i2) {
        notifyItemRemoved(positionFromChildPosition(i, i2));
    }

    public final void notifyParentChanged(int i) {
        notifyItemChanged(positionFromParentPosition(i));
    }

    public final void notifyParentInserted(int i) {
        notifyItemInserted(positionFromParentPosition(i));
    }

    public final void notifyParentRemoved(int i) {
        notifyItemRemoved(positionFromParentPosition(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@kya RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
    }

    public abstract int parentItemCount();

    public final int parentItemPosition(int i) {
        int iChildItemCount = 0;
        for (int i2 = 0; i2 < parentItemCount(); i2++) {
            iChildItemCount++;
            if (isExpanded(i2)) {
                iChildItemCount += childItemCount(i2);
            }
            if (i < iChildItemCount) {
                return i2;
            }
        }
        throw new IllegalStateException("The adapter position is not a parent type: " + i);
    }

    public int parentItemViewType(int i) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(@kya RecyclerView.ViewHolder viewHolder, int i, @kya List list) {
        onBindViewHolder((b) viewHolder, i, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public final VH onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        return this.b.contains(Integer.valueOf(i)) ? (VH) createParentHolder(viewGroup, i) : (VH) createChildHolder(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@kya VH vh) {
        if (isParentItem(vh.getAdapterPosition())) {
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }

    public final void onBindViewHolder(@kya VH vh, int i, @kya List<Object> list) {
        int iParentItemPosition = parentItemPosition(i);
        if (isParentItem(i)) {
            bindParentHolder(vh, iParentItemPosition, list);
        } else {
            bindChildHolder(vh, iParentItemPosition, childItemPosition(i), list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @Deprecated
    public final void onBindViewHolder(@kya VH vh, int i) {
    }
}
