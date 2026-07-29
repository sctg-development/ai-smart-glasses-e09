package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import im.zego.zegoexpress.ZegoRangeScene;
import im.zego.zegoexpress.ZegoRangeSceneTeam;
import im.zego.zegoexpress.callback.IZegoRangeSceneJoinTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneLeaveTeamCallback;
import im.zego.zegoexpress.callback.IZegoRangeSceneTeamEventHandler;
import im.zego.zegoexpress.entity.ZegoSeq;
import im.zego.zegoexpress.entity.ZegoTeamParam;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeSceneTeamInternalImpl extends ZegoRangeSceneTeam {
    private int rangeSceneHandle;

    public ZegoRangeSceneTeamInternalImpl(int rangeSceneHandle) {
        this.rangeSceneHandle = rangeSceneHandle;
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneTeam
    public void joinTeam(ZegoTeamParam config, IZegoRangeSceneJoinTeamCallback callback) {
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        if (value == null) {
            if (callback != null) {
                callback.onJoinTeamCallback(ZegoExpressErrorCode.RangeSceneNoInstance, config.teamID);
            }
        } else {
            ZegoSeq zegoSeq = new ZegoSeq();
            if (ZegoRangeSceneTeamJniAPI.joinTeamJni(value.rangeSceneHandle, zegoSeq, config) != 0 || callback == null) {
                return;
            }
            value.joinTeamCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneTeam
    public void leaveTeam(int teamID, IZegoRangeSceneLeaveTeamCallback callback) {
        ZegoRangeSceneInternalImpl.HandleAndHandler value = null;
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                value = entry.getValue();
            }
        }
        if (value == null) {
            if (callback != null) {
                callback.onLeaveTeamCallback(ZegoExpressErrorCode.RangeSceneNoInstance, teamID);
            }
        } else {
            ZegoSeq zegoSeq = new ZegoSeq();
            if (ZegoRangeSceneTeamJniAPI.leaveTeamJni(value.rangeSceneHandle, zegoSeq, teamID) != 0 || callback == null) {
                return;
            }
            value.leaveTeamCallbackHashMap.put(Integer.valueOf(zegoSeq.seq), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoRangeSceneTeam
    public boolean setEventHandler(IZegoRangeSceneTeamEventHandler handler) {
        for (Map.Entry<ZegoRangeScene, ZegoRangeSceneInternalImpl.HandleAndHandler> entry : ZegoRangeSceneInternalImpl.rangeSceneToHandleAndHandler.entrySet()) {
            if (entry.getValue().rangeSceneHandle == this.rangeSceneHandle) {
                entry.getValue().rangeSceneTeamEventHandler = handler;
                return true;
            }
        }
        return false;
    }
}
