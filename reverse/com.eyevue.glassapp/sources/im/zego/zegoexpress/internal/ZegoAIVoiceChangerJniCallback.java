package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoAIVoiceChanger;
import im.zego.zegoexpress.callback.IZegoAIVoiceChangerEventHandler;
import im.zego.zegoexpress.constants.ZegoAIVoiceChangerEvent;
import im.zego.zegoexpress.entity.ZegoAIVoiceChangerSpeakerInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoAIVoiceChangerJniCallback {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());

    public static void onEvent(final int index, final int event) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.5
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onEvent((ZegoAIVoiceChanger) entry.getKey(), ZegoAIVoiceChangerEvent.getZegoAIVoiceChangerEvent(event));
                    }
                });
                return;
            }
        }
    }

    public static void onGetSpeakerList(final int index, final int errorCode, final ZegoAIVoiceChangerSpeakerInfo[] speakers) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.4
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onGetSpeakerList((ZegoAIVoiceChanger) entry.getKey(), errorCode, speakers != null ? new ArrayList<>(Arrays.asList(speakers)) : new ArrayList<>());
                    }
                });
                return;
            }
        }
    }

    public static void onInit(final int index, final int errorCode) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.1
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onInit((ZegoAIVoiceChanger) entry.getKey(), errorCode);
                    }
                });
                return;
            }
        }
    }

    public static void onSetSpeaker(final int index, final int errorCode) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.6
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onSetSpeaker((ZegoAIVoiceChanger) entry.getKey(), errorCode);
                    }
                });
                return;
            }
        }
    }

    public static void onUpdate(final int index, final int errorCode) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.3
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onUpdate((ZegoAIVoiceChanger) entry.getKey(), errorCode);
                    }
                });
                return;
            }
        }
    }

    public static void onUpdateProgress(final int index, final double percent, final int fileIndex, final int fileCount) {
        for (final Map.Entry<ZegoAIVoiceChanger, ZegoAIVoiceChangerInternalImpl.IndexAndHandler> entry : ZegoAIVoiceChangerInternalImpl.aiVoiceChangerToIndexAndHandler.entrySet()) {
            if (entry.getValue().index == index) {
                final IZegoAIVoiceChangerEventHandler iZegoAIVoiceChangerEventHandler = entry.getValue().eventHandler;
                if (iZegoAIVoiceChangerEventHandler == null) {
                    return;
                }
                mUIHandler.post(new Runnable() { // from class: im.zego.zegoexpress.internal.ZegoAIVoiceChangerJniCallback.2
                    @Override // java.lang.Runnable
                    public void run() {
                        iZegoAIVoiceChangerEventHandler.onUpdateProgress((ZegoAIVoiceChanger) entry.getKey(), percent, fileIndex, fileCount);
                    }
                });
                return;
            }
        }
    }
}
