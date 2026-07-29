package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoScreenCaptureExceptionType {
    UNKNOWN(0),
    VIDEO_NOT_SUPPORTED(1),
    AUDIO_NOT_SUPPORTED(2),
    AUDIO_CREATE_FAILED(3),
    MEDIA_PROJECTION_PERMISSION_DENIED(4),
    NOT_START_CAPTURE(5),
    ALREADY_STARTED(6),
    FOREGROUND_SERVICE_FAILED(7),
    SOURCE_NOT_SPECIFIED(8),
    SYSTEM_ERROR(9);

    private int value;

    ZegoScreenCaptureExceptionType(int value) {
        this.value = value;
    }

    public static ZegoScreenCaptureExceptionType getZegoScreenCaptureExceptionType(int value) {
        try {
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType = UNKNOWN;
            if (zegoScreenCaptureExceptionType.value == value) {
                return zegoScreenCaptureExceptionType;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType2 = VIDEO_NOT_SUPPORTED;
            if (zegoScreenCaptureExceptionType2.value == value) {
                return zegoScreenCaptureExceptionType2;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType3 = AUDIO_NOT_SUPPORTED;
            if (zegoScreenCaptureExceptionType3.value == value) {
                return zegoScreenCaptureExceptionType3;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType4 = AUDIO_CREATE_FAILED;
            if (zegoScreenCaptureExceptionType4.value == value) {
                return zegoScreenCaptureExceptionType4;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType5 = MEDIA_PROJECTION_PERMISSION_DENIED;
            if (zegoScreenCaptureExceptionType5.value == value) {
                return zegoScreenCaptureExceptionType5;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType6 = NOT_START_CAPTURE;
            if (zegoScreenCaptureExceptionType6.value == value) {
                return zegoScreenCaptureExceptionType6;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType7 = ALREADY_STARTED;
            if (zegoScreenCaptureExceptionType7.value == value) {
                return zegoScreenCaptureExceptionType7;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType8 = FOREGROUND_SERVICE_FAILED;
            if (zegoScreenCaptureExceptionType8.value == value) {
                return zegoScreenCaptureExceptionType8;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType9 = SOURCE_NOT_SPECIFIED;
            if (zegoScreenCaptureExceptionType9.value == value) {
                return zegoScreenCaptureExceptionType9;
            }
            ZegoScreenCaptureExceptionType zegoScreenCaptureExceptionType10 = SYSTEM_ERROR;
            if (zegoScreenCaptureExceptionType10.value == value) {
                return zegoScreenCaptureExceptionType10;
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
