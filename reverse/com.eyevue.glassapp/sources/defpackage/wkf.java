package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class wkf extends mpf {
    public wkf(String str) {
        super(str);
    }

    @kd5
    public static oi9<String> startsWith(String str) {
        return new wkf(str);
    }

    @Override // defpackage.mpf
    public boolean a(String str) {
        return str.startsWith(this.c);
    }

    @Override // defpackage.mpf
    public String b() {
        return "starting with";
    }
}
