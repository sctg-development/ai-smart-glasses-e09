package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class xxf extends nc2 {
    public int c;

    public xxf() {
        this(0);
    }

    public int getMask() {
        return this.c;
    }

    public void setMask(int i) {
        this.c = i;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "TargetFeatureMapResponse{mask=" + this.c + '}';
    }

    public xxf(int i) {
        setMask(i);
    }
}
