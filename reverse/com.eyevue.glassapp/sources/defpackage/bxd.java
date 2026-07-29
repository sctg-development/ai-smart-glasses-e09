package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class bxd {
    public final nwd a;
    public final int b;
    public final byte[] c;

    public bxd(nwd nwdVar, int i, byte[] bArr) {
        this.a = nwdVar;
        this.b = i;
        this.c = bArr;
    }

    public nwd getBleDevice() {
        return this.a;
    }

    public int getRssi() {
        return this.b;
    }

    public byte[] getScanRecord() {
        return this.c;
    }

    public String toString() {
        return "RxBleScanResult{bleDevice=" + this.a + ", rssi=" + this.b + ", scanRecord=" + h69.bytesToHex(this.c) + '}';
    }
}
