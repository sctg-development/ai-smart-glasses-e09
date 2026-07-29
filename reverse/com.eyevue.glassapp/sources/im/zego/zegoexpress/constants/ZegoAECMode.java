package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAECMode {
    AGGRESSIVE(0),
    MEDIUM(1),
    SOFT(2),
    AI(3);

    private int value;

    ZegoAECMode(int value) {
        this.value = value;
    }

    public static ZegoAECMode getZegoAECMode(int value) {
        try {
            ZegoAECMode zegoAECMode = AGGRESSIVE;
            if (zegoAECMode.value == value) {
                return zegoAECMode;
            }
            ZegoAECMode zegoAECMode2 = MEDIUM;
            if (zegoAECMode2.value == value) {
                return zegoAECMode2;
            }
            ZegoAECMode zegoAECMode3 = SOFT;
            if (zegoAECMode3.value == value) {
                return zegoAECMode3;
            }
            ZegoAECMode zegoAECMode4 = AI;
            if (zegoAECMode4.value == value) {
                return zegoAECMode4;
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
