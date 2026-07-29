package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioDataCallbackBitMask {
    CAPTURED(1),
    PLAYBACK(2),
    MIXED(4),
    PLAYER(8);

    private int value;

    ZegoAudioDataCallbackBitMask(int value) {
        this.value = value;
    }

    public static ZegoAudioDataCallbackBitMask getZegoAudioDataCallbackBitMask(int value) {
        try {
            ZegoAudioDataCallbackBitMask zegoAudioDataCallbackBitMask = CAPTURED;
            if (zegoAudioDataCallbackBitMask.value == value) {
                return zegoAudioDataCallbackBitMask;
            }
            ZegoAudioDataCallbackBitMask zegoAudioDataCallbackBitMask2 = PLAYBACK;
            if (zegoAudioDataCallbackBitMask2.value == value) {
                return zegoAudioDataCallbackBitMask2;
            }
            ZegoAudioDataCallbackBitMask zegoAudioDataCallbackBitMask3 = MIXED;
            if (zegoAudioDataCallbackBitMask3.value == value) {
                return zegoAudioDataCallbackBitMask3;
            }
            ZegoAudioDataCallbackBitMask zegoAudioDataCallbackBitMask4 = PLAYER;
            if (zegoAudioDataCallbackBitMask4.value == value) {
                return zegoAudioDataCallbackBitMask4;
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
