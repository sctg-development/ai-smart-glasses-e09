package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoPosition;
import im.zego.zegoexpress.entity.ZegoSceneParam;
import im.zego.zegoexpress.entity.ZegoSceneStreamConfig;
import im.zego.zegoexpress.entity.ZegoSeq;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneJniAPI {
    public static native int RenewToken(int rangeSceneHandle, String token);

    public static native int SetStreamConfig(int rangeSceneHandle, ZegoSceneStreamConfig config);

    public static native int createRangeSceneJni();

    public static native int destroyRangeSceneJni(int rangeSceneHandle);

    public static native int getUserCount(int rangeSceneHandle, ZegoSeq seq);

    public static native int getUserListInView(int rangeSceneHandle, ZegoSeq seq);

    public static native int loginScene(int rangeSceneHandle, ZegoSeq seq, ZegoSceneParam param);

    public static native int logoutScene(int rangeSceneHandle, ZegoSeq seq);

    public static native int sendCustomCommand(int rangeSceneHandle, ZegoSeq seq, byte[] command);

    public static native int updateUserCommand(int rangeSceneHandle, ZegoPosition position, int channel, byte[] command);

    public static native int updateUserPosition(int rangeSceneHandle, ZegoPosition position);

    public static native int updateUserStatus(int rangeSceneHandle, ZegoPosition position, int channel, byte[] status);
}
