package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoANSMode {
    SOFT(0),
    MEDIUM(1),
    AGGRESSIVE(2),
    AI(3),
    AI_BALANCED(4),
    AI_LOW_LATENCY(5);

    private int value;

    ZegoANSMode(int value) {
        this.value = value;
    }

    public static ZegoANSMode getZegoANSMode(int value) {
        try {
            ZegoANSMode zegoANSMode = SOFT;
            if (zegoANSMode.value == value) {
                return zegoANSMode;
            }
            ZegoANSMode zegoANSMode2 = MEDIUM;
            if (zegoANSMode2.value == value) {
                return zegoANSMode2;
            }
            ZegoANSMode zegoANSMode3 = AGGRESSIVE;
            if (zegoANSMode3.value == value) {
                return zegoANSMode3;
            }
            ZegoANSMode zegoANSMode4 = AI;
            if (zegoANSMode4.value == value) {
                return zegoANSMode4;
            }
            ZegoANSMode zegoANSMode5 = AI_BALANCED;
            if (zegoANSMode5.value == value) {
                return zegoANSMode5;
            }
            ZegoANSMode zegoANSMode6 = AI_LOW_LATENCY;
            if (zegoANSMode6.value == value) {
                return zegoANSMode6;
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
