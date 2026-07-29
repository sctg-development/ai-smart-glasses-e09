package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class h67 extends j0 {
    public final f67 a;
    public final String b;

    public static class a extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            CharSequence paragraphContent;
            if (c1cVar.getIndent() >= e1c.k) {
                return x41.none();
            }
            CharSequence line = c1cVar.getLine();
            int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
            h67 atxHeading = h67.getAtxHeading(line, nextNonSpaceIndex);
            if (atxHeading != null) {
                return x41.of(atxHeading).atIndex(line.length());
            }
            int setextHeadingLevel = h67.getSetextHeadingLevel(line, nextNonSpaceIndex);
            return (setextHeadingLevel <= 0 || (paragraphContent = ni9Var.getParagraphContent()) == null) ? x41.none() : x41.of(new h67(setextHeadingLevel, paragraphContent.toString())).atIndex(line.length()).replaceActiveBlockParser();
        }
    }

    public h67(int i, String str) {
        f67 f67Var = new f67();
        this.a = f67Var;
        f67Var.setLevel(i);
        this.b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h67 getAtxHeading(CharSequence charSequence, int i) {
        int iSkip = e1c.skip('#', charSequence, i, charSequence.length()) - i;
        if (iSkip == 0 || iSkip > 6) {
            return null;
        }
        int i2 = i + iSkip;
        if (i2 >= charSequence.length()) {
            return new h67(iSkip, "");
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iSkipSpaceTabBackwards = e1c.skipSpaceTabBackwards(charSequence, charSequence.length() - 1, i2);
        int iSkipBackwards = e1c.skipBackwards('#', charSequence, iSkipSpaceTabBackwards, i2);
        int iSkipSpaceTabBackwards2 = e1c.skipSpaceTabBackwards(charSequence, iSkipBackwards, i2);
        return iSkipSpaceTabBackwards2 != iSkipBackwards ? new h67(iSkip, charSequence.subSequence(i2, iSkipSpaceTabBackwards2 + 1).toString()) : new h67(iSkip, charSequence.subSequence(i2, iSkipSpaceTabBackwards + 1).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getSetextHeadingLevel(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (isSetextHeadingRest(charSequence, i + 1, '=')) {
                return 1;
            }
        }
        return isSetextHeadingRest(charSequence, i + 1, '-') ? 2 : 0;
    }

    private static boolean isSetextHeadingRest(CharSequence charSequence, int i, char c) {
        return e1c.skipSpaceTab(charSequence, e1c.skip(c, charSequence, i, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.j0, defpackage.q41
    public void parseInlines(cq7 cq7Var) {
        cq7Var.parse(this.b, this.a);
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        return h41.none();
    }
}
