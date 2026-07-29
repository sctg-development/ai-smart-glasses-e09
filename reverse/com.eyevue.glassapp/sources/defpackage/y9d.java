package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class y9d extends ar0 {
    public int c;

    public y9d(int i) {
        this.c = i;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return new byte[]{(byte) this.c};
    }

    @Override // defpackage.ar0
    public String toString() {
        return "RebootDeviceParam{param=" + this.c + '}';
    }
}
