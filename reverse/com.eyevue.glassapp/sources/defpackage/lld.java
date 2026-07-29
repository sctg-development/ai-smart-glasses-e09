package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class lld extends ar0 {
    public int c;

    public lld(int i) {
        this.c = i;
    }

    public int getOp() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return new byte[mj1.intToByte(this.c)];
    }

    public lld setOp(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "RequestAdvOpParam{op=" + this.c + "} ";
    }
}
