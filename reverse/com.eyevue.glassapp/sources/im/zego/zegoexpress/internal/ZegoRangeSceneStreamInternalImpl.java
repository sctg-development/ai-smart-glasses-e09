package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoRangeScene;
import im.zego.zegoexpress.ZegoRangeSceneStream;
import im.zego.zegoexpress.callback.IZegoRangeSceneStreamEventHandler;
import im.zego.zegoexpress.entity.ZegoReceiveRangeParam;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneStreamInternalImpl extends ZegoRangeSceneStream {
    private int rangeSceneHandle;

    public ZegoRangeSceneStreamInternalImpl(int rangeSceneHandle) {
        this.rangeSceneHandle = rangeSceneHandle;
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public int enableRangeSpatializer(boolean enable) {
        return ZegoRangeSceneStreamJniAPI.enableRangeSpatializer(this.rangeSceneHandle, enable);
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public int mutePlayAudio(String userID, boolean mute) {
        return ZegoRangeSceneStreamJniAPI.mutePlayAudio(this.rangeSceneHandle, userID, mute);
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public int mutePlayVideo(String userID, boolean mute) {
        return ZegoRangeSceneStreamJniAPI.mutePlayVideo(this.rangeSceneHandle, userID, mute);
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public boolean setEventHandler(IZegoRangeSceneStreamEventHandler handler) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                entry.getValue().rangeSceneStreamEventHandler = handler;
                return true;
            }
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public int setReceiveRange(float range) {
        return ZegoRangeSceneStreamJniAPI.setReceiveRange(this.rangeSceneHandle, range);
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneStream
    public int setReceiveRange(ZegoReceiveRangeParam param) {
        return ZegoRangeSceneStreamJniAPI.setReceiveRange(this.rangeSceneHandle, param);
    }
}
