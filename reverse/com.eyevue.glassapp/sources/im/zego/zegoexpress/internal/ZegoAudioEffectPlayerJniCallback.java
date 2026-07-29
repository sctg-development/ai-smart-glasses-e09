package im.zego.zegoexpress.internal;

import im.zego.zegoexpress.ZegoAudioEffectPlayer;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerEventHandler;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerLoadResourceCallback;
import im.zego.zegoexpress.callback.IZegoAudioEffectPlayerSeekToCallback;
import im.zego.zegoexpress.constants.ZegoAudioEffectPlayState;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
class ZegoAudioEffectPlayerJniCallback {
    public static void onAudioEffectPlayerPlayStateUpdate(final int audio_effect_id, int state, final int error_code, int instance_index) {
        final ZegoAudioEffectPlayState zegoAudioEffectPlayState = ZegoAudioEffectPlayState.values()[state];
        for (final Map.Entry<ZegoAudioEffectPlayer, ZegoAudioEffectPlayerInternalImpl.IdxAndHandler> entry : ZegoAudioEffectPlayerInternalImpl.audioEffectPlayerToIdxAndEventhandler.entrySet()) {
            if (entry.getValue().kAudioEffectPlayerIdx == instance_index) {
                final IZegoAudioEffectPlayerEventHandler iZegoAudioEffectPlayerEventHandler = entry.getValue().eventHandler;
                if (iZegoAudioEffectPlayerEventHandler == null) {
                    return;
                } else {
                    ZegoAudioEffectPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAudioEffectPlayerJniCallback.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Map.Entry entry2;
                            IZegoAudioEffectPlayerEventHandler iZegoAudioEffectPlayerEventHandler2 = iZegoAudioEffectPlayerEventHandler;
                            if (iZegoAudioEffectPlayerEventHandler2 == null || (entry2 = entry) == null) {
                                return;
                            }
                            iZegoAudioEffectPlayerEventHandler2.onAudioEffectPlayStateUpdate((ZegoAudioEffectPlayer) entry2.getKey(), audio_effect_id, zegoAudioEffectPlayState, error_code);
                        }
                    });
                }
            }
        }
    }

    public static void onLoadResourceCallback(final int seq, int idx, final int errorcode) {
        synchronized (ZegoAudioEffectPlayerInternalImpl.class) {
            try {
                for (final Map.Entry<ZegoAudioEffectPlayer, ZegoAudioEffectPlayerInternalImpl.IdxAndHandler> entry : ZegoAudioEffectPlayerInternalImpl.audioEffectPlayerToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kAudioEffectPlayerIdx == idx) {
                        final IZegoAudioEffectPlayerLoadResourceCallback iZegoAudioEffectPlayerLoadResourceCallback = entry.getValue().loadResourceCallbackHashMap.get(Integer.valueOf(seq));
                        if (iZegoAudioEffectPlayerLoadResourceCallback == null) {
                            return;
                        } else {
                            ZegoAudioEffectPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAudioEffectPlayerJniCallback.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    IZegoAudioEffectPlayerLoadResourceCallback iZegoAudioEffectPlayerLoadResourceCallback2 = iZegoAudioEffectPlayerLoadResourceCallback;
                                    if (iZegoAudioEffectPlayerLoadResourceCallback2 != null) {
                                        iZegoAudioEffectPlayerLoadResourceCallback2.onLoadResourceCallback(errorcode);
                                    }
                                    Map.Entry entry2 = entry;
                                    if (entry2 == null || entry2.getValue() == null || ((ZegoAudioEffectPlayerInternalImpl.IdxAndHandler) entry.getValue()).loadResourceCallbackHashMap == null) {
                                        return;
                                    }
                                    ((ZegoAudioEffectPlayerInternalImpl.IdxAndHandler) entry.getValue()).loadResourceCallbackHashMap.remove(Integer.valueOf(seq));
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void onSeekToTimeCallback(final int seq, int idx, final int errorcode) {
        synchronized (ZegoAudioEffectPlayerInternalImpl.class) {
            try {
                for (final Map.Entry<ZegoAudioEffectPlayer, ZegoAudioEffectPlayerInternalImpl.IdxAndHandler> entry : ZegoAudioEffectPlayerInternalImpl.audioEffectPlayerToIdxAndEventhandler.entrySet()) {
                    if (entry.getValue().kAudioEffectPlayerIdx == idx) {
                        final IZegoAudioEffectPlayerSeekToCallback iZegoAudioEffectPlayerSeekToCallback = entry.getValue().seekToTimeCallbackHashMap.get(Integer.valueOf(seq));
                        if (iZegoAudioEffectPlayerSeekToCallback == null) {
                            return;
                        } else {
                            ZegoAudioEffectPlayerInternalImpl.mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAudioEffectPlayerJniCallback.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    IZegoAudioEffectPlayerSeekToCallback iZegoAudioEffectPlayerSeekToCallback2 = iZegoAudioEffectPlayerSeekToCallback;
                                    if (iZegoAudioEffectPlayerSeekToCallback2 != null) {
                                        iZegoAudioEffectPlayerSeekToCallback2.onSeekToCallback(errorcode);
                                    }
                                    Map.Entry entry2 = entry;
                                    if (entry2 == null || entry2.getValue() == null || ((ZegoAudioEffectPlayerInternalImpl.IdxAndHandler) entry.getValue()).seekToTimeCallbackHashMap == null) {
                                        return;
                                    }
                                    ((ZegoAudioEffectPlayerInternalImpl.IdxAndHandler) entry.getValue()).seekToTimeCallbackHashMap.remove(Integer.valueOf(seq));
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
