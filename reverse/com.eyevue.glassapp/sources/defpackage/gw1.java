package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@a22
public class gw1 {
    public final kw1 a;
    public final String[][] b;

    @jp7
    public gw1(kw1 kw1Var, @esa(p02.h.f) String[][] strArr) {
        this.a = kw1Var;
        this.b = strArr;
    }

    public String[] getRecommendedConnectRuntimePermissions() {
        int length = 0;
        for (String[] strArr : this.b) {
            length += strArr.length;
        }
        String[] strArr2 = new String[length];
        int i = 0;
        for (String[] strArr3 : this.b) {
            int length2 = strArr3.length;
            int i2 = 0;
            while (i2 < length2) {
                strArr2[i] = strArr3[i2];
                i2++;
                i++;
            }
        }
        return strArr2;
    }

    public boolean isConnectRuntimePermissionGranted() {
        boolean zA = true;
        for (String[] strArr : this.b) {
            zA &= this.a.a(strArr);
        }
        return zA;
    }
}
