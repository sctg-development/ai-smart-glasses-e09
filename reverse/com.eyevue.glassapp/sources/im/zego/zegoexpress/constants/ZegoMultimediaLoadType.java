package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMultimediaLoadType {
    FILE_PATH(0),
    MEMORY(1),
    RESOURCE_ID(2);

    private int value;

    ZegoMultimediaLoadType(int value) {
        this.value = value;
    }

    public static ZegoMultimediaLoadType getZegoMultimediaLoadType(int value) {
        try {
            ZegoMultimediaLoadType zegoMultimediaLoadType = FILE_PATH;
            if (zegoMultimediaLoadType.value == value) {
                return zegoMultimediaLoadType;
            }
            ZegoMultimediaLoadType zegoMultimediaLoadType2 = MEMORY;
            if (zegoMultimediaLoadType2.value == value) {
                return zegoMultimediaLoadType2;
            }
            ZegoMultimediaLoadType zegoMultimediaLoadType3 = RESOURCE_ID;
            if (zegoMultimediaLoadType3.value == value) {
                return zegoMultimediaLoadType3;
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
