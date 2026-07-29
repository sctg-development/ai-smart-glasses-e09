package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R;

/* JADX INFO: loaded from: classes.dex */
public class o20 extends PopupWindow {
    public static final boolean b = false;
    public boolean a;

    public o20(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i) {
        super(context, attributeSet, i);
        init(context, attributeSet, i, 0);
    }

    private void init(Context context, AttributeSet attributeSet, int i, int i2) {
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, R.styleable.PopupWindow, i, i2);
        if (fdgVarObtainStyledAttributes.hasValue(R.styleable.PopupWindow_overlapAnchor)) {
            setSupportOverlapAnchor(fdgVarObtainStyledAttributes.getBoolean(R.styleable.PopupWindow_overlapAnchor, false));
        }
        setBackgroundDrawable(fdgVarObtainStyledAttributes.getDrawable(R.styleable.PopupWindow_android_popupBackground));
        fdgVarObtainStyledAttributes.recycle();
    }

    private void setSupportOverlapAnchor(boolean z) {
        if (b) {
            this.a = z;
        } else {
            gnc.setOverlapAnchor(this, z);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i, int i2, int i3, int i4) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.update(view, i, i2, i3, i4);
    }

    public o20(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(context, attributeSet, i, i2);
        init(context, attributeSet, i, i2);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i, int i2, int i3) {
        if (b && this.a) {
            i2 -= view.getHeight();
        }
        super.showAsDropDown(view, i, i2, i3);
    }
}
