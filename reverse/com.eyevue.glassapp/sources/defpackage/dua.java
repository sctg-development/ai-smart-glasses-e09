package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class dua {
    public int a;
    public int b;

    public dua(@kya ViewGroup viewGroup) {
    }

    public int getNestedScrollAxes() {
        return this.a | this.b;
    }

    public void onNestedScrollAccepted(@kya View view, @kya View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    public void onStopNestedScroll(@kya View view) {
        onStopNestedScroll(view, 0);
    }

    public void onNestedScrollAccepted(@kya View view, @kya View view2, int i, int i2) {
        if (i2 == 1) {
            this.b = i;
        } else {
            this.a = i;
        }
    }

    public void onStopNestedScroll(@kya View view, int i) {
        if (i == 1) {
            this.b = 0;
        } else {
            this.a = 0;
        }
    }
}
