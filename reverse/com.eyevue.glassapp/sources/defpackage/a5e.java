package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class a5e {
    public final nwd a;
    public final int b;
    public final long c;
    public final k4e d;
    public final u4e e;
    public final o28 f;

    public a5e(nwd nwdVar, int i, long j, k4e k4eVar, u4e u4eVar, o28 o28Var) {
        this.a = nwdVar;
        this.b = i;
        this.c = j;
        this.d = k4eVar;
        this.e = u4eVar;
        this.f = o28Var;
    }

    public nwd getBleDevice() {
        return this.a;
    }

    public k4e getCallbackType() {
        return this.d;
    }

    public int getRssi() {
        return this.b;
    }

    public u4e getScanRecord() {
        return this.e;
    }

    public long getTimestampNanos() {
        return this.c;
    }

    public o28 isConnectable() {
        return this.f;
    }

    @kya
    public String toString() {
        return "ScanResult{bleDevice=" + this.a + ", rssi=" + this.b + ", timestampNanos=" + this.c + ", callbackType=" + this.d + ", scanRecord=" + h69.bytesToHex(this.e.getBytes()) + ", isConnectable=" + this.f + '}';
    }
}
