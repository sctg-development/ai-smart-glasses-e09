package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCapturePipelineScaleMode {
    PRE(0),
    POST(1);

    private int value;

    ZegoCapturePipelineScaleMode(int value) {
        this.value = value;
    }

    public static ZegoCapturePipelineScaleMode getZegoCapturePipelineScaleMode(int value) {
        try {
            ZegoCapturePipelineScaleMode zegoCapturePipelineScaleMode = PRE;
            if (zegoCapturePipelineScaleMode.value == value) {
                return zegoCapturePipelineScaleMode;
            }
            ZegoCapturePipelineScaleMode zegoCapturePipelineScaleMode2 = POST;
            if (zegoCapturePipelineScaleMode2.value == value) {
                return zegoCapturePipelineScaleMode2;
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
