package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class j31 {
    public static final j31 b = new j31("CONNECTION_STATE");
    public static final j31 c = new j31("SERVICE_DISCOVERY");
    public static final j31 d = new j31("CHARACTERISTIC_READ");
    public static final j31 e = new j31("CHARACTERISTIC_WRITE");
    public static final j31 f = new j31("CHARACTERISTIC_LONG_WRITE");
    public static final j31 g = new j31("CHARACTERISTIC_CHANGED");
    public static final j31 h = new j31("DESCRIPTOR_READ");
    public static final j31 i = new j31("DESCRIPTOR_WRITE");
    public static final j31 j = new j31("RELIABLE_WRITE_COMPLETED");
    public static final j31 k = new j31("READ_RSSI");
    public static final j31 l = new j31("ON_MTU_CHANGED");
    public static final j31 m = new j31("CONNECTION_PRIORITY_CHANGE");
    public final String a;

    private j31(String str) {
        this.a = str;
    }

    public String toString() {
        return "BleGattOperation{description='" + this.a + "'}";
    }
}
