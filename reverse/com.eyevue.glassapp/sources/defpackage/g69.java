package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class g69 {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final c59.b f;

    public g69(int i, int i2, int i3, boolean z, boolean z2, c59.b bVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
        this.f = bVar;
    }

    public g69 merge(c59 c59Var) {
        return new g69(c59Var.getLogLevel() != null ? c59Var.getLogLevel().intValue() : this.a, c59Var.getMacAddressLogSetting() != null ? c59Var.getMacAddressLogSetting().intValue() : this.b, c59Var.getUuidLogSetting() != null ? c59Var.getUuidLogSetting().intValue() : this.c, c59Var.getShouldLogAttributeValues() != null ? c59Var.getShouldLogAttributeValues().booleanValue() : this.d, c59Var.getShouldLogScannedPeripherals() != null ? c59Var.getShouldLogScannedPeripherals().booleanValue() : this.e, c59Var.getLogger() != null ? c59Var.getLogger() : this.f);
    }

    public String toString() {
        return "LoggerSetup{logLevel=" + this.a + ", macAddressLogSetting=" + this.b + ", uuidLogSetting=" + this.c + ", shouldLogAttributeValues=" + this.d + ", shouldLogScannedPeripherals=" + this.e + ", logger=" + this.f + '}';
    }
}
