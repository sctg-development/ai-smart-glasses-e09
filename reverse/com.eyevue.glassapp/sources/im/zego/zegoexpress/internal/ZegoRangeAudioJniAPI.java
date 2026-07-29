package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoReceiveRangeParam;
import im.zego.zegoexpress.entity.ZegoVocalRangeParam;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoRangeAudioJniAPI {
    public static native int createRangeAudioJni();

    public static native int destroyRangeAudioJni(int idx);

    public static native int enableMicrophoneJni(boolean enable, int idx);

    public static native int enableSpatializerJni(boolean enable, int idx);

    public static native int enableSpeakerJni(boolean enable, int idx);

    public static native int muteUserJni(String userID, boolean mute, int idx);

    public static native int setAudioReceiveRangeJni(float range, int idx);

    public static native int setAudioReceiveRangeJni(ZegoReceiveRangeParam param, int idx);

    public static native int setPositionUpdateFrequencyJni(int frequency, int idx);

    public static native int setRangeAudioCustomModeJni(int speakMode, int listenMode, int idx);

    public static native int setRangeAudioModeJni(int mode, int idx);

    public static native int setRangeAudioVolumeJni(int volume, int idx);

    public static native int setStreamVocalRangeJni(String streamID, float vocalRange, int idx);

    public static native int setStreamVocalRangeJni(String streamID, ZegoVocalRangeParam param, int idx);

    public static native int setTeamIDJni(String teamID, int idx);

    public static native int updateAudioSourceJni(String userID, float[] position, int idx);

    public static native int updateSelfPositionJni(float[] position, float[] axisForward, float[] axisRight, float[] axisUp, int idx);

    public static native int updateStreamPositionJni(String streamID, float[] position, int idx);
}
