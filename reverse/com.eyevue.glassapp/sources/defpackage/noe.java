package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class noe extends nc2 {
    public int c;

    public noe(int i) {
        this.c = i;
    }

    public int getRealMtu() {
        return this.c;
    }

    public noe setRealMtu(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "SettingsMtuResponse{realMtu=" + this.c + '}';
    }
}
