package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class uqb extends fw8 {
    public final char e;
    public int f;

    public uqb(fw8 fw8Var, tqb tqbVar) {
        super(fw8Var);
        this.e = tqbVar.getDelimiter();
        this.f = tqbVar.getStartNumber();
    }

    public int getCounter() {
        return this.f;
    }

    public char getDelimiter() {
        return this.e;
    }

    public void increaseCounter() {
        this.f++;
    }
}
