package defpackage;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.arthenica.ffmpegkit.MediaInformation;
import com.blankj.utilcode.util.f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class tqh {
    public static final int A = 2;
    public static final float B = 0.5f;
    public static final String C = "WebvttCueParser";
    public static final Map<String, Integer> D;
    public static final Map<String, Integer> E;
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final Pattern f = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*)?$");
    public static final Pattern g = Pattern.compile("(\\S+?):(\\S+)");
    public static final char h = '<';
    public static final char i = '>';
    public static final char j = '/';
    public static final char k = '&';
    public static final char l = ';';
    public static final char m = ' ';
    public static final String n = "lt";
    public static final String o = "gt";
    public static final String p = "amp";
    public static final String q = "nbsp";
    public static final String r = "b";
    public static final String s = "c";
    public static final String t = "i";
    public static final String u = "lang";
    public static final String v = "ruby";
    public static final String w = "rt";
    public static final String x = "u";
    public static final String y = "v";
    public static final int z = 1;

    public static class b {
        public static final Comparator<b> c = new Comparator() { // from class: uqh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return tqh.b.lambda$static$0((tqh.b) obj, (tqh.b) obj2);
            }
        };
        public final c a;
        public final int b;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$static$0(b bVar, b bVar2) {
            return Integer.compare(bVar.a.b, bVar2.a.b);
        }

        private b(c cVar, int i) {
            this.a = cVar;
            this.b = i;
        }
    }

    public static final class c {
        public final String a;
        public final int b;
        public final String c;
        public final Set<String> d;

        private c(String str, int i, String str2, Set<String> set) {
            this.b = i;
            this.a = str;
            this.c = str2;
            this.d = set;
        }

        public static c buildStartTag(String str, int i) {
            String str2;
            String strTrim = str.trim();
            r80.checkArgument(!strTrim.isEmpty());
            int iIndexOf = strTrim.indexOf(f.z);
            if (iIndexOf == -1) {
                str2 = "";
            } else {
                String strTrim2 = strTrim.substring(iIndexOf).trim();
                strTrim = strTrim.substring(0, iIndexOf);
                str2 = strTrim2;
            }
            String[] strArrSplit = x8h.split(strTrim, "\\.");
            String str3 = strArrSplit[0];
            HashSet hashSet = new HashSet();
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                hashSet.add(strArrSplit[i2]);
            }
            return new c(str3, i, str2, hashSet);
        }

        public static c buildWholeCueVirtualTag() {
            return new c("", 0, "", Collections.emptySet());
        }
    }

    public static final class d implements Comparable<d> {
        public final int a;
        public final rqh b;

        public d(int i, rqh rqhVar) {
            this.a = i;
            this.b = rqhVar;
        }

        @Override // java.lang.Comparable
        public int compareTo(d dVar) {
            return Integer.compare(this.a, dVar.a);
        }
    }

    public static final class e {
        public CharSequence c;
        public long a = 0;
        public long b = 0;
        public int d = 2;
        public float e = -3.4028235E38f;
        public int f = 1;
        public int g = 0;
        public float h = -3.4028235E38f;
        public int i = Integer.MIN_VALUE;
        public float j = 1.0f;
        public int k = Integer.MIN_VALUE;

        private static float computeLine(float f, int i) {
            if (f != -3.4028235E38f && i == 0 && (f < 0.0f || f > 1.0f)) {
                return 1.0f;
            }
            if (f != -3.4028235E38f) {
                return f;
            }
            return i == 0 ? 1.0f : -3.4028235E38f;
        }

        @l1b
        private static Layout.Alignment convertTextAlignment(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            q49.w(tqh.C, "Unknown textAlignment: " + i);
                            return null;
                        }
                    }
                }
                return Layout.Alignment.ALIGN_OPPOSITE;
            }
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float deriveMaxSize(int i, float f) {
            if (i == 0) {
                return 1.0f - f;
            }
            if (i == 1) {
                return f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
            }
            if (i == 2) {
                return f;
            }
            throw new IllegalStateException(String.valueOf(i));
        }

        private static float derivePosition(int i) {
            if (i != 4) {
                return i != 5 ? 0.5f : 1.0f;
            }
            return 0.0f;
        }

        private static int derivePositionAnchor(int i) {
            if (i == 1) {
                return 0;
            }
            if (i == 3) {
                return 2;
            }
            if (i != 4) {
                return i != 5 ? 1 : 2;
            }
            return 0;
        }

        public sqh build() {
            return new sqh(toCueBuilder().build(), this.a, this.b);
        }

        public d93.c toCueBuilder() {
            float fDerivePosition = this.h;
            if (fDerivePosition == -3.4028235E38f) {
                fDerivePosition = derivePosition(this.d);
            }
            int iDerivePositionAnchor = this.i;
            if (iDerivePositionAnchor == Integer.MIN_VALUE) {
                iDerivePositionAnchor = derivePositionAnchor(this.d);
            }
            d93.c verticalType = new d93.c().setTextAlignment(convertTextAlignment(this.d)).setLine(computeLine(this.e, this.f), this.f).setLineAnchor(this.g).setPosition(fDerivePosition).setPositionAnchor(iDerivePositionAnchor).setSize(Math.min(this.j, deriveMaxSize(iDerivePositionAnchor, fDerivePosition))).setVerticalType(this.k);
            CharSequence charSequence = this.c;
            if (charSequence != null) {
                verticalType.setText(charSequence);
            }
            return verticalType;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        D = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        E = Collections.unmodifiableMap(map2);
    }

    public static d93.c a(String str) {
        e eVar = new e();
        parseCueSettingsList(str, eVar);
        return eVar.toCueBuilder();
    }

    private static void applyDefaultColors(SpannableStringBuilder spannableStringBuilder, Set<String> set, int i2, int i3) {
        for (String str : set) {
            Map<String, Integer> map = D;
            if (map.containsKey(str)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str).intValue()), i2, i3, 33);
            } else {
                Map<String, Integer> map2 = E;
                if (map2.containsKey(str)) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str).intValue()), i2, i3, 33);
                }
            }
        }
    }

    private static void applyEntity(String str, SpannableStringBuilder spannableStringBuilder) {
        str.hashCode();
        switch (str) {
            case "gt":
                spannableStringBuilder.append('>');
                break;
            case "lt":
                spannableStringBuilder.append('<');
                break;
            case "amp":
                spannableStringBuilder.append('&');
                break;
            case "nbsp":
                spannableStringBuilder.append(' ');
                break;
            default:
                q49.w(C, "ignoring unsupported entity: '&" + str + ";'");
                break;
        }
    }

    private static void applyRubySpans(SpannableStringBuilder spannableStringBuilder, @l1b String str, c cVar, List<b> list, List<rqh> list2) {
        int rubyPosition = getRubyPosition(list2, str, cVar);
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        Collections.sort(arrayList, b.c);
        int i2 = cVar.b;
        int length = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (w.equals(((b) arrayList.get(i3)).a.a)) {
                b bVar = (b) arrayList.get(i3);
                int iFirstKnownRubyPosition = firstKnownRubyPosition(getRubyPosition(list2, str, bVar.a), rubyPosition, 1);
                int i4 = bVar.a.b - length;
                int i5 = bVar.b - length;
                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i4, i5);
                spannableStringBuilder.delete(i4, i5);
                spannableStringBuilder.setSpan(new cud(charSequenceSubSequence.toString(), iFirstKnownRubyPosition), i2, i4, 33);
                length += charSequenceSubSequence.length();
                i2 = i4;
            }
        }
    }

    private static void applySpansForTag(@l1b String str, c cVar, List<b> list, SpannableStringBuilder spannableStringBuilder, List<rqh> list2) {
        int i2 = cVar.b;
        int length = spannableStringBuilder.length();
        String str2 = cVar.a;
        str2.hashCode();
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i2, length, 33);
                break;
            case "c":
                applyDefaultColors(spannableStringBuilder, cVar.d, i2, length);
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i2, length, 33);
                break;
            case "v":
                applyVoiceSpan(spannableStringBuilder, cVar.c, i2, length);
                break;
            case "ruby":
                applyRubySpans(spannableStringBuilder, str, cVar, list, list2);
                break;
            default:
                return;
        }
        List<d> applicableStyles = getApplicableStyles(list2, str, cVar);
        for (int i3 = 0; i3 < applicableStyles.size(); i3++) {
            applyStyleToText(spannableStringBuilder, applicableStyles.get(i3).b, i2, length);
        }
    }

    private static void applyStyleToText(SpannableStringBuilder spannableStringBuilder, rqh rqhVar, int i2, int i3) {
        if (rqhVar == null) {
            return;
        }
        if (rqhVar.getStyle() != -1) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new StyleSpan(rqhVar.getStyle()), i2, i3, 33);
        }
        if (rqhVar.isLinethrough()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
        if (rqhVar.isUnderline()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i2, i3, 33);
        }
        if (rqhVar.hasFontColor()) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new ForegroundColorSpan(rqhVar.getFontColor()), i2, i3, 33);
        }
        if (rqhVar.hasBackgroundColor()) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new BackgroundColorSpan(rqhVar.getBackgroundColor()), i2, i3, 33);
        }
        if (rqhVar.getFontFamily() != null) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new TypefaceSpan(rqhVar.getFontFamily()), i2, i3, 33);
        }
        int fontSizeUnit = rqhVar.getFontSizeUnit();
        if (fontSizeUnit == 1) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new AbsoluteSizeSpan((int) rqhVar.getFontSize(), true), i2, i3, 33);
        } else if (fontSizeUnit == 2) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(rqhVar.getFontSize()), i2, i3, 33);
        } else if (fontSizeUnit == 3) {
            gaf.addOrReplaceSpan(spannableStringBuilder, new RelativeSizeSpan(rqhVar.getFontSize() / 100.0f), i2, i3, 33);
        }
        if (rqhVar.getCombineUpright()) {
            spannableStringBuilder.setSpan(new z87(), i2, i3, 33);
        }
    }

    private static void applyVoiceSpan(SpannableStringBuilder spannableStringBuilder, String str, int i2, int i3) {
        spannableStringBuilder.setSpan(new gnh(str), i2, i3, 33);
    }

    public static SpannedString b(@l1b String str, String str2, List<rqh> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str2.length()) {
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '&') {
                i2++;
                int iIndexOf = str2.indexOf(59, i2);
                int iIndexOf2 = str2.indexOf(32, i2);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    applyEntity(str2.substring(i2, iIndexOf), spannableStringBuilder);
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) f.z);
                    }
                    i2 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i2++;
            } else {
                int iFindEndOfTag = i2 + 1;
                if (iFindEndOfTag < str2.length()) {
                    boolean z2 = str2.charAt(iFindEndOfTag) == '/';
                    iFindEndOfTag = findEndOfTag(str2, iFindEndOfTag);
                    int i3 = iFindEndOfTag - 2;
                    boolean z3 = str2.charAt(i3) == '/';
                    int i4 = i2 + (z2 ? 2 : 1);
                    if (!z3) {
                        i3 = iFindEndOfTag - 1;
                    }
                    String strSubstring = str2.substring(i4, i3);
                    if (!strSubstring.trim().isEmpty()) {
                        String tagName = getTagName(strSubstring);
                        if (isSupportedTag(tagName)) {
                            if (z2) {
                                while (!arrayDeque.isEmpty()) {
                                    c cVar = (c) arrayDeque.pop();
                                    applySpansForTag(str, cVar, arrayList, spannableStringBuilder, list);
                                    if (arrayDeque.isEmpty()) {
                                        arrayList.clear();
                                    } else {
                                        arrayList.add(new b(cVar, spannableStringBuilder.length()));
                                    }
                                    if (cVar.a.equals(tagName)) {
                                        break;
                                    }
                                }
                            } else if (!z3) {
                                arrayDeque.push(c.buildStartTag(strSubstring, spannableStringBuilder.length()));
                            }
                        }
                    }
                }
                i2 = iFindEndOfTag;
            }
        }
        while (!arrayDeque.isEmpty()) {
            applySpansForTag(str, (c) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        applySpansForTag(str, c.buildWholeCueVirtualTag(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    private static int findEndOfTag(String str, int i2) {
        int iIndexOf = str.indexOf(62, i2);
        return iIndexOf == -1 ? str.length() : iIndexOf + 1;
    }

    private static int firstKnownRubyPosition(int i2, int i3, int i4) {
        if (i2 != -1) {
            return i2;
        }
        if (i3 != -1) {
            return i3;
        }
        if (i4 != -1) {
            return i4;
        }
        throw new IllegalArgumentException();
    }

    private static List<d> getApplicableStyles(List<rqh> list, @l1b String str, c cVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            rqh rqhVar = list.get(i2);
            int specificityScore = rqhVar.getSpecificityScore(str, cVar.a, cVar.d, cVar.c);
            if (specificityScore > 0) {
                arrayList.add(new d(specificityScore, rqhVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static int getRubyPosition(List<rqh> list, @l1b String str, c cVar) {
        List<d> applicableStyles = getApplicableStyles(list, str, cVar);
        for (int i2 = 0; i2 < applicableStyles.size(); i2++) {
            rqh rqhVar = applicableStyles.get(i2).b;
            if (rqhVar.getRubyPosition() != -1) {
                return rqhVar.getRubyPosition();
            }
        }
        return -1;
    }

    private static String getTagName(String str) {
        String strTrim = str.trim();
        r80.checkArgument(!strTrim.isEmpty());
        return x8h.splitAtFirst(strTrim, "[ \\.]")[0];
    }

    private static boolean isSupportedTag(String str) {
        str.hashCode();
        switch (str) {
            case "b":
            case "c":
            case "i":
            case "u":
            case "v":
            case "rt":
            case "lang":
            case "ruby":
                return true;
            default:
                return false;
        }
    }

    @mkh(otherwise = 3)
    public static d93 newCueForText(CharSequence charSequence) {
        e eVar = new e();
        eVar.c = charSequence;
        return eVar.toCueBuilder().build();
    }

    @l1b
    public static sqh parseCue(o0c o0cVar, List<rqh> list) {
        String line = o0cVar.readLine();
        if (line == null) {
            return null;
        }
        Pattern pattern = f;
        Matcher matcher = pattern.matcher(line);
        if (matcher.matches()) {
            return parseCue(null, matcher, o0cVar, list);
        }
        String line2 = o0cVar.readLine();
        if (line2 == null) {
            return null;
        }
        Matcher matcher2 = pattern.matcher(line2);
        if (matcher2.matches()) {
            return parseCue(line.trim(), matcher2, o0cVar, list);
        }
        return null;
    }

    private static void parseCueSettingsList(String str, e eVar) {
        Matcher matcher = g.matcher(str);
        while (matcher.find()) {
            String str2 = (String) r80.checkNotNull(matcher.group(1));
            String str3 = (String) r80.checkNotNull(matcher.group(2));
            try {
                if ("line".equals(str2)) {
                    parseLineAttribute(str3, eVar);
                } else if ("align".equals(str2)) {
                    eVar.d = parseTextAlignment(str3);
                } else if (com.eyevue.glassapp.view.photo.a.r.equals(str2)) {
                    parsePositionAttribute(str3, eVar);
                } else if (MediaInformation.KEY_SIZE.equals(str2)) {
                    eVar.j = wqh.parsePercentage(str3);
                } else if ("vertical".equals(str2)) {
                    eVar.k = parseVerticalAttribute(str3);
                } else {
                    q49.w(C, "Unknown cue setting " + str2 + j9h.c + str3);
                }
            } catch (NumberFormatException unused) {
                q49.w(C, "Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    private static int parseLineAnchor(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 1;
            case "end":
                return 2;
            case "start":
                return 0;
            default:
                q49.w(C, "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void parseLineAttribute(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.g = parseLineAnchor(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith(bj7.a)) {
            eVar.e = wqh.parsePercentage(str);
            eVar.f = 0;
        } else {
            eVar.e = Integer.parseInt(str);
            eVar.f = 1;
        }
    }

    private static int parsePositionAnchor(String str) {
        str.hashCode();
        switch (str) {
            case "line-left":
            case "start":
                return 0;
            case "center":
            case "middle":
                return 1;
            case "line-right":
            case "end":
                return 2;
            default:
                q49.w(C, "Invalid anchor value: " + str);
                return Integer.MIN_VALUE;
        }
    }

    private static void parsePositionAttribute(String str, e eVar) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            eVar.i = parsePositionAnchor(str.substring(iIndexOf + 1));
            str = str.substring(0, iIndexOf);
        }
        eVar.h = wqh.parsePercentage(str);
    }

    private static int parseTextAlignment(String str) {
        str.hashCode();
        switch (str) {
            case "center":
            case "middle":
                return 2;
            case "end":
                return 3;
            case "left":
                return 4;
            case "right":
                return 5;
            case "start":
                return 1;
            default:
                q49.w(C, "Invalid alignment value: " + str);
                return 2;
        }
    }

    private static int parseVerticalAttribute(String str) {
        str.hashCode();
        if (str.equals("lr")) {
            return 2;
        }
        if (str.equals("rl")) {
            return 1;
        }
        q49.w(C, "Invalid 'vertical' value: " + str);
        return Integer.MIN_VALUE;
    }

    @l1b
    private static sqh parseCue(@l1b String str, Matcher matcher, o0c o0cVar, List<rqh> list) {
        e eVar = new e();
        try {
            eVar.a = wqh.parseTimestampUs((String) r80.checkNotNull(matcher.group(1)));
            eVar.b = wqh.parseTimestampUs((String) r80.checkNotNull(matcher.group(2)));
            parseCueSettingsList((String) r80.checkNotNull(matcher.group(3)), eVar);
            StringBuilder sb = new StringBuilder();
            String line = o0cVar.readLine();
            while (!TextUtils.isEmpty(line)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(line.trim());
                line = o0cVar.readLine();
            }
            eVar.c = b(str, sb.toString(), list);
            return eVar.build();
        } catch (IllegalArgumentException unused) {
            q49.w(C, "Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }
}
