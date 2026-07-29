package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoScenario {
    GENERAL(0),
    COMMUNICATION(1),
    LIVE(2),
    DEFAULT(3),
    STANDARD_VIDEO_CALL(4),
    HIGH_QUALITY_VIDEO_CALL(5),
    STANDARD_CHATROOM(6),
    HIGH_QUALITY_CHATROOM(7),
    BROADCAST(8),
    KARAOKE(9),
    STANDARD_VOICE_CALL(10);

    private int value;

    ZegoScenario(int value) {
        this.value = value;
    }

    public static ZegoScenario getZegoScenario(int value) {
        try {
            ZegoScenario zegoScenario = GENERAL;
            if (zegoScenario.value == value) {
                return zegoScenario;
            }
            ZegoScenario zegoScenario2 = COMMUNICATION;
            if (zegoScenario2.value == value) {
                return zegoScenario2;
            }
            ZegoScenario zegoScenario3 = LIVE;
            if (zegoScenario3.value == value) {
                return zegoScenario3;
            }
            ZegoScenario zegoScenario4 = DEFAULT;
            if (zegoScenario4.value == value) {
                return zegoScenario4;
            }
            ZegoScenario zegoScenario5 = STANDARD_VIDEO_CALL;
            if (zegoScenario5.value == value) {
                return zegoScenario5;
            }
            ZegoScenario zegoScenario6 = HIGH_QUALITY_VIDEO_CALL;
            if (zegoScenario6.value == value) {
                return zegoScenario6;
            }
            ZegoScenario zegoScenario7 = STANDARD_CHATROOM;
            if (zegoScenario7.value == value) {
                return zegoScenario7;
            }
            ZegoScenario zegoScenario8 = HIGH_QUALITY_CHATROOM;
            if (zegoScenario8.value == value) {
                return zegoScenario8;
            }
            ZegoScenario zegoScenario9 = BROADCAST;
            if (zegoScenario9.value == value) {
                return zegoScenario9;
            }
            ZegoScenario zegoScenario10 = KARAOKE;
            if (zegoScenario10.value == value) {
                return zegoScenario10;
            }
            ZegoScenario zegoScenario11 = STANDARD_VOICE_CALL;
            if (zegoScenario11.value == value) {
                return zegoScenario11;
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
