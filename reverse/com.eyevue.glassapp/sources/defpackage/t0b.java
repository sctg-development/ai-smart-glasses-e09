package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class t0b extends ar0 {
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public String i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;

    public int getAction() {
        return this.k;
    }

    public int getChargingBinQuantity() {
        return this.p;
    }

    public int getDeviceType() {
        return this.f;
    }

    public String getEdrAddr() {
        return this.i;
    }

    public int getLeftDeviceQuantity() {
        return this.l;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        byte[] bArr = new byte[18];
        byte[] bArrInt2byte2 = mj1.int2byte2(this.d);
        System.arraycopy(bArrInt2byte2, 0, bArr, 0, bArrInt2byte2.length);
        int length = bArrInt2byte2.length;
        byte[] bArrInt2byte3 = mj1.int2byte2(this.e);
        System.arraycopy(bArrInt2byte3, 0, bArr, length, bArrInt2byte3.length);
        int length2 = length + bArrInt2byte3.length;
        byte[] bArrInt2byte4 = mj1.int2byte2(this.c);
        System.arraycopy(bArrInt2byte4, 0, bArr, length2, bArrInt2byte4.length);
        int length3 = length2 + bArrInt2byte4.length;
        bArr[length3] = (byte) ((this.f << 4) | (this.g & 15));
        int i = length3 + 1;
        byte[] bArrAddressCovertToByteArray = c81.addressCovertToByteArray(this.i);
        if (bArrAddressCovertToByteArray != null && bArrAddressCovertToByteArray.length == 6) {
            System.arraycopy(bArrAddressCovertToByteArray, 0, bArr, i, bArrAddressCovertToByteArray.length);
            i = length3 + 7;
        }
        bArr[i] = mj1.intToByte(this.k);
        bArr[i + 1] = this.m ? (byte) -128 : (byte) 0;
        bArr[i + 2] = this.o ? (byte) -128 : (byte) 0;
        bArr[i + 3] = this.q ? (byte) -128 : (byte) 0;
        bArr[i + 4] = mj1.intToByte(this.j);
        return bArr;
    }

    public int getPid() {
        return this.c;
    }

    public int getRightDeviceQuantity() {
        return this.n;
    }

    public int getSeq() {
        return this.j;
    }

    public int getUid() {
        return this.e;
    }

    public int getVersion() {
        return this.g;
    }

    public int getVid() {
        return this.d;
    }

    public boolean isDeviceCharging() {
        return this.q;
    }

    public boolean isLeftCharging() {
        return this.m;
    }

    public boolean isRightCharging() {
        return this.o;
    }

    public boolean isShowDialog() {
        return this.h;
    }

    public t0b setAction(int i) {
        this.k = i;
        return this;
    }

    public t0b setChargingBinQuantity(int i) {
        this.p = i;
        return this;
    }

    public t0b setDeviceCharging(boolean z) {
        this.q = z;
        return this;
    }

    public t0b setDeviceType(int i) {
        this.f = i;
        return this;
    }

    public t0b setEdrAddr(String str) {
        this.i = str;
        return this;
    }

    public t0b setLeftCharging(boolean z) {
        this.m = z;
        return this;
    }

    public t0b setLeftDeviceQuantity(int i) {
        this.l = i;
        return this;
    }

    public t0b setPid(int i) {
        this.c = i;
        return this;
    }

    public t0b setRightCharging(boolean z) {
        this.o = z;
        return this;
    }

    public t0b setRightDeviceQuantity(int i) {
        this.n = i;
        return this;
    }

    public t0b setSeq(int i) {
        this.j = i;
        return this;
    }

    public t0b setShowDialog(boolean z) {
        this.h = z;
        return this;
    }

    public t0b setUid(int i) {
        this.e = i;
        return this;
    }

    public t0b setVersion(int i) {
        this.g = i;
        return this;
    }

    public t0b setVid(int i) {
        this.d = i;
        return this;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "NotifyAdvInfoParam{pid=" + this.c + ", vid=" + this.d + ", uid=" + this.e + ", chipType=" + this.f + ", version=" + this.g + ", showDialog=" + this.h + ", edrAddr='" + this.i + "', seq=" + this.j + ", action=" + this.k + ", leftDeviceQuantity=" + this.l + ", isLeftCharging=" + this.m + ", rightDeviceQuantity=" + this.n + ", isRightCharging=" + this.o + ", chargingBinQuantity=" + this.p + ", isDeviceCharging=" + this.q + "} ";
    }
}
