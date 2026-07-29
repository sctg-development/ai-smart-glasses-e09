package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoObjectSegmentationType {
    ANY_BACKGROUND(0),
    GREEN_SCREEN_BACKGROUND(1);

    private int value;

    ZegoObjectSegmentationType(int value) {
        this.value = value;
    }

    public static ZegoObjectSegmentationType getZegoObjectSegmentationType(int value) {
        try {
            ZegoObjectSegmentationType zegoObjectSegmentationType = ANY_BACKGROUND;
            if (zegoObjectSegmentationType.value == value) {
                return zegoObjectSegmentationType;
            }
            ZegoObjectSegmentationType zegoObjectSegmentationType2 = GREEN_SCREEN_BACKGROUND;
            if (zegoObjectSegmentationType2.value == value) {
                return zegoObjectSegmentationType2;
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
