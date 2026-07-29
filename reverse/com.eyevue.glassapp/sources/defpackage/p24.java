package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class p24 {
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public dyf e;
    public String f;

    public String getDevMD5() {
        return this.f;
    }

    public int getStatus() {
        return this.a;
    }

    public dyf getTargetInfo() {
        return this.e;
    }

    public boolean isAuthDevice() {
        return this.b;
    }

    public boolean isEnterLowPowerMode() {
        return this.c;
    }

    public boolean isMandatoryUpgrade() {
        return this.d;
    }

    public p24 setAuthDevice(boolean z) {
        this.b = z;
        return this;
    }

    public p24 setDevMD5(String str) {
        this.f = str;
        return this;
    }

    public p24 setEnterLowPowerMode(boolean z) {
        this.c = z;
        return this;
    }

    public p24 setMandatoryUpgrade(boolean z) {
        this.d = z;
        return this;
    }

    public p24 setStatus(int i) {
        this.a = i;
        return this;
    }

    public p24 setTargetInfo(dyf dyfVar) {
        this.e = dyfVar;
        return this;
    }

    public String toString() {
        return "DeviceStatus{status=" + this.a + ", isAuthDevice=" + this.b + ", isEnterLowPowerMode=" + this.c + ", isMandatoryUpgrade=" + this.d + ", mTargetInfo=" + this.e + ", mDevMD5='" + this.f + "'}";
    }
}
