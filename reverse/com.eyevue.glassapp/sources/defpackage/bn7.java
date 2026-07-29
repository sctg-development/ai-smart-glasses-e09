package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class bn7 extends j0 {
    public final an7 a = new an7();
    public final List<CharSequence> b = new ArrayList();

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            return (c1cVar.getIndent() < e1c.k || c1cVar.isBlank() || (c1cVar.getActiveBlockParser().getBlock() instanceof jwb)) ? x41.none() : x41.of(new bn7()).atColumn(c1cVar.getColumn() + e1c.k);
        }
    }

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
        this.b.add(charSequence);
    }

    @Override // defpackage.j0, defpackage.q41
    public void closeBlock() {
        int size = this.b.size() - 1;
        while (size >= 0 && e1c.isBlank(this.b.get(size))) {
            size--;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size + 1; i++) {
            sb.append(this.b.get(i));
            sb.append('\n');
        }
        this.a.setLiteral(sb.toString());
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        if (c1cVar.getIndent() >= e1c.k) {
            return h41.atColumn(c1cVar.getColumn() + e1c.k);
        }
        return c1cVar.isBlank() ? h41.atIndex(c1cVar.getNextNonSpaceIndex()) : h41.none();
    }
}
