package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.entity.ZegoCopyrightedMusicConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetLyricConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetSharedConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetSharedConfigV2;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicQueryCacheConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicQueryCacheConfigV2;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicRequestConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicRequestConfigV2;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCopyrightedMusicJniAPI {
    public static native int cancelDownload(String resourceID);

    public static native int clearCache();

    public static native int createCopyrightedMusicJni();

    public static native int destroyCopyrightedMusicJni(int idx);

    public static native int download(String resourceID);

    public static native int getAverageScore(String resourceID);

    public static native long getCacheSize();

    public static native int getCurrentPitch(String resourceID);

    public static native long getDuration(String resourceID);

    public static native int getFullScore(String resourceID);

    public static native int getKrcLyricByToken(String krcToken);

    public static native int getLrcLyric(ZegoCopyrightedMusicGetLyricConfig config);

    public static native int getLrcLyric(String songID);

    public static native int getLrcLyric(String songID, int vendorID);

    public static native int getMusicByToken(String songToken);

    public static native int getPreviousScore(String resourceID);

    public static native int getSharedResource(ZegoCopyrightedMusicGetSharedConfig config, int type);

    public static native int getSharedResource(ZegoCopyrightedMusicGetSharedConfigV2 config);

    public static native int getStandardPitch(String resourceID);

    public static native int getTotalScore(String resourceID);

    public static native int initCopyrightedMusic(ZegoCopyrightedMusicConfig config);

    public static native int pauseScore(String resourceID);

    public static native boolean queryCache(ZegoCopyrightedMusicQueryCacheConfig config);

    public static native boolean queryCache(ZegoCopyrightedMusicQueryCacheConfigV2 config);

    public static native boolean queryCache(String songID, int type);

    public static native boolean queryCache(String songID, int type, int vendorID);

    public static native int requestAccompaniment(ZegoCopyrightedMusicRequestConfig config);

    public static native int requestAccompanimentClip(ZegoCopyrightedMusicRequestConfig config);

    public static native int requestResource(ZegoCopyrightedMusicRequestConfig config, int type);

    public static native int requestResource(ZegoCopyrightedMusicRequestConfigV2 config);

    public static native int requestSong(ZegoCopyrightedMusicRequestConfig config);

    public static native int resetScore(String resourceID);

    public static native int resumeScore(String resourceID);

    public static native int sendExtendedRequest(String command, String params);

    public static native void setScoringLevel(int level);

    public static native int startScore(String resourceID, int pitchValueInterval);

    public static native int stopScore(String resourceID);
}
