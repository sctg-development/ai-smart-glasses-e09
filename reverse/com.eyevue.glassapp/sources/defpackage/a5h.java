package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class a5h extends nc2 {
    public int c;
    public int d;

    public int getUpdateFileFlagLen() {
        return this.d;
    }

    public int getUpdateFileFlagOffset() {
        return this.c;
    }

    public a5h setUpdateFileFlagLen(int i) {
        this.d = i;
        return this;
    }

    public a5h setUpdateFileFlagOffset(int i) {
        this.c = i;
        return this;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "UpdateFileOffsetResponse{updateFileFlagOffset=" + this.c + ", updateFileFlagLen=" + this.d + '}';
    }
}
