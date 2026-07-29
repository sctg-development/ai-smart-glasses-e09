package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class pd2 extends q80 {
    public static final int c = 20;
    private static final long serialVersionUID = 1;
    public String a;
    public String b;

    public pd2(String str, String str2, String str3) {
        super(str);
        this.a = str2;
        this.b = str3;
    }

    public String getActual() {
        return this.b;
    }

    public String getExpected() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new md2(20, this.a, this.b).compact(super.getMessage());
    }
}
