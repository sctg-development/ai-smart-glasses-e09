package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class jj9 extends RecyclerView.ItemDecoration {
    public static final int i = 0;
    public static final int j = 1;
    public static final int k = R.style.Widget_MaterialComponents_MaterialDivider;

    @kya
    public Drawable a;
    public int b;

    @m92
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public final Rect h;

    public jj9(@kya Context context, int i2) {
        this(context, null, i2);
    }

    private void drawForHorizontalOrientation(@kya Canvas canvas, @kya RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i2 = paddingTop + this.e;
        int i3 = height - this.f;
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            if (shouldDrawDivider(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.h);
                int iRound = this.h.right + Math.round(childAt.getTranslationX());
                this.a.setBounds(iRound - this.b, i2, iRound, i3);
                this.a.draw(canvas);
            }
        }
        canvas.restore();
    }

    private void drawForVerticalOrientation(@kya Canvas canvas, @kya RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        boolean z = vfh.getLayoutDirection(recyclerView) == 1;
        int i2 = paddingLeft + (z ? this.f : this.e);
        int i3 = width - (z ? this.e : this.f);
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            if (shouldDrawDivider(recyclerView, childAt)) {
                recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.h);
                int iRound = this.h.bottom + Math.round(childAt.getTranslationY());
                this.a.setBounds(i2, iRound - this.b, i3, iRound);
                this.a.draw(canvas);
            }
        }
        canvas.restore();
    }

    private boolean shouldDrawDivider(@kya RecyclerView recyclerView, @kya View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        boolean z = adapter != null && childAdapterPosition == adapter.getItemCount() - 1;
        if (childAdapterPosition != -1) {
            return (!z || this.g) && a(childAdapterPosition, adapter);
        }
        return false;
    }

    public boolean a(int i2, @l1b RecyclerView.Adapter<?> adapter) {
        return true;
    }

    @m92
    public int getDividerColor() {
        return this.c;
    }

    @v1d
    public int getDividerInsetEnd() {
        return this.f;
    }

    @v1d
    public int getDividerInsetStart() {
        return this.e;
    }

    @v1d
    public int getDividerThickness() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@kya Rect rect, @kya View view, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
        rect.set(0, 0, 0, 0);
        if (shouldDrawDivider(recyclerView, view)) {
            if (this.d == 1) {
                rect.bottom = this.b;
            } else {
                rect.right = this.b;
            }
        }
    }

    public int getOrientation() {
        return this.d;
    }

    public boolean isLastItemDecorated() {
        return this.g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDraw(@kya Canvas canvas, @kya RecyclerView recyclerView, @kya RecyclerView.State state) {
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        if (this.d == 1) {
            drawForVerticalOrientation(canvas, recyclerView);
        } else {
            drawForHorizontalOrientation(canvas, recyclerView);
        }
    }

    public void setDividerColor(@m92 int i2) {
        this.c = i2;
        Drawable drawableWrap = mi4.wrap(this.a);
        this.a = drawableWrap;
        mi4.setTint(drawableWrap, i2);
    }

    public void setDividerColorResource(@kya Context context, @ba2 int i2) {
        setDividerColor(gx2.getColor(context, i2));
    }

    public void setDividerInsetEnd(@v1d int i2) {
        this.f = i2;
    }

    public void setDividerInsetEndResource(@kya Context context, @z54 int i2) {
        setDividerInsetEnd(context.getResources().getDimensionPixelOffset(i2));
    }

    public void setDividerInsetStart(@v1d int i2) {
        this.e = i2;
    }

    public void setDividerInsetStartResource(@kya Context context, @z54 int i2) {
        setDividerInsetStart(context.getResources().getDimensionPixelOffset(i2));
    }

    public void setDividerThickness(@v1d int i2) {
        this.b = i2;
    }

    public void setDividerThicknessResource(@kya Context context, @z54 int i2) {
        setDividerThickness(context.getResources().getDimensionPixelSize(i2));
    }

    public void setLastItemDecorated(boolean z) {
        this.g = z;
    }

    public void setOrientation(int i2) {
        if (i2 == 0 || i2 == 1) {
            this.d = i2;
            return;
        }
        throw new IllegalArgumentException("Invalid orientation: " + i2 + ". It should be either HORIZONTAL or VERTICAL");
    }

    public jj9(@kya Context context, @l1b AttributeSet attributeSet, int i2) {
        this(context, attributeSet, R.attr.materialDividerStyle, i2);
    }

    public jj9(@kya Context context, @l1b AttributeSet attributeSet, int i2, int i3) {
        this.h = new Rect();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context, attributeSet, R.styleable.MaterialDivider, i2, k, new int[0]);
        this.c = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.MaterialDivider_dividerColor).getDefaultColor();
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.MaterialDivider_dividerThickness, context.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetStart, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetEnd, 0);
        this.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialDivider_lastItemDecorated, true);
        typedArrayObtainStyledAttributes.recycle();
        this.a = new ShapeDrawable();
        setDividerColor(this.c);
        setOrientation(i3);
    }
}
