package im.zego.zegoexpress.internal;

import android.os.Handler;
import android.os.Looper;
import im.zego.zegoexpress.ZegoMediaDataPublisher;
import im.zego.zegoexpress.callback.IZegoMediaDataPublisherEventHandler;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class ZegoMediaDataInternalImpl extends ZegoMediaDataPublisher {
    public static Handler mUIHandler = new Handler(Looper.getMainLooper());
    public static HashMap<Integer, PublisherAndHandler> mediaDataInternalHandler = new HashMap<>();
    private int index;

    public static class PublisherAndHandler {
        IZegoMediaDataPublisherEventHandler eventHandler;
        ZegoMediaDataPublisher publisher;

        public PublisherAndHandler(ZegoMediaDataPublisher publisher) {
            this.publisher = publisher;
        }
    }

    private ZegoMediaDataInternalImpl(int index) {
        this.index = index;
    }

    public static ZegoMediaDataPublisher createMediaDataPublisher(int mode, int channel) {
        ZegoMediaDataPublisher zegoMediaDataPublisher;
        int iCreateMediaDataPublisher = ZegoMediaDataJniApi.createMediaDataPublisher(mode, channel);
        if (iCreateMediaDataPublisher < 0) {
            return null;
        }
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                if (mediaDataInternalHandler.containsKey(Integer.valueOf(iCreateMediaDataPublisher))) {
                    PublisherAndHandler publisherAndHandler = mediaDataInternalHandler.get(Integer.valueOf(iCreateMediaDataPublisher));
                    if (publisherAndHandler != null && (zegoMediaDataPublisher = publisherAndHandler.publisher) != null) {
                        return zegoMediaDataPublisher;
                    }
                    mediaDataInternalHandler.remove(Integer.valueOf(iCreateMediaDataPublisher));
                }
                ZegoMediaDataInternalImpl zegoMediaDataInternalImpl = new ZegoMediaDataInternalImpl(iCreateMediaDataPublisher);
                mediaDataInternalHandler.put(Integer.valueOf(iCreateMediaDataPublisher), new PublisherAndHandler(zegoMediaDataInternalImpl));
                return zegoMediaDataInternalImpl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void destroyMediaDataPublisher(ZegoMediaDataPublisher mediaDataPublisher) {
        if (mediaDataPublisher == null) {
            return;
        }
        synchronized (ZegoMediaDataInternalImpl.class) {
            int index = mediaDataPublisher.getIndex();
            ZegoMediaDataJniApi.destroyMediaDataPublisher(index);
            mediaDataInternalHandler.remove(Integer.valueOf(index));
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public void addMediaFilePath(String path, boolean is_clear) {
        ZegoMediaDataJniApi.addMediaFilePath(this.index, path, is_clear);
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public long getCurrentDuration() {
        return ZegoMediaDataJniApi.getCurrentDuration(this.index);
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public int getIndex() {
        return this.index;
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public long getTotalDuration() {
        return ZegoMediaDataJniApi.getTotalDuration(this.index);
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public void reset() {
        ZegoMediaDataJniApi.reset(this.index);
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public void seekTo(long millisecond) {
        ZegoMediaDataJniApi.seekTo(this.index, millisecond);
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public void setEventHandler(IZegoMediaDataPublisherEventHandler handler) {
        synchronized (ZegoMediaDataInternalImpl.class) {
            try {
                PublisherAndHandler publisherAndHandler = mediaDataInternalHandler.get(Integer.valueOf(this.index));
                if (publisherAndHandler != null) {
                    publisherAndHandler.eventHandler = handler;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // im.zego.zegoexpress.ZegoMediaDataPublisher
    public void setVideoSendDelayTime(int delayTime) {
        ZegoMediaDataJniApi.setVideoSendDelayTime(this.index, delayTime);
    }
}
