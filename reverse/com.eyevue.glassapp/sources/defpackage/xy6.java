package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.f;

/* JADX INFO: loaded from: classes4.dex */
public class xy6 extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final boolean c;

    public xy6(int spanCount, int spacing, boolean includeEdge) {
        this.a = spanCount;
        this.b = spacing;
        this.c = includeEdge;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int spanSize = ((GridLayoutManager) parent.getLayoutManager()).getSpanSizeLookup().getSpanSize(childAdapterPosition);
        int i = this.a;
        int i2 = childAdapterPosition % i;
        if (!this.c) {
            if (spanSize == 2) {
                int i3 = this.b;
                outRect.left = (i2 * i3) / i;
                outRect.right = i3 - (((i2 + 1) * i3) / i);
            } else {
                int i4 = this.b;
                outRect.left = (i2 * i4) / i;
                outRect.right = i4 - (((i2 + 1) * i4) / i);
            }
            if (childAdapterPosition >= i) {
                outRect.top = this.b;
                return;
            }
            return;
        }
        if (spanSize == 2) {
            int i5 = this.b;
            outRect.left = i5 - ((i2 * i5) / i);
            outRect.right = ((i2 + 1) * i5) / i;
            outRect.top = i5;
            outRect.bottom = i5;
            f.e("ltttt首个item", outRect.left + "::" + outRect.right + "::" + outRect.top + "::" + outRect.bottom);
            return;
        }
        int i6 = this.b;
        outRect.left = (i2 * i6) / i;
        outRect.right = i6 - (((i2 + 1) * i6) / i);
        outRect.top = i6;
        outRect.bottom = i6;
        f.e("ltttt", outRect.left + "::" + outRect.right + "::" + outRect.top + "::" + outRect.bottom);
    }
}
