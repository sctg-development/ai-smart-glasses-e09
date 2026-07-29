package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class zjf extends mpf {
    public zjf(String str) {
        super(str);
    }

    @kd5
    public static oi9<String> containsString(String str) {
        return new zjf(str);
    }

    @Override // defpackage.mpf
    public boolean a(String str) {
        return str.indexOf(this.c) >= 0;
    }

    @Override // defpackage.mpf
    public String b() {
        return "containing";
    }
}
