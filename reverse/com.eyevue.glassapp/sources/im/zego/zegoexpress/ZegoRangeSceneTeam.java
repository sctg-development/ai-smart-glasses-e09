package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoRangeSceneJoinTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneLeaveTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneTeamEventHandler;
import im.zego.zegoexpress.entity.ZegoTeamParam;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoRangeSceneTeam {
    public abstract void joinTeam(ZegoTeamParam config, IZegoRangeSceneJoinTeamCallback callback);

    public abstract void leaveTeam(int teamID, IZegoRangeSceneLeaveTeamCallback callback);

    public abstract boolean setEventHandler(IZegoRangeSceneTeamEventHandler handler);
}
