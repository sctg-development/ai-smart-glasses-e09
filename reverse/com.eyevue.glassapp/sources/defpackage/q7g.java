package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class q7g extends j0 {
    public final p7g a = new p7g();

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            if (c1cVar.getIndent() >= 4) {
                return x41.none();
            }
            int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
            CharSequence line = c1cVar.getLine();
            return q7g.isThematicBreak(line, nextNonSpaceIndex) ? x41.of(new q7g()).atIndex(line.length()) : x41.none();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isThematicBreak(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i4++;
                } else if (cCharAt == '-') {
                    i2++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i3++;
                }
            }
            i++;
        }
        return (i2 >= 3 && i3 == 0 && i4 == 0) || (i3 >= 3 && i2 == 0 && i4 == 0) || (i4 >= 3 && i2 == 0 && i3 == 0);
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        return h41.none();
    }
}
