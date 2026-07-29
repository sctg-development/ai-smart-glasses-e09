package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class iw8 extends j0 {
    public final hw8 a = new hw8();
    public int b;
    public boolean c;

    public iw8(int i) {
        this.b = i;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canContain(f41 f41Var) {
        if (!this.c) {
            return true;
        }
        f41 parent = this.a.getParent();
        if (!(parent instanceof iv8)) {
            return true;
        }
        ((iv8) parent).setTight(false);
        return true;
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean isContainer() {
        return true;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        if (!c1cVar.isBlank()) {
            return c1cVar.getIndent() >= this.b ? h41.atColumn(c1cVar.getColumn() + this.b) : h41.none();
        }
        if (this.a.getFirstChild() == null) {
            return h41.none();
        }
        f41 block = c1cVar.getActiveBlockParser().getBlock();
        this.c = (block instanceof jwb) || (block instanceof hw8);
        return h41.atIndex(c1cVar.getNextNonSpaceIndex());
    }
}
