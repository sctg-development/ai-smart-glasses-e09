package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zcf implements xpf {
    public static final int g = 1;
    public static final String h = "SsaParser";
    public static final Pattern i = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public static final String j = "Format:";
    public static final String k = "Style:";
    public static final String l = "Dialogue:";
    public static final float m = 0.05f;
    public final boolean a;

    @l1b
    public final ycf b;
    public final o0c c;
    public Map<String, adf> d;
    public float e;
    public float f;

    public zcf() {
        this(null);
    }

    private static int addCuePlacerholderByTime(long j2, List<Long> list, List<List<d93>> list2) {
        int i2;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (list.get(size).longValue() == j2) {
                return size;
            }
            if (list.get(size).longValue() < j2) {
                i2 = size + 1;
                break;
            }
            size--;
        }
        list.add(i2, Long.valueOf(j2));
        list2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList(list2.get(i2 - 1)));
        return i2;
    }

    private static float computeDefaultLineOrPosition(int i2) {
        if (i2 == 0) {
            return 0.05f;
        }
        if (i2 != 1) {
            return i2 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static d93 createCue(String str, int i2, @l1b adf adfVar, adf.b bVar, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        d93.c zIndex = new d93.c().setText(spannableString).setZIndex(i2);
        if (adfVar != null) {
            if (adfVar.c != null) {
                spannableString.setSpan(new ForegroundColorSpan(adfVar.c.intValue()), 0, spannableString.length(), 33);
            }
            if (adfVar.j == 3 && adfVar.d != null) {
                spannableString.setSpan(new BackgroundColorSpan(adfVar.d.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = adfVar.e;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                zIndex.setTextSize(f3 / f2, 1);
            }
            boolean z = adfVar.f;
            if (z && adfVar.g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (adfVar.g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (adfVar.h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (adfVar.i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i3 = bVar.a;
        if (i3 == -1) {
            i3 = adfVar != null ? adfVar.b : -1;
        }
        zIndex.setTextAlignment(toTextAlignment(i3)).setPositionAnchor(toPositionAnchor(i3)).setLineAnchor(toLineAnchor(i3));
        PointF pointF = bVar.b;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            zIndex.setPosition(computeDefaultLineOrPosition(zIndex.getPositionAnchor()));
            zIndex.setLine(computeDefaultLineOrPosition(zIndex.getLineAnchor()), 0);
        } else {
            zIndex.setPosition(pointF.x / f);
            zIndex.setLine(bVar.b.y / f2, 0);
        }
        return zIndex.build();
    }

    private Charset detectUtfCharset(o0c o0cVar) {
        Charset utfCharsetFromBom = o0cVar.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    private void parseDialogueLine(String str, ycf ycfVar, List<List<d93>> list, List<Long> list2) {
        int i2;
        int i3;
        r80.checkArgument(str.startsWith(l));
        String[] strArrSplit = str.substring(9).split(",", ycfVar.f);
        if (strArrSplit.length != ycfVar.f) {
            q49.w(h, "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        int i4 = ycfVar.a;
        if (i4 != -1) {
            try {
                i2 = Integer.parseInt(strArrSplit[i4].trim());
            } catch (RuntimeException unused) {
                q49.w(h, "Fail to parse layer: " + strArrSplit[ycfVar.a]);
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        int i5 = i2;
        long timecodeUs = parseTimecodeUs(strArrSplit[ycfVar.b]);
        if (timecodeUs == ij1.b) {
            q49.w(h, "Skipping invalid timing: " + str);
            return;
        }
        long timecodeUs2 = parseTimecodeUs(strArrSplit[ycfVar.c]);
        if (timecodeUs2 == ij1.b || timecodeUs2 <= timecodeUs) {
            q49.w(h, "Skipping invalid timing: " + str);
            return;
        }
        Map<String, adf> map = this.d;
        adf adfVar = (map == null || (i3 = ycfVar.d) == -1) ? null : map.get(strArrSplit[i3].trim());
        String str2 = strArrSplit[ycfVar.e];
        d93 d93VarCreateCue = createCue(adf.b.stripStyleOverrides(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", o97.b), i5, adfVar, adf.b.parseFromDialogue(str2), this.e, this.f);
        int iAddCuePlacerholderByTime = addCuePlacerholderByTime(timecodeUs2, list2, list);
        for (int iAddCuePlacerholderByTime2 = addCuePlacerholderByTime(timecodeUs, list2, list); iAddCuePlacerholderByTime2 < iAddCuePlacerholderByTime; iAddCuePlacerholderByTime2++) {
            list.get(iAddCuePlacerholderByTime2).add(d93VarCreateCue);
        }
    }

    private void parseEventBody(o0c o0cVar, List<List<d93>> list, List<Long> list2, Charset charset) {
        ycf ycfVarFromFormatLine = this.a ? this.b : null;
        while (true) {
            String line = o0cVar.readLine(charset);
            if (line == null) {
                return;
            }
            if (line.startsWith(j)) {
                ycfVarFromFormatLine = ycf.fromFormatLine(line);
            } else if (line.startsWith(l)) {
                if (ycfVarFromFormatLine == null) {
                    q49.w(h, "Skipping dialogue line before complete format: " + line);
                } else {
                    parseDialogueLine(line, ycfVarFromFormatLine, list, list2);
                }
            }
        }
    }

    private void parseHeader(o0c o0cVar, Charset charset) {
        while (true) {
            String line = o0cVar.readLine(charset);
            if (line == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(line)) {
                parseScriptInfo(o0cVar, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(line)) {
                this.d = parseStyles(o0cVar, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(line)) {
                q49.i(h, "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(line)) {
                return;
            }
        }
    }

    private void parseScriptInfo(o0c o0cVar, Charset charset) {
        while (true) {
            String line = o0cVar.readLine(charset);
            if (line == null) {
                return;
            }
            if (o0cVar.bytesLeft() != 0 && o0cVar.peekCodePoint(charset) == 91) {
                return;
            }
            String[] strArrSplit = line.split(j9h.c);
            if (strArrSplit.length == 2) {
                String lowerCase = e80.toLowerCase(strArrSplit[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.e = Float.parseFloat(strArrSplit[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map<String, adf> parseStyles(o0c o0cVar, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        adf.a aVarFromFormatLine = null;
        while (true) {
            String line = o0cVar.readLine(charset);
            if (line == null || (o0cVar.bytesLeft() != 0 && o0cVar.peekCodePoint(charset) == 91)) {
                break;
            }
            if (line.startsWith(j)) {
                aVarFromFormatLine = adf.a.fromFormatLine(line);
            } else if (line.startsWith(k)) {
                if (aVarFromFormatLine == null) {
                    q49.w(h, "Skipping 'Style:' line before 'Format:' line: " + line);
                } else {
                    adf adfVarFromStyleLine = adf.fromStyleLine(line, aVarFromFormatLine);
                    if (adfVarFromStyleLine != null) {
                        linkedHashMap.put(adfVarFromStyleLine.a, adfVarFromStyleLine);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long parseTimecodeUs(String str) {
        Matcher matcher = i.matcher(str.trim());
        return !matcher.matches() ? ij1.b : (Long.parseLong((String) x8h.castNonNull(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) x8h.castNonNull(matcher.group(2))) * 60000000) + (Long.parseLong((String) x8h.castNonNull(matcher.group(3))) * 1000000) + (Long.parseLong((String) x8h.castNonNull(matcher.group(4))) * 10000);
    }

    private static int toLineAnchor(int i2) {
        switch (i2) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                q49.w(h, "Unknown alignment: " + i2);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    private static int toPositionAnchor(int i2) {
        switch (i2) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                q49.w(h, "Unknown alignment: " + i2);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    @l1b
    private static Layout.Alignment toTextAlignment(int i2) {
        switch (i2) {
            case -1:
                return null;
            case 0:
            default:
                q49.w(h, "Unknown alignment: " + i2);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // defpackage.xpf
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // defpackage.xpf
    public void parse(byte[] bArr, int i2, int i3, xpf.b bVar, qu2<m93> qu2Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c.reset(bArr, i2 + i3);
        this.c.setPosition(i2);
        Charset charsetDetectUtfCharset = detectUtfCharset(this.c);
        if (!this.a) {
            parseHeader(this.c, charsetDetectUtfCharset);
        }
        parseEventBody(this.c, arrayList, arrayList2, charsetDetectUtfCharset);
        ArrayList arrayList3 = (bVar.a == ij1.b || !bVar.b) ? null : new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            List<d93> list = arrayList.get(i4);
            if (!list.isEmpty() || i4 == 0) {
                if (i4 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = arrayList2.get(i4).longValue();
                long jLongValue2 = arrayList2.get(i4 + 1).longValue();
                m93 m93Var = new m93(list, jLongValue, jLongValue2 - jLongValue);
                long j2 = bVar.a;
                if (j2 == ij1.b || jLongValue2 >= j2) {
                    qu2Var.accept(m93Var);
                } else if (arrayList3 != null) {
                    arrayList3.add(m93Var);
                }
            }
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                qu2Var.accept((m93) it.next());
            }
        }
    }

    public zcf(@l1b List<byte[]> list) {
        this.e = -3.4028235E38f;
        this.f = -3.4028235E38f;
        this.c = new o0c();
        if (list == null || list.isEmpty()) {
            this.a = false;
            this.b = null;
            return;
        }
        this.a = true;
        String strFromUtf8Bytes = x8h.fromUtf8Bytes(list.get(0));
        r80.checkArgument(strFromUtf8Bytes.startsWith(j));
        this.b = (ycf) r80.checkNotNull(ycf.fromFormatLine(strFromUtf8Bytes));
        parseHeader(new o0c(list.get(1)), StandardCharsets.UTF_8);
    }
}
