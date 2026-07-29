package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCopyrightedMusicVendorID {
    ZEGO_COPYRIGHTED_MUSIC_VENDOR_DEFAULT(0),
    ZEGO_COPYRIGHTED_MUSIC_VENDOR1(1),
    ZEGO_COPYRIGHTED_MUSIC_VENDOR2(2),
    ZEGO_COPYRIGHTED_MUSIC_VENDOR3(4);

    private int value;

    ZegoCopyrightedMusicVendorID(int value) {
        this.value = value;
    }

    public static ZegoCopyrightedMusicVendorID getZegoCopyrightedMusicVendorID(int value) {
        try {
            ZegoCopyrightedMusicVendorID zegoCopyrightedMusicVendorID = ZEGO_COPYRIGHTED_MUSIC_VENDOR_DEFAULT;
            if (zegoCopyrightedMusicVendorID.value == value) {
                return zegoCopyrightedMusicVendorID;
            }
            ZegoCopyrightedMusicVendorID zegoCopyrightedMusicVendorID2 = ZEGO_COPYRIGHTED_MUSIC_VENDOR1;
            if (zegoCopyrightedMusicVendorID2.value == value) {
                return zegoCopyrightedMusicVendorID2;
            }
            ZegoCopyrightedMusicVendorID zegoCopyrightedMusicVendorID3 = ZEGO_COPYRIGHTED_MUSIC_VENDOR2;
            if (zegoCopyrightedMusicVendorID3.value == value) {
                return zegoCopyrightedMusicVendorID3;
            }
            ZegoCopyrightedMusicVendorID zegoCopyrightedMusicVendorID4 = ZEGO_COPYRIGHTED_MUSIC_VENDOR3;
            if (zegoCopyrightedMusicVendorID4.value == value) {
                return zegoCopyrightedMusicVendorID4;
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
