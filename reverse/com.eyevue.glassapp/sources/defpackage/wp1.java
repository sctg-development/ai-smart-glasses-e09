package defpackage;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class wp1 {

    @dza
    public final aq a = new aq();

    @o1d
    public static /* synthetic */ void getAndroidCanvas$annotations() {
    }

    public final void drawInto(@dza Canvas canvas, @dza gm6<? super cp1, u1h> gm6Var) {
        Canvas internalCanvas = getAndroidCanvas().getInternalCanvas();
        getAndroidCanvas().setInternalCanvas(canvas);
        gm6Var.invoke(getAndroidCanvas());
        getAndroidCanvas().setInternalCanvas(internalCanvas);
    }

    @dza
    public final aq getAndroidCanvas() {
        return this.a;
    }
}
