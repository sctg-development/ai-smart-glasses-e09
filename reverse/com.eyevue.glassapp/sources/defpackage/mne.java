package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class mne extends nc2 {
    public int c;

    public mne(int i) {
        this.c = i;
    }

    public int getResult() {
        return this.c;
    }

    public mne setResult(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "SetDeviceNotifyAdvInfoResponse{result=" + this.c + '}';
    }
}
