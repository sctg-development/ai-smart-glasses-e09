package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class afa extends RecyclerView.ItemDecoration {
    public final Drawable a;
    public final int b;
    public final int c;

    public afa(Drawable divider, int leftIndent, int rightIndent) {
        this.a = divider;
        this.b = leftIndent;
        this.c = rightIndent;
    }

    private int dpToPx(Context context, int dp) {
        return (int) (dp * context.getResources().getDisplayMetrics().density);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@kya Rect outRect, @kya View view, @kya RecyclerView parent, @kya RecyclerView.State state) {
        if (parent.getChildAdapterPosition(view) < parent.getAdapter().getItemCount() - 1) {
            outRect.bottom = this.a.getIntrinsicHeight();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@kya Canvas canvas, @kya RecyclerView parent, @kya RecyclerView.State state) {
        int paddingLeft = parent.getPaddingLeft();
        int width = parent.getWidth() - parent.getPaddingRight();
        for (int i = 0; i < parent.getChildCount() - 1; i++) {
            View childAt = parent.getChildAt(i);
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt.getLayoutParams();
            int iDpToPx = dpToPx(parent.getContext(), this.b) + paddingLeft;
            int iDpToPx2 = width - dpToPx(parent.getContext(), this.c);
            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            this.a.setBounds(iDpToPx, bottom, iDpToPx2, this.a.getIntrinsicHeight() + bottom);
            this.a.draw(canvas);
        }
    }
}
