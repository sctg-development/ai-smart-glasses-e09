package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class gf5 extends j0 {
    public final ff5 a;
    public String b;
    public StringBuilder c;

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            int indent = c1cVar.getIndent();
            if (indent >= e1c.k) {
                return x41.none();
            }
            int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
            gf5 gf5VarCheckOpener = gf5.checkOpener(c1cVar.getLine(), nextNonSpaceIndex, indent);
            return gf5VarCheckOpener != null ? x41.of(gf5VarCheckOpener).atIndex(nextNonSpaceIndex + gf5VarCheckOpener.a.getFenceLength()) : x41.none();
        }
    }

    public gf5(char c, int i, int i2) {
        ff5 ff5Var = new ff5();
        this.a = ff5Var;
        this.c = new StringBuilder();
        ff5Var.setFenceChar(c);
        ff5Var.setFenceLength(i);
        ff5Var.setFenceIndent(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static gf5 checkOpener(CharSequence charSequence, int i, int i2) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '`') {
                i3++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i4++;
            }
        }
        if (i3 >= 3 && i4 == 0) {
            if (e1c.find('`', charSequence, i + i3) != -1) {
                return null;
            }
            return new gf5('`', i3, i2);
        }
        if (i4 < 3 || i3 != 0) {
            return null;
        }
        return new gf5('~', i4, i2);
    }

    private boolean isClosing(CharSequence charSequence, int i) {
        char fenceChar = this.a.getFenceChar();
        int fenceLength = this.a.getFenceLength();
        int iSkip = e1c.skip(fenceChar, charSequence, i, charSequence.length()) - i;
        return iSkip >= fenceLength && e1c.skipSpaceTab(charSequence, i + iSkip, charSequence.length()) == charSequence.length();
    }

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
        } else {
            this.c.append(charSequence);
            this.c.append('\n');
        }
    }

    @Override // defpackage.j0, defpackage.q41
    public void closeBlock() {
        this.a.setInfo(hx4.unescapeString(this.b.trim()));
        this.a.setLiteral(this.c.toString());
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
        int index = c1cVar.getIndex();
        CharSequence line = c1cVar.getLine();
        if (c1cVar.getIndent() < e1c.k && isClosing(line, nextNonSpaceIndex)) {
            return h41.finished();
        }
        int length = line.length();
        for (int fenceIndent = this.a.getFenceIndent(); fenceIndent > 0 && index < length && line.charAt(index) == ' '; fenceIndent--) {
            index++;
        }
        return h41.atIndex(index);
    }
}
