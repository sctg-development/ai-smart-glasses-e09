package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class qqh {
    public static final String c = "WebvttCssParser";
    public static final String d = "{";
    public static final String e = "}";
    public static final String f = "color";
    public static final String g = "background-color";
    public static final String h = "font-family";
    public static final String i = "font-weight";
    public static final String j = "font-size";
    public static final String k = "ruby-position";
    public static final String l = "over";
    public static final String m = "under";
    public static final String n = "text-combine-upright";
    public static final String o = "all";
    public static final String p = "digits";
    public static final String q = "text-decoration";
    public static final String r = "bold";
    public static final String s = "underline";
    public static final String t = "font-style";
    public static final String u = "italic";
    public static final Pattern v = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern w = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final o0c a = new o0c();
    public final StringBuilder b = new StringBuilder();

    @l1b
    public static String a(o0c o0cVar, StringBuilder sb) {
        c(o0cVar);
        if (o0cVar.bytesLeft() == 0) {
            return null;
        }
        String identifier = parseIdentifier(o0cVar, sb);
        if (!identifier.isEmpty()) {
            return identifier;
        }
        return "" + ((char) o0cVar.readUnsignedByte());
    }

    private void applySelectorToStyle(rqh rqhVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = v.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                rqhVar.setTargetVoice((String) r80.checkNotNull(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrSplit = x8h.split(str, "\\.");
        String str2 = strArrSplit[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            rqhVar.setTargetTagName(str2.substring(0, iIndexOf2));
            rqhVar.setTargetId(str2.substring(iIndexOf2 + 1));
        } else {
            rqhVar.setTargetTagName(str2);
        }
        if (strArrSplit.length > 1) {
            rqhVar.setTargetClasses((String[]) x8h.nullSafeArrayCopyOfRange(strArrSplit, 1, strArrSplit.length));
        }
    }

    public static void b(o0c o0cVar) {
        while (!TextUtils.isEmpty(o0cVar.readLine())) {
        }
    }

    public static void c(o0c o0cVar) {
        while (true) {
            for (boolean z = true; o0cVar.bytesLeft() > 0 && z; z = false) {
                if (!maybeSkipWhitespace(o0cVar) && !maybeSkipComment(o0cVar)) {
                }
            }
            return;
        }
    }

    private static boolean maybeSkipComment(o0c o0cVar) {
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        byte[] data = o0cVar.getData();
        if (position + 2 > iLimit) {
            return false;
        }
        int i2 = position + 1;
        if (data[position] != 47) {
            return false;
        }
        int i3 = position + 2;
        if (data[i2] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= iLimit) {
                o0cVar.skipBytes(iLimit - o0cVar.getPosition());
                return true;
            }
            if (((char) data[i3]) == '*' && ((char) data[i4]) == '/') {
                i3 += 2;
                iLimit = i3;
            } else {
                i3 = i4;
            }
        }
    }

    private static boolean maybeSkipWhitespace(o0c o0cVar) {
        char cPeekCharAtPosition = peekCharAtPosition(o0cVar, o0cVar.getPosition());
        if (cPeekCharAtPosition != '\t' && cPeekCharAtPosition != '\n' && cPeekCharAtPosition != '\f' && cPeekCharAtPosition != '\r' && cPeekCharAtPosition != ' ') {
            return false;
        }
        o0cVar.skipBytes(1);
        return true;
    }

    private static void parseFontSize(String str, rqh rqhVar) {
        Matcher matcher = w.matcher(e80.toLowerCase(str));
        if (!matcher.matches()) {
            q49.w(c, "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) r80.checkNotNull(matcher.group(2));
        str2.hashCode();
        switch (str2) {
            case "%":
                rqhVar.setFontSizeUnit(3);
                break;
            case "em":
                rqhVar.setFontSizeUnit(2);
                break;
            case "px":
                rqhVar.setFontSizeUnit(1);
                break;
            default:
                throw new IllegalStateException();
        }
        rqhVar.setFontSize(Float.parseFloat((String) r80.checkNotNull(matcher.group(1))));
    }

    private static String parseIdentifier(o0c o0cVar, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        while (position < iLimit && !z) {
            char c2 = (char) o0cVar.getData()[position];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                position++;
                sb.append(c2);
            }
        }
        o0cVar.skipBytes(position - o0cVar.getPosition());
        return sb.toString();
    }

    @l1b
    private static String parsePropertyValue(o0c o0cVar, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int position = o0cVar.getPosition();
            String strA = a(o0cVar, sb);
            if (strA == null) {
                return null;
            }
            if (e.equals(strA) || ";".equals(strA)) {
                o0cVar.setPosition(position);
                z = true;
            } else {
                sb2.append(strA);
            }
        }
        return sb2.toString();
    }

    @l1b
    private static String parseSelector(o0c o0cVar, StringBuilder sb) {
        c(o0cVar);
        if (o0cVar.bytesLeft() < 5 || !"::cue".equals(o0cVar.readString(5))) {
            return null;
        }
        int position = o0cVar.getPosition();
        String strA = a(o0cVar, sb);
        if (strA == null) {
            return null;
        }
        if ("{".equals(strA)) {
            o0cVar.setPosition(position);
            return "";
        }
        String cueTarget = wja.c.equals(strA) ? readCueTarget(o0cVar) : null;
        if (wja.d.equals(a(o0cVar, sb))) {
            return cueTarget;
        }
        return null;
    }

    private static void parseStyleDeclaration(o0c o0cVar, rqh rqhVar, StringBuilder sb) {
        c(o0cVar);
        String identifier = parseIdentifier(o0cVar, sb);
        if (!identifier.isEmpty() && j9h.c.equals(a(o0cVar, sb))) {
            c(o0cVar);
            String propertyValue = parsePropertyValue(o0cVar, sb);
            if (propertyValue == null || propertyValue.isEmpty()) {
                return;
            }
            int position = o0cVar.getPosition();
            String strA = a(o0cVar, sb);
            if (!";".equals(strA)) {
                if (!e.equals(strA)) {
                    return;
                } else {
                    o0cVar.setPosition(position);
                }
            }
            if ("color".equals(identifier)) {
                rqhVar.setFontColor(y92.parseCssColor(propertyValue));
                return;
            }
            if (g.equals(identifier)) {
                rqhVar.setBackgroundColor(y92.parseCssColor(propertyValue));
                return;
            }
            boolean z = true;
            if (k.equals(identifier)) {
                if (l.equals(propertyValue)) {
                    rqhVar.setRubyPosition(1);
                    return;
                } else {
                    if (m.equals(propertyValue)) {
                        rqhVar.setRubyPosition(2);
                        return;
                    }
                    return;
                }
            }
            if (n.equals(identifier)) {
                if (!"all".equals(propertyValue) && !propertyValue.startsWith(p)) {
                    z = false;
                }
                rqhVar.setCombineUpright(z);
                return;
            }
            if (q.equals(identifier)) {
                if ("underline".equals(propertyValue)) {
                    rqhVar.setUnderline(true);
                    return;
                }
                return;
            }
            if (h.equals(identifier)) {
                rqhVar.setFontFamily(propertyValue);
                return;
            }
            if (i.equals(identifier)) {
                if ("bold".equals(propertyValue)) {
                    rqhVar.setBold(true);
                }
            } else if (t.equals(identifier)) {
                if ("italic".equals(propertyValue)) {
                    rqhVar.setItalic(true);
                }
            } else if (j.equals(identifier)) {
                parseFontSize(propertyValue, rqhVar);
            }
        }
    }

    private static char peekCharAtPosition(o0c o0cVar, int i2) {
        return (char) o0cVar.getData()[i2];
    }

    private static String readCueTarget(o0c o0cVar) {
        int position = o0cVar.getPosition();
        int iLimit = o0cVar.limit();
        boolean z = false;
        while (position < iLimit && !z) {
            int i2 = position + 1;
            z = ((char) o0cVar.getData()[position]) == ')';
            position = i2;
        }
        return o0cVar.readString((position - 1) - o0cVar.getPosition()).trim();
    }

    public List<rqh> parseBlock(o0c o0cVar) {
        this.b.setLength(0);
        int position = o0cVar.getPosition();
        b(o0cVar);
        this.a.reset(o0cVar.getData(), o0cVar.getPosition());
        this.a.setPosition(position);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String selector = parseSelector(this.a, this.b);
            if (selector == null || !"{".equals(a(this.a, this.b))) {
                return arrayList;
            }
            rqh rqhVar = new rqh();
            applySelectorToStyle(rqhVar, selector);
            String str = null;
            boolean z = false;
            while (!z) {
                int position2 = this.a.getPosition();
                String strA = a(this.a, this.b);
                boolean z2 = strA == null || e.equals(strA);
                if (!z2) {
                    this.a.setPosition(position2);
                    parseStyleDeclaration(this.a, rqhVar, this.b);
                }
                str = strA;
                z = z2;
            }
            if (e.equals(str)) {
                arrayList.add(rqhVar);
            }
        }
    }
}
