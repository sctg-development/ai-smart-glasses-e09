package defpackage;

import android.text.Layout;
import com.blankj.utilcode.util.f;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class jtg implements xpf {
    public static final int b = 1;
    public static final String c = "TtmlParser";
    public static final String d = "http://www.w3.org/ns/ttml#parameter";
    public static final String e = "begin";
    public static final String f = "dur";
    public static final String g = "end";
    public static final String h = "style";
    public static final String i = "region";
    public static final String j = "backgroundImage";
    public static final int r = 30;
    public static final int t = 15;
    public final XmlPullParserFactory a;
    public static final Pattern k = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern l = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern m = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern n = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern o = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern p = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern q = Pattern.compile("^(\\d+) (\\d+)$");
    public static final a s = new a(30.0f, 1, 1);

    public static final class a {
        public final float a;
        public final int b;
        public final int c;

        public a(float f, int i, int i2) {
            this.a = f;
            this.b = i;
            this.c = i2;
        }
    }

    public static final class b {
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public jtg() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    private static mtg createIfNull(@l1b mtg mtgVar) {
        return mtgVar == null ? new mtg() : mtgVar;
    }

    private static boolean isSupportedTag(String str) {
        return str.equals(itg.n) || str.equals(itg.o) || str.equals("body") || str.equals(itg.q) || str.equals("p") || str.equals(itg.s) || str.equals("br") || str.equals("style") || str.equals(itg.v) || str.equals(itg.w) || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals(itg.B);
    }

    @l1b
    private static Layout.Alignment parseAlignment(String str) {
        String lowerCase = e80.toLowerCase(str);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int parseCellRows(XmlPullParser xmlPullParser, int i2) {
        String attributeValue = xmlPullParser.getAttributeValue(d, "cellResolution");
        if (attributeValue == null) {
            return i2;
        }
        Matcher matcher = q.matcher(attributeValue);
        if (!matcher.matches()) {
            q49.w(c, "Ignoring malformed cell resolution: " + attributeValue);
            return i2;
        }
        boolean z = true;
        try {
            int i3 = Integer.parseInt((String) r80.checkNotNull(matcher.group(1)));
            int i4 = Integer.parseInt((String) r80.checkNotNull(matcher.group(2)));
            if (i3 == 0 || i4 == 0) {
                z = false;
            }
            r80.checkArgument(z, "Invalid cell resolution " + i3 + f.z + i4);
            return i4;
        } catch (NumberFormatException unused) {
            q49.w(c, "Ignoring malformed cell resolution: " + attributeValue);
            return i2;
        }
    }

    private static void parseFontSize(String str, mtg mtgVar) throws ppf {
        Matcher matcher;
        String[] strArrSplit = x8h.split(str, "\\s+");
        if (strArrSplit.length == 1) {
            matcher = m.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                throw new ppf("Invalid number of entries for fontSize: " + strArrSplit.length + ".");
            }
            matcher = m.matcher(strArrSplit[1]);
            q49.w(c, "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new ppf("Invalid expression for fontSize: '" + str + "'.");
        }
        String str2 = (String) r80.checkNotNull(matcher.group(3));
        str2.hashCode();
        switch (str2) {
            case "%":
                mtgVar.setFontSizeUnit(3);
                break;
            case "em":
                mtgVar.setFontSizeUnit(2);
                break;
            case "px":
                mtgVar.setFontSizeUnit(1);
                break;
            default:
                throw new ppf("Invalid unit for fontSize: '" + str2 + "'.");
        }
        mtgVar.setFontSize(Float.parseFloat((String) r80.checkNotNull(matcher.group(1))));
    }

    private static a parseFrameAndTickRates(XmlPullParser xmlPullParser) {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue(d, "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue(d, "frameRateMultiplier");
        if (attributeValue2 != null) {
            String[] strArrSplit = x8h.split(attributeValue2, f.z);
            r80.checkArgument(strArrSplit.length == 2, "frameRateMultiplier doesn't have 2 parts");
            f2 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f2 = 1.0f;
        }
        a aVar = s;
        int i3 = aVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue(d, "subFrameRate");
        if (attributeValue3 != null) {
            i3 = Integer.parseInt(attributeValue3);
        }
        int i4 = aVar.c;
        String attributeValue4 = xmlPullParser.getAttributeValue(d, "tickRate");
        if (attributeValue4 != null) {
            i4 = Integer.parseInt(attributeValue4);
        }
        return new a(i2 * f2, i3, i4);
    }

    private static Map<String, mtg> parseHeader(XmlPullParser xmlPullParser, Map<String, mtg> map, int i2, @l1b b bVar, Map<String, ktg> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "style")) {
                String attributeValue = a0i.getAttributeValue(xmlPullParser, "style");
                mtg styleAttributes = parseStyleAttributes(xmlPullParser, new mtg());
                if (attributeValue != null) {
                    for (String str : parseStyleIds(attributeValue)) {
                        styleAttributes.chain(map.get(str));
                    }
                }
                String id = styleAttributes.getId();
                if (id != null) {
                    map.put(id, styleAttributes);
                }
            } else if (a0i.isStartTag(xmlPullParser, "region")) {
                ktg regionAttributes = parseRegionAttributes(xmlPullParser, i2, bVar, map);
                if (regionAttributes != null) {
                    map2.put(regionAttributes.a, regionAttributes);
                }
            } else if (a0i.isStartTag(xmlPullParser, "metadata")) {
                parseMetadata(xmlPullParser, map3);
            }
        } while (!a0i.isEndTag(xmlPullParser, itg.o));
        return map;
    }

    private static void parseMetadata(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String attributeValue;
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "image") && (attributeValue = a0i.getAttributeValue(xmlPullParser, "id")) != null) {
                map.put(attributeValue, xmlPullParser.nextText());
            }
        } while (!a0i.isEndTag(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:6:0x0039  */
    private static itg parseNode(XmlPullParser xmlPullParser, @l1b itg itgVar, Map<String, ktg> map, a aVar) throws ppf {
        long j2;
        long j3;
        int attributeCount = xmlPullParser.getAttributeCount();
        mtg styleAttributes = parseStyleAttributes(xmlPullParser, null);
        String strSubstring = null;
        String str = "";
        long timeExpression = ij1.b;
        long timeExpression2 = ij1.b;
        long timeExpression3 = ij1.b;
        String[] strArr = null;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlPullParser.getAttributeName(i2);
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            attributeName.hashCode();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    break;
                case "dur":
                    timeExpression3 = parseTimeExpression(attributeValue, aVar);
                    break;
                case "end":
                    timeExpression2 = parseTimeExpression(attributeValue, aVar);
                    break;
                case "begin":
                    timeExpression = parseTimeExpression(attributeValue, aVar);
                    break;
                case "style":
                    String[] styleIds = parseStyleIds(attributeValue);
                    if (styleIds.length > 0) {
                        strArr = styleIds;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
        }
        if (itgVar != null) {
            long j4 = itgVar.d;
            j2 = ij1.b;
            if (j4 != ij1.b) {
                if (timeExpression != ij1.b) {
                    timeExpression += j4;
                }
                if (timeExpression2 != ij1.b) {
                    timeExpression2 += j4;
                }
            }
        } else {
            j2 = ij1.b;
        }
        long j5 = timeExpression;
        if (timeExpression2 != j2) {
            j3 = timeExpression2;
        } else if (timeExpression3 != j2) {
            j3 = j5 + timeExpression3;
        } else if (itgVar != null) {
            long j6 = itgVar.e;
            if (j6 != j2) {
                j3 = j6;
            } else {
                j3 = timeExpression2;
            }
        } else {
            j3 = timeExpression2;
        }
        return itg.buildNode(xmlPullParser.getName(), j5, j3, styleAttributes, strArr, str, strSubstring, itgVar);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:90:0x0239  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @l1b
    private static ktg parseRegionAttributes(XmlPullParser xmlPullParser, int i2, @l1b b bVar, Map<String, mtg> map) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        int i4;
        float f7;
        String attributeValue;
        mtg mtgVar;
        String attributeValue2;
        mtg mtgVar2;
        int i5 = 1;
        String attributeValue3 = a0i.getAttributeValue(xmlPullParser, "id");
        if (attributeValue3 == null) {
            return null;
        }
        String attributeValue4 = a0i.getAttributeValue(xmlPullParser, "origin");
        if (attributeValue4 == null && (attributeValue2 = a0i.getAttributeValue(xmlPullParser, "style")) != null && (mtgVar2 = map.get(attributeValue2)) != null) {
            attributeValue4 = mtgVar2.getOrigin();
        }
        if (attributeValue4 != null) {
            Matcher matcher = o.matcher(attributeValue4);
            Matcher matcher2 = p.matcher(attributeValue4);
            if (matcher.matches()) {
                try {
                    f3 = Float.parseFloat((String) r80.checkNotNull(matcher.group(1))) / 100.0f;
                    f2 = Float.parseFloat((String) r80.checkNotNull(matcher.group(2))) / 100.0f;
                } catch (NumberFormatException unused) {
                    q49.w(c, "Ignoring region with malformed origin: " + attributeValue4);
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    q49.w(c, "Ignoring region with unsupported origin: " + attributeValue4);
                    return null;
                }
                if (bVar == null) {
                    q49.w(c, "Ignoring region with missing tts:extent: " + attributeValue4);
                    return null;
                }
                try {
                    int i6 = Integer.parseInt((String) r80.checkNotNull(matcher2.group(1)));
                    int i7 = Integer.parseInt((String) r80.checkNotNull(matcher2.group(2)));
                    float f8 = i6 / bVar.a;
                    f2 = i7 / bVar.b;
                    f3 = f8;
                } catch (NumberFormatException unused2) {
                    q49.w(c, "Ignoring region with malformed origin: " + attributeValue4);
                    return null;
                }
            }
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        String attributeValue5 = a0i.getAttributeValue(xmlPullParser, itg.G);
        if (attributeValue5 == null && (attributeValue = a0i.getAttributeValue(xmlPullParser, "style")) != null && (mtgVar = map.get(attributeValue)) != null) {
            attributeValue5 = mtgVar.getExtent();
        }
        if (attributeValue5 != null) {
            Matcher matcher3 = o.matcher(attributeValue5);
            Matcher matcher4 = p.matcher(attributeValue5);
            if (matcher3.matches()) {
                try {
                    f7 = Float.parseFloat((String) r80.checkNotNull(matcher3.group(1))) / 100.0f;
                    f4 = Float.parseFloat((String) r80.checkNotNull(matcher3.group(2))) / 100.0f;
                } catch (NumberFormatException unused3) {
                    q49.w(c, "Ignoring region with malformed extent: " + attributeValue4);
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    q49.w(c, "Ignoring region with unsupported extent: " + attributeValue4);
                    return null;
                }
                if (bVar == null) {
                    q49.w(c, "Ignoring region with missing tts:extent: " + attributeValue4);
                    return null;
                }
                try {
                    int i8 = Integer.parseInt((String) r80.checkNotNull(matcher4.group(1)));
                    int i9 = Integer.parseInt((String) r80.checkNotNull(matcher4.group(2)));
                    float f9 = i8 / bVar.a;
                    f4 = i9 / bVar.b;
                    f7 = f9;
                } catch (NumberFormatException unused4) {
                    q49.w(c, "Ignoring region with malformed extent: " + attributeValue4);
                    return null;
                }
            }
            f5 = f7;
        } else {
            f4 = 1.0f;
            f5 = 1.0f;
        }
        String attributeValue6 = a0i.getAttributeValue(xmlPullParser, itg.H);
        if (attributeValue6 != null) {
            String lowerCase = e80.toLowerCase(attributeValue6);
            lowerCase.hashCode();
            if (lowerCase.equals(itg.n0)) {
                f6 = f2 + (f4 / 2.0f);
                i3 = 1;
            } else if (lowerCase.equals(itg.e0)) {
                f6 = f2 + f4;
                i3 = 2;
            } else {
                f6 = f2;
                i3 = 0;
            }
        } else {
            f6 = f2;
            i3 = 0;
        }
        float f10 = 1.0f / i2;
        String attributeValue7 = a0i.getAttributeValue(xmlPullParser, itg.U);
        if (attributeValue7 != null) {
            String lowerCase2 = e80.toLowerCase(attributeValue7);
            lowerCase2.hashCode();
            byte b2 = -1;
            switch (lowerCase2.hashCode()) {
                case 3694:
                    if (lowerCase2.equals("tb")) {
                        b2 = 0;
                    }
                    break;
                case 3553396:
                    if (lowerCase2.equals(itg.u0)) {
                        b2 = 1;
                    }
                    break;
                case 3553576:
                    if (lowerCase2.equals(itg.v0)) {
                        b2 = 2;
                    }
                    break;
            }
            switch (b2) {
                case 0:
                case 1:
                    i4 = 2;
                    break;
                default:
                    i5 = Integer.MIN_VALUE;
                case 2:
                    i4 = i5;
                    break;
            }
        } else {
            i5 = Integer.MIN_VALUE;
            i4 = i5;
        }
        return new ktg(attributeValue3, f3, f6, 0, i3, f5, f4, 1, f10, i4);
    }

    private static float parseShear(String str) {
        Matcher matcher = n.matcher(str);
        if (!matcher.matches()) {
            q49.w(c, "Invalid value for shear: " + str);
            return Float.MAX_VALUE;
        }
        try {
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat((String) r80.checkNotNull(matcher.group(1)))));
        } catch (NumberFormatException e2) {
            q49.w(c, "Failed to parse shear: " + str, e2);
            return Float.MAX_VALUE;
        }
    }

    private static mtg parseStyleAttributes(XmlPullParser xmlPullParser, mtg mtgVar) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeValue = xmlPullParser.getAttributeValue(i2);
            String attributeName = xmlPullParser.getAttributeName(i2);
            attributeName.hashCode();
            switch (attributeName) {
                case "fontStyle":
                    mtgVar = createIfNull(mtgVar).setItalic("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "extent":
                    mtgVar = createIfNull(mtgVar).setExtent(attributeValue);
                    break;
                case "fontFamily":
                    mtgVar = createIfNull(mtgVar).setFontFamily(attributeValue);
                    break;
                case "textAlign":
                    mtgVar = createIfNull(mtgVar).setTextAlign(parseAlignment(attributeValue));
                    break;
                case "origin":
                    mtgVar = createIfNull(mtgVar).setOrigin(attributeValue);
                    break;
                case "textDecoration":
                    String lowerCase = e80.toLowerCase(attributeValue);
                    lowerCase.hashCode();
                    switch (lowerCase) {
                        case "nounderline":
                            mtgVar = createIfNull(mtgVar).setUnderline(false);
                            break;
                        case "underline":
                            mtgVar = createIfNull(mtgVar).setUnderline(true);
                            break;
                        case "nolinethrough":
                            mtgVar = createIfNull(mtgVar).setLinethrough(false);
                            break;
                        case "linethrough":
                            mtgVar = createIfNull(mtgVar).setLinethrough(true);
                            break;
                    }
                    break;
                case "fontWeight":
                    mtgVar = createIfNull(mtgVar).setBold("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "id":
                    if (!"style".equals(xmlPullParser.getName())) {
                        break;
                    } else {
                        mtgVar = createIfNull(mtgVar).setId(attributeValue);
                        break;
                    }
                    break;
                case "ruby":
                    String lowerCase2 = e80.toLowerCase(attributeValue);
                    lowerCase2.hashCode();
                    switch (lowerCase2) {
                        case "baseContainer":
                        case "base":
                            mtgVar = createIfNull(mtgVar).setRubyType(2);
                            break;
                        case "container":
                            mtgVar = createIfNull(mtgVar).setRubyType(1);
                            break;
                        case "delimiter":
                            mtgVar = createIfNull(mtgVar).setRubyType(4);
                            break;
                        case "textContainer":
                        case "text":
                            mtgVar = createIfNull(mtgVar).setRubyType(3);
                            break;
                    }
                    break;
                case "color":
                    mtgVar = createIfNull(mtgVar);
                    try {
                        mtgVar.setFontColor(y92.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        q49.w(c, "Failed parsing color value: " + attributeValue);
                        break;
                    }
                    break;
                case "shear":
                    mtgVar = createIfNull(mtgVar).setShearPercentage(parseShear(attributeValue));
                    break;
                case "textCombine":
                    String lowerCase3 = e80.toLowerCase(attributeValue);
                    lowerCase3.hashCode();
                    if (!lowerCase3.equals("all")) {
                        if (lowerCase3.equals("none")) {
                            mtgVar = createIfNull(mtgVar).setTextCombine(false);
                        }
                        break;
                    } else {
                        mtgVar = createIfNull(mtgVar).setTextCombine(true);
                        break;
                    }
                    break;
                case "fontSize":
                    try {
                        mtgVar = createIfNull(mtgVar);
                        parseFontSize(attributeValue, mtgVar);
                        break;
                    } catch (ppf unused2) {
                        q49.w(c, "Failed parsing fontSize value: " + attributeValue);
                        break;
                    }
                    break;
                case "textEmphasis":
                    mtgVar = createIfNull(mtgVar).setTextEmphasis(b2g.parse(attributeValue));
                    break;
                case "rubyPosition":
                    String lowerCase4 = e80.toLowerCase(attributeValue);
                    lowerCase4.hashCode();
                    if (!lowerCase4.equals(itg.d0)) {
                        if (lowerCase4.equals(itg.e0)) {
                            mtgVar = createIfNull(mtgVar).setRubyPosition(2);
                        }
                        break;
                    } else {
                        mtgVar = createIfNull(mtgVar).setRubyPosition(1);
                        break;
                    }
                    break;
                case "backgroundColor":
                    mtgVar = createIfNull(mtgVar);
                    try {
                        mtgVar.setBackgroundColor(y92.parseTtmlColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused3) {
                        q49.w(c, "Failed parsing background value: " + attributeValue);
                        break;
                    }
                    break;
                case "multiRowAlign":
                    mtgVar = createIfNull(mtgVar).setMultiRowAlign(parseAlignment(attributeValue));
                    break;
            }
        }
        return mtgVar;
    }

    private static String[] parseStyleIds(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : x8h.split(strTrim, "\\s+");
    }

    private static long parseTimeExpression(String str, a aVar) throws ppf {
        double d2;
        double d3;
        byte b2 = 4;
        Matcher matcher = k.matcher(str);
        if (matcher.matches()) {
            double d4 = (Long.parseLong((String) r80.checkNotNull(matcher.group(1))) * 3600) + (Long.parseLong((String) r80.checkNotNull(matcher.group(2))) * 60) + Long.parseLong((String) r80.checkNotNull(matcher.group(3)));
            String strGroup = matcher.group(4);
            double d5 = d4 + (strGroup != null ? Double.parseDouble(strGroup) : 0.0d);
            String strGroup2 = matcher.group(5);
            double d6 = d5 + (strGroup2 != null ? Long.parseLong(strGroup2) / aVar.a : 0.0d);
            String strGroup3 = matcher.group(6);
            return (long) ((d6 + (strGroup3 != null ? (Long.parseLong(strGroup3) / ((double) aVar.b)) / ((double) aVar.a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = l.matcher(str);
        if (!matcher2.matches()) {
            throw new ppf("Malformed time expression: " + str);
        }
        double d7 = Double.parseDouble((String) r80.checkNotNull(matcher2.group(1)));
        String str2 = (String) r80.checkNotNull(matcher2.group(2));
        str2.hashCode();
        switch (str2.hashCode()) {
            case 102:
                b2 = !str2.equals("f") ? (byte) -1 : (byte) 0;
                break;
            case 104:
                b2 = !str2.equals(w32.g) ? (byte) -1 : (byte) 1;
                break;
            case 109:
                b2 = !str2.equals("m") ? (byte) -1 : (byte) 2;
                break;
            case 116:
                b2 = !str2.equals("t") ? (byte) -1 : (byte) 3;
                break;
            case 3494:
                if (!str2.equals("ms")) {
                    b2 = -1;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                d2 = aVar.a;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            case 1:
                d3 = 3600.0d;
                break;
            case 2:
                d3 = 60.0d;
                break;
            case 3:
                d2 = aVar.c;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            case 4:
                d2 = 1000.0d;
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            default:
                return (long) (d7 * 1000000.0d);
        }
        d7 *= d3;
        return (long) (d7 * 1000000.0d);
    }

    @l1b
    private static b parseTtsExtent(XmlPullParser xmlPullParser) {
        String attributeValue = a0i.getAttributeValue(xmlPullParser, itg.G);
        if (attributeValue == null) {
            return null;
        }
        Matcher matcher = p.matcher(attributeValue);
        if (!matcher.matches()) {
            q49.w(c, "Ignoring non-pixel tts extent: " + attributeValue);
            return null;
        }
        try {
            return new b(Integer.parseInt((String) r80.checkNotNull(matcher.group(1))), Integer.parseInt((String) r80.checkNotNull(matcher.group(2))));
        } catch (NumberFormatException unused) {
            q49.w(c, "Ignoring malformed tts extent: " + attributeValue);
            return null;
        }
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        cr8.toCuesWithTiming(parseToLegacySubtitle(bArr, i2, i3), bVar, qu2Var);
    }

    @Override // defpackage.xpf
    public npf parseToLegacySubtitle(byte[] bArr, int i2, int i3) {
        char c2;
        a aVar;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new ktg(""));
            b ttsExtent = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            a frameAndTickRates = s;
            ntg ntgVar = null;
            int i4 = 0;
            int cellRows = 15;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                itg itgVar = (itg) arrayDeque.peek();
                if (i4 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if (itg.n.equals(name)) {
                            frameAndTickRates = parseFrameAndTickRates(xmlPullParserNewPullParser);
                            c2 = 15;
                            cellRows = parseCellRows(xmlPullParserNewPullParser, 15);
                            ttsExtent = parseTtsExtent(xmlPullParserNewPullParser);
                        } else {
                            c2 = 15;
                        }
                        b bVar = ttsExtent;
                        a aVar2 = frameAndTickRates;
                        int i5 = cellRows;
                        if (isSupportedTag(name)) {
                            if (itg.o.equals(name)) {
                                aVar = aVar2;
                                parseHeader(xmlPullParserNewPullParser, map, i5, bVar, map2, map3);
                            } else {
                                aVar = aVar2;
                                try {
                                    itg node = parseNode(xmlPullParserNewPullParser, itgVar, map2, aVar);
                                    arrayDeque.push(node);
                                    if (itgVar != null) {
                                        itgVar.addChild(node);
                                    }
                                } catch (ppf e2) {
                                    q49.w(c, "Suppressing parser error", e2);
                                    i4++;
                                }
                            }
                            frameAndTickRates = aVar;
                            ttsExtent = bVar;
                            cellRows = i5;
                        } else {
                            q49.i(c, "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            i4++;
                            frameAndTickRates = aVar2;
                            ttsExtent = bVar;
                            cellRows = i5;
                        }
                    } else if (eventType == 4) {
                        ((itg) r80.checkNotNull(itgVar)).addChild(itg.buildTextNode(xmlPullParserNewPullParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlPullParserNewPullParser.getName().equals(itg.n)) {
                            ntgVar = new ntg((itg) r80.checkNotNull((itg) arrayDeque.peek()), map, map2, map3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i4++;
                } else if (eventType == 3) {
                    i4--;
                }
                xmlPullParserNewPullParser.next();
            }
            return (npf) r80.checkNotNull(ntgVar);
        } catch (IOException e3) {
            throw new IllegalStateException("Unexpected error when reading input.", e3);
        } catch (XmlPullParserException e4) {
            throw new IllegalStateException("Unable to decode source", e4);
        }
    }
}
