package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes4.dex */
public final class wrd extends qre {
    public final SideSheetBehavior<? extends View> a;

    public wrd(@kya SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.a = sideSheetBehavior;
    }

    private boolean isReleasedCloseToOriginEdge(@kya View view) {
        return view.getLeft() > (e() - d()) / 2;
    }

    private boolean isSwipeSignificant(float f, float f2) {
        return tre.a(f, f2) && f2 > ((float) this.a.getSignificantVelocityThreshold());
    }

    @Override // defpackage.qre
    public int a(@kya ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // defpackage.qre
    public float b(int i) {
        float fE = e();
        return (fE - i) / (fE - d());
    }

    @Override // defpackage.qre
    public int c(@kya View view, float f, float f2) {
        if (f < 0.0f) {
            return 3;
        }
        if (i(view, f)) {
            if (!isSwipeSignificant(f, f2) && !isReleasedCloseToOriginEdge(view)) {
                return 3;
            }
        } else if (f == 0.0f || !tre.a(f, f2)) {
            int left = view.getLeft();
            if (Math.abs(left - d()) < Math.abs(left - e())) {
                return 3;
            }
        }
        return 5;
    }

    @Override // defpackage.qre
    public int d() {
        return Math.max(0, (e() - this.a.k()) - this.a.m());
    }

    @Override // defpackage.qre
    public int e() {
        return this.a.o();
    }

    @Override // defpackage.qre
    public <V extends View> int f(@kya V v) {
        return v.getLeft() - this.a.m();
    }

    @Override // defpackage.qre
    public int g() {
        return 0;
    }

    @Override // defpackage.qre
    public boolean h(View view, int i, boolean z) {
        int iN = this.a.n(i);
        ggh gghVarP = this.a.p();
        return gghVarP != null && (!z ? !gghVarP.smoothSlideViewTo(view, iN, view.getTop()) : !gghVarP.settleCapturedViewAt(iN, view.getTop()));
    }

    @Override // defpackage.qre
    public boolean i(@kya View view, float f) {
        return Math.abs(((float) view.getRight()) + (f * this.a.getHideFriction())) > this.a.l();
    }

    @Override // defpackage.qre
    public void j(@kya ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int iO = this.a.o();
        if (i <= iO) {
            marginLayoutParams.rightMargin = iO - i;
        }
    }
}
