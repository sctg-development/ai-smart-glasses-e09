package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smart.refresh.layout.kernel.R;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes5.dex */
public class bed implements aed, wz2, ValueAnimator.AnimatorUpdateListener {
    public View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public int f = 0;
    public boolean m = true;
    public boolean C = true;
    public lwe F = new lwe();

    public bed(@kya View view) {
        this.c = view;
        this.b = view;
        this.a = view;
    }

    public void a(View view, eed eedVar) {
        boolean zIsInEditMode = this.a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof cua) || (view2 instanceof yta))) {
                break;
            }
            view = c(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                v04.checkCoordinatorLayout(view, eedVar, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.c = view2;
        }
    }

    public View b(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (p5f.isTransformedTouchPointInView(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && p5f.isContentView(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewB = b(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewB;
                }
            }
        }
        return view2;
    }

    public View c(View view, boolean z) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z || view3 != view) && p5f.isContentView(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i = 0; i < viewGroup.getChildCount(); i++) {
                        linkedList.add(viewGroup.getChildAt(i));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    @Override // defpackage.aed
    public boolean canLoadMore() {
        return this.C && this.F.canLoadMore(this.a);
    }

    @Override // defpackage.aed
    public boolean canRefresh() {
        return this.m && this.F.canRefresh(this.a);
    }

    @Override // defpackage.aed
    @kya
    public View getScrollableView() {
        return this.c;
    }

    @Override // defpackage.aed
    @kya
    public View getView() {
        return this.a;
    }

    @Override // defpackage.aed
    public void moveSpinner(int i, int i2, int i3) {
        boolean z;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z2 = true;
        if (i2 == -1 || (viewFindViewById2 = this.b.findViewById(i2)) == null) {
            z = false;
        } else if (i > 0) {
            viewFindViewById2.setTranslationY(i);
            z = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z = false;
        }
        if (i3 == -1 || (viewFindViewById = this.b.findViewById(i3)) == null) {
            z2 = z;
        } else if (i < 0) {
            viewFindViewById.setTranslationY(i);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z2 = z;
        }
        if (z2) {
            this.b.setTranslationY(0.0f);
        } else {
            this.b.setTranslationY(i);
        }
        View view = this.d;
        if (view != null) {
            view.setTranslationY(Math.max(0, i));
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setTranslationY(Math.min(0, i));
        }
    }

    @Override // defpackage.aed
    public void onActionDown(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.a.getLeft(), -this.a.getTop());
        View view = this.c;
        View view2 = this.a;
        if (view != view2) {
            this.c = b(view2, pointF, view);
        }
        if (this.c == this.a) {
            this.F.a = null;
        } else {
            this.F.a = pointF;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                p5f.scrollListBy((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f = iIntValue;
    }

    @Override // defpackage.wz2
    public void onCoordinatorUpdate(boolean z, boolean z2) {
        this.m = z;
        this.C = z2;
    }

    @Override // defpackage.aed
    public ValueAnimator.AnimatorUpdateListener scrollContentWhenFinished(int i) {
        View view = this.c;
        if (view == null || i == 0) {
            return null;
        }
        if ((i >= 0 || !view.canScrollVertically(1)) && (i <= 0 || !this.c.canScrollVertically(-1))) {
            return null;
        }
        this.f = i;
        return this;
    }

    @Override // defpackage.aed
    public void setEnableLoadMoreWhenContentNotFull(boolean z) {
        this.F.c = z;
    }

    @Override // defpackage.aed
    public void setScrollBoundaryDecider(q8e q8eVar) {
        if (q8eVar instanceof lwe) {
            this.F = (lwe) q8eVar;
        } else {
            this.F.b = q8eVar;
        }
    }

    @Override // defpackage.aed
    public void setUpComponent(eed eedVar, View view, View view2) {
        a(this.a, eedVar);
        if (view == null && view2 == null) {
            return;
        }
        this.d = view;
        this.e = view2;
        FrameLayout frameLayout = new FrameLayout(this.a.getContext());
        int iIndexOfChild = eedVar.getRefreshLayout().getLayout().indexOfChild(this.a);
        eedVar.getRefreshLayout().getLayout().removeView(this.a);
        frameLayout.addView(this.a, 0, new ViewGroup.LayoutParams(-1, -1));
        eedVar.getRefreshLayout().getLayout().addView(frameLayout, iIndexOfChild, this.a.getLayoutParams());
        this.a = frameLayout;
        if (view != null) {
            view.setTag(R.id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = p5f.measureViewHeight(view);
            viewGroup.addView(new Space(this.a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(R.id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = p5f.measureViewHeight(view2);
            viewGroup2.addView(new Space(this.a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }
}
