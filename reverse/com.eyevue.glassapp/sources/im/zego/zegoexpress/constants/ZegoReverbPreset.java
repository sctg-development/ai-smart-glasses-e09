package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoReverbPreset {
    NONE(0),
    SOFT_ROOM(1),
    LARGE_ROOM(2),
    CONCERT_HALL(3),
    VALLEY(4),
    RECORDING_STUDIO(5),
    BASEMENT(6),
    KTV(7),
    POPULAR(8),
    ROCK(9),
    VOCAL_CONCERT(10),
    GRAMO_PHONE(11),
    ENHANCED_KTV(12),
    ENHANCED_ROCK(13),
    ENHANCED_MISTY(14);

    private int value;

    ZegoReverbPreset(int value) {
        this.value = value;
    }

    public static ZegoReverbPreset getZegoReverbPreset(int value) {
        try {
            ZegoReverbPreset zegoReverbPreset = NONE;
            if (zegoReverbPreset.value == value) {
                return zegoReverbPreset;
            }
            ZegoReverbPreset zegoReverbPreset2 = SOFT_ROOM;
            if (zegoReverbPreset2.value == value) {
                return zegoReverbPreset2;
            }
            ZegoReverbPreset zegoReverbPreset3 = LARGE_ROOM;
            if (zegoReverbPreset3.value == value) {
                return zegoReverbPreset3;
            }
            ZegoReverbPreset zegoReverbPreset4 = CONCERT_HALL;
            if (zegoReverbPreset4.value == value) {
                return zegoReverbPreset4;
            }
            ZegoReverbPreset zegoReverbPreset5 = VALLEY;
            if (zegoReverbPreset5.value == value) {
                return zegoReverbPreset5;
            }
            ZegoReverbPreset zegoReverbPreset6 = RECORDING_STUDIO;
            if (zegoReverbPreset6.value == value) {
                return zegoReverbPreset6;
            }
            ZegoReverbPreset zegoReverbPreset7 = BASEMENT;
            if (zegoReverbPreset7.value == value) {
                return zegoReverbPreset7;
            }
            ZegoReverbPreset zegoReverbPreset8 = KTV;
            if (zegoReverbPreset8.value == value) {
                return zegoReverbPreset8;
            }
            ZegoReverbPreset zegoReverbPreset9 = POPULAR;
            if (zegoReverbPreset9.value == value) {
                return zegoReverbPreset9;
            }
            ZegoReverbPreset zegoReverbPreset10 = ROCK;
            if (zegoReverbPreset10.value == value) {
                return zegoReverbPreset10;
            }
            ZegoReverbPreset zegoReverbPreset11 = VOCAL_CONCERT;
            if (zegoReverbPreset11.value == value) {
                return zegoReverbPreset11;
            }
            ZegoReverbPreset zegoReverbPreset12 = GRAMO_PHONE;
            if (zegoReverbPreset12.value == value) {
                return zegoReverbPreset12;
            }
            ZegoReverbPreset zegoReverbPreset13 = ENHANCED_KTV;
            if (zegoReverbPreset13.value == value) {
                return zegoReverbPreset13;
            }
            ZegoReverbPreset zegoReverbPreset14 = ENHANCED_ROCK;
            if (zegoReverbPreset14.value == value) {
                return zegoReverbPreset14;
            }
            ZegoReverbPreset zegoReverbPreset15 = ENHANCED_MISTY;
            if (zegoReverbPreset15.value == value) {
                return zegoReverbPreset15;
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
