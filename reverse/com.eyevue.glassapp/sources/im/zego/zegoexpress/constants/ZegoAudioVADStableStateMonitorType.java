package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioVADStableStateMonitorType {
    CAPTURED(0),
    CUSTOM_PROCESSED(1);

    private int value;

    ZegoAudioVADStableStateMonitorType(int value) {
        this.value = value;
    }

    public static ZegoAudioVADStableStateMonitorType getZegoAudioVADStableStateMonitorType(int value) {
        try {
            ZegoAudioVADStableStateMonitorType zegoAudioVADStableStateMonitorType = CAPTURED;
            if (zegoAudioVADStableStateMonitorType.value == value) {
                return zegoAudioVADStableStateMonitorType;
            }
            ZegoAudioVADStableStateMonitorType zegoAudioVADStableStateMonitorType2 = CUSTOM_PROCESSED;
            if (zegoAudioVADStableStateMonitorType2.value == value) {
                return zegoAudioVADStableStateMonitorType2;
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
