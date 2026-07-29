package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVolumeType {
    LOCAL(0),
    REMOTE(1);

    private int value;

    ZegoVolumeType(int value) {
        this.value = value;
    }

    public static ZegoVolumeType getZegoVolumeType(int value) {
        try {
            ZegoVolumeType zegoVolumeType = LOCAL;
            if (zegoVolumeType.value == value) {
                return zegoVolumeType;
            }
            ZegoVolumeType zegoVolumeType2 = REMOTE;
            if (zegoVolumeType2.value == value) {
                return zegoVolumeType2;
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
