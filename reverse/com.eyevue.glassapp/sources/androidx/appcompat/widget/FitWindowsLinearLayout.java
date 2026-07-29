package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import defpackage.fpd;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class FitWindowsLinearLayout extends LinearLayout implements b {
    public b.a a;

    public FitWindowsLinearLayout(@kya Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        b.a aVar = this.a;
        if (aVar != null) {
            aVar.onFitSystemWindows(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.b
    public void setOnFitSystemWindowsListener(b.a aVar) {
        this.a = aVar;
    }

    public FitWindowsLinearLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
