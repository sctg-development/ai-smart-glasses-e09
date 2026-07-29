package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class vmf extends jxa implements uy3 {
    public String f;

    public vmf() {
    }

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    @Override // defpackage.uy3
    public String getClosingDelimiter() {
        return this.f;
    }

    @Override // defpackage.uy3
    public String getOpeningDelimiter() {
        return this.f;
    }

    public void setDelimiter(String str) {
        this.f = str;
    }

    public vmf(String str) {
        this.f = str;
    }
}
