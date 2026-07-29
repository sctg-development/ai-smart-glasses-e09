package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoObjectSegmentationState {
    OFF(0),
    ON(1);

    private int value;

    ZegoObjectSegmentationState(int value) {
        this.value = value;
    }

    public static ZegoObjectSegmentationState getZegoObjectSegmentationState(int value) {
        try {
            ZegoObjectSegmentationState zegoObjectSegmentationState = OFF;
            if (zegoObjectSegmentationState.value == value) {
                return zegoObjectSegmentationState;
            }
            ZegoObjectSegmentationState zegoObjectSegmentationState2 = ON;
            if (zegoObjectSegmentationState2.value == value) {
                return zegoObjectSegmentationState2;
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
