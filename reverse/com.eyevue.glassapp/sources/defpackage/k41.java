package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class k41 implements qh9.a {
    @Override // qh9.a
    public void blockEnd(@kya qh9 qh9Var, @kya jxa jxaVar) {
        if (qh9Var.hasNext(jxaVar)) {
            qh9Var.ensureNewLine();
            qh9Var.forceNewLine();
        }
    }

    @Override // qh9.a
    public void blockStart(@kya qh9 qh9Var, @kya jxa jxaVar) {
        qh9Var.ensureNewLine();
    }
}
