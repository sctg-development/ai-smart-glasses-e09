package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface cua {
    int getNestedScrollAxes();

    boolean onNestedFling(@kya View view, float f, float f2, boolean z);

    boolean onNestedPreFling(@kya View view, float f, float f2);

    void onNestedPreScroll(@kya View view, int i, int i2, @kya int[] iArr);

    void onNestedScroll(@kya View view, int i, int i2, int i3, int i4);

    void onNestedScrollAccepted(@kya View view, @kya View view2, int i);

    boolean onStartNestedScroll(@kya View view, @kya View view2, int i);

    void onStopNestedScroll(@kya View view);
}
