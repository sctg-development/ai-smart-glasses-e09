package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCopyrightedMusicResourceType {
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_SONG(0),
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT(1),
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT_CLIP(2),
    ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT_SEGMENT(3);

    private int value;

    ZegoCopyrightedMusicResourceType(int value) {
        this.value = value;
    }

    public static ZegoCopyrightedMusicResourceType getZegoCopyrightedMusicResourceType(int value) {
        try {
            ZegoCopyrightedMusicResourceType zegoCopyrightedMusicResourceType = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_SONG;
            if (zegoCopyrightedMusicResourceType.value == value) {
                return zegoCopyrightedMusicResourceType;
            }
            ZegoCopyrightedMusicResourceType zegoCopyrightedMusicResourceType2 = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT;
            if (zegoCopyrightedMusicResourceType2.value == value) {
                return zegoCopyrightedMusicResourceType2;
            }
            ZegoCopyrightedMusicResourceType zegoCopyrightedMusicResourceType3 = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT_CLIP;
            if (zegoCopyrightedMusicResourceType3.value == value) {
                return zegoCopyrightedMusicResourceType3;
            }
            ZegoCopyrightedMusicResourceType zegoCopyrightedMusicResourceType4 = ZEGO_COPYRIGHTED_MUSIC_RESOURCE_ACCOMPANIMENT_SEGMENT;
            if (zegoCopyrightedMusicResourceType4.value == value) {
                return zegoCopyrightedMusicResourceType4;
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
