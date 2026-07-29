package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class z57 extends whh<View> {
    public final Rect i;
    public final Rect j;
    public int k;
    public int l;

    public z57() {
        this.i = new Rect();
        this.j = new Rect();
        this.k = 0;
    }

    private static int resolveGravity(int i) {
        if (i == 0) {
            return 8388659;
        }
        return i;
    }

    @Override // defpackage.whh
    public void a(@kya CoordinatorLayout coordinatorLayout, @kya View view, int i) {
        View viewB = b(coordinatorLayout.getDependencies(view));
        if (viewB == null) {
            super.a(coordinatorLayout, view, i);
            this.k = 0;
            return;
        }
        CoordinatorLayout.g gVar = (CoordinatorLayout.g) view.getLayoutParams();
        Rect rect = this.i;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) gVar).leftMargin, viewB.getBottom() + ((ViewGroup.MarginLayoutParams) gVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) gVar).rightMargin, ((coordinatorLayout.getHeight() + viewB.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin);
        vth lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && vfh.getFitsSystemWindows(coordinatorLayout) && !vfh.getFitsSystemWindows(view)) {
            rect.left += lastWindowInsets.getSystemWindowInsetLeft();
            rect.right -= lastWindowInsets.getSystemWindowInsetRight();
        }
        Rect rect2 = this.j;
        py6.apply(resolveGravity(gVar.c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
        int iC = c(viewB);
        view.layout(rect2.left, rect2.top - iC, rect2.right, rect2.bottom - iC);
        this.k = rect2.top - viewB.getBottom();
    }

    @l1b
    public abstract View b(List<View> list);

    public final int c(View view) {
        if (this.l == 0) {
            return 0;
        }
        float fD = d(view);
        int i = this.l;
        return hq9.clamp((int) (fD * i), 0, i);
    }

    public float d(View view) {
        return 1.0f;
    }

    public int e(@kya View view) {
        return view.getMeasuredHeight();
    }

    public final int f() {
        return this.k;
    }

    public boolean g() {
        return false;
    }

    public final int getOverlayTop() {
        return this.l;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya View view, int i, int i2, int i3, int i4) {
        View viewB;
        vth lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewB = b(coordinatorLayout.getDependencies(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (vfh.getFitsSystemWindows(viewB) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.getSystemWindowInsetTop() + lastWindowInsets.getSystemWindowInsetBottom();
        }
        int iE = size + e(viewB);
        int measuredHeight = viewB.getMeasuredHeight();
        if (g()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iE -= measuredHeight;
        }
        coordinatorLayout.onMeasureChild(view, i, i2, View.MeasureSpec.makeMeasureSpec(iE, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    public final void setOverlayTop(int i) {
        this.l = i;
    }

    public z57(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new Rect();
        this.j = new Rect();
        this.k = 0;
    }
}
