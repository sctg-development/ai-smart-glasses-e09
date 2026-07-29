package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class kwe implements qh9.c<jxa> {
    @Override // qh9.c
    public void visit(@kya qh9 qh9Var, @kya jxa jxaVar) {
        qh9Var.blockStart(jxaVar);
        int length = qh9Var.length();
        qh9Var.visitChildren(jxaVar);
        qh9Var.setSpansForNodeOptional(jxaVar, length);
        qh9Var.blockEnd(jxaVar);
    }
}
