package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class s71 {
    public static final int p = 1;
    public static final int q = 0;
    public int a;
    public String g;
    public byte[] h;
    public yc7 i;

    @Deprecated
    public String k;
    public s21 o;
    public boolean b = false;
    public boolean c = true;

    @Deprecated
    public int d = 500;
    public int e = 3000;

    @Deprecated
    public boolean f = false;
    public boolean j = false;
    public boolean l = false;
    public int m = 20;
    public int n = 1;

    public static s71 createDefault() {
        return new s71();
    }

    public s21 getBleConnectParam() {
        return this.o;
    }

    @Deprecated
    public int getBleIntervalMs() {
        return this.d;
    }

    public int getBleScanMode() {
        return this.n;
    }

    public byte[] getFirmwareFileData() {
        return this.h;
    }

    public String getFirmwareFilePath() {
        return this.g;
    }

    public int getMtu() {
        return this.m;
    }

    public int getPriority() {
        return this.a;
    }

    @Deprecated
    public String getScanFilterData() {
        return this.k;
    }

    public yc7 getSnGenerator() {
        return this.i;
    }

    public int getTimeoutMs() {
        return this.e;
    }

    public boolean isAutoConnectBle() {
        s21 s21Var;
        return (this.b || (s21Var = this.o) == null || !s21Var.isValid()) ? false : true;
    }

    public boolean isNeedChangeMtu() {
        return this.l;
    }

    public boolean isPriorityCallbackOtaFinish() {
        return this.j;
    }

    public boolean isUseAuthDevice() {
        return this.c;
    }

    @Deprecated
    public boolean isUseJLServer() {
        return this.f;
    }

    public boolean isUseReconnect() {
        return this.b;
    }

    public s71 setBleConnectParam(s21 s21Var) {
        this.o = s21Var;
        return this;
    }

    @Deprecated
    public s71 setBleIntervalMs(int i) {
        this.d = i;
        return this;
    }

    public s71 setBleScanMode(int i) {
        this.n = i;
        return this;
    }

    public s71 setFirmwareFileData(byte[] bArr) {
        this.h = bArr;
        return this;
    }

    public s71 setFirmwareFilePath(String str) {
        this.g = str;
        return this;
    }

    public s71 setMtu(int i) {
        this.m = i;
        return this;
    }

    public s71 setNeedChangeMtu(boolean z) {
        this.l = z;
        return this;
    }

    public s71 setPriority(int i) {
        this.a = i;
        return this;
    }

    public s71 setPriorityCallbackOtaFinish(boolean z) {
        this.j = z;
        return this;
    }

    @Deprecated
    public s71 setScanFilterData(String str) {
        this.k = str;
        return this;
    }

    public s71 setSnGenerator(yc7 yc7Var) {
        this.i = yc7Var;
        return this;
    }

    public s71 setTimeoutMs(int i) {
        if (i < 500) {
            i = 500;
        }
        this.e = i;
        return this;
    }

    public s71 setUseAuthDevice(boolean z) {
        this.c = z;
        return this;
    }

    @Deprecated
    public s71 setUseJLServer(boolean z) {
        this.f = z;
        return this;
    }

    public s71 setUseReconnect(boolean z) {
        this.b = z;
        return this;
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BluetoothOTAConfigure{priority=");
        sb.append(this.a);
        sb.append(", isUseReconnect=");
        sb.append(this.b);
        sb.append(", isUseAuthDevice=");
        sb.append(this.c);
        sb.append(", timeoutMs=");
        sb.append(this.e);
        sb.append(",\n firmwareFilePath='");
        sb.append(this.g);
        sb.append('\'');
        sb.append(",\n firmwareFileData= ");
        byte[] bArr = this.h;
        sb.append(bArr == null ? 0 : bArr.length);
        sb.append(", isNeedChangeMtu=");
        sb.append(this.l);
        sb.append(", mtu=");
        sb.append(this.m);
        sb.append(", bleScanMode=");
        sb.append(this.n);
        sb.append(", isPriorityCallbackOtaFinish=");
        sb.append(this.j);
        sb.append(",\n snGenerator=");
        sb.append(this.i);
        sb.append(",\n bleConnectParam=");
        sb.append(this.o);
        sb.append('}');
        return sb.toString();
    }
}
