package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoAudioEffectPlayConfig;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAudioEffectPlayerJniAPI {
    public static native int createZegoAudioEffectPlayerJni();

    public static native int destroyAudioEffectPlayerJni(int idx);

    public static native long getCurrentProgress(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native long getTotalDuration(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native int loadResourceJni(int audioEffectID, int kAudioEffectPlayerIdx, String path);

    public static native int pause(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native int pauseAll(int kAudioEffectPlayerIdx);

    public static native int resume(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native int resumeAll(int kAudioEffectPlayerIdx);

    public static native int seekToJni(int audioEffectID, int kAudioEffectPlayerIdx, long millisecond);

    public static native int setPlaySpeed(int audioEffectID, float speed, int kAudioEffectPlayerIdx);

    public static native int setPlayVolume(int audioEffectID, int volume, int kAudioEffectPlayerIdx);

    public static native int setPlayVolumeAll(int volume, int kAudioEffectPlayerIdx);

    public static native int setPublishVolume(int audioEffectID, int volume, int kAudioEffectPlayerIdx);

    public static native int setPublishVolumeAll(int volume, int kAudioEffectPlayerIdx);

    public static native int setVolume(int audioEffectID, int volume, int kAudioEffectPlayerIdx);

    public static native int setVolumeAll(int volume, int kAudioEffectPlayerIdx);

    public static native int start(int audioEffectID, String path, ZegoAudioEffectPlayConfig config, int kAudioEffectPlayerIdx);

    public static native int stop(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native int stopAll(int kAudioEffectPlayerIdx);

    public static native int unloadResource(int audioEffectID, int kAudioEffectPlayerIdx);

    public static native void updatePosition(int audioEffectID, float[] position, int kAudioEffectPlayerIdx);
}
