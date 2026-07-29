package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class dv4 extends nc2 {
    public int c;

    public dv4(int i) {
        this.c = i;
    }

    public int getCanUpdateFlag() {
        return this.c;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "EnterUpdateModeResponse{canUpdateFlag=" + this.c + '}';
    }
}
