package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class lne extends ar0 {
    public int c;

    public lne(int i) {
        this.c = i;
    }

    public int getOp() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return new byte[]{(byte) this.c};
    }

    public lne setOp(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "SetDeviceNotifyAdvInfoParam{op=" + this.c + "} ";
    }
}
