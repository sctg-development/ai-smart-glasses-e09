package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class xhh {
    public final View a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f = true;
    public boolean g = true;

    public xhh(View view) {
        this.a = view;
    }

    public void a() {
        View view = this.a;
        vfh.offsetTopAndBottom(view, this.d - (view.getTop() - this.b));
        View view2 = this.a;
        vfh.offsetLeftAndRight(view2, this.e - (view2.getLeft() - this.c));
    }

    public void b() {
        this.b = this.a.getTop();
        this.c = this.a.getLeft();
    }

    public int getLayoutLeft() {
        return this.c;
    }

    public int getLayoutTop() {
        return this.b;
    }

    public int getLeftAndRightOffset() {
        return this.e;
    }

    public int getTopAndBottomOffset() {
        return this.d;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.g;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.f;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        this.g = z;
    }

    public boolean setLeftAndRightOffset(int i) {
        if (!this.g || this.e == i) {
            return false;
        }
        this.e = i;
        a();
        return true;
    }

    public boolean setTopAndBottomOffset(int i) {
        if (!this.f || this.d == i) {
            return false;
        }
        this.d = i;
        a();
        return true;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        this.f = z;
    }
}
