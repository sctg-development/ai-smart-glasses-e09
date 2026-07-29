package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class er4 implements xy3 {
    public final char a;

    public er4(char c) {
        this.a = c;
    }

    @Override // defpackage.xy3
    public char getClosingCharacter() {
        return this.a;
    }

    @Override // defpackage.xy3
    public int getDelimiterUse(yy3 yy3Var, yy3 yy3Var2) {
        if ((yy3Var.canClose() || yy3Var2.canOpen()) && yy3Var2.originalLength() % 3 != 0 && (yy3Var.originalLength() + yy3Var2.originalLength()) % 3 == 0) {
            return 0;
        }
        return (yy3Var.length() < 2 || yy3Var2.length() < 2) ? 1 : 2;
    }

    @Override // defpackage.xy3
    public int getMinLength() {
        return 1;
    }

    @Override // defpackage.xy3
    public char getOpeningCharacter() {
        return this.a;
    }

    @Override // defpackage.xy3
    public void process(y0g y0gVar, y0g y0gVar2, int i) {
        jxa vmfVar;
        String strValueOf = String.valueOf(getOpeningCharacter());
        if (i == 1) {
            vmfVar = new dr4(strValueOf);
        } else {
            vmfVar = new vmf(strValueOf + strValueOf);
        }
        jxa next = y0gVar.getNext();
        while (next != null && next != y0gVar2) {
            jxa next2 = next.getNext();
            vmfVar.appendChild(next);
            next = next2;
        }
        y0gVar.insertAfter(vmfVar);
    }
}
