package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class rz7 {
    public View a;
    public rp9 b;
    public ScrollView c;
    public final int[] d = new int[2];
    public final int[] e = new int[2];
    public final ViewTreeObserver.OnScrollChangedListener f = new a();

    public class a implements ViewTreeObserver.OnScrollChangedListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            rz7.this.updateInterpolationForScreenPosition();
        }
    }

    public rz7(View view, rp9 rp9Var, ScrollView scrollView) {
        this.a = view;
        this.b = rp9Var;
        this.c = scrollView;
    }

    public void setContainingScrollView(ScrollView scrollView) {
        this.c = scrollView;
    }

    public void setMaterialShapeDrawable(rp9 rp9Var) {
        this.b = rp9Var;
    }

    public void startListeningForScrollChanges(@kya ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.addOnScrollChangedListener(this.f);
    }

    public void stopListeningForScrollChanges(@kya ViewTreeObserver viewTreeObserver) {
        viewTreeObserver.removeOnScrollChangedListener(this.f);
    }

    public void updateInterpolationForScreenPosition() {
        ScrollView scrollView = this.c;
        if (scrollView == null) {
            return;
        }
        if (scrollView.getChildCount() == 0) {
            throw new IllegalStateException("Scroll bar must contain a child to calculate interpolation.");
        }
        this.c.getLocationInWindow(this.d);
        this.c.getChildAt(0).getLocationInWindow(this.e);
        int top = (this.a.getTop() - this.d[1]) + this.e[1];
        int height = this.a.getHeight();
        int height2 = this.c.getHeight();
        if (top < 0) {
            this.b.setInterpolation(Math.max(0.0f, Math.min(1.0f, (top / height) + 1.0f)));
            this.a.invalidate();
            return;
        }
        int i = top + height;
        if (i > height2) {
            this.b.setInterpolation(Math.max(0.0f, Math.min(1.0f, 1.0f - ((i - height2) / height))));
            this.a.invalidate();
        } else if (this.b.getInterpolation() != 1.0f) {
            this.b.setInterpolation(1.0f);
            this.a.invalidate();
        }
    }
}
