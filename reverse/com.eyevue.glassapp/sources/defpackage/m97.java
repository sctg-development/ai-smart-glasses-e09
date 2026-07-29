package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class m97 extends j0 {
    public static final Pattern[][] e = {new Pattern[]{null, null}, new Pattern[]{Pattern.compile("^<(?:script|pre|style)(?:\\s|>|$)", 2), Pattern.compile("</(?:script|pre|style)>", 2)}, new Pattern[]{Pattern.compile("^<!--"), Pattern.compile("-->")}, new Pattern[]{Pattern.compile("^<[?]"), Pattern.compile("\\?>")}, new Pattern[]{Pattern.compile("^<![A-Z]"), Pattern.compile(">")}, new Pattern[]{Pattern.compile("^<!\\[CDATA\\["), Pattern.compile("\\]\\]>")}, new Pattern[]{Pattern.compile("^</?(?:address|article|aside|base|basefont|blockquote|body|caption|center|col|colgroup|dd|details|dialog|dir|div|dl|dt|fieldset|figcaption|figure|footer|form|frame|frameset|h1|h2|h3|h4|h5|h6|head|header|hr|html|iframe|legend|li|link|main|menu|menuitem|nav|noframes|ol|optgroup|option|p|param|section|source|summary|table|tbody|td|tfoot|th|thead|title|tr|track|ul)(?:\\s|[/]?[>]|$)", 2), null}, new Pattern[]{Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>])\\s*$", 2), null}};
    public final l97 a;
    public final Pattern b;
    public boolean c;
    public g41 d;

    public static class b extends k0 {
        @Override // defpackage.r41
        public x41 tryStart(c1c c1cVar, ni9 ni9Var) {
            int nextNonSpaceIndex = c1cVar.getNextNonSpaceIndex();
            CharSequence line = c1cVar.getLine();
            if (c1cVar.getIndent() < 4 && line.charAt(nextNonSpaceIndex) == '<') {
                for (int i = 1; i <= 7; i++) {
                    if (i != 7 || !(ni9Var.getMatchedBlockParser().getBlock() instanceof jwb)) {
                        Pattern pattern = m97.e[i][0];
                        Pattern pattern2 = m97.e[i][1];
                        if (pattern.matcher(line.subSequence(nextNonSpaceIndex, line.length())).find()) {
                            return x41.of(new m97(pattern2)).atIndex(c1cVar.getIndex());
                        }
                    }
                }
            }
            return x41.none();
        }
    }

    @Override // defpackage.j0, defpackage.q41
    public void addLine(CharSequence charSequence) {
        this.d.add(charSequence);
        Pattern pattern = this.b;
        if (pattern == null || !pattern.matcher(charSequence).find()) {
            return;
        }
        this.c = true;
    }

    @Override // defpackage.j0, defpackage.q41
    public void closeBlock() {
        this.a.setLiteral(this.d.getString());
        this.d = null;
    }

    @Override // defpackage.q41
    public f41 getBlock() {
        return this.a;
    }

    @Override // defpackage.q41
    public h41 tryContinue(c1c c1cVar) {
        if (this.c) {
            return h41.none();
        }
        return (c1cVar.isBlank() && this.b == null) ? h41.none() : h41.atIndex(c1cVar.getIndex());
    }

    private m97(Pattern pattern) {
        this.a = new l97();
        this.c = false;
        this.d = new g41();
        this.b = pattern;
    }
}
