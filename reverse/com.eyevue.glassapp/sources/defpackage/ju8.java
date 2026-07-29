package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ju8 extends jxa {
    public String f;
    public String g;
    public String h;

    public ju8() {
    }

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    public String getDestination() {
        return this.g;
    }

    public String getLabel() {
        return this.f;
    }

    public String getTitle() {
        return this.h;
    }

    public void setDestination(String str) {
        this.g = str;
    }

    public void setLabel(String str) {
        this.f = str;
    }

    public void setTitle(String str) {
        this.h = str;
    }

    public ju8(String str, String str2, String str3) {
        this.f = str;
        this.g = str2;
        this.h = str3;
    }
}
