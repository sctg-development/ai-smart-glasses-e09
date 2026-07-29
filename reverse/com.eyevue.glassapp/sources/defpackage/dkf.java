package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class dkf extends mpf {
    public dkf(String str) {
        super(str);
    }

    @kd5
    public static oi9<String> endsWith(String str) {
        return new dkf(str);
    }

    @Override // defpackage.mpf
    public boolean a(String str) {
        return str.endsWith(this.c);
    }

    @Override // defpackage.mpf
    public String b() {
        return "ending with";
    }
}
