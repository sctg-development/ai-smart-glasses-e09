package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: loaded from: classes.dex */
public final class cs extends go0 implements TextureView.SurfaceTextureListener {

    @k1b
    public Surface C;
    public long f;

    @dza
    public final Matrix m;

    public cs(@dza r13 r13Var) {
        super(r13Var);
        this.f = xu7.b.m5253getZeroYbymL2g();
        this.m = new Matrix();
    }

    @dza
    public final Matrix getMatrix() {
        return this.m;
    }

    /* JADX INFO: renamed from: getSurfaceSize-YbymL2g, reason: not valid java name */
    public final long m1086getSurfaceSizeYbymL2g() {
        return this.f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@dza SurfaceTexture surfaceTexture, int i, int i2) {
        if (!xu7.m5246equalsimpl0(this.f, xu7.b.m5253getZeroYbymL2g())) {
            i = xu7.m5248getWidthimpl(this.f);
            i2 = xu7.m5247getHeightimpl(this.f);
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        Surface surface = new Surface(surfaceTexture);
        this.C = surface;
        dispatchSurfaceCreated(surface, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@dza SurfaceTexture surfaceTexture) {
        Surface surface = this.C;
        t08.checkNotNull(surface);
        dispatchSurfaceDestroyed(surface);
        this.C = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@dza SurfaceTexture surfaceTexture, int i, int i2) {
        if (!xu7.m5246equalsimpl0(this.f, xu7.b.m5253getZeroYbymL2g())) {
            i = xu7.m5248getWidthimpl(this.f);
            i2 = xu7.m5247getHeightimpl(this.f);
            surfaceTexture.setDefaultBufferSize(i, i2);
        }
        Surface surface = this.C;
        t08.checkNotNull(surface);
        dispatchSurfaceChanged(surface, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@dza SurfaceTexture surfaceTexture) {
    }

    /* JADX INFO: renamed from: setSurfaceSize-ozmzZPI, reason: not valid java name */
    public final void m1087setSurfaceSizeozmzZPI(long j) {
        this.f = j;
    }
}
