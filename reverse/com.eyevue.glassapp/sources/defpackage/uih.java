package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class uih {
    public float a;
    public int b;
    public int c;
    public int d;
    public int e;

    public void getState(View v) {
        this.b = v.getLeft();
        this.c = v.getTop();
        this.d = v.getRight();
        this.e = v.getBottom();
        this.a = v.getRotation();
    }

    public int height() {
        return this.e - this.c;
    }

    public int width() {
        return this.d - this.b;
    }
}
