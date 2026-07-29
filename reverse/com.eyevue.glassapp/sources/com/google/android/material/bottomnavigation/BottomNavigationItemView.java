package com.google.android.material.bottomnavigation;

import android.content.Context;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarItemView;
import defpackage.fpd;
import defpackage.kya;
import defpackage.z54;
import defpackage.zj8;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class BottomNavigationItemView extends NavigationBarItemView {
    public BottomNavigationItemView(@kya Context context) {
        super(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarItemView
    @z54
    public int getItemDefaultMarginResId() {
        return R.dimen.design_bottom_navigation_margin;
    }

    @Override // com.google.android.material.navigation.NavigationBarItemView
    @zj8
    public int getItemLayoutResId() {
        return R.layout.design_bottom_navigation_item;
    }
}
