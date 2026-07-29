package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCopyrightedMusicType {
    ZEGO_COPYRIGHTED_MUSIC_SONG(0),
    ZEGO_COPYRIGHTED_MUSIC_SONG_HQ(1),
    ZEGO_COPYRIGHTED_MUSIC_SONG_SQ(2),
    ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT(3),
    ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT_CLIP(4),
    ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT_SEGMENT(5);

    private int value;

    ZegoCopyrightedMusicType(int value) {
        this.value = value;
    }

    public static ZegoCopyrightedMusicType getZegoCopyrightedMusicType(int value) {
        try {
            ZegoCopyrightedMusicType zegoCopyrightedMusicType = ZEGO_COPYRIGHTED_MUSIC_SONG;
            if (zegoCopyrightedMusicType.value == value) {
                return zegoCopyrightedMusicType;
            }
            ZegoCopyrightedMusicType zegoCopyrightedMusicType2 = ZEGO_COPYRIGHTED_MUSIC_SONG_HQ;
            if (zegoCopyrightedMusicType2.value == value) {
                return zegoCopyrightedMusicType2;
            }
            ZegoCopyrightedMusicType zegoCopyrightedMusicType3 = ZEGO_COPYRIGHTED_MUSIC_SONG_SQ;
            if (zegoCopyrightedMusicType3.value == value) {
                return zegoCopyrightedMusicType3;
            }
            ZegoCopyrightedMusicType zegoCopyrightedMusicType4 = ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT;
            if (zegoCopyrightedMusicType4.value == value) {
                return zegoCopyrightedMusicType4;
            }
            ZegoCopyrightedMusicType zegoCopyrightedMusicType5 = ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT_CLIP;
            if (zegoCopyrightedMusicType5.value == value) {
                return zegoCopyrightedMusicType5;
            }
            ZegoCopyrightedMusicType zegoCopyrightedMusicType6 = ZEGO_COPYRIGHTED_MUSIC_ACCOMPANIMENT_SEGMENT;
            if (zegoCopyrightedMusicType6.value == value) {
                return zegoCopyrightedMusicType6;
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
