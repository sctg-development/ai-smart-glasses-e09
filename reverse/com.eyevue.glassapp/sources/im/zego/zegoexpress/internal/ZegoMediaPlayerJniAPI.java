package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoAccurateSeekConfig;
import im.zego.zegoexpress.entity.ZegoMediaPlayerMediaInfo;
import im.zego.zegoexpress.entity.ZegoMediaPlayerStatisticsInfo;
import im.zego.zegoexpress.entity.ZegoNetWorkResourceCache;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoMediaPlayerJniAPI {
    public static native int clearViewJni(int kMediaPlayerIdx);

    public static native int createMediaPlayerJni();

    public static native int destroyMediaPlayerJni(int idx);

    public static native int enableAccurateSeek(int kMediaPlayerIdx, boolean enable, ZegoAccurateSeekConfig config);

    public static native int enableAudioDataJni(boolean enable, int idx);

    public static native int enableAuxJni(int idx, boolean enable);

    public static native int enableBlockDataJni(boolean enable, int blockSize, int idx);

    public static native int enableFrequencySpectrumMonitor(int kMediaPlayerIdx, boolean enable, int millisecond);

    public static native void enableLiveAudioEffectJni(boolean enable, int mode, int kMediaPlayerIdx);

    public static native void enableLocalCacheJni(boolean enable, String cacheDir, int index);

    public static native int enableRepeatJni(int idx, boolean enable);

    public static native int enableSoundLevelMonitor(int kMediaPlayerIdx, boolean enable, int millisecond);

    public static native int enableVideoDataJni(int value, boolean enable, int idx);

    public static native void enableViewMirrorJni(boolean enable, int index);

    public static native int enableVoiceChanger(int audioChannel, boolean enable, float param, int kMediaPlayerIdx);

    public static native int getAudioTrackCount(int kMediaPlayerIdx);

    public static native long getCurrentProgressJni(int idx);

    public static native long getCurrentRenderingProgressJni(int idx);

    public static native int getCurrentStateJni(int idx);

    public static native int getMediaInfoJni(int kMediaPlayerIdx, ZegoMediaPlayerMediaInfo mediaInfo);

    public static native int getNetWorkResourceCache(int kMediaPlayerIdx, ZegoNetWorkResourceCache zegoNetWorkResourceCache);

    public static native int getPlayVolumeJni(int kMediaPlayerIdx);

    public static native int getPlaybackStatisticsJni(int kMediaPlayerIdx, ZegoMediaPlayerStatisticsInfo stat);

    public static native int getPublishVolumeJni(int kMediaPlayerIdx);

    public static native long getTotalDurationJni(int idx);

    public static native int loadCopyrightedMusicResourceWithPositionJni(int idx, String resourceId, long startPosition);

    public static native int loadResourceFromMediaDataJni(int idx, byte[] mediaData, long startPosition);

    public static native int loadResourceJni(int idx, String path);

    public static native int loadResourceWithConfigJni(int idx, int loadType, long startPosition, int alphaLayout, String filePath, ByteBuffer memory, int memoryLength, String resourceID);

    public static native int loadResourceWithPositionJni(int idx, String path, long startPosition);

    public static native int muteLocalJni(int idx, boolean mute);

    public static native int pauseJni(int idx);

    public static native int resumeJni(int idx);

    public static native int seekToJni(int idx, long millisecond, int seq);

    public static native int setActiveAudioChannelJni(int kMediaPlayerIdx, int audioChannel);

    public static native int setAudioTrackIndex(int index, int kMediaPlayerIdx);

    public static native int setAudioTrackMode(int mode, int kMediaPlayerIdx);

    public static native int setAudioTrackPublishIndex(int index, int kMediaPlayerIdx);

    public static native void setHttpHeader(HashMap<String, String> headers, int kMediaPlayerIdx);

    public static native int setNetWorkBufferThreshold(int kMediaPlayerIdx, int threshold);

    public static native int setNetWorkResourceMaxCache(int kMediaPlayerIdx, int time, int size);

    public static native void setPlayMediaStreamTypeJni(int type, int index);

    public static native int setPlaySpeedJni(int idx, float speed);

    public static native int setPlayVolumeJni(int kMediaPlayerIdx, int volume);

    public static native int setPlayerCanvasJni(int idx, Object view, int viewMode, int backgroundColor, boolean alphaBlend);

    public static native int setProgressIntervalJni(int idx, long millisecond);

    public static native int setPublishVolumeJni(int kMediaPlayerIdx, int volume);

    public static native int setVoiceChangerParam(int audioChannel, float param, int kMediaPlayerIdx);

    public static native int setVolumeJni(int idx, int volume);

    public static native int startJni(int idx);

    public static native int stopJni(int idx);

    public static native int takeSnapshotJni(int kMediaPlayerIdx);

    public static native void updatePosition(float[] position, int kMediaPlayerIdx);
}
