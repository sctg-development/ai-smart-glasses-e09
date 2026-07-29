package im.zego.zegoexpress.internal;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAIVoiceChangerJniAPI {
    public static native int createAIVoiceChangerJni();

    public static native int destroyAIVoiceChangerJni(int index);

    public static native int getSpeakerListJni(int index);

    public static native int initEngineJni(int index);

    public static native boolean isAIVoiceChangerSupportedJni();

    public static native int setSpeakerJni(int index, int speakerID);

    public static native int updateJni(int index);
}
