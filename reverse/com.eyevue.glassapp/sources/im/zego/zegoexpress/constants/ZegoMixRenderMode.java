package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMixRenderMode {
    FILL(0),
    FIT(1);

    private int value;

    ZegoMixRenderMode(int value) {
        this.value = value;
    }

    public static ZegoMixRenderMode getZegoMixRenderMode(int value) {
        try {
            ZegoMixRenderMode zegoMixRenderMode = FILL;
            if (zegoMixRenderMode.value == value) {
                return zegoMixRenderMode;
            }
            ZegoMixRenderMode zegoMixRenderMode2 = FIT;
            if (zegoMixRenderMode2.value == value) {
                return zegoMixRenderMode2;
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
