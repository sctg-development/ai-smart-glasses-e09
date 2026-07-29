package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public interface aua extends cua {
    void onNestedPreScroll(@kya View view, int i, int i2, @kya int[] iArr, int i3);

    void onNestedScroll(@kya View view, int i, int i2, int i3, int i4, int i5);

    void onNestedScrollAccepted(@kya View view, @kya View view2, int i, int i2);

    boolean onStartNestedScroll(@kya View view, @kya View view2, int i, int i2);

    void onStopNestedScroll(@kya View view, int i);
}
