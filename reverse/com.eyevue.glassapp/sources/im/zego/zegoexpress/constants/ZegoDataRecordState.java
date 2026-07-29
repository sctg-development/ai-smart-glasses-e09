package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoDataRecordState {
    NO_RECORD(0),
    RECORDING(1),
    SUCCESS(2);

    private int value;

    ZegoDataRecordState(int value) {
        this.value = value;
    }

    public static ZegoDataRecordState getZegoDataRecordState(int value) {
        try {
            ZegoDataRecordState zegoDataRecordState = NO_RECORD;
            if (zegoDataRecordState.value == value) {
                return zegoDataRecordState;
            }
            ZegoDataRecordState zegoDataRecordState2 = RECORDING;
            if (zegoDataRecordState2.value == value) {
                return zegoDataRecordState2;
            }
            ZegoDataRecordState zegoDataRecordState3 = SUCCESS;
            if (zegoDataRecordState3.value == value) {
                return zegoDataRecordState3;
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
