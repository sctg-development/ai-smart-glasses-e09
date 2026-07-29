package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioDeviceType {
    INPUT(0),
    OUTPUT(1);

    private int value;

    ZegoAudioDeviceType(int value) {
        this.value = value;
    }

    public static ZegoAudioDeviceType getZegoAudioDeviceType(int value) {
        try {
            ZegoAudioDeviceType zegoAudioDeviceType = INPUT;
            if (zegoAudioDeviceType.value == value) {
                return zegoAudioDeviceType;
            }
            ZegoAudioDeviceType zegoAudioDeviceType2 = OUTPUT;
            if (zegoAudioDeviceType2.value == value) {
                return zegoAudioDeviceType2;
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
