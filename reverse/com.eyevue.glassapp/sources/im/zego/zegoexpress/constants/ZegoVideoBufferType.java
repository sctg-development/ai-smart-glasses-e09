package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoBufferType {
    UNKNOWN(0),
    RAW_DATA(1),
    ENCODED_DATA(2),
    GL_TEXTURE_2D(3),
    SURFACE_TEXTURE(5),
    GL_TEXTURE_EXTERNAL_OES(6),
    GL_TEXTURE_2D_AND_RAW_DATA(7);

    private int value;

    ZegoVideoBufferType(int value) {
        this.value = value;
    }

    public static ZegoVideoBufferType getZegoVideoBufferType(int value) {
        try {
            ZegoVideoBufferType zegoVideoBufferType = UNKNOWN;
            if (zegoVideoBufferType.value == value) {
                return zegoVideoBufferType;
            }
            ZegoVideoBufferType zegoVideoBufferType2 = RAW_DATA;
            if (zegoVideoBufferType2.value == value) {
                return zegoVideoBufferType2;
            }
            ZegoVideoBufferType zegoVideoBufferType3 = ENCODED_DATA;
            if (zegoVideoBufferType3.value == value) {
                return zegoVideoBufferType3;
            }
            ZegoVideoBufferType zegoVideoBufferType4 = GL_TEXTURE_2D;
            if (zegoVideoBufferType4.value == value) {
                return zegoVideoBufferType4;
            }
            ZegoVideoBufferType zegoVideoBufferType5 = SURFACE_TEXTURE;
            if (zegoVideoBufferType5.value == value) {
                return zegoVideoBufferType5;
            }
            ZegoVideoBufferType zegoVideoBufferType6 = GL_TEXTURE_EXTERNAL_OES;
            if (zegoVideoBufferType6.value == value) {
                return zegoVideoBufferType6;
            }
            ZegoVideoBufferType zegoVideoBufferType7 = GL_TEXTURE_2D_AND_RAW_DATA;
            if (zegoVideoBufferType7.value == value) {
                return zegoVideoBufferType7;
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
