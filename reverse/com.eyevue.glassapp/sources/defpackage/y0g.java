package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class y0g extends jxa {
    public String f;

    public y0g() {
    }

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    @Override // defpackage.jxa
    public String b() {
        return "literal=" + this.f;
    }

    public String getLiteral() {
        return this.f;
    }

    public void setLiteral(String str) {
        this.f = str;
    }

    public y0g(String str) {
        this.f = str;
    }
}
