package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class p31 implements Serializable {
    public int C;
    public String F;
    public boolean H;
    public int L;
    public int M;
    public int N;
    public byte[] a;
    public int b;
    public boolean c = true;
    public int d;
    public int e;
    public int f;
    public String m;

    public int getBattery() {
        return this.N;
    }

    public int getDeviceType() {
        return this.L;
    }

    public int getDeviceVersion() {
        return this.M;
    }

    public String getIdentify() {
        return this.m;
    }

    public String getOldBleAddress() {
        return this.F;
    }

    public int getPid() {
        return this.f;
    }

    public byte[] getRawData() {
        return this.a;
    }

    public int getRssi() {
        return this.b;
    }

    public int getUid() {
        return this.e;
    }

    public int getVersion() {
        return this.C;
    }

    public int getVid() {
        return this.d;
    }

    public boolean isEnableConnect() {
        return this.c;
    }

    public boolean isOTA() {
        return this.H;
    }

    public p31 setBattery(int i) {
        this.N = i;
        return this;
    }

    public p31 setDeviceType(int i) {
        this.L = i;
        return this;
    }

    public p31 setDeviceVersion(int i) {
        this.M = i;
        return this;
    }

    public p31 setEnableConnect(boolean z) {
        this.c = z;
        return this;
    }

    public p31 setIdentify(String str) {
        this.m = str;
        return this;
    }

    public p31 setOTA(boolean z) {
        this.H = z;
        return this;
    }

    public p31 setOldBleAddress(String str) {
        this.F = str;
        return this;
    }

    public p31 setPid(int i) {
        this.f = i;
        return this;
    }

    public p31 setRawData(byte[] bArr) {
        this.a = bArr;
        return this;
    }

    public p31 setRssi(int i) {
        this.b = i;
        return this;
    }

    public p31 setUid(int i) {
        this.e = i;
        return this;
    }

    public p31 setVersion(int i) {
        this.C = i;
        return this;
    }

    public p31 setVid(int i) {
        this.d = i;
        return this;
    }

    public String toString() {
        return "BleScanMessage{rawData=" + mj1.byte2HexStr(this.a) + ", rssi=" + this.b + ", isEnableConnect=" + this.c + ", vid=" + this.d + ", uid=" + this.e + ", pid=" + this.f + ", identify='" + this.m + "', version=" + this.C + ", oldBleAddress='" + this.F + "', isOTA=" + this.H + ", deviceType=" + this.L + ", deviceVersion=" + this.M + ", battery=" + this.N + '}';
    }
}
