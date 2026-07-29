package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum phb {
    CN("cn", 0, 1),
    EN(dpg.c, 0, 1),
    JA(dpg.d, 20, 5),
    KO(dpg.e, 21, 16),
    ES(dpg.g, 24, 23),
    PT(dpg.l, 30, 22),
    FR(dpg.f, 23, 97),
    AR("ar", 28, 88),
    DE(dpg.i, 25, 93),
    RU(dpg.h, 22, 6),
    TH(dpg.k, 27, 27),
    VI(dpg.j, 26, 11),
    HI(dpg.n, 31, 8),
    ID("id", 32, 0);

    public String a;
    public int b;
    public int c;

    phb(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public String getCode() {
        return this.a;
    }

    public int getRecognizeLanguageType() {
        return this.b;
    }

    public int getTtsLanguageType() {
        return this.c;
    }
}
