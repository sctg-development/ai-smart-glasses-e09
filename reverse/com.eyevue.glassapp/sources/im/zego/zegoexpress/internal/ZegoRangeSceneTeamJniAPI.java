package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoSeq;
import im.zego.zegoexpress.entity.ZegoTeamParam;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneTeamJniAPI {
    public static native int joinTeamJni(int rangeSceneHandle, ZegoSeq seq, ZegoTeamParam config);

    public static native int leaveTeamJni(int rangeSceneHandle, ZegoSeq seq, int teamID);
}
