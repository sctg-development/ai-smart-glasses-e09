package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.a64;
import defpackage.it5;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qy;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    @a64(unit = 0)
    public static final int a = 24;

    public static RectF a(TabLayout tabLayout, @l1b View view) {
        if (view == null) {
            return new RectF();
        }
        return (tabLayout.isTabIndicatorFullWidth() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((TabLayout.TabView) view, 24);
    }

    public static RectF b(@kya TabLayout.TabView tabView, @a64(unit = 0) int i) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int iDpToPx = (int) jjh.dpToPx(tabView.getContext(), i);
        if (contentWidth < iDpToPx) {
            contentWidth = iDpToPx;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    public void c(TabLayout tabLayout, View view, @kya Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
    }

    public void d(TabLayout tabLayout, View view, View view2, @it5(from = 0.0d, to = 1.0d) float f, @kya Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        RectF rectFA2 = a(tabLayout, view2);
        drawable.setBounds(qy.lerp((int) rectFA.left, (int) rectFA2.left, f), drawable.getBounds().top, qy.lerp((int) rectFA.right, (int) rectFA2.right, f), drawable.getBounds().bottom);
    }
}
