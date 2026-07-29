package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioCaptureStereoMode {
    NONE(0),
    ALWAYS(1),
    ADAPTIVE(2);

    private int value;

    ZegoAudioCaptureStereoMode(int value) {
        this.value = value;
    }

    public static ZegoAudioCaptureStereoMode getZegoAudioCaptureStereoMode(int value) {
        try {
            ZegoAudioCaptureStereoMode zegoAudioCaptureStereoMode = NONE;
            if (zegoAudioCaptureStereoMode.value == value) {
                return zegoAudioCaptureStereoMode;
            }
            ZegoAudioCaptureStereoMode zegoAudioCaptureStereoMode2 = ALWAYS;
            if (zegoAudioCaptureStereoMode2.value == value) {
                return zegoAudioCaptureStereoMode2;
            }
            ZegoAudioCaptureStereoMode zegoAudioCaptureStereoMode3 = ADAPTIVE;
            if (zegoAudioCaptureStereoMode3.value == value) {
                return zegoAudioCaptureStereoMode3;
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
