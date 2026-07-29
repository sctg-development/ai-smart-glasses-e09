package im.zego.zegoexpress.internal;

import android.graphics.Bitmap;
import android.os.Handler;
import im.zego.zegoexpress.ZegoMediaPlayer;
import im.zego.zegoexpress.callback.IZegoMediaPlayerAudioHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerBlockDataHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerEventHandler;
import im.zego.zegoexpress.callback.IZegoMediaPlayerLoadResourceCallback;
import im.zego.zegoexpress.callback.IZegoMediaPlayerSeekToCallback;
import im.zego.zegoexpress.constants.ZegoAudioChannel;
import im.zego.zegoexpress.constants.ZegoAudioSampleRate;
import im.zego.zegoexpress.constants.ZegoMediaPlayerFirstFrameEvent;
import im.zego.zegoexpress.constants.ZegoMediaPlayerNetworkEvent;
import im.zego.zegoexpress.constants.ZegoMediaPlayerState;
import im.zego.zegoexpress.constants.ZegoVideoFrameFormat;
import im.zego.zegoexpress.entity.ZegoAudioFrameParam;
import im.zego.zegoexpress.entity.ZegoVideoFrameParam;
import im.zego.zegoexpress.utils.ZegoCallbackHelpers;
import java.nio.ByteBuffer;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
class ZegoMediaPlayerJniCallback {
    public static ZegoMediaPlayer getMediaPlayerWithInstanceIndex(int intanceIndex) {
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == intanceIndex) {
                return entry.getKey();
            }
        }
        return null;
    }

    public static void onLoadResourceCallback(int idx, final int errorcode) {
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                if (entry.getValue().loadResourceCallbacks.isEmpty()) {
                    return;
                }
                final IZegoMediaPlayerLoadResourceCallback iZegoMediaPlayerLoadResourceCallbackRemove = entry.getValue().loadResourceCallbacks.remove(0);
                ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IZegoMediaPlayerLoadResourceCallback iZegoMediaPlayerLoadResourceCallback = iZegoMediaPlayerLoadResourceCallbackRemove;
                        if (iZegoMediaPlayerLoadResourceCallback != null) {
                            iZegoMediaPlayerLoadResourceCallback.onLoadResourceCallback(errorcode);
                        }
                    }
                });
            }
        }
    }

    public static void onMediaPlayerAudioHandlerCallback(int idx, final ByteBuffer buffer, final int bufferLength, int channel, int samplesRate) {
        ZegoAudioFrameParam zegoAudioFrameParam = new ZegoAudioFrameParam();
        zegoAudioFrameParam.channel = ZegoAudioChannel.values()[channel];
        zegoAudioFrameParam.sampleRate = ZegoAudioSampleRate.getZegoAudioSampleRate(samplesRate);
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                IZegoMediaPlayerAudioHandler iZegoMediaPlayerAudioHandler = entry.getValue().audioHandler;
                if (iZegoMediaPlayerAudioHandler == null) {
                    return;
                } else {
                    iZegoMediaPlayerAudioHandler.onAudioFrame(entry.getKey(), buffer, bufferLength, zegoAudioFrameParam);
                }
            }
        }
    }

    public static void onMediaPlayerBlockBeginCallback(String path, final int idx) {
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                IZegoMediaPlayerBlockDataHandler iZegoMediaPlayerBlockDataHandler = entry.getValue().blockDataHandler;
                if (iZegoMediaPlayerBlockDataHandler == null) {
                    return;
                } else {
                    iZegoMediaPlayerBlockDataHandler.onBlockBegin(entry.getKey(), path);
                }
            }
        }
    }

    public static int onMediaPlayerBlockDataCallback(final ByteBuffer buffer, final int idx) {
        IZegoMediaPlayerBlockDataHandler iZegoMediaPlayerBlockDataHandler;
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx && (iZegoMediaPlayerBlockDataHandler = entry.getValue().blockDataHandler) != null) {
                return iZegoMediaPlayerBlockDataHandler.onBlockData(entry.getKey(), buffer);
            }
        }
        return -1;
    }

    public static void onMediaPlayerFirstFrameEventCallback(final int event, final int idx) {
        final ZegoMediaPlayerFirstFrameEvent zegoMediaPlayerFirstFrameEvent = ZegoMediaPlayerFirstFrameEvent.values()[event];
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.11
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerFirstFrameEvent((ZegoMediaPlayer) entry2.getKey(), zegoMediaPlayerFirstFrameEvent);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerFrequencySpectrumUpdateCallback(final float[] spectrumList, final int idx) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.10
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerFrequencySpectrumUpdate((ZegoMediaPlayer) entry2.getKey(), spectrumList);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerLocalCache(final int errorCode, final String resource, final String cachedFile, final int idx) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.13
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerLocalCache((ZegoMediaPlayer) entry2.getKey(), errorCode, resource, cachedFile);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerNetWorkEventCallback(int event, int idx) {
        final ZegoMediaPlayerNetworkEvent zegoMediaPlayerNetworkEvent = ZegoMediaPlayerNetworkEvent.values()[event];
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.4
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerNetworkEvent((ZegoMediaPlayer) entry2.getKey(), zegoMediaPlayerNetworkEvent);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerPlayingProgressCallback(int idx, final long millisecond) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.5
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerPlayingProgress((ZegoMediaPlayer) entry2.getKey(), millisecond);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerRecvSEICallback(int idx, final byte[] data) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.8
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerRecvSEI((ZegoMediaPlayer) entry2.getKey(), data);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerRenderingProgressCallback(int idx, final long millisecond) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.6
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerRenderingProgress((ZegoMediaPlayer) entry2.getKey(), millisecond);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerSoundLevelUpdateCallback(final float soundLevel, int idx) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.9
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerSoundLevelUpdate((ZegoMediaPlayer) entry2.getKey(), soundLevel);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerStateUpdateCallback(int state, final int errorcode, int idx) {
        final ZegoMediaPlayerState zegoMediaPlayerState = ZegoMediaPlayerState.values()[state];
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerStateUpdate((ZegoMediaPlayer) entry2.getKey(), zegoMediaPlayerState, errorcode);
                        }
                    });
                }
            }
        }
    }

    public static void onMediaPlayerVideoHandlerCallback(int idx, final ByteBuffer[] buffer, final int[] datalength, int[] strides, int format, int width, int height, int rotation, String extraInfo) {
        JSONObject jSONObject;
        ZegoVideoFrameParam zegoVideoFrameParam = new ZegoVideoFrameParam();
        zegoVideoFrameParam.height = height;
        for (int i = 0; i < strides.length; i++) {
            zegoVideoFrameParam.strides[i] = strides[i];
        }
        zegoVideoFrameParam.width = width;
        zegoVideoFrameParam.format = ZegoVideoFrameFormat.values()[format];
        zegoVideoFrameParam.rotation = rotation;
        try {
            jSONObject = new JSONObject(extraInfo);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                Object obj = entry.getValue().videoHandler;
                if (obj == null) {
                    return;
                } else {
                    ZegoCallbackHelpers.callMediaVideoFrameMethod(obj, entry.getKey(), buffer, datalength, zegoVideoFrameParam, jSONObject2);
                }
            }
        }
    }

    public static void onMediaPlayerVideoSizeChangedCallback(int idx, final int width, final int height) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoMediaPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.7
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoMediaPlayerEventHandler iZegoMediaPlayerEventHandler2 = iZegoMediaPlayerEventHandler;
                            if (iZegoMediaPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoMediaPlayerEventHandler2.onMediaPlayerVideoSizeChanged((ZegoMediaPlayer) entry2.getKey(), width, height);
                        }
                    });
                }
            }
        }
    }

    public static void onSeekToTimeCallback(final int seq, int idx, final int errorcode) {
        for (final Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final IZegoMediaPlayerSeekToCallback iZegoMediaPlayerSeekToCallback = entry.getValue().seekToTimeCallbackHashMap.get(Integer.valueOf(seq));
                if (iZegoMediaPlayerSeekToCallback == null) {
                    return;
                } else {
                    ZegoMediaPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.2
                        @Override // java.lang.Runnable
                        public void run() {
                            IZegoMediaPlayerSeekToCallback iZegoMediaPlayerSeekToCallback2 = iZegoMediaPlayerSeekToCallback;
                            if (iZegoMediaPlayerSeekToCallback2 != null) {
                                iZegoMediaPlayerSeekToCallback2.onSeekToTimeCallback(errorcode);
                            }
                            Map.Entry entry2 = entry;
                            if (entry2 == null || entry2.getValue() == null || ((ZegoMediaPlayerInternalImpl.IdxAndHandler) entry.getValue()).seekToTimeCallbackHashMap == null) {
                                return;
                            }
                            ((ZegoMediaPlayerInternalImpl.IdxAndHandler) entry.getValue()).seekToTimeCallbackHashMap.remove(Integer.valueOf(seq));
                        }
                    });
                }
            }
        }
    }

    public static void onTakeSnapshotResult(int idx, final int errorCode, final Bitmap image) {
        Handler handler = ZegoExpressEngineInternalImpl.mUIHandler;
        if (handler == null) {
            return;
        }
        for (Map.Entry<ZegoMediaPlayer, ZegoMediaPlayerInternalImpl.IdxAndHandler> entry : ZegoMediaPlayerInternalImpl.mediaplayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kMediaPlayerIdx == idx) {
                final Object obj = entry.getValue().mediaPlayerTakeSnapshotCallback;
                if (obj == null) {
                    return;
                } else {
                    handler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoMediaPlayerJniCallback.12
                        @Override // java.lang.Runnable
                        public void run() {
                            Bitmap bitmap;
                            Object obj2 = obj;
                            if (obj2 == null || (bitmap = image) == null) {
                                return;
                            }
                            ZegoCallbackHelpers.callMediaPlayerSnapshotMethod(obj2, errorCode, bitmap);
                        }
                    });
                }
            }
        }
    }
}
