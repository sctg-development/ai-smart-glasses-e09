package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoMediaPlayer;
import im.zego.zegoexpress.callback.IZegoMediaPlayerAudioHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerBlockDataHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerEventHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerLoadResourceCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerSeekToCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerTakeSnapshotCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerVideoHandler;
import im.zego.zegoexpress.constants.ZegoLiveAudioEffectMode;
import im.zego.zegoexpress.constants.ZegoMediaPlayerAudioChannel;
import im.zego.zegoexpress.constants.ZegoMediaPlayerAudioTrackMode;
import im.zego.zegoexpress.constants.ZegoMediaPlayerState;
import im.zego.zegoexpress.constants.ZegoMediaStreamType;
import im.zego.zegoexpress.constants.ZegoVideoFrameFormat;
import im.zego.zegoexpress.entity.ZegoAccurateSeekConfig;
import im.zego.zegoexpress.entity.ZegoCanvas;
import im.zego.zegoexpress.entity.ZegoMediaPlayerMediaInfo;
import im.zego.zegoexpress.entity.ZegoMediaPlayerResource;
import im.zego.zegoexpress.entity.ZegoMediaPlayerStatisticsInfo;
import im.zego.zegoexpress.entity.ZegoNetWorkResourceCache;
import im.zego.zegoexpress.entity.ZegoVoiceChangerParam;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoMediaPlayerInternalImpl extends ZegoMediaPlayer {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static ConcurrentHashMap<ZegoMediaPlayer, IdxAndHandler> mediaplayerToIdxAndEventhandler = new ConcurrentHashMap<>();

    public static class IdxAndHandler {
        IZegoMediaPlayerAudioHandler audioHandler;
        IZegoMediaPlayerBlockDataHandler blockDataHandler;
        IZegoMediaPlayerEventHandler eventHandler;
        int kMediaPlayerIdx;
        CopyOnWriteArrayList<IZegoMediaPlayerLoadResourceCallback> loadResourceCallbacks;
        Object mediaPlayerTakeSnapshotCallback;
        ConcurrentHashMap<Integer, IZegoMediaPlayerSeekToCallback> seekToTimeCallbackHashMap;
        Object videoHandler;

        public IdxAndHandler(int idx) {
            this.kMediaPlayerIdx = idx;
        }
    }

    public static ZegoMediaPlayer createMediaPlayer() {
        int iCreateMediaPlayerJni = ZegoMediaPlayerJniAPI.createMediaPlayerJni();
        if (iCreateMediaPlayerJni < 0) {
            return null;
        }
        ZegoMediaPlayerInternalImpl zegoMediaPlayerInternalImpl = new ZegoMediaPlayerInternalImpl();
        IdxAndHandler idxAndHandler = new IdxAndHandler(iCreateMediaPlayerJni);
        idxAndHandler.seekToTimeCallbackHashMap = new ConcurrentHashMap<>();
        idxAndHandler.loadResourceCallbacks = new CopyOnWriteArrayList<>();
        mediaplayerToIdxAndEventhandler.put(zegoMediaPlayerInternalImpl, idxAndHandler);
        return zegoMediaPlayerInternalImpl;
    }

    public static void destroyAllMediaPlayer() {
        Iterator<Map.Entry<ZegoMediaPlayer, IdxAndHandler>> it = mediaplayerToIdxAndEventhandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoMediaPlayer, IdxAndHandler> next = it.next();
            next.getValue().videoHandler = null;
            next.getValue().audioHandler = null;
            next.getValue().eventHandler = null;
            next.getValue().loadResourceCallbacks = null;
            next.getValue().mediaPlayerTakeSnapshotCallback = null;
            Iterator<Map.Entry<Integer, IZegoMediaPlayerSeekToCallback>> it2 = next.getValue().seekToTimeCallbackHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next();
                it2.remove();
            }
            next.getValue().seekToTimeCallbackHashMap = null;
            ZegoMediaPlayerJniAPI.destroyMediaPlayerJni(next.getValue().kMediaPlayerIdx);
            it.remove();
        }
    }

    public static void destroyMediaPlayer(ZegoMediaPlayer mediaplayer) {
        Iterator<Map.Entry<ZegoMediaPlayer, IdxAndHandler>> it = mediaplayerToIdxAndEventhandler.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ZegoMediaPlayer, IdxAndHandler> next = it.next();
            if (next.getKey() == mediaplayer) {
                next.getValue().videoHandler = null;
                next.getValue().audioHandler = null;
                next.getValue().eventHandler = null;
                next.getValue().loadResourceCallbacks = null;
                next.getValue().mediaPlayerTakeSnapshotCallback = null;
                Iterator<Map.Entry<Integer, IZegoMediaPlayerSeekToCallback>> it2 = next.getValue().seekToTimeCallbackHashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next();
                    it2.remove();
                }
                next.getValue().seekToTimeCallbackHashMap = null;
                ZegoMediaPlayerJniAPI.destroyMediaPlayerJni(next.getValue().kMediaPlayerIdx);
                it.remove();
                return;
            }
        }
    }

    private void handleLoadResourceCallback(IdxAndHandler idxAndHandler, final int errorCode, final IZegoMediaPlayerLoadResourceCallback callback) {
        if (errorCode != 0) {
            mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerInternalImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    IZegoMediaPlayerLoadResourceCallback iZegoMediaPlayerLoadResourceCallback = callback;
                    if (iZegoMediaPlayerLoadResourceCallback != null) {
                        iZegoMediaPlayerLoadResourceCallback.onLoadResourceCallback(errorCode);
                    }
                }
            });
        } else if (callback != null) {
            idxAndHandler.loadResourceCallbacks.add(callback);
        } else {
            idxAndHandler.loadResourceCallbacks.add(new IZegoMediaPlayerLoadResourceCallback() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerInternalImpl.1
                @Override // im.zego.zegoexpress.callback.IZegoMediaPlayerLoadResourceCallback
                public void onLoadResourceCallback(int errorCode2) {
                }
            });
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void clearView() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.clearViewJni(idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableAccurateSeek(boolean enable, ZegoAccurateSeekConfig config) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            if (config == null) {
                config = new ZegoAccurateSeekConfig();
            }
            ZegoMediaPlayerJniAPI.enableAccurateSeek(idxAndHandler.kMediaPlayerIdx, enable, config);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableAux(boolean enable) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableAuxJni(idxAndHandler.kMediaPlayerIdx, enable);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableFrequencySpectrumMonitor(boolean enable, int millisecond) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableFrequencySpectrumMonitor(idxAndHandler.kMediaPlayerIdx, enable, millisecond);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableLiveAudioEffect(boolean enable, ZegoLiveAudioEffectMode mode) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableLiveAudioEffectJni(enable, mode.value(), idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableLocalCache(boolean enable, String cacheDir) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableLocalCacheJni(enable, cacheDir, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableRepeat(boolean enable) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableRepeatJni(idxAndHandler.kMediaPlayerIdx, enable);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableSoundLevelMonitor(boolean enable, int millisecond) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableSoundLevelMonitor(idxAndHandler.kMediaPlayerIdx, enable, millisecond);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableViewMirror(boolean enable) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.enableViewMirrorJni(enable, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void enableVoiceChanger(ZegoMediaPlayerAudioChannel audioChannel, boolean enable, ZegoVoiceChangerParam param) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            if (enable) {
                ZegoMediaPlayerJniAPI.enableVoiceChanger(audioChannel.value(), enable, param.pitch, idxAndHandler.kMediaPlayerIdx);
            } else {
                ZegoMediaPlayerJniAPI.enableVoiceChanger(audioChannel.value(), enable, param != null ? param.pitch : 0.0f, idxAndHandler.kMediaPlayerIdx);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public int getAudioTrackCount() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getAudioTrackCount(idxAndHandler.kMediaPlayerIdx);
        }
        return -1;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public long getCurrentProgress() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getCurrentProgressJni(idxAndHandler.kMediaPlayerIdx);
        }
        return -1L;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public long getCurrentRenderingProgress() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getCurrentRenderingProgressJni(idxAndHandler.kMediaPlayerIdx);
        }
        return -1L;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public ZegoMediaPlayerState getCurrentState() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler == null) {
            return ZegoMediaPlayerState.NO_PLAY;
        }
        int currentStateJni = ZegoMediaPlayerJniAPI.getCurrentStateJni(idxAndHandler.kMediaPlayerIdx);
        ZegoMediaPlayerState zegoMediaPlayerState = ZegoMediaPlayerState.NO_PLAY;
        if (currentStateJni == zegoMediaPlayerState.value()) {
            return zegoMediaPlayerState;
        }
        ZegoMediaPlayerState zegoMediaPlayerState2 = ZegoMediaPlayerState.PLAYING;
        if (currentStateJni != zegoMediaPlayerState2.value()) {
            zegoMediaPlayerState2 = ZegoMediaPlayerState.PAUSING;
            if (currentStateJni != zegoMediaPlayerState2.value()) {
                zegoMediaPlayerState2 = ZegoMediaPlayerState.PLAY_ENDED;
                if (currentStateJni != zegoMediaPlayerState2.value()) {
                    return zegoMediaPlayerState;
                }
            }
        }
        return zegoMediaPlayerState2;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public int getIndex() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return idxAndHandler.kMediaPlayerIdx;
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public ZegoMediaPlayerMediaInfo getMediaInfo() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        ZegoMediaPlayerMediaInfo zegoMediaPlayerMediaInfo = new ZegoMediaPlayerMediaInfo();
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.getMediaInfoJni(idxAndHandler.kMediaPlayerIdx, zegoMediaPlayerMediaInfo);
        }
        return zegoMediaPlayerMediaInfo;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public ZegoNetWorkResourceCache getNetWorkResourceCache() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        ZegoNetWorkResourceCache zegoNetWorkResourceCache = new ZegoNetWorkResourceCache();
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.getNetWorkResourceCache(idxAndHandler.kMediaPlayerIdx, zegoNetWorkResourceCache);
        }
        return zegoNetWorkResourceCache;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public int getPlayVolume() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getPlayVolumeJni(idxAndHandler.kMediaPlayerIdx);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public ZegoMediaPlayerStatisticsInfo getPlaybackStatistics() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        ZegoMediaPlayerStatisticsInfo zegoMediaPlayerStatisticsInfo = new ZegoMediaPlayerStatisticsInfo();
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.getPlaybackStatisticsJni(idxAndHandler.kMediaPlayerIdx, zegoMediaPlayerStatisticsInfo);
        }
        return zegoMediaPlayerStatisticsInfo;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public int getPublishVolume() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getPublishVolumeJni(idxAndHandler.kMediaPlayerIdx);
        }
        return 0;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public long getTotalDuration() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            return ZegoMediaPlayerJniAPI.getTotalDurationJni(idxAndHandler.kMediaPlayerIdx);
        }
        return -1L;
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void loadCopyrightedMusicResourceWithPosition(String resourceId, long startPosition, IZegoMediaPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            handleLoadResourceCallback(idxAndHandler, ZegoMediaPlayerJniAPI.loadCopyrightedMusicResourceWithPositionJni(idxAndHandler.kMediaPlayerIdx, resourceId, startPosition), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void loadResource(String path, IZegoMediaPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            handleLoadResourceCallback(idxAndHandler, ZegoMediaPlayerJniAPI.loadResourceJni(idxAndHandler.kMediaPlayerIdx, path), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void loadResourceFromMediaData(byte[] mediaData, long startPosition, IZegoMediaPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            handleLoadResourceCallback(idxAndHandler, ZegoMediaPlayerJniAPI.loadResourceFromMediaDataJni(idxAndHandler.kMediaPlayerIdx, mediaData, startPosition), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void loadResourceWithConfig(ZegoMediaPlayerResource resource, IZegoMediaPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            handleLoadResourceCallback(idxAndHandler, ZegoMediaPlayerJniAPI.loadResourceWithConfigJni(idxAndHandler.kMediaPlayerIdx, resource.loadType.value(), resource.startPosition, resource.alphaLayout.value(), resource.filePath, resource.memory, resource.memoryLength, resource.resourceID), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void loadResourceWithPosition(String path, long startPosition, IZegoMediaPlayerLoadResourceCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            handleLoadResourceCallback(idxAndHandler, ZegoMediaPlayerJniAPI.loadResourceWithPositionJni(idxAndHandler.kMediaPlayerIdx, path, startPosition), callback);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void muteLocal(boolean mute) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.muteLocalJni(idxAndHandler.kMediaPlayerIdx, mute);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void pause() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.pauseJni(idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void resume() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.resumeJni(idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void seekTo(long millisecond, IZegoMediaPlayerSeekToCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            int increaseSeq = ZegoExpressEngineJniAPI.getIncreaseSeq();
            idxAndHandler.seekToTimeCallbackHashMap.put(Integer.valueOf(increaseSeq), callback);
            ZegoMediaPlayerJniAPI.seekToJni(idxAndHandler.kMediaPlayerIdx, millisecond, increaseSeq);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setActiveAudioChannel(ZegoMediaPlayerAudioChannel audioChannel) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setActiveAudioChannelJni(idxAndHandler.kMediaPlayerIdx, audioChannel.value());
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setAudioHandler(IZegoMediaPlayerAudioHandler handler) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.audioHandler = handler;
            ZegoMediaPlayerJniAPI.enableAudioDataJni(handler != null, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setAudioTrackIndex(int index) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setAudioTrackIndex(index, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setAudioTrackMode(ZegoMediaPlayerAudioTrackMode mode) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setAudioTrackMode(mode.value(), idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setAudioTrackPublishIndex(int index) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setAudioTrackPublishIndex(index, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setBlockDataHandler(IZegoMediaPlayerBlockDataHandler handler, int blockSize) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.blockDataHandler = handler;
            ZegoMediaPlayerJniAPI.enableBlockDataJni(handler != null, blockSize, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setEventHandler(IZegoMediaPlayerEventHandler handler) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.eventHandler = handler;
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setHttpHeader(HashMap<String, String> headers) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setHttpHeader(headers, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setNetWorkBufferThreshold(int threshold) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setNetWorkBufferThreshold(idxAndHandler.kMediaPlayerIdx, threshold);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setNetWorkResourceMaxCache(int time, int size) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setNetWorkResourceMaxCache(idxAndHandler.kMediaPlayerIdx, time, size);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setPlayMediaStreamType(ZegoMediaStreamType streamType) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setPlayMediaStreamTypeJni(streamType.value(), idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setPlaySpeed(float speed) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setPlaySpeedJni(idxAndHandler.kMediaPlayerIdx, speed);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setPlayVolume(int volume) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setPlayVolumeJni(idxAndHandler.kMediaPlayerIdx, volume);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setPlayerCanvas(ZegoCanvas canvas) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            if (canvas != null) {
                ZegoMediaPlayerJniAPI.setPlayerCanvasJni(idxAndHandler.kMediaPlayerIdx, canvas.view, canvas.viewMode.value(), canvas.backgroundColor, canvas.alphaBlend);
            } else {
                ZegoMediaPlayerJniAPI.setPlayerCanvasJni(idxAndHandler.kMediaPlayerIdx, null, 0, 0, false);
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setProgressInterval(long millisecond) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setProgressIntervalJni(idxAndHandler.kMediaPlayerIdx, millisecond);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setPublishVolume(int volume) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setPublishVolumeJni(idxAndHandler.kMediaPlayerIdx, volume);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setVideoHandler(IZegoMediaPlayerVideoHandler handler, ZegoVideoFrameFormat frameFormat) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            idxAndHandler.videoHandler = handler;
            ZegoMediaPlayerJniAPI.enableVideoDataJni(frameFormat.value(), handler != null, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setVoiceChangerParam(ZegoMediaPlayerAudioChannel audioChannel, ZegoVoiceChangerParam param) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setVoiceChangerParam(audioChannel.value(), param.pitch, idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void setVolume(int volume) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.setVolumeJni(idxAndHandler.kMediaPlayerIdx, volume);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void start() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.startJni(idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void stop() {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.stopJni(idxAndHandler.kMediaPlayerIdx);
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void takeSnapshot(IZegoMediaPlayerTakeSnapshotCallback callback) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.takeSnapshotJni(idxAndHandler.kMediaPlayerIdx);
            idxAndHandler.mediaPlayerTakeSnapshotCallback = callback;
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaPlayer
    public void updatePosition(float[] position) {
        IdxAndHandler idxAndHandler = mediaplayerToIdxAndEventhandler.get(this);
        if (idxAndHandler != null) {
            ZegoMediaPlayerJniAPI.updatePosition(position, idxAndHandler.kMediaPlayerIdx);
        }
    }
}
