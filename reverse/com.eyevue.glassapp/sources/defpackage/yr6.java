package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class yr6 extends nc2 {
    public String c;

    public yr6(String str) {
        setMd5(str);
    }

    public String getMd5() {
        return this.c;
    }

    public void setMd5(String str) {
        this.c = str;
    }

    @Override // defpackage.nc2
    public String toString() {
        return "GetDevMD5Response{md5='" + this.c + "'}";
    }
}
