package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class tqb extends iv8 {
    public int g;
    public char h;

    @Override // defpackage.jxa
    public void accept(pkh pkhVar) {
        pkhVar.visit(this);
    }

    public char getDelimiter() {
        return this.h;
    }

    public int getStartNumber() {
        return this.g;
    }

    public void setDelimiter(char c) {
        this.h = c;
    }

    public void setStartNumber(int i) {
        this.g = i;
    }
}
