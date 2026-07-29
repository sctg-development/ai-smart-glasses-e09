package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaPlayerNetworkEvent {
    BUFFER_BEGIN(0),
    BUFFER_ENDED(1);

    private int value;

    ZegoMediaPlayerNetworkEvent(int value) {
        this.value = value;
    }

    public static ZegoMediaPlayerNetworkEvent getZegoMediaPlayerNetworkEvent(int value) {
        try {
            ZegoMediaPlayerNetworkEvent zegoMediaPlayerNetworkEvent = BUFFER_BEGIN;
            if (zegoMediaPlayerNetworkEvent.value == value) {
                return zegoMediaPlayerNetworkEvent;
            }
            ZegoMediaPlayerNetworkEvent zegoMediaPlayerNetworkEvent2 = BUFFER_ENDED;
            if (zegoMediaPlayerNetworkEvent2.value == value) {
                return zegoMediaPlayerNetworkEvent2;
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
