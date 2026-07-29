package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoElectronicEffectsMode {
    MAJOR(0),
    MINOR(1),
    HARMONIC_MINOR(2);

    private int value;

    ZegoElectronicEffectsMode(int value) {
        this.value = value;
    }

    public static ZegoElectronicEffectsMode getZegoElectronicEffectsMode(int value) {
        try {
            ZegoElectronicEffectsMode zegoElectronicEffectsMode = MAJOR;
            if (zegoElectronicEffectsMode.value == value) {
                return zegoElectronicEffectsMode;
            }
            ZegoElectronicEffectsMode zegoElectronicEffectsMode2 = MINOR;
            if (zegoElectronicEffectsMode2.value == value) {
                return zegoElectronicEffectsMode2;
            }
            ZegoElectronicEffectsMode zegoElectronicEffectsMode3 = HARMONIC_MINOR;
            if (zegoElectronicEffectsMode3.value == value) {
                return zegoElectronicEffectsMode3;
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
