package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoPublishChannel {
    MAIN(0),
    AUX(1),
    THIRD(2),
    FOURTH(3);

    private int value;

    ZegoPublishChannel(int value) {
        this.value = value;
    }

    public static ZegoPublishChannel getZegoPublishChannel(int value) {
        try {
            ZegoPublishChannel zegoPublishChannel = MAIN;
            if (zegoPublishChannel.value == value) {
                return zegoPublishChannel;
            }
            ZegoPublishChannel zegoPublishChannel2 = AUX;
            if (zegoPublishChannel2.value == value) {
                return zegoPublishChannel2;
            }
            ZegoPublishChannel zegoPublishChannel3 = THIRD;
            if (zegoPublishChannel3.value == value) {
                return zegoPublishChannel3;
            }
            ZegoPublishChannel zegoPublishChannel4 = FOURTH;
            if (zegoPublishChannel4.value == value) {
                return zegoPublishChannel4;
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
