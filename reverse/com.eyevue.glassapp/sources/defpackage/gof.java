package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gof implements xpf {
    public static final int d = 1;
    public static final float e = 0.08f;
    public static final float f = 0.92f;
    public static final float g = 0.5f;
    public static final String h = "SubripParser";
    public static final String i = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?";
    public static final Pattern j = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern k = Pattern.compile("\\{\\\\.*?\\}");
    public static final String l = "\\{\\\\an[1-9]\\}";
    public static final String m = "{\\an1}";
    public static final String n = "{\\an2}";
    public static final String o = "{\\an3}";
    public static final String p = "{\\an4}";
    public static final String q = "{\\an5}";
    public static final String r = "{\\an6}";
    public static final String s = "{\\an7}";
    public static final String t = "{\\an8}";
    public static final String u = "{\\an9}";
    public final StringBuilder a = new StringBuilder();
    public final ArrayList<String> b = new ArrayList<>();
    public final o0c c = new o0c();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private d93 buildCue(Spanned spanned, @l1b String str) {
        byte b;
        byte b2;
        d93.c text = new d93.c().setText(spanned);
        if (str == null) {
            return text.build();
        }
        switch (str) {
            case "{\an1}":
                b = 0;
                break;
            case "{\an2}":
                b = 6;
                break;
            case "{\an3}":
                b = 3;
                break;
            case "{\an4}":
                b = 1;
                break;
            case "{\an5}":
                b = 7;
                break;
            case "{\an6}":
                b = 4;
                break;
            case "{\an7}":
                b = 2;
                break;
            case "{\an8}":
                b = 8;
                break;
            case "{\an9}":
                b = 5;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1 || b == 2) {
            text.setPositionAnchor(0);
        } else if (b == 3 || b == 4 || b == 5) {
            text.setPositionAnchor(2);
        } else {
            text.setPositionAnchor(1);
        }
        switch (str) {
            case "{\an1}":
                b2 = 0;
                break;
            case "{\an2}":
                b2 = 1;
                break;
            case "{\an3}":
                b2 = 2;
                break;
            case "{\an4}":
                b2 = 6;
                break;
            case "{\an5}":
                b2 = 7;
                break;
            case "{\an6}":
                b2 = 8;
                break;
            case "{\an7}":
                b2 = 3;
                break;
            case "{\an8}":
                b2 = 4;
                break;
            case "{\an9}":
                b2 = 5;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0 || b2 == 1 || b2 == 2) {
            text.setLineAnchor(2);
        } else if (b2 == 3 || b2 == 4 || b2 == 5) {
            text.setLineAnchor(0);
        } else {
            text.setLineAnchor(1);
        }
        return text.setPosition(getFractionalPositionForAnchorType(text.getPositionAnchor())).setLine(getFractionalPositionForAnchorType(text.getLineAnchor()), 0).build();
    }

    private Charset detectUtfCharset(o0c o0cVar) {
        Charset utfCharsetFromBom = o0cVar.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    @mkh(otherwise = 2)
    public static float getFractionalPositionForAnchorType(int i2) {
        if (i2 == 0) {
            return 0.08f;
        }
        if (i2 == 1) {
            return 0.5f;
        }
        if (i2 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long parseTimecode(Matcher matcher, int i2) {
        String strGroup = matcher.group(i2 + 1);
        long j2 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) r80.checkNotNull(matcher.group(i2 + 2))) * 60000) + (Long.parseLong((String) r80.checkNotNull(matcher.group(i2 + 3))) * 1000);
        String strGroup2 = matcher.group(i2 + 4);
        if (strGroup2 != null) {
            j2 += Long.parseLong(strGroup2);
        }
        return j2 * 1000;
    }

    private String processLine(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = k.matcher(strTrim);
        int i2 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i2;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i2 += length;
        }
        return sb.toString();
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        String str;
        String str2;
        qu2<m93> qu2Var2;
        qu2<m93> qu2Var3 = qu2Var;
        String str3 = h;
        this.c.reset(bArr, i2 + i3);
        this.c.setPosition(i2);
        Charset charsetDetectUtfCharset = detectUtfCharset(this.c);
        ArrayList arrayList = (bVar.a == ij1.b || !bVar.b) ? null : new ArrayList();
        while (true) {
            String line = this.c.readLine(charsetDetectUtfCharset);
            if (line == null) {
                break;
            }
            if (!line.isEmpty()) {
                try {
                    Integer.parseInt(line);
                    String line2 = this.c.readLine(charsetDetectUtfCharset);
                    if (line2 == null) {
                        q49.w(str3, "Unexpected end");
                        break;
                    }
                    Matcher matcher = j.matcher(line2);
                    if (matcher.matches()) {
                        long timecode = parseTimecode(matcher, 1);
                        long timecode2 = parseTimecode(matcher, 6);
                        int i4 = 0;
                        this.a.setLength(0);
                        this.b.clear();
                        String line3 = this.c.readLine(charsetDetectUtfCharset);
                        while (!TextUtils.isEmpty(line3)) {
                            if (this.a.length() > 0) {
                                this.a.append("<br>");
                            }
                            this.a.append(processLine(line3, this.b));
                            line3 = this.c.readLine(charsetDetectUtfCharset);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.a.toString());
                        while (true) {
                            if (i4 >= this.b.size()) {
                                str2 = null;
                                break;
                            }
                            str2 = this.b.get(i4);
                            if (str2.matches(l)) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        long j2 = bVar.a;
                        if (j2 == ij1.b || timecode2 >= j2) {
                            qu2Var2 = qu2Var;
                            qu2Var2.accept(new m93(qk7.of(buildCue(spannedFromHtml, str2)), timecode, timecode2 - timecode));
                        } else {
                            if (arrayList != null) {
                                arrayList.add(new m93(qk7.of(buildCue(spannedFromHtml, str2)), timecode, timecode2 - timecode));
                            }
                            qu2Var2 = qu2Var;
                        }
                        qu2Var3 = qu2Var2;
                        str3 = str3;
                    } else {
                        str = str3;
                        q49.w(str, "Skipping invalid timing: " + line2);
                        qu2Var3 = qu2Var3;
                        str3 = str;
                    }
                } catch (NumberFormatException unused) {
                    str = str3;
                    q49.w(str, "Skipping invalid index: " + line);
                }
            }
        }
        qu2<m93> qu2Var4 = qu2Var3;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qu2Var4.accept((m93) it.next());
            }
        }
    }
}
