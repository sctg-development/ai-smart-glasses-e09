package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaPlayerFirstFrameEvent {
    VIDEO_RENDERED(0),
    AUDIO_RENDERED(1);

    private int value;

    ZegoMediaPlayerFirstFrameEvent(int value) {
        this.value = value;
    }

    public static ZegoMediaPlayerFirstFrameEvent getZegoMediaPlayerFirstFrameEvent(int value) {
        try {
            ZegoMediaPlayerFirstFrameEvent zegoMediaPlayerFirstFrameEvent = VIDEO_RENDERED;
            if (zegoMediaPlayerFirstFrameEvent.value == value) {
                return zegoMediaPlayerFirstFrameEvent;
            }
            ZegoMediaPlayerFirstFrameEvent zegoMediaPlayerFirstFrameEvent2 = AUDIO_RENDERED;
            if (zegoMediaPlayerFirstFrameEvent2.value == value) {
                return zegoMediaPlayerFirstFrameEvent2;
            }
            return null;
        } catch (Exception unused) {
            throw new RuntimeException("The enumeration cannot be found");
        }
    }

    public int value() {
        return this.value;
    }
}
