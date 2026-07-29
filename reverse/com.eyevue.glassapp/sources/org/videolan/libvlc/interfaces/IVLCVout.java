package org.videolan.libvlc.interfaces;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import defpackage.be9;

/* JADX INFO: loaded from: classes7.dex */
public interface IVLCVout {

    public interface Callback {
        @be9
        void onSurfacesCreated(IVLCVout iVLCVout);

        @be9
        void onSurfacesDestroyed(IVLCVout iVLCVout);
    }

    public interface OnNewVideoLayoutListener {
        @be9
        void onNewVideoLayout(IVLCVout iVLCVout, int i, int i2, int i3, int i4, int i5, int i6);
    }

    @be9
    void addCallback(Callback callback);

    @be9
    boolean areViewsAttached();

    @be9
    void attachViews();

    @be9
    void attachViews(OnNewVideoLayoutListener onNewVideoLayoutListener);

    @be9
    void detachViews();

    @be9
    void removeCallback(Callback callback);

    @be9
    void sendMouseEvent(int i, int i2, int i3, int i4);

    @be9
    void setSubtitlesSurface(SurfaceTexture surfaceTexture);

    @be9
    void setSubtitlesSurface(Surface surface, SurfaceHolder surfaceHolder);

    @be9
    void setSubtitlesView(SurfaceView surfaceView);

    @be9
    void setSubtitlesView(TextureView textureView);

    @be9
    void setVideoSurface(SurfaceTexture surfaceTexture);

    @be9
    void setVideoSurface(Surface surface, SurfaceHolder surfaceHolder);

    @be9
    void setVideoView(SurfaceView surfaceView);

    @be9
    void setVideoView(TextureView textureView);

    @be9
    void setWindowSize(int i, int i2);
}
