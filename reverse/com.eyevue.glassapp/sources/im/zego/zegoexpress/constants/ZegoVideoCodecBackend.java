package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoCodecBackend {
    ANY(0),
    SOFTWARE(1),
    HARDWARE(2);

    private int value;

    ZegoVideoCodecBackend(int value) {
        this.value = value;
    }

    public static ZegoVideoCodecBackend getZegoVideoCodecBackend(int value) {
        try {
            ZegoVideoCodecBackend zegoVideoCodecBackend = ANY;
            if (zegoVideoCodecBackend.value == value) {
                return zegoVideoCodecBackend;
            }
            ZegoVideoCodecBackend zegoVideoCodecBackend2 = SOFTWARE;
            if (zegoVideoCodecBackend2.value == value) {
                return zegoVideoCodecBackend2;
            }
            ZegoVideoCodecBackend zegoVideoCodecBackend3 = HARDWARE;
            if (zegoVideoCodecBackend3.value == value) {
                return zegoVideoCodecBackend3;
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
