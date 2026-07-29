package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class z0b extends ar0 {
    public int c;
    public int d = 0;

    public z0b(int i) {
        this.c = i;
    }

    public int getContentSize() {
        return this.c;
    }

    public int getCurrentProgress() {
        return this.d;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        if (this.d <= 0) {
            return mj1.intToBigBytes(this.c);
        }
        byte[] bArr = new byte[8];
        byte[] bArrIntToBigBytes = mj1.intToBigBytes(this.c);
        byte[] bArrIntToBigBytes2 = mj1.intToBigBytes(this.d);
        System.arraycopy(bArrIntToBigBytes, 0, bArr, 0, bArrIntToBigBytes.length);
        System.arraycopy(bArrIntToBigBytes2, 0, bArr, bArrIntToBigBytes.length, bArrIntToBigBytes2.length);
        return bArr;
    }

    public z0b setContentSize(int i) {
        this.c = i;
        return this;
    }

    public z0b setCurrentProgress(int i) {
        this.d = i;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "NotifyUpdateContentSizeParam{contentSize=" + this.c + ", currentProgress=" + this.d + "} ";
    }
}
