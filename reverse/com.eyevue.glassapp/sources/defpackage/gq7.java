package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class gq7 implements cq7 {
    public static final String i = "<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->";
    public static final String j = "[<][?].*?[?][>]";
    public static final String k = "<![A-Z]+\\s+[^>]*>";
    public static final String l = "<!\\[CDATA\\[[\\s\\S]*?\\]\\]>";
    public static final String m = "(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)";
    public static final String n = "!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~";
    public static final Pattern o = Pattern.compile("^[!\"#\\$%&'\\(\\)\\*\\+,\\-\\./:;<=>\\?@\\[\\\\\\]\\^_`\\{\\|\\}~\\p{Pc}\\p{Pd}\\p{Pe}\\p{Pf}\\p{Pi}\\p{Po}\\p{Ps}]");
    public static final Pattern p = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);
    public static final Pattern q = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");
    public static final Pattern r = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);
    public static final Pattern s = Pattern.compile("`+");
    public static final Pattern t = Pattern.compile("^`+");
    public static final Pattern u = Pattern.compile("^<([a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*)>");
    public static final Pattern v = Pattern.compile("^<[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*>");
    public static final Pattern w = Pattern.compile("^ *(?:\n *)?");
    public static final Pattern x = Pattern.compile("^[\\p{Zs}\t\r\n\f]");
    public static final Pattern y = Pattern.compile("\\s+");
    public static final Pattern z = Pattern.compile(" *$");
    public final BitSet a;
    public final BitSet b;
    public final Map<Character, xy3> c;
    public final dq7 d;
    public String e;
    public int f;
    public wy3 g;
    public gb1 h;

    public static class a {
        public final int a;
        public final boolean b;
        public final boolean c;

        public a(int i, boolean z, boolean z2) {
            this.a = i;
            this.c = z;
            this.b = z2;
        }
    }

    public gq7(dq7 dq7Var) {
        Map<Character, xy3> mapCalculateDelimiterProcessors = calculateDelimiterProcessors(dq7Var.getCustomDelimiterProcessors());
        this.c = mapCalculateDelimiterProcessors;
        BitSet bitSetCalculateDelimiterCharacters = calculateDelimiterCharacters(mapCalculateDelimiterProcessors.keySet());
        this.b = bitSetCalculateDelimiterCharacters;
        this.a = calculateSpecialCharacters(bitSetCalculateDelimiterCharacters);
        this.d = dq7Var;
    }

    private void addBracket(gb1 gb1Var) {
        gb1 gb1Var2 = this.h;
        if (gb1Var2 != null) {
            gb1Var2.g = true;
        }
        this.h = gb1Var;
    }

    private static void addDelimiterProcessorForChar(char c, xy3 xy3Var, Map<Character, xy3> map) {
        if (map.put(Character.valueOf(c), xy3Var) == null) {
            return;
        }
        throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
    }

    private static void addDelimiterProcessors(Iterable<xy3> iterable, Map<Character, xy3> map) {
        ndf ndfVar;
        for (xy3 xy3Var : iterable) {
            char openingCharacter = xy3Var.getOpeningCharacter();
            char closingCharacter = xy3Var.getClosingCharacter();
            if (openingCharacter == closingCharacter) {
                xy3 xy3Var2 = map.get(Character.valueOf(openingCharacter));
                if (xy3Var2 == null || xy3Var2.getOpeningCharacter() != xy3Var2.getClosingCharacter()) {
                    addDelimiterProcessorForChar(openingCharacter, xy3Var, map);
                } else {
                    if (xy3Var2 instanceof ndf) {
                        ndfVar = (ndf) xy3Var2;
                    } else {
                        ndf ndfVar2 = new ndf(openingCharacter);
                        ndfVar2.a(xy3Var2);
                        ndfVar = ndfVar2;
                    }
                    ndfVar.a(xy3Var);
                    map.put(Character.valueOf(openingCharacter), ndfVar);
                }
            } else {
                addDelimiterProcessorForChar(openingCharacter, xy3Var, map);
                addDelimiterProcessorForChar(closingCharacter, xy3Var, map);
            }
        }
    }

    public static BitSet calculateDelimiterCharacters(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        return bitSet;
    }

    public static Map<Character, xy3> calculateDelimiterProcessors(List<xy3> list) {
        HashMap map = new HashMap();
        addDelimiterProcessors(Arrays.asList(new d90(), new r0h()), map);
        addDelimiterProcessors(list, map);
        return map;
    }

    public static BitSet calculateSpecialCharacters(BitSet bitSet) {
        BitSet bitSet2 = new BitSet();
        bitSet2.or(bitSet);
        bitSet2.set(10);
        bitSet2.set(96);
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(92);
        bitSet2.set(33);
        bitSet2.set(60);
        bitSet2.set(38);
        return bitSet2;
    }

    private String match(Pattern pattern) {
        if (this.f >= this.e.length()) {
            return null;
        }
        Matcher matcher = pattern.matcher(this.e);
        matcher.region(this.f, this.e.length());
        if (!matcher.find()) {
            return null;
        }
        this.f = matcher.end();
        return matcher.group();
    }

    private void mergeChildTextNodes(jxa jxaVar) {
        if (jxaVar.getFirstChild() == jxaVar.getLastChild()) {
            return;
        }
        mergeTextNodesInclusive(jxaVar.getFirstChild(), jxaVar.getLastChild());
    }

    private void mergeIfNeeded(y0g y0gVar, y0g y0gVar2, int i2) {
        if (y0gVar == null || y0gVar2 == null || y0gVar == y0gVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i2);
        sb.append(y0gVar.getLiteral());
        jxa next = y0gVar.getNext();
        jxa next2 = y0gVar2.getNext();
        while (next != next2) {
            sb.append(((y0g) next).getLiteral());
            jxa next3 = next.getNext();
            next.unlink();
            next = next3;
        }
        y0gVar.setLiteral(sb.toString());
    }

    private void mergeTextNodesBetweenExclusive(jxa jxaVar, jxa jxaVar2) {
        if (jxaVar == jxaVar2 || jxaVar.getNext() == jxaVar2) {
            return;
        }
        mergeTextNodesInclusive(jxaVar.getNext(), jxaVar2.getPrevious());
    }

    private void mergeTextNodesInclusive(jxa jxaVar, jxa jxaVar2) {
        y0g y0gVar = null;
        y0g y0gVar2 = null;
        int length = 0;
        while (jxaVar != null) {
            if (jxaVar instanceof y0g) {
                y0gVar2 = (y0g) jxaVar;
                if (y0gVar == null) {
                    y0gVar = y0gVar2;
                }
                length += y0gVar2.getLiteral().length();
            } else {
                mergeIfNeeded(y0gVar, y0gVar2, length);
                y0gVar = null;
                y0gVar2 = null;
                length = 0;
            }
            if (jxaVar == jxaVar2) {
                break;
            } else {
                jxaVar = jxaVar.getNext();
            }
        }
        mergeIfNeeded(y0gVar, y0gVar2, length);
    }

    private jxa parseAutolink() {
        String strMatch = match(u);
        if (strMatch != null) {
            String strSubstring = strMatch.substring(1, strMatch.length() - 1);
            cu8 cu8Var = new cu8(od9.b + strSubstring, null);
            cu8Var.appendChild(new y0g(strSubstring));
            return cu8Var;
        }
        String strMatch2 = match(v);
        if (strMatch2 == null) {
            return null;
        }
        String strSubstring2 = strMatch2.substring(1, strMatch2.length() - 1);
        cu8 cu8Var2 = new cu8(strSubstring2, null);
        cu8Var2.appendChild(new y0g(strSubstring2));
        return cu8Var2;
    }

    private jxa parseBackslash() {
        this.f++;
        if (peek() == '\n') {
            g47 g47Var = new g47();
            this.f++;
            return g47Var;
        }
        if (this.f < this.e.length()) {
            Pattern pattern = q;
            String str = this.e;
            int i2 = this.f;
            if (pattern.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.e;
                int i3 = this.f;
                y0g y0gVarText = text(str2, i3, i3 + 1);
                this.f++;
                return y0gVarText;
            }
        }
        return text(kj1.h);
    }

    private jxa parseBackticks() {
        String strMatch;
        String strMatch2 = match(t);
        if (strMatch2 == null) {
            return null;
        }
        int i2 = this.f;
        do {
            strMatch = match(s);
            if (strMatch == null) {
                this.f = i2;
                return text(strMatch2);
            }
        } while (!strMatch.equals(strMatch2));
        a42 a42Var = new a42();
        String strReplace = this.e.substring(i2, this.f - strMatch2.length()).replace('\n', ' ');
        if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && e1c.hasNonSpace(strReplace)) {
            strReplace = strReplace.substring(1, strReplace.length() - 1);
        }
        a42Var.setLiteral(strReplace);
        return a42Var;
    }

    private jxa parseBang() {
        int i2 = this.f;
        this.f = i2 + 1;
        if (peek() != '[') {
            return text("!");
        }
        this.f++;
        y0g y0gVarText = text("![");
        addBracket(gb1.image(y0gVarText, i2 + 1, this.h, this.g));
        return y0gVarText;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    private jxa parseCloseBracket() {
        boolean z2;
        String destination;
        String title;
        boolean z3 = true;
        int i2 = this.f + 1;
        this.f = i2;
        gb1 gb1Var = this.h;
        if (gb1Var == null) {
            return text("]");
        }
        if (!gb1Var.f) {
            removeLastBracket();
            return text("]");
        }
        String strSubstring = null;
        if (peek() == '(') {
            this.f++;
            spnl();
            destination = parseLinkDestination();
            if (destination != null) {
                spnl();
                Pattern pattern = y;
                String str = this.e;
                int i3 = this.f;
                if (pattern.matcher(str.substring(i3 - 1, i3)).matches()) {
                    title = parseLinkTitle();
                    spnl();
                } else {
                    title = null;
                }
                if (peek() == ')') {
                    this.f++;
                    z2 = true;
                } else {
                    this.f = i2;
                    z2 = false;
                }
            } else {
                z2 = false;
                title = null;
            }
        } else {
            z2 = false;
            destination = null;
            title = null;
        }
        if (z2) {
            z3 = z2;
        } else {
            int i4 = this.f;
            a();
            int i5 = this.f - i4;
            if (i5 > 2) {
                strSubstring = this.e.substring(i4, i5 + i4);
            } else if (!gb1Var.g) {
                strSubstring = this.e.substring(gb1Var.b, i2);
            }
            if (strSubstring != null) {
                ju8 linkReferenceDefinition = this.d.getLinkReferenceDefinition(hx4.normalizeReference(strSubstring));
                if (linkReferenceDefinition != null) {
                    destination = linkReferenceDefinition.getDestination();
                    title = linkReferenceDefinition.getTitle();
                } else {
                    z3 = z2;
                }
            } else {
                z3 = z2;
            }
        }
        if (!z3) {
            this.f = i2;
            removeLastBracket();
            return text("]");
        }
        jxa rf7Var = gb1Var.c ? new rf7(destination, title) : new cu8(destination, title);
        jxa next = gb1Var.a.getNext();
        while (next != null) {
            jxa next2 = next.getNext();
            rf7Var.appendChild(next);
            next = next2;
        }
        processDelimiters(gb1Var.e);
        mergeChildTextNodes(rf7Var);
        gb1Var.a.unlink();
        removeLastBracket();
        if (!gb1Var.c) {
            for (gb1 gb1Var2 = this.h; gb1Var2 != null; gb1Var2 = gb1Var2.d) {
                if (!gb1Var2.c) {
                    gb1Var2.f = false;
                }
            }
        }
        return rf7Var;
    }

    private jxa parseDelimiters(xy3 xy3Var, char c) {
        a aVarScanDelimiters = scanDelimiters(xy3Var, c);
        if (aVarScanDelimiters == null) {
            return null;
        }
        int i2 = aVarScanDelimiters.a;
        int i3 = this.f;
        int i4 = i3 + i2;
        this.f = i4;
        y0g y0gVarText = text(this.e, i3, i4);
        wy3 wy3Var = new wy3(y0gVarText, c, aVarScanDelimiters.c, aVarScanDelimiters.b, this.g);
        this.g = wy3Var;
        wy3Var.g = i2;
        wy3Var.h = i2;
        wy3 wy3Var2 = wy3Var.e;
        if (wy3Var2 != null) {
            wy3Var2.f = wy3Var;
        }
        return y0gVarText;
    }

    private jxa parseEntity() {
        String strMatch = match(r);
        if (strMatch != null) {
            return text(k97.entityToString(strMatch));
        }
        return null;
    }

    private jxa parseHtmlInline() {
        String strMatch = match(p);
        if (strMatch == null) {
            return null;
        }
        q97 q97Var = new q97();
        q97Var.setLiteral(strMatch);
        return q97Var;
    }

    private jxa parseInline(jxa jxaVar) {
        jxa newline;
        char cPeek = peek();
        if (cPeek == 0) {
            return null;
        }
        if (cPeek == '\n') {
            newline = parseNewline(jxaVar);
        } else if (cPeek == '!') {
            newline = parseBang();
        } else if (cPeek == '&') {
            newline = parseEntity();
        } else if (cPeek == '<') {
            newline = parseAutolink();
            if (newline == null) {
                newline = parseHtmlInline();
            }
        } else if (cPeek != '`') {
            switch (cPeek) {
                case '[':
                    newline = parseOpenBracket();
                    break;
                case '\\':
                    newline = parseBackslash();
                    break;
                case ']':
                    newline = parseCloseBracket();
                    break;
                default:
                    newline = !this.b.get(cPeek) ? parseString() : parseDelimiters(this.c.get(Character.valueOf(cPeek)), cPeek);
                    break;
            }
        } else {
            newline = parseBackticks();
        }
        if (newline != null) {
            return newline;
        }
        this.f++;
        return text(String.valueOf(cPeek));
    }

    private String parseLinkDestination() {
        int iScanLinkDestination = nu8.scanLinkDestination(this.e, this.f);
        if (iScanLinkDestination == -1) {
            return null;
        }
        String strSubstring = peek() == '<' ? this.e.substring(this.f + 1, iScanLinkDestination - 1) : this.e.substring(this.f, iScanLinkDestination);
        this.f = iScanLinkDestination;
        return hx4.unescapeString(strSubstring);
    }

    private String parseLinkTitle() {
        int iScanLinkTitle = nu8.scanLinkTitle(this.e, this.f);
        if (iScanLinkTitle == -1) {
            return null;
        }
        String strSubstring = this.e.substring(this.f + 1, iScanLinkTitle - 1);
        this.f = iScanLinkTitle;
        return hx4.unescapeString(strSubstring);
    }

    private jxa parseNewline(jxa jxaVar) {
        this.f++;
        if (jxaVar instanceof y0g) {
            y0g y0gVar = (y0g) jxaVar;
            if (y0gVar.getLiteral().endsWith(f.z)) {
                String literal = y0gVar.getLiteral();
                Matcher matcher = z.matcher(literal);
                int iEnd = matcher.find() ? matcher.end() - matcher.start() : 0;
                if (iEnd > 0) {
                    y0gVar.setLiteral(literal.substring(0, literal.length() - iEnd));
                }
                return iEnd >= 2 ? new g47() : new f8f();
            }
        }
        return new f8f();
    }

    private jxa parseOpenBracket() {
        int i2 = this.f;
        this.f = i2 + 1;
        y0g y0gVarText = text("[");
        addBracket(gb1.link(y0gVarText, i2, this.h, this.g));
        return y0gVarText;
    }

    private jxa parseString() {
        int i2 = this.f;
        int length = this.e.length();
        while (true) {
            int i3 = this.f;
            if (i3 == length || this.a.get(this.e.charAt(i3))) {
                break;
            }
            this.f++;
        }
        int i4 = this.f;
        if (i2 != i4) {
            return text(this.e, i2, i4);
        }
        return null;
    }

    private char peek() {
        if (this.f < this.e.length()) {
            return this.e.charAt(this.f);
        }
        return (char) 0;
    }

    private void processDelimiters(wy3 wy3Var) {
        boolean z2;
        HashMap map = new HashMap();
        wy3 wy3Var2 = this.g;
        while (wy3Var2 != null) {
            wy3 wy3Var3 = wy3Var2.e;
            if (wy3Var3 == wy3Var) {
                break;
            } else {
                wy3Var2 = wy3Var3;
            }
        }
        while (wy3Var2 != null) {
            char c = wy3Var2.b;
            xy3 xy3Var = this.c.get(Character.valueOf(c));
            if (!wy3Var2.d || xy3Var == null) {
                wy3Var2 = wy3Var2.f;
            } else {
                char openingCharacter = xy3Var.getOpeningCharacter();
                wy3 wy3Var4 = wy3Var2.e;
                int delimiterUse = 0;
                boolean z3 = false;
                while (true) {
                    if (wy3Var4 == null || wy3Var4 == wy3Var || wy3Var4 == map.get(Character.valueOf(c))) {
                        z2 = z3;
                        z3 = false;
                        break;
                    }
                    if (wy3Var4.c && wy3Var4.b == openingCharacter) {
                        delimiterUse = xy3Var.getDelimiterUse(wy3Var4, wy3Var2);
                        z3 = true;
                        if (delimiterUse > 0) {
                            z2 = true;
                            break;
                        }
                    }
                    wy3Var4 = wy3Var4.e;
                }
                if (z3) {
                    y0g y0gVar = wy3Var4.a;
                    y0g y0gVar2 = wy3Var2.a;
                    wy3Var4.g -= delimiterUse;
                    wy3Var2.g -= delimiterUse;
                    y0gVar.setLiteral(y0gVar.getLiteral().substring(0, y0gVar.getLiteral().length() - delimiterUse));
                    y0gVar2.setLiteral(y0gVar2.getLiteral().substring(0, y0gVar2.getLiteral().length() - delimiterUse));
                    removeDelimitersBetween(wy3Var4, wy3Var2);
                    mergeTextNodesBetweenExclusive(y0gVar, y0gVar2);
                    xy3Var.process(y0gVar, y0gVar2, delimiterUse);
                    if (wy3Var4.g == 0) {
                        removeDelimiterAndNode(wy3Var4);
                    }
                    if (wy3Var2.g == 0) {
                        wy3 wy3Var5 = wy3Var2.f;
                        removeDelimiterAndNode(wy3Var2);
                        wy3Var2 = wy3Var5;
                    }
                } else {
                    if (!z2) {
                        map.put(Character.valueOf(c), wy3Var2.e);
                        if (!wy3Var2.c) {
                            removeDelimiterKeepNode(wy3Var2);
                        }
                    }
                    wy3Var2 = wy3Var2.f;
                }
            }
        }
        while (true) {
            wy3 wy3Var6 = this.g;
            if (wy3Var6 == null || wy3Var6 == wy3Var) {
                return;
            } else {
                removeDelimiterKeepNode(wy3Var6);
            }
        }
    }

    private void removeDelimiter(wy3 wy3Var) {
        wy3 wy3Var2 = wy3Var.e;
        if (wy3Var2 != null) {
            wy3Var2.f = wy3Var.f;
        }
        wy3 wy3Var3 = wy3Var.f;
        if (wy3Var3 == null) {
            this.g = wy3Var2;
        } else {
            wy3Var3.e = wy3Var2;
        }
    }

    private void removeDelimiterAndNode(wy3 wy3Var) {
        wy3Var.a.unlink();
        removeDelimiter(wy3Var);
    }

    private void removeDelimiterKeepNode(wy3 wy3Var) {
        removeDelimiter(wy3Var);
    }

    private void removeDelimitersBetween(wy3 wy3Var, wy3 wy3Var2) {
        wy3 wy3Var3 = wy3Var2.e;
        while (wy3Var3 != null && wy3Var3 != wy3Var) {
            wy3 wy3Var4 = wy3Var3.e;
            removeDelimiterKeepNode(wy3Var3);
            wy3Var3 = wy3Var4;
        }
    }

    private void removeLastBracket() {
        this.h = this.h.d;
    }

    private a scanDelimiters(xy3 xy3Var, char c) {
        boolean z2;
        int i2 = this.f;
        boolean z3 = false;
        int i3 = 0;
        while (peek() == c) {
            i3++;
            this.f++;
        }
        if (i3 < xy3Var.getMinLength()) {
            this.f = i2;
            return null;
        }
        String strSubstring = i2 == 0 ? "\n" : this.e.substring(i2 - 1, i2);
        char cPeek = peek();
        String strValueOf = cPeek != 0 ? String.valueOf(cPeek) : "\n";
        Pattern pattern = o;
        boolean zMatches = pattern.matcher(strSubstring).matches();
        Pattern pattern2 = x;
        boolean zMatches2 = pattern2.matcher(strSubstring).matches();
        boolean zMatches3 = pattern.matcher(strValueOf).matches();
        boolean zMatches4 = pattern2.matcher(strValueOf).matches();
        boolean z4 = !zMatches4 && (!zMatches3 || zMatches2 || zMatches);
        boolean z5 = !zMatches2 && (!zMatches || zMatches4 || zMatches3);
        if (c == '_') {
            z2 = z4 && (!z5 || zMatches);
            if (z5 && (!z4 || zMatches3)) {
                z3 = true;
            }
        } else {
            boolean z6 = z4 && c == xy3Var.getOpeningCharacter();
            if (z5 && c == xy3Var.getClosingCharacter()) {
                z3 = true;
            }
            z2 = z6;
        }
        this.f = i2;
        return new a(i3, z2, z3);
    }

    private void spnl() {
        match(w);
    }

    private y0g text(String str, int i2, int i3) {
        return new y0g(str.substring(i2, i3));
    }

    public int a() {
        if (this.f < this.e.length() && this.e.charAt(this.f) == '[') {
            int i2 = this.f + 1;
            int iScanLinkLabelContent = nu8.scanLinkLabelContent(this.e, i2);
            int i3 = iScanLinkLabelContent - i2;
            if (iScanLinkLabelContent != -1 && i3 <= 999 && iScanLinkLabelContent < this.e.length() && this.e.charAt(iScanLinkLabelContent) == ']') {
                this.f = iScanLinkLabelContent + 1;
                return i3 + 2;
            }
        }
        return 0;
    }

    public void b(String str) {
        this.e = str;
        this.f = 0;
        this.g = null;
        this.h = null;
    }

    @Override // defpackage.cq7
    public void parse(String str, jxa jxaVar) {
        b(str.trim());
        jxa inline = null;
        while (true) {
            inline = parseInline(inline);
            if (inline == null) {
                processDelimiters(null);
                mergeChildTextNodes(jxaVar);
                return;
            }
            jxaVar.appendChild(inline);
        }
    }

    private y0g text(String str) {
        return new y0g(str);
    }
}
