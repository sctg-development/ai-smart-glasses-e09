package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class cu8 extends jxa {
    public String f;
    public String g;

    public cu8() {
    }

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    @Override // defpackage.jxa
    public String b() {
        return "destination=" + this.f + ", title=" + this.g;
    }

    public String getDestination() {
        return this.f;
    }

    public String getTitle() {
        return this.g;
    }

    public void setDestination(String str) {
        this.f = str;
    }

    public void setTitle(String str) {
        this.g = str;
    }

    public cu8(String str, String str2) {
        this.f = str;
        this.g = str2;
    }
}
