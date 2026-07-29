package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoPublisherState {
    NO_PUBLISH(0),
    PUBLISH_REQUESTING(1),
    PUBLISHING(2);

    private int value;

    ZegoPublisherState(int value) {
        this.value = value;
    }

    public static ZegoPublisherState getZegoPublisherState(int value) {
        try {
            ZegoPublisherState zegoPublisherState = NO_PUBLISH;
            if (zegoPublisherState.value == value) {
                return zegoPublisherState;
            }
            ZegoPublisherState zegoPublisherState2 = PUBLISH_REQUESTING;
            if (zegoPublisherState2.value == value) {
                return zegoPublisherState2;
            }
            ZegoPublisherState zegoPublisherState3 = PUBLISHING;
            if (zegoPublisherState3.value == value) {
                return zegoPublisherState3;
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
