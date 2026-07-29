package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCopyrightedMusicResourceQualityType {
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_NORMAL(0),
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_HQ(1),
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_SQ(2);

    private int value;

    ZegoCopyrightedMusicResourceQualityType(int value) {
        this.value = value;
    }

    public static ZegoCopyrightedMusicResourceQualityType getZegoCopyrightedMusicResourceQualityType(int value) {
        try {
            ZegoCopyrightedMusicResourceQualityType zegoCopyrightedMusicResourceQualityType = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_NORMAL;
            if (zegoCopyrightedMusicResourceQualityType.value == value) {
                return zegoCopyrightedMusicResourceQualityType;
            }
            ZegoCopyrightedMusicResourceQualityType zegoCopyrightedMusicResourceQualityType2 = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_HQ;
            if (zegoCopyrightedMusicResourceQualityType2.value == value) {
                return zegoCopyrightedMusicResourceQualityType2;
            }
            ZegoCopyrightedMusicResourceQualityType zegoCopyrightedMusicResourceQualityType3 = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_QUALITY_SQ;
            if (zegoCopyrightedMusicResourceQualityType3.value == value) {
                return zegoCopyrightedMusicResourceQualityType3;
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
