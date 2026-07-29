package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class jw8 implements caf {
    @Override // defpackage.caf
    @l1b
    public Object getSpans(@kya eh9 eh9Var, @kya jjd jjdVar) {
        if (i03.a.BULLET == i03.a.require(jjdVar)) {
            return new tf1(eh9Var.theme(), i03.b.require(jjdVar).intValue());
        }
        return new vqb(eh9Var.theme(), String.valueOf(i03.c.require(jjdVar)) + "." + rwg.g);
    }
}
