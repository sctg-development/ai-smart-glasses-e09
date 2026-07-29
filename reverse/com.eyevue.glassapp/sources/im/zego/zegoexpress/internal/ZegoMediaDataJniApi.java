package im.zego.zegoexpress.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoMediaDataJniApi {
    public static native void addMediaFilePath(int kMediaPlayerIdx, String path, boolean is_clear);

    public static native int createMediaDataPublisher(int mode, int channel);

    public static native void destroyMediaDataPublisher(int idx);

    public static native long getCurrentDuration(int kMediaPlayerIdx);

    public static native long getTotalDuration(int kMediaPlayerIdx);

    public static native void reset(int kMediaPlayerIdx);

    public static native void seekTo(int kMediaPlayerIdx, long millisecond);

    public static native void setVideoSendDelayTime(int kMediaPlayerIdx, int delayTime);
}
