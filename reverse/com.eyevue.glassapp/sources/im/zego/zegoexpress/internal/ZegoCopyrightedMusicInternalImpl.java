package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoCopyrightedMusic;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicDownloadCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicEventHandler;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetKrcLyricByTokenCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetLrcLyricCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetMusicByTokenCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetSharedResourceCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicGetStandardPitchCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicInitCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestAccompanimentCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestAccompanimentClipCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestResourceCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicRequestSongCallback;
import im.zego.zegoexpress.callback.IZegoCopyrightedMusicSendExtendedRequestCallback;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicResourceType;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicType;
import im.zego.zegoexpress.constants.ZegoCopyrightedMusicVendorID;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetLyricConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetSharedConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicGetSharedConfigV2;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicQueryCacheConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicQueryCacheConfigV2;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicRequestConfig;
import im.zego.zegoexpress.entity.ZegoCopyrightedMusicRequestConfigV2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoCopyrightedMusicInternalImpl extends ZegoCopyrightedMusic {
    private static volatile ZegoCopyrightedMusic mCopyrightedMusic;
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoCopyrightedMusic, IdxAndHandler> copyrightedMusicToIdxAndEventhandler = new ConcurrentHashMap<>();

    public static class IdxAndHandler {
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicDownloadCallback> downloadCallbackHashMap;
        IZegoCopyrightedMusicEventHandler eventHandler;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicGetKrcLyricByTokenCallback> getKrcLyricByTokenCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicGetLrcLyricCallback> getLrcLyricCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicGetMusicByTokenCallback> getMusicByTokenCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicGetSharedResourceCallback> getSharedResourceCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicGetStandardPitchCallback> getStandardPitchCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicInitCallback> initCallbackHashMap;
        int kCopyrightedMusicIdx;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicRequestAccompanimentCallback> requestAccompanimentCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicRequestAccompanimentClipCallback> requestAccompanimentClipCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicRequestResourceCallback> requestResourceCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicRequestSongCallback> requestSongCallbackHashMap;
        ConcurrentHashMap<Integer, IZegoCopyrightedMusicSendExtendedRequestCallback> sendExtendedRequestCallbackHashMap;

        public IdxAndHandler(int idx) {
            this.kCopyrightedMusicIdx = idx;
        }
    }

    public static ZegoCopyrightedMusic createCopyrightedMusic() {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            try {
                if (mCopyrightedMusic != null) {
                    return mCopyrightedMusic;
                }
                if (ZegoCopyrightedMusicJniAPI.createCopyrightedMusicJni() != 0) {
                    return null;
                }
                mCopyrightedMusic = new ZegoCopyrightedMusicInternalImpl();
                IdxAndHandler idxAndHandler = new IdxAndHandler(1);
                idxAndHandler.initCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.sendExtendedRequestCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.getLrcLyricCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.getKrcLyricByTokenCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.requestSongCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.requestAccompanimentCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.requestAccompanimentClipCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.getMusicByTokenCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.requestResourceCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.getSharedResourceCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.downloadCallbackHashMap = new ConcurrentHashMap<>();
                idxAndHandler.getStandardPitchCallbackHashMap = new ConcurrentHashMap<>();
                copyrightedMusicToIdxAndEventhandler.put(mCopyrightedMusic, idxAndHandler);
                return mCopyrightedMusic;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void destroyCopyrightedMusic(ZegoCopyrightedMusic copyrightedMusic) {
        synchronized (ZegoCopyrightedMusicInternalImpl.class) {
            if (copyrightedMusic != null) {
                try {
                    if (copyrightedMusic == mCopyrightedMusic) {
                        Iterator<Map.Entry<ZegoCopyrightedMusic, IdxAndHandler>> it = copyrightedMusicToIdxAndEventhandler.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry<ZegoCopyrightedMusic, IdxAndHandler> next = it.next();
                            if (next.getKey() == copyrightedMusic) {
                                next.getValue().eventHandler = null;
                                next.getValue().initCallbackHashMap = null;
                                next.getValue().sendExtendedRequestCallbackHashMap = null;
                                next.getValue().getLrcLyricCallbackHashMap = null;
                                next.getValue().getKrcLyricByTokenCallbackHashMap = null;
                                next.getValue().requestSongCallbackHashMap = null;
                                next.getValue().requestAccompanimentCallbackHashMap = null;
                                next.getValue().requestAccompanimentClipCallbackHashMap = null;
                                next.getValue().getMusicByTokenCallbackHashMap = null;
                                next.getValue().requestResourceCallbackHashMap = null;
                                next.getValue().getSharedResourceCallbackHashMap = null;
                                next.getValue().downloadCallbackHashMap = null;
                                next.getValue().getStandardPitchCallbackHashMap = null;
                                ZegoCopyrightedMusicJniAPI.destroyCopyrightedMusicJni(next.getValue().kCopyrightedMusicIdx);
                                it.remove();
                                break;
                            }
                        }
                        mCopyrightedMusic = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void cancelDownload(String resourceID) {
        ZegoCopyrightedMusicJniAPI.cancelDownload(resourceID);
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void clearCache() {
        ZegoCopyrightedMusicJniAPI.clearCache();
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void download(String resourceID, IZegoCopyrightedMusicDownloadCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iDownload = ZegoCopyrightedMusicJniAPI.download(resourceID);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.downloadCallbackHashMap.put(Integer.valueOf(iDownload), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int getAverageScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getAverageScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public long getCacheSize() {
        return ZegoCopyrightedMusicJniAPI.getCacheSize();
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int getCurrentPitch(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getCurrentPitch(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public long getDuration(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getDuration(resourceID);
        }
        return 0L;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int getFullScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getFullScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getKrcLyricByToken(String krcToken, IZegoCopyrightedMusicGetKrcLyricByTokenCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int krcLyricByToken = ZegoCopyrightedMusicJniAPI.getKrcLyricByToken(krcToken);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getKrcLyricByTokenCallbackHashMap.put(Integer.valueOf(krcLyricByToken), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getLrcLyric(String songID, IZegoCopyrightedMusicGetLrcLyricCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int lrcLyric = ZegoCopyrightedMusicJniAPI.getLrcLyric(songID);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getLrcLyricCallbackHashMap.put(Integer.valueOf(lrcLyric), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getMusicByToken(String songToken, IZegoCopyrightedMusicGetMusicByTokenCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int musicByToken = ZegoCopyrightedMusicJniAPI.getMusicByToken(songToken);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getMusicByTokenCallbackHashMap.put(Integer.valueOf(musicByToken), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int getPreviousScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getPreviousScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getSharedResource(ZegoCopyrightedMusicGetSharedConfig config, ZegoCopyrightedMusicResourceType type, IZegoCopyrightedMusicGetSharedResourceCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int sharedResource = ZegoCopyrightedMusicJniAPI.getSharedResource(config, type.value());
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getSharedResourceCallbackHashMap.put(Integer.valueOf(sharedResource), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getStandardPitch(String resourceID, IZegoCopyrightedMusicGetStandardPitchCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int standardPitch = ZegoCopyrightedMusicJniAPI.getStandardPitch(resourceID);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getStandardPitchCallbackHashMap.put(Integer.valueOf(standardPitch), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int getTotalScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.getTotalScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void initCopyrightedMusic(ZegoCopyrightedMusicConfig config, IZegoCopyrightedMusicInitCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iInitCopyrightedMusic = ZegoCopyrightedMusicJniAPI.initCopyrightedMusic(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.initCallbackHashMap.put(Integer.valueOf(iInitCopyrightedMusic), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int pauseScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.pauseScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public boolean queryCache(String songID, ZegoCopyrightedMusicType type) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.queryCache(songID, type.value());
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void requestAccompaniment(ZegoCopyrightedMusicRequestConfig config, IZegoCopyrightedMusicRequestAccompanimentCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iRequestAccompaniment = ZegoCopyrightedMusicJniAPI.requestAccompaniment(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.requestAccompanimentCallbackHashMap.put(Integer.valueOf(iRequestAccompaniment), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void requestAccompanimentClip(ZegoCopyrightedMusicRequestConfig config, IZegoCopyrightedMusicRequestAccompanimentClipCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iRequestAccompanimentClip = ZegoCopyrightedMusicJniAPI.requestAccompanimentClip(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.requestAccompanimentClipCallbackHashMap.put(Integer.valueOf(iRequestAccompanimentClip), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void requestResource(ZegoCopyrightedMusicRequestConfig config, ZegoCopyrightedMusicResourceType type, IZegoCopyrightedMusicRequestResourceCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iRequestResource = ZegoCopyrightedMusicJniAPI.requestResource(config, type.value());
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.requestResourceCallbackHashMap.put(Integer.valueOf(iRequestResource), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void requestSong(ZegoCopyrightedMusicRequestConfig config, IZegoCopyrightedMusicRequestSongCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iRequestSong = ZegoCopyrightedMusicJniAPI.requestSong(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.requestSongCallbackHashMap.put(Integer.valueOf(iRequestSong), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int resetScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.resetScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int resumeScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.resumeScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void sendExtendedRequest(String command, String params, IZegoCopyrightedMusicSendExtendedRequestCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iSendExtendedRequest = ZegoCopyrightedMusicJniAPI.sendExtendedRequest(command, params);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.sendExtendedRequestCallbackHashMap.put(Integer.valueOf(iSendExtendedRequest), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void setEventHandler(IZegoCopyrightedMusicEventHandler handler) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void setScoringLevel(int level) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            ZegoCopyrightedMusicJniAPI.setScoringLevel(level);
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int startScore(String resourceID, int pitchValueInterval) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.startScore(resourceID, pitchValueInterval);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public int stopScore(String resourceID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.stopScore(resourceID);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public boolean queryCache(String songID, ZegoCopyrightedMusicType type, ZegoCopyrightedMusicVendorID vendorID) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.queryCache(songID, type.value(), vendorID.value());
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getLrcLyric(String songID, ZegoCopyrightedMusicVendorID vendorID, IZegoCopyrightedMusicGetLrcLyricCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int lrcLyric = ZegoCopyrightedMusicJniAPI.getLrcLyric(songID, vendorID.value());
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getLrcLyricCallbackHashMap.put(Integer.valueOf(lrcLyric), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getSharedResource(ZegoCopyrightedMusicGetSharedConfigV2 config, IZegoCopyrightedMusicGetSharedResourceCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int sharedResource = ZegoCopyrightedMusicJniAPI.getSharedResource(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getSharedResourceCallbackHashMap.put(Integer.valueOf(sharedResource), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public boolean queryCache(ZegoCopyrightedMusicQueryCacheConfig config) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.queryCache(config);
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void requestResource(ZegoCopyrightedMusicRequestConfigV2 config, IZegoCopyrightedMusicRequestResourceCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int iRequestResource = ZegoCopyrightedMusicJniAPI.requestResource(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.requestResourceCallbackHashMap.put(Integer.valueOf(iRequestResource), callback);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public boolean queryCache(ZegoCopyrightedMusicQueryCacheConfigV2 config) {
        if (copyrightedMusicToIdxAndEventhandler.get(this) != null) {
            return ZegoCopyrightedMusicJniAPI.queryCache(config);
        }
        return false;
    }

    @Override // im.zego.zegoexpress.ZegoCopyrightedMusic
    public void getLrcLyric(ZegoCopyrightedMusicGetLyricConfig config, IZegoCopyrightedMusicGetLrcLyricCallback callback) {
        IdxAndHandler idxAndHandler = copyrightedMusicToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int lrcLyric = ZegoCopyrightedMusicJniAPI.getLrcLyric(config);
            synchronized (ZegoCopyrightedMusicInternalImpl.class) {
                idxAndHandler.getLrcLyricCallbackHashMap.put(Integer.valueOf(lrcLyric), callback);
            }
        }
    }
}
