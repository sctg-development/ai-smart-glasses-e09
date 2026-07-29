package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class t41 extends j0 {
    public final s41 a = new s41();

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
            if (!t41.isMarker(c1cVar, nextNonSpaceIndex)) {
                return x41.none();
            }
            int column = c1cVar.getColumn() + c1cVar.getIndent();
            int i = column + 1;
            if (e1c.isSpaceOrTab(c1cVar.getLine(), nextNonSpaceIndex + 1)) {
                i = column + 2;
            }
            return x41.of(new t41()).atColumn(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMarker(c1c c1cVar, int i) {
        CharSequence line = c1cVar.getLine();
        return c1cVar.getIndent() < e1c.k && i < line.length() && line.charAt(i) == '>';
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean canContain(f41 f41Var) {
        return true;
    }

    @Override // defpackage.j0, defpackage.q41
    public boolean isContainer() {
        return true;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
        if (!isMarker(c1cVar, nextNonSpaceIndex)) {
            return h41.none();
        }
        int column = c1cVar.getColumn() + c1cVar.getIndent();
        int i = column + 1;
        if (e1c.isSpaceOrTab(c1cVar.getLine(), nextNonSpaceIndex + 1)) {
            i = column + 2;
        }
        return h41.atColumn(i);
    }

    @Override // defpackage.q41
    public s41 getBlock() {
        return this.a;
    }
}
