package com.yanzhenjie.recyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public int a;
    public View b;
    public C0290a c = new C0290a();

    /* JADX INFO: renamed from: com.yanzhenjie.recyclerview.a$a, reason: collision with other inner class name */
    public static final class C0290a {
        public int a;
        public int b;
        public boolean c;
    }

    public a(int i, View view) {
        this.a = i;
        this.b = view;
    }

    public abstract void autoCloseMenu(OverScroller overScroller, int i, int i2);

    public abstract void autoOpenMenu(OverScroller overScroller, int i, int i2);

    public boolean canSwipe() {
        View view = this.b;
        return (view instanceof ViewGroup) && ((ViewGroup) view).getChildCount() > 0;
    }

    public abstract C0290a checkXY(int i, int i2);

    public int getDirection() {
        return this.a;
    }

    public View getMenuView() {
        return this.b;
    }

    public int getMenuWidth() {
        return this.b.getWidth();
    }

    public abstract boolean isClickOnContentView(int i, float f);

    public boolean isCompleteClose(int i) {
        return i == 0 && (-getMenuView().getWidth()) * getDirection() != 0;
    }

    public abstract boolean isMenuOpen(int i);

    public abstract boolean isMenuOpenNotEqual(int i);
}
