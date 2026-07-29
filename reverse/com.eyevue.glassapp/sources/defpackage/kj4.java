package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class kj4 {
    public final Drawable a;
    public final int b;
    public final int c;

    public kj4(Drawable drawable, int i, int i2) {
        this.a = drawable;
        this.b = i;
        this.c = i2;
    }

    public void drawBottom(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        int bottom = view.getBottom();
        this.a.setBounds(left, bottom, view.getRight() + this.b, this.c + bottom);
        this.a.draw(canvas);
    }

    public void drawLeft(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        this.a.setBounds(left, view.getTop() - this.c, this.b + left, view.getBottom() + this.c);
        this.a.draw(canvas);
    }

    public void drawRight(View view, Canvas canvas) {
        int right = view.getRight();
        this.a.setBounds(right, view.getTop() - this.c, this.b + right, view.getBottom() + this.c);
        this.a.draw(canvas);
    }

    public void drawTop(View view, Canvas canvas) {
        int left = view.getLeft() - this.b;
        int top = view.getTop() - this.c;
        this.a.setBounds(left, top, view.getRight() + this.b, this.c + top);
        this.a.draw(canvas);
    }
}
