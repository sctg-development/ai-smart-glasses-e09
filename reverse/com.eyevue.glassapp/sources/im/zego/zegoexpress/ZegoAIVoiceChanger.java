package im.zego.zegoexpress;

import im.zego.zegoexpress.callback.IZegoAIVoiceChangerEventHandler;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ZegoAIVoiceChanger {
    public abstract int getIndex();

    public abstract void getSpeakerList();

    public abstract void initEngine();

    public abstract void setEventHandler(IZegoAIVoiceChangerEventHandler handler);

    public abstract void setSpeaker(int speakerID);

    public abstract void update();
}
