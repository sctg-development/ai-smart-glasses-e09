package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes6.dex */
public class c extends a {
    public c(View view) {
        super(-1, view);
    }

    @Override // com.yanzhenjie.recyclerview.a
    public void autoCloseMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(-Math.abs(i), 0, Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.a
    public void autoOpenMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(Math.abs(i), 0, getMenuView().getWidth() - Math.abs(i), 0, i2);
    }

    @Override // com.yanzhenjie.recyclerview.a
    public a.C0290a checkXY(int i, int i2) {
        a.C0290a c0290a = this.c;
        c0290a.a = i;
        c0290a.b = i2;
        c0290a.c = false;
        if (i == 0) {
            c0290a.c = true;
        }
        if (i < 0) {
            c0290a.a = 0;
        }
        if (c0290a.a > getMenuView().getWidth()) {
            this.c.a = getMenuView().getWidth();
        }
        return this.c;
    }

    @Override // com.yanzhenjie.recyclerview.a
    public boolean isClickOnContentView(int i, float f) {
        return f < ((float) (i - getMenuView().getWidth()));
    }

    @Override // com.yanzhenjie.recyclerview.a
    public boolean isMenuOpen(int i) {
        int direction = (-getMenuView().getWidth()) * getDirection();
        return i >= direction && direction != 0;
    }

    @Override // com.yanzhenjie.recyclerview.a
    public boolean isMenuOpenNotEqual(int i) {
        return i > (-getMenuView().getWidth()) * getDirection();
    }
}
