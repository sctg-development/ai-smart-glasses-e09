package androidx.transition;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import defpackage.aq1;
import defpackage.kjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.tt6;
import defpackage.vfh;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"ViewConstructor"})
public class l extends ViewGroup implements tt6 {
    public ViewGroup a;
    public View b;
    public final View c;
    public int d;

    @l1b
    public Matrix e;
    public final ViewTreeObserver.OnPreDrawListener f;

    public class a implements ViewTreeObserver.OnPreDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            vfh.postInvalidateOnAnimation(l.this);
            l lVar = l.this;
            ViewGroup viewGroup = lVar.a;
            if (viewGroup == null || (view = lVar.b) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            vfh.postInvalidateOnAnimation(l.this.a);
            l lVar2 = l.this;
            lVar2.a = null;
            lVar2.b = null;
            return true;
        }
    }

    public l(View view) {
        super(view.getContext());
        this.f = new a();
        this.c = view;
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    public static l a(View view, ViewGroup viewGroup, Matrix matrix) {
        int i;
        k kVar;
        if (!(view.getParent() instanceof ViewGroup)) {
            throw new IllegalArgumentException("Ghosted views must be parented by a ViewGroup");
        }
        k kVarB = k.b(viewGroup);
        l lVarD = d(view);
        if (lVarD == null || (kVar = (k) lVarD.getParent()) == kVarB) {
            i = 0;
        } else {
            i = lVarD.d;
            kVar.removeView(lVarD);
            lVarD = null;
        }
        if (lVarD == null) {
            if (matrix == null) {
                matrix = new Matrix();
                b(view, viewGroup, matrix);
            }
            lVarD = new l(view);
            lVarD.g(matrix);
            if (kVarB == null) {
                kVarB = new k(viewGroup);
            } else {
                kVarB.c();
            }
            c(viewGroup, kVarB);
            c(viewGroup, lVarD);
            kVarB.a(lVarD);
            lVarD.d = i;
        } else if (matrix != null) {
            lVarD.g(matrix);
        }
        lVarD.d++;
        return lVarD;
    }

    public static void b(View view, ViewGroup viewGroup, Matrix matrix) {
        ViewGroup viewGroup2 = (ViewGroup) view.getParent();
        matrix.reset();
        kjh.j(viewGroup2, matrix);
        matrix.preTranslate(-viewGroup2.getScrollX(), -viewGroup2.getScrollY());
        kjh.k(viewGroup, matrix);
    }

    public static void c(View view, View view2) {
        kjh.g(view2, view2.getLeft(), view2.getTop(), view2.getLeft() + view.getWidth(), view2.getTop() + view.getHeight());
    }

    public static l d(View view) {
        return (l) view.getTag(R.id.ghost_view);
    }

    public static void e(View view) {
        l lVarD = d(view);
        if (lVarD != null) {
            int i = lVarD.d - 1;
            lVarD.d = i;
            if (i <= 0) {
                ((k) lVarD.getParent()).removeView(lVarD);
            }
        }
    }

    public static void f(@kya View view, @l1b l lVar) {
        view.setTag(R.id.ghost_view, lVar);
    }

    public void g(@kya Matrix matrix) {
        this.e = matrix;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f(this.c, this);
        this.c.getViewTreeObserver().addOnPreDrawListener(this.f);
        kjh.i(this.c, 4);
        if (this.c.getParent() != null) {
            ((View) this.c.getParent()).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.c.getViewTreeObserver().removeOnPreDrawListener(this.f);
        kjh.i(this.c, 0);
        f(this.c, null);
        if (this.c.getParent() != null) {
            ((View) this.c.getParent()).invalidate();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        aq1.a(canvas, true);
        canvas.setMatrix(this.e);
        kjh.i(this.c, 0);
        this.c.invalidate();
        kjh.i(this.c, 4);
        drawChild(canvas, this.c, getDrawingTime());
        aq1.a(canvas, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // defpackage.tt6
    public void reserveEndViewTransition(ViewGroup viewGroup, View view) {
        this.a = viewGroup;
        this.b = view;
    }

    @Override // android.view.View, defpackage.tt6
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (d(this.c) == this) {
            kjh.i(this.c, i == 0 ? 4 : 0);
        }
    }
}
