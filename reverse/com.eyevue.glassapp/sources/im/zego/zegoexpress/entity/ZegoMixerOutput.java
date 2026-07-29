package im.zego.zegoexpress.entity;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMixerOutput {
    public String target;
    public ZegoMixerOutputVideoConfig videoConfig = new ZegoMixerOutputVideoConfig();
    public ZegoMixerOutputRoomInfo targetRoom = new ZegoMixerOutputRoomInfo("", "");

    public ZegoMixerOutput(String target) {
        this.target = target;
    }

    public void setTargetRoom(ZegoMixerOutputRoomInfo info) {
        this.targetRoom = info;
    }

    public void setVideoConfig(ZegoMixerOutputVideoConfig config) {
        this.videoConfig = config;
    }
}
