package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class a42 extends jxa {
    public String f;

    public a42() {
    }

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    public String getLiteral() {
        return this.f;
    }

    public void setLiteral(String str) {
        this.f = str;
    }

    public a42(String str) {
        this.f = str;
    }
}
