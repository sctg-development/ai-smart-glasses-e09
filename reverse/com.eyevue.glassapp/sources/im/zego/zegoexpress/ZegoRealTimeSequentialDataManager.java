package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoRealTimeSequentialDataEventHandler;
import im.zego.zegoexpress.callback.IZegoRealTimeSequentialDataSentCallback;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoRealTimeSequentialDataManager {
    public abstract int getIndex();

    public abstract void sendRealTimeSequentialData(byte[] data, String streamID, IZegoRealTimeSequentialDataSentCallback callback);

    public abstract void setEventHandler(IZegoRealTimeSequentialDataEventHandler handler);

    public abstract void startBroadcasting(String streamID);

    public abstract void startSubscribing(String streamID);

    public abstract void stopBroadcasting(String streamID);

    public abstract void stopSubscribing(String streamID);
}
