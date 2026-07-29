package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoRangeSceneStreamEventHandler;
import im.zego.zegoexpress.entity.ZegoReceiveRangeParam;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoRangeSceneStream {
    public abstract int enableRangeSpatializer(boolean enable);

    public abstract int mutePlayAudio(String userID, boolean mute);

    public abstract int mutePlayVideo(String userID, boolean mute);

    public abstract boolean setEventHandler(IZegoRangeSceneStreamEventHandler handler);

    public abstract int setReceiveRange(float range);

    public abstract int setReceiveRange(ZegoReceiveRangeParam param);
}
