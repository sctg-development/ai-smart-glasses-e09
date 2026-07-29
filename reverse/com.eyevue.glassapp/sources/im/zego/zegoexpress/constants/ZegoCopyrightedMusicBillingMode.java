package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCopyrightedMusicBillingMode {
    COUNT(0),
    USER(1),
    ROOM(2),
    MASTER(3);

    private int value;

    ZegoCopyrightedMusicBillingMode(int value) {
        this.value = value;
    }

    public static ZegoCopyrightedMusicBillingMode getZegoCopyrightedMusicBillingMode(int value) {
        try {
            ZegoCopyrightedMusicBillingMode zegoCopyrightedMusicBillingMode = COUNT;
            if (zegoCopyrightedMusicBillingMode.value == value) {
                return zegoCopyrightedMusicBillingMode;
            }
            ZegoCopyrightedMusicBillingMode zegoCopyrightedMusicBillingMode2 = USER;
            if (zegoCopyrightedMusicBillingMode2.value == value) {
                return zegoCopyrightedMusicBillingMode2;
            }
            ZegoCopyrightedMusicBillingMode zegoCopyrightedMusicBillingMode3 = ROOM;
            if (zegoCopyrightedMusicBillingMode3.value == value) {
                return zegoCopyrightedMusicBillingMode3;
            }
            ZegoCopyrightedMusicBillingMode zegoCopyrightedMusicBillingMode4 = MASTER;
            if (zegoCopyrightedMusicBillingMode4.value == value) {
                return zegoCopyrightedMusicBillingMode4;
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
