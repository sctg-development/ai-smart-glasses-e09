package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCDNProtocol {
    TCP(1),
    QUIC(2);

    private int value;

    ZegoCDNProtocol(int value) {
        this.value = value;
    }

    public static ZegoCDNProtocol getZegoCDNProtocol(int value) {
        try {
            ZegoCDNProtocol zegoCDNProtocol = TCP;
            if (zegoCDNProtocol.value == value) {
                return zegoCDNProtocol;
            }
            ZegoCDNProtocol zegoCDNProtocol2 = QUIC;
            if (zegoCDNProtocol2.value == value) {
                return zegoCDNProtocol2;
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
