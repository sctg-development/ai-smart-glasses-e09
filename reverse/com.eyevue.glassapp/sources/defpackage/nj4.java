package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import defpackage.lr0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class nj4<S extends lr0> {
    public S a;
    public ij4 b;

    public nj4(S s) {
        this.a = s;
    }

    public abstract void a(@kya Canvas canvas, @kya Paint paint);

    public abstract void adjustCanvas(@kya Canvas canvas, @kya Rect rect, @it5(from = 0.0d, to = 1.0d) float f);

    public void b(@kya ij4 ij4Var) {
        this.b = ij4Var;
    }

    public void c(@kya Canvas canvas, @kya Rect rect, @it5(from = 0.0d, to = 1.0d) float f) {
        this.a.a();
        adjustCanvas(canvas, rect, f);
    }

    public abstract void fillIndicator(@kya Canvas canvas, @kya Paint paint, @it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2, @m92 int i);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();
}
