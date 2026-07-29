package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class qwb extends j0 {
    public final jwb a = new jwb();
    public ku8 b = new ku8();

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
        this.b.parse(charSequence);
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canHaveLazyContinuationLines() {
        return true;
    }

    @Override // defpackage.j0, defpackage.q41
    public void closeBlock() {
        if (this.b.b().length() == 0) {
            this.a.unlink();
        }
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    public CharSequence getContentString() {
        return this.b.b();
    }

    public List<ju8> getDefinitions() {
        return this.b.a();
    }

    @Override // defpackage.j0, defpackage.q41
    public void parseInlines(cq7 cq7Var) {
        CharSequence charSequenceB = this.b.b();
        if (charSequenceB.length() > 0) {
            cq7Var.parse(charSequenceB.toString(), this.a);
        }
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        return !c1cVar.isBlank() ? h41.atIndex(c1cVar.getIndex()) : h41.none();
    }
}
