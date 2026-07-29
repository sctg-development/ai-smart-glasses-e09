package defpackage;

import android.graphics.Rect;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public final class fs extends go0 implements SurfaceHolder.Callback {
    public int f;
    public int m;

    public fs(@dza r13 r13Var) {
        super(r13Var);
        this.f = -1;
        this.m = -1;
    }

    public final int getLastHeight() {
        return this.m;
    }

    public final int getLastWidth() {
        return this.f;
    }

    public final void setLastHeight(int i) {
        this.m = i;
    }

    public final void setLastWidth(int i) {
        this.f = i;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@dza SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.f == i2 && this.m == i3) {
            return;
        }
        this.f = i2;
        this.m = i3;
        dispatchSurfaceChanged(surfaceHolder.getSurface(), i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@dza SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.f = surfaceFrame.width();
        this.m = surfaceFrame.height();
        dispatchSurfaceCreated(surfaceHolder.getSurface(), this.f, this.m);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@dza SurfaceHolder surfaceHolder) {
        dispatchSurfaceDestroyed(surfaceHolder.getSurface());
    }
}
