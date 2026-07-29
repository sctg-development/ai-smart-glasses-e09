package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes4.dex */
public class whh<V extends View> extends CoordinatorLayout.c<V> {
    public xhh f;
    public int g;
    public int h;

    public whh() {
        this.g = 0;
        this.h = 0;
    }

    public void a(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i) {
        coordinatorLayout.onLayoutChild(v, i);
    }

    public int getLeftAndRightOffset() {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            return xhhVar.getLeftAndRightOffset();
        }
        return 0;
    }

    public int getTopAndBottomOffset() {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            return xhhVar.getTopAndBottomOffset();
        }
        return 0;
    }

    public boolean isHorizontalOffsetEnabled() {
        xhh xhhVar = this.f;
        return xhhVar != null && xhhVar.isHorizontalOffsetEnabled();
    }

    public boolean isVerticalOffsetEnabled() {
        xhh xhhVar = this.f;
        return xhhVar != null && xhhVar.isVerticalOffsetEnabled();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i) {
        a(coordinatorLayout, v, i);
        if (this.f == null) {
            this.f = new xhh(v);
        }
        this.f.b();
        this.f.a();
        int i2 = this.g;
        if (i2 != 0) {
            this.f.setTopAndBottomOffset(i2);
            this.g = 0;
        }
        int i3 = this.h;
        if (i3 == 0) {
            return true;
        }
        this.f.setLeftAndRightOffset(i3);
        this.h = 0;
        return true;
    }

    public void setHorizontalOffsetEnabled(boolean z) {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            xhhVar.setHorizontalOffsetEnabled(z);
        }
    }

    public boolean setLeftAndRightOffset(int i) {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            return xhhVar.setLeftAndRightOffset(i);
        }
        this.h = i;
        return false;
    }

    public boolean setTopAndBottomOffset(int i) {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            return xhhVar.setTopAndBottomOffset(i);
        }
        this.g = i;
        return false;
    }

    public void setVerticalOffsetEnabled(boolean z) {
        xhh xhhVar = this.f;
        if (xhhVar != null) {
            xhhVar.setVerticalOffsetEnabled(z);
        }
    }

    public whh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = 0;
        this.h = 0;
    }
}
