package im.zego.zegoexpress.entity;

import im.zego.zegoexpress.constants.ZegoEncodeProfile;
import im.zego.zegoexpress.constants.ZegoVideoCodecID;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMixerOutputVideoConfig {
    public int bitrate;
    public boolean enableLowBitrateHD;
    public int encodeLatency;
    public ZegoEncodeProfile encodeProfile;
    public ZegoVideoCodecID videoCodecID;

    public ZegoMixerOutputVideoConfig() {
        this.videoCodecID = ZegoVideoCodecID.DEFAULT;
        this.bitrate = 0;
        this.encodeProfile = ZegoEncodeProfile.DEFAULT;
        this.encodeLatency = 0;
        this.enableLowBitrateHD = false;
    }

    public ZegoMixerOutputVideoConfig(ZegoVideoCodecID codecID, int bitrate) {
        this.videoCodecID = codecID;
        this.bitrate = bitrate;
        this.encodeProfile = ZegoEncodeProfile.DEFAULT;
        this.encodeLatency = 0;
        this.enableLowBitrateHD = false;
    }

    public ZegoMixerOutputVideoConfig(ZegoVideoCodecID codecID, int bitrate, ZegoEncodeProfile profile, int encodeLatency) {
        this.videoCodecID = codecID;
        this.bitrate = bitrate;
        this.encodeProfile = profile;
        this.encodeLatency = encodeLatency;
        this.enableLowBitrateHD = false;
    }

    public ZegoMixerOutputVideoConfig(ZegoVideoCodecID codecID, int bitrate, ZegoEncodeProfile profile, int encodeLatency, boolean enableLowBitrateHD) {
        this.videoCodecID = codecID;
        this.bitrate = bitrate;
        this.encodeProfile = profile;
        this.encodeLatency = encodeLatency;
        this.enableLowBitrateHD = enableLowBitrateHD;
    }
}
