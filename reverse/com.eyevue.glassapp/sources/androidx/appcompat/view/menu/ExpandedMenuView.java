package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.fdg;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class ExpandedMenuView extends ListView implements e.b, k, AdapterView.OnItemClickListener {
    public static final int[] c = {R.attr.background, R.attr.divider};
    public e a;
    public int b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.k
    public int getWindowAnimations() {
        return this.b;
    }

    @Override // androidx.appcompat.view.menu.k
    public void initialize(e eVar) {
        this.a = eVar;
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean invokeItem(h hVar) {
        return this.a.performItemAction(hVar, 0);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        invokeItem((h) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(context, attributeSet, c, i, 0);
        if (fdgVarObtainStyledAttributes.hasValue(0)) {
            setBackgroundDrawable(fdgVarObtainStyledAttributes.getDrawable(0));
        }
        if (fdgVarObtainStyledAttributes.hasValue(1)) {
            setDivider(fdgVarObtainStyledAttributes.getDrawable(1));
        }
        fdgVarObtainStyledAttributes.recycle();
    }
}
