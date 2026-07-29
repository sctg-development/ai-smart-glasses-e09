package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoMediaDataPublisherEventHandler;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoMediaDataPublisher {
    public abstract void addMediaFilePath(String path, boolean isClear);

    public abstract long getCurrentDuration();

    public abstract int getIndex();

    public abstract long getTotalDuration();

    public abstract void reset();

    public abstract void seekTo(long millisecond);

    public abstract void setEventHandler(IZegoMediaDataPublisherEventHandler handler);

    public abstract void setVideoSendDelayTime(int delayTime);
}
