package im.zego.zegoexpress.callback;

import android.graphics.SurfaceTexture;
import im.zego.zegoexpress.constants.ZegoPublishChannel;
import im.zego.zegoexpress.entity.ZegoVideoFrameParam;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IZegoCustomVideoProcessHandler {
    public SurfaceTexture getCustomVideoProcessInputSurfaceTexture(int width, int height, ZegoPublishChannel channel) {
        return null;
    }

    public void onCapturedUnprocessedRawData(ByteBuffer data, int[] dataLength, ZegoVideoFrameParam param, long referenceTimeMillisecond, ZegoPublishChannel channel) {
    }

    public void onCapturedUnprocessedTextureData(int textureID, int width, int height, long referenceTimeMillisecond, ZegoPublishChannel channel) {
    }

    public void onStart(ZegoPublishChannel channel) {
    }

    public void onStop(ZegoPublishChannel channel) {
    }
}
