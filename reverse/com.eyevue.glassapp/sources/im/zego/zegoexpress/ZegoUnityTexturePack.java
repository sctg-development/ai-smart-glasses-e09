package im.zego.zegoexpress;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes6.dex */
class ZegoUnityTexturePack {
    public ZegoUnityTextureOES oesTexture;
    public String streamId;
    public SurfaceTexture surfaceTexture;

    public ZegoUnityTexturePack(ZegoUnityTextureOES oesT, SurfaceTexture surfaceT) {
        this.oesTexture = oesT;
        this.surfaceTexture = surfaceT;
    }

    public void releaseAllTexture() {
        this.oesTexture.destory();
        this.surfaceTexture.setOnFrameAvailableListener(null);
        this.surfaceTexture.release();
    }
}
