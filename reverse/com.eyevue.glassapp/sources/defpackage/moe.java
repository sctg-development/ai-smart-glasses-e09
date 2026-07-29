package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class moe extends ar0 {
    public int c;

    public moe(int i) {
        this.c = i;
    }

    public int getMtu() {
        return this.c;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return mj1.int2byte2(this.c);
    }

    public void setMtu(int i) {
        this.c = i;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "SettingsMtuParam{mtu=" + this.c + '}';
    }
}
