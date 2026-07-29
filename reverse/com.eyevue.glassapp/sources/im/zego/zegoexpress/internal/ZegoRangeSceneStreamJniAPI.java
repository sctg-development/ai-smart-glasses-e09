package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoReceiveRangeParam;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneStreamJniAPI {
    public static native int enableRangeSpatializer(int rangeSceneHandle, boolean enable);

    public static native int mutePlayAudio(int rangeSceneHandle, String userID, boolean mute);

    public static native int mutePlayVideo(int rangeSceneHandle, String userID, boolean mute);

    public static native int setReceiveRange(int rangeSceneHandle, float range);

    public static native int setReceiveRange(int rangeSceneHandle, ZegoReceiveRangeParam param);
}
