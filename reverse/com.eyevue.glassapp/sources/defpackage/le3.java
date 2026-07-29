package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import androidx.media3.common.DrmInitData;
import com.arthenica.ffmpegkit.StreamInformation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class le3 extends DefaultHandler implements f1c.a<ke3> {
    public static final String b = "MpdParser";
    public static final Pattern c = Pattern.compile("(\\d+)(?:/(\\d+))?");
    public static final Pattern d = Pattern.compile("CC([1-4])=.*");
    public static final Pattern e = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
    public static final int[] f = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};
    public static final int[] g = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
    public final XmlPullParserFactory a;

    public static final class a {
        public final androidx.media3.common.a a;
        public final qk7<ps0> b;
        public final ube c;

        @l1b
        public final String d;
        public final ArrayList<DrmInitData.SchemeData> e;
        public final ArrayList<k04> f;
        public final long g;
        public final List<k04> h;
        public final List<k04> i;

        public a(androidx.media3.common.a aVar, List<ps0> list, ube ubeVar, @l1b String str, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<k04> arrayList2, List<k04> list2, List<k04> list3, long j) {
            this.a = aVar;
            this.b = qk7.copyOf((Collection) list);
            this.c = ubeVar;
            this.d = str;
            this.e = arrayList;
            this.f = arrayList2;
            this.h = list2;
            this.i = list3;
            this.g = j;
        }
    }

    public le3() {
        try {
            this.a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    public static int A(XmlPullParser xmlPullParser) {
        int iK = K(xmlPullParser, "value", -1);
        if (iK <= 0 || iK >= 33) {
            return -1;
        }
        return iK;
    }

    public static int B(XmlPullParser xmlPullParser) {
        int iBitCount;
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || (iBitCount = Integer.bitCount(Integer.parseInt(attributeValue, 16))) == 0) {
            return -1;
        }
        return iBitCount;
    }

    public static long C(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : x8h.parseXsDuration(attributeValue);
    }

    public static String D(List<k04> list) {
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            String str = k04Var.a;
            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str) && "JOC".equals(k04Var.b)) {
                return hfa.U;
            }
            if ("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str) && hfa.e1.equals(k04Var.b)) {
                return hfa.U;
            }
        }
        return hfa.T;
    }

    public static float H(XmlPullParser xmlPullParser, String str, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? f2 : Float.parseFloat(attributeValue);
    }

    public static float I(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue == null) {
            return f2;
        }
        Matcher matcher = c.matcher(attributeValue);
        if (!matcher.matches()) {
            return f2;
        }
        int i = Integer.parseInt(matcher.group(1));
        String strGroup = matcher.group(2);
        return !TextUtils.isEmpty(strGroup) ? i / Integer.parseInt(strGroup) : i;
    }

    public static int K(XmlPullParser xmlPullParser, String str, int i) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? i : Integer.parseInt(attributeValue);
    }

    public static long M(List<k04> list) {
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if (e80.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", k04Var.a)) {
                return Long.parseLong(k04Var.b);
            }
        }
        return -1L;
    }

    public static long N(XmlPullParser xmlPullParser, String str, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : Long.parseLong(attributeValue);
    }

    public static int P(XmlPullParser xmlPullParser) {
        int iK = K(xmlPullParser, "value", -1);
        if (iK < 0) {
            return -1;
        }
        int[] iArr = g;
        if (iK < iArr.length) {
            return iArr[iK];
        }
        return -1;
    }

    private long addSegmentTimelineElementsToList(List<ube.d> list, long j, long j2, int i, long j3) {
        int iCeilDivide = i >= 0 ? i + 1 : (int) x8h.ceilDivide(j3 - j, j2);
        for (int i2 = 0; i2 < iCeilDivide; i2++) {
            list.add(k(j, j2));
            j += j2;
        }
        return j;
    }

    private static int checkContentTypeConsistency(int i, int i2) {
        if (i == -1) {
            return i2;
        }
        if (i2 == -1) {
            return i;
        }
        r80.checkState(i == i2);
        return i;
    }

    @l1b
    private static String checkLanguageConsistency(@l1b String str, @l1b String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        r80.checkState(str.equals(str2));
        return str;
    }

    private static void fillInClearKeyInformation(ArrayList<DrmInitData.SchemeData> arrayList) {
        String str;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                str = null;
                break;
            }
            DrmInitData.SchemeData schemeData = arrayList.get(i);
            if (ij1.m2.equals(schemeData.b) && (str = schemeData.c) != null) {
                arrayList.remove(i);
                break;
            }
            i++;
        }
        if (str == null) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            DrmInitData.SchemeData schemeData2 = arrayList.get(i2);
            if (ij1.l2.equals(schemeData2.b) && schemeData2.c == null) {
                arrayList.set(i2, new DrmInitData.SchemeData(ij1.m2, str, schemeData2.d, schemeData2.e));
            }
        }
    }

    private static void filterRedundantIncompleteSchemeDatas(ArrayList<DrmInitData.SchemeData> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            DrmInitData.SchemeData schemeData = arrayList.get(size);
            if (!schemeData.hasData()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i).canReplace(schemeData)) {
                        arrayList.remove(size);
                        break;
                    }
                }
            }
        }
    }

    private static long getFinalAvailabilityTimeOffset(long j, long j2) {
        if (j2 != ij1.b) {
            j = j2;
        }
        return j == Long.MAX_VALUE ? ij1.b : j;
    }

    @l1b
    private static String getSampleMimeType(@l1b String str, @l1b String str2) {
        if (hfa.isAudio(str)) {
            return hfa.getAudioMediaMimeType(str2);
        }
        if (hfa.isVideo(str)) {
            return hfa.getVideoMediaMimeType(str2);
        }
        if (hfa.isText(str) || hfa.isImage(str)) {
            return str;
        }
        if (!hfa.s0.equals(str)) {
            return null;
        }
        String mediaMimeType = hfa.getMediaMimeType(str2);
        return hfa.p0.equals(mediaMimeType) ? hfa.E0 : mediaMimeType;
    }

    public static String h0(XmlPullParser xmlPullParser, String str, String str2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? str2 : attributeValue;
    }

    public static String i0(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!a0i.isEndTag(xmlPullParser, str));
        return text;
    }

    private boolean isDvbProfileDeclared(String[] strArr) {
        for (String str : strArr) {
            if (str.startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                return true;
            }
        }
        return false;
    }

    public static void maybeSkipTag(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (a0i.isStartTag(xmlPullParser)) {
            int i = 1;
            while (i != 0) {
                xmlPullParser.next();
                if (a0i.isStartTag(xmlPullParser)) {
                    i++;
                } else if (a0i.isEndTag(xmlPullParser)) {
                    i--;
                }
            }
        }
    }

    private static int parseDolbyAc4ChannelBasedChannelConfiguration(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr = f;
            if (i2 >= iArr.length) {
                break;
            }
            i3 += ((i >> i2) & 1) * iArr[i2];
            i2++;
        }
        if (i3 == 0) {
            return -1;
        }
        return i3;
    }

    private static int parseDolbyAc4ObjectBasedChannelConfiguration(String str) {
        String[] strArrSplitCodecs = x8h.splitCodecs(str);
        if (strArrSplitCodecs.length == 0) {
            return -1;
        }
        List<String> listSplitToList = dcf.on(jo7.c).splitToList(e80.toLowerCase(strArrSplitCodecs[0].trim()));
        if (listSplitToList.size() != 4 || !listSplitToList.get(0).equals(m42.o)) {
            return -1;
        }
        String str2 = listSplitToList.get(3);
        str2.hashCode();
        if (str2.equals("03")) {
            return 18;
        }
        return !str2.equals("04") ? -1 : 21;
    }

    public static int s(List<k04> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if ("urn:scte:dash:cc:cea-608:2015".equals(k04Var.a) && (str = k04Var.b) != null) {
                Matcher matcher = d.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                q49.w(b, "Unable to parse CEA-608 channel number from: " + k04Var.b);
            }
        }
        return -1;
    }

    public static int t(List<k04> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if ("urn:scte:dash:cc:cea-708:2015".equals(k04Var.a) && (str = k04Var.b) != null) {
                Matcher matcher = e.matcher(str);
                if (matcher.matches()) {
                    return Integer.parseInt(matcher.group(1));
                }
                q49.w(b, "Unable to parse CEA-708 service block number from: " + k04Var.b);
            }
        }
        return -1;
    }

    public static long w(XmlPullParser xmlPullParser, String str, long j) throws b1c {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? j : x8h.parseXsDateTime(attributeValue);
    }

    public static k04 x(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strH0 = h0(xmlPullParser, "schemeIdUri", "");
        String strH1 = h0(xmlPullParser, "value", null);
        String strH2 = h0(xmlPullParser, "id", null);
        do {
            xmlPullParser.next();
        } while (!a0i.isEndTag(xmlPullParser, str));
        return new k04(strH0, strH1, strH2);
    }

    public static int y(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null || attributeValue.length() != 6) {
            return -1;
        }
        int i = Integer.parseInt(attributeValue, 16);
        return (8388608 & i) != 0 ? parseDolbyAc4ObjectBasedChannelConfiguration(str) : parseDolbyAc4ChannelBasedChannelConfiguration(i);
    }

    public static int z(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue == null) {
            return -1;
        }
        String lowerCase = e80.toLowerCase(attributeValue);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "4000":
                return 1;
            case "a000":
                return 2;
            case "f800":
                return 5;
            case "f801":
                return 6;
            case "fa01":
                return 8;
            default:
                return -1;
        }
    }

    public Pair<Long, dy4> E(XmlPullParser xmlPullParser, String str, String str2, long j, long j2, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        long jN = N(xmlPullParser, "id", 0L);
        long jN2 = N(xmlPullParser, "duration", ij1.b);
        long jN3 = N(xmlPullParser, "presentationTime", 0L);
        long jScaleLargeTimestamp = x8h.scaleLargeTimestamp(jN2, 1000L, j);
        long jScaleLargeTimestamp2 = x8h.scaleLargeTimestamp(jN3 - j2, 1000000L, j);
        String strH0 = h0(xmlPullParser, "messageData", null);
        byte[] bArrF = F(xmlPullParser, byteArrayOutputStream);
        Long lValueOf = Long.valueOf(jScaleLargeTimestamp2);
        if (strH0 != null) {
            bArrF = x8h.getUtf8Bytes(strH0);
        }
        return Pair.create(lValueOf, b(str, str2, jN, jScaleLargeTimestamp, bArrF));
    }

    public byte[] F(XmlPullParser xmlPullParser, ByteArrayOutputStream byteArrayOutputStream) throws XmlPullParserException, IOException {
        byteArrayOutputStream.reset();
        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream, StandardCharsets.UTF_8.name());
        xmlPullParser.nextToken();
        while (!a0i.isEndTag(xmlPullParser, "Event")) {
            switch (xmlPullParser.getEventType()) {
                case 0:
                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                    break;
                case 1:
                    xmlSerializerNewSerializer.endDocument();
                    break;
                case 2:
                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i), xmlPullParser.getAttributeName(i), xmlPullParser.getAttributeValue(i));
                    }
                    break;
                case 3:
                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                    break;
                case 4:
                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                    break;
                case 5:
                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                    break;
                case 6:
                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                    break;
                case 7:
                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                    break;
                case 8:
                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                    break;
                case 9:
                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                    break;
                case 10:
                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                    break;
            }
            xmlPullParser.nextToken();
        }
        xmlSerializerNewSerializer.flush();
        return byteArrayOutputStream.toByteArray();
    }

    public ry4 G(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ArrayList arrayList;
        String strH0 = h0(xmlPullParser, "schemeIdUri", "");
        String strH1 = h0(xmlPullParser, "value", "");
        long jN = N(xmlPullParser, "timescale", 1L);
        long jN2 = N(xmlPullParser, "presentationTimeOffset", 0L);
        ArrayList arrayList2 = new ArrayList();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(512);
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Event")) {
                byteArrayOutputStream = byteArrayOutputStream2;
                long j = jN2;
                arrayList = arrayList2;
                arrayList.add(E(xmlPullParser, strH0, strH1, jN, j, byteArrayOutputStream));
            } else {
                byteArrayOutputStream = byteArrayOutputStream2;
                arrayList = arrayList2;
                maybeSkipTag(xmlPullParser);
            }
            if (a0i.isEndTag(xmlPullParser, "EventStream")) {
                break;
            }
            arrayList2 = arrayList;
            byteArrayOutputStream2 = byteArrayOutputStream;
            jN2 = jN2;
        }
        long[] jArr = new long[arrayList.size()];
        dy4[] dy4VarArr = new dy4[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            Pair pair = (Pair) arrayList.get(i);
            jArr[i] = ((Long) pair.first).longValue();
            dy4VarArr[i] = (dy4) pair.second;
        }
        return c(strH0, strH1, jN, jArr, dy4VarArr);
    }

    public v6d J(XmlPullParser xmlPullParser) {
        return T(xmlPullParser, "sourceURL", "range");
    }

    public ug8 L(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return new ug8(xmlPullParser.getAttributeValue(null, tqh.u), i0(xmlPullParser, "Label"));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[LOOP:0: B:24:0x00a2->B:81:0x01e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a2 A[SYNTHETIC] */
    public ke3 O(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        long j;
        boolean z;
        long j2;
        Throwable th;
        ArrayList arrayList;
        boolean z2;
        long j3;
        le3 le3Var = this;
        boolean zIsDvbProfileDeclared = le3Var.isDvbProfileDeclared(le3Var.R(xmlPullParser, "profiles", new String[0]));
        long j4 = ij1.b;
        long jW = w(xmlPullParser, "availabilityStartTime", ij1.b);
        long jC = C(xmlPullParser, "mediaPresentationDuration", ij1.b);
        long jC2 = C(xmlPullParser, "minBufferTime", ij1.b);
        Throwable th2 = null;
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jC3 = zEquals ? C(xmlPullParser, "minimumUpdatePeriod", ij1.b) : -9223372036854775807L;
        long jC4 = zEquals ? C(xmlPullParser, "timeShiftBufferDepth", ij1.b) : -9223372036854775807L;
        long jC5 = zEquals ? C(xmlPullParser, "suggestedPresentationDelay", ij1.b) : -9223372036854775807L;
        long jW2 = w(xmlPullParser, "publishTime", ij1.b);
        long jQ = zEquals ? 0L : -9223372036854775807L;
        boolean z3 = true;
        ArrayList arrayListNewArrayList = dy8.newArrayList(new ps0(uri.toString(), uri.toString(), zIsDvbProfileDeclared ? 1 : Integer.MIN_VALUE, 1));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long j5 = zEquals ? -9223372036854775807L : 0L;
        lwc lwcVarS = null;
        t7h t7hVarM0 = null;
        Uri uriResolveToUri = null;
        ile ileVarG0 = null;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "BaseURL")) {
                if (!z5) {
                    jQ = le3Var.q(xmlPullParser, jQ);
                    z5 = z3;
                }
                arrayList3.addAll(le3Var.r(xmlPullParser, arrayListNewArrayList, zIsDvbProfileDeclared));
            } else if (a0i.isStartTag(xmlPullParser, "ProgramInformation")) {
                lwcVarS = S(xmlPullParser);
            } else if (a0i.isStartTag(xmlPullParser, "UTCTiming")) {
                t7hVarM0 = m0(xmlPullParser);
            } else if (a0i.isStartTag(xmlPullParser, "Location")) {
                uriResolveToUri = k6h.resolveToUri(uri.toString(), xmlPullParser.nextText());
            } else {
                if (a0i.isStartTag(xmlPullParser, "ServiceDescription")) {
                    ileVarG0 = g0(xmlPullParser);
                } else {
                    if (!a0i.isStartTag(xmlPullParser, "Period") || z4) {
                        j = jQ;
                        z = z3;
                        j2 = j4;
                        th = th2;
                        arrayList = arrayList2;
                        maybeSkipTag(xmlPullParser);
                    } else {
                        j = jQ;
                        arrayList = arrayList2;
                        z = z3;
                        j2 = j4;
                        th = th2;
                        Pair<w6c, Long> pairQ = Q(xmlPullParser, !arrayList3.isEmpty() ? arrayList3 : arrayListNewArrayList, j5, j, jW, jC4, zIsDvbProfileDeclared);
                        w6c w6cVar = (w6c) pairQ.first;
                        if (w6cVar.b != j2) {
                            long jLongValue = ((Long) pairQ.second).longValue();
                            long j6 = jLongValue == j2 ? j2 : w6cVar.b + jLongValue;
                            arrayList.add(w6cVar);
                            j5 = j6;
                            z2 = z4;
                        } else {
                            if (!zEquals) {
                                throw b1c.createForMalformedManifest("Unable to determine start of period " + arrayList.size(), th);
                            }
                            arrayList = arrayList;
                            z2 = z;
                        }
                        z4 = z2;
                    }
                    jQ = j;
                }
                if (a0i.isEndTag(xmlPullParser, "MPD")) {
                    if (jC != j2) {
                        j3 = jC;
                    } else if (j5 != j2) {
                        j3 = j5;
                    } else {
                        if (!zEquals) {
                            throw b1c.createForMalformedManifest("Unable to determine duration of static manifest.", th);
                        }
                        j3 = jC;
                    }
                    if (arrayList.isEmpty()) {
                        throw b1c.createForMalformedManifest("No periods found.", th);
                    }
                    return e(jW, j3, jC2, zEquals, jC3, jC4, jC5, jW2, lwcVarS, t7hVarM0, ileVarG0, uriResolveToUri, arrayList);
                }
                arrayList2 = arrayList;
                th2 = th;
                arrayList3 = arrayList3;
                z3 = z;
                arrayListNewArrayList = arrayListNewArrayList;
                j4 = j2;
                le3Var = this;
            }
            arrayList3 = arrayList3;
            arrayListNewArrayList = arrayListNewArrayList;
            z = z3;
            j2 = j4;
            th = th2;
            arrayList = arrayList2;
            if (a0i.isEndTag(xmlPullParser, "MPD")) {
                if (jC != j2) {
                    j3 = jC;
                } else if (j5 != j2) {
                    j3 = j5;
                } else {
                    if (!zEquals) {
                        throw b1c.createForMalformedManifest("Unable to determine duration of static manifest.", th);
                    }
                    j3 = jC;
                }
                if (arrayList.isEmpty()) {
                    return e(jW, j3, jC2, zEquals, jC3, jC4, jC5, jW2, lwcVarS, t7hVarM0, ileVarG0, uriResolveToUri, arrayList);
                }
                throw b1c.createForMalformedManifest("No periods found.", th);
            }
            arrayList2 = arrayList;
            th2 = th;
            arrayList3 = arrayList3;
            z3 = z;
            arrayListNewArrayList = arrayListNewArrayList;
            j4 = j2;
            le3Var = this;
        }
    }

    public Pair<w6c, Long> Q(XmlPullParser xmlPullParser, List<ps0> list, long j, long j2, long j3, long j4, boolean z) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        List<hh> list2;
        List<ry4> list3;
        Object obj;
        long j5;
        ube ubeVarB0;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        Object obj2 = null;
        String attributeValue = xmlPullParser2.getAttributeValue(null, "id");
        long jC = C(xmlPullParser2, "start", j);
        long j6 = ij1.b;
        long j7 = j3 != ij1.b ? j3 + jC : -9223372036854775807L;
        long jC2 = C(xmlPullParser2, "duration", ij1.b);
        List<hh> arrayList2 = new ArrayList<>();
        List<ry4> arrayList3 = new ArrayList<>();
        ArrayList arrayList4 = new ArrayList();
        long jQ = j2;
        boolean z2 = false;
        long j8 = -9223372036854775807L;
        ube ubeVarZ = null;
        k04 k04VarX = null;
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jQ = q(xmlPullParser2, jQ);
                    z2 = true;
                }
                arrayList4.addAll(r(xmlPullParser2, list, z));
                list3 = arrayList3;
                arrayList = arrayList4;
                j5 = j6;
                obj = obj2;
                list2 = arrayList2;
            } else {
                if (a0i.isStartTag(xmlPullParser2, "AdaptationSet")) {
                    jQ = jQ;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    list2.add(n(xmlPullParser, !arrayList4.isEmpty() ? arrayList4 : list, ubeVarZ, jC2, jQ, j8, j7, j4, z));
                    xmlPullParser2 = xmlPullParser;
                    list3 = arrayList3;
                } else {
                    jQ = jQ;
                    List<ry4> list4 = arrayList3;
                    arrayList = arrayList4;
                    list2 = arrayList2;
                    xmlPullParser2 = xmlPullParser;
                    if (a0i.isStartTag(xmlPullParser2, "EventStream")) {
                        list4.add(G(xmlPullParser));
                        list3 = list4;
                    } else if (a0i.isStartTag(xmlPullParser2, "SegmentBase")) {
                        list3 = list4;
                        ubeVarZ = Z(xmlPullParser2, null);
                        obj = null;
                        jQ = jQ;
                        j5 = ij1.b;
                    } else {
                        list3 = list4;
                        if (a0i.isStartTag(xmlPullParser2, "SegmentList")) {
                            long jQ2 = q(xmlPullParser2, ij1.b);
                            obj = null;
                            ubeVarB0 = a0(xmlPullParser, null, j7, jC2, jQ, jQ2, j4);
                            j8 = jQ2;
                            j5 = ij1.b;
                        } else {
                            obj = null;
                            if (a0i.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                                long jQ3 = q(xmlPullParser2, ij1.b);
                                j5 = -9223372036854775807L;
                                ubeVarB0 = b0(xmlPullParser, null, qk7.of(), j7, jC2, jQ, jQ3, j4);
                                j8 = jQ3;
                            } else {
                                j5 = ij1.b;
                                if (a0i.isStartTag(xmlPullParser2, "AssetIdentifier")) {
                                    k04VarX = x(xmlPullParser2, "AssetIdentifier");
                                } else {
                                    maybeSkipTag(xmlPullParser);
                                }
                                jQ = jQ;
                            }
                        }
                        ubeVarZ = ubeVarB0;
                    }
                }
                obj = null;
                j5 = ij1.b;
                jQ = jQ;
            }
            if (a0i.isEndTag(xmlPullParser2, "Period")) {
                return Pair.create(f(attributeValue, jC, list2, list3, k04VarX), Long.valueOf(jC2));
            }
            arrayList2 = list2;
            arrayList4 = arrayList;
            obj2 = obj;
            arrayList3 = list3;
            j6 = j5;
        }
    }

    public String[] R(XmlPullParser xmlPullParser, String str, String[] strArr) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue == null ? strArr : attributeValue.split(",");
    }

    public lwc S(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String strNextText = null;
        String strH0 = h0(xmlPullParser, "moreInformationURL", null);
        String strH1 = h0(xmlPullParser, tqh.u, null);
        String strNextText2 = null;
        String strNextText3 = null;
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Title")) {
                strNextText = xmlPullParser.nextText();
            } else if (a0i.isStartTag(xmlPullParser, "Source")) {
                strNextText2 = xmlPullParser.nextText();
            } else if (a0i.isStartTag(xmlPullParser, b15.a0)) {
                strNextText3 = xmlPullParser.nextText();
            } else {
                maybeSkipTag(xmlPullParser);
            }
            String str = strNextText3;
            if (a0i.isEndTag(xmlPullParser, "ProgramInformation")) {
                return new lwc(strNextText, strNextText2, str, strH0, strH1);
            }
            strNextText3 = str;
        }
    }

    public v6d T(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j2 = (Long.parseLong(strArrSplit[1]) - j) + 1;
            }
            return g(attributeValue, j, j2);
        }
        j = 0;
        j2 = -1;
        return g(attributeValue, j, j2);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x021c A[LOOP:0: B:3:0x007a->B:59:0x021c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x01c0 A[EDGE_INSN: B:60:0x01c0->B:49:0x01c0 BREAK  A[LOOP:0: B:3:0x007a->B:59:0x021c], SYNTHETIC] */
    public a U(XmlPullParser xmlPullParser, List<ps0> list, @l1b String str, @l1b String str2, @l1b String str3, @l1b String str4, int i, int i2, float f2, int i3, int i4, @l1b String str5, List<k04> list2, List<k04> list3, List<k04> list4, List<k04> list5, @l1b ube ubeVar, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        long j6;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        long jQ;
        ArrayList arrayList7;
        ube eVar;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        String attributeValue = xmlPullParser.getAttributeValue(null, "id");
        int iK = K(xmlPullParser, "bandwidth", -1);
        String strH0 = h0(xmlPullParser, "mimeType", str);
        String strH1 = h0(xmlPullParser, "codecs", str2);
        String strH2 = h0(xmlPullParser, "scte214:supplementalCodecs", str3);
        String strH3 = h0(xmlPullParser, "scte214:supplementalProfiles", str4);
        int iK2 = K(xmlPullParser, StreamInformation.KEY_WIDTH, i);
        int iK3 = K(xmlPullParser, StreamInformation.KEY_HEIGHT, i2);
        float fI = I(xmlPullParser, f2);
        int iK4 = K(xmlPullParser, "audioSamplingRate", i4);
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList(list4);
        ArrayList arrayList14 = new ArrayList(list5);
        int iP = i3;
        long jQ2 = j3;
        boolean z2 = false;
        String str6 = null;
        ube ubeVarB0 = ubeVar;
        long j7 = j4;
        ArrayList arrayList15 = new ArrayList();
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "BaseURL")) {
                if (!z2) {
                    jQ2 = q(xmlPullParser, jQ2);
                    z2 = true;
                }
                arrayList15.addAll(r(xmlPullParser, list, z));
                jQ2 = jQ2;
            } else {
                if (a0i.isStartTag(xmlPullParser, "AudioChannelConfiguration")) {
                    eVar = ubeVarB0;
                    iP = p(xmlPullParser, strH1);
                    arrayList5 = arrayList11;
                    arrayList6 = arrayList13;
                    arrayList10 = arrayList15;
                } else if (a0i.isStartTag(xmlPullParser, "SegmentBase")) {
                    ubeVarB0 = Z(xmlPullParser, (ube.e) ubeVarB0);
                } else {
                    if (a0i.isStartTag(xmlPullParser, "SegmentList")) {
                        jQ = q(xmlPullParser, j7);
                        j6 = jQ2;
                        arrayList9 = arrayList15;
                        arrayList = arrayList13;
                        arrayList2 = arrayList14;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        ubeVarB0 = a0(xmlPullParser, (ube.b) ubeVarB0, j, j2, j6, jQ, j5);
                    } else {
                        j6 = jQ2;
                        ArrayList arrayList16 = arrayList15;
                        arrayList = arrayList13;
                        arrayList2 = arrayList14;
                        arrayList3 = arrayList11;
                        arrayList4 = arrayList12;
                        if (a0i.isStartTag(xmlPullParser, "SegmentTemplate")) {
                            jQ = q(xmlPullParser, j7);
                            ubeVarB0 = b0(xmlPullParser, (ube.c) ubeVarB0, list5, j, j2, j6, jQ, j5);
                            arrayList9 = arrayList16;
                        } else {
                            strH1 = strH1;
                            if (a0i.isStartTag(xmlPullParser, "ContentProtection")) {
                                Pair<String, DrmInitData.SchemeData> pairU = u(xmlPullParser);
                                Object obj = pairU.first;
                                if (obj != null) {
                                    str6 = (String) obj;
                                }
                                Object obj2 = pairU.second;
                                if (obj2 != null) {
                                    arrayList5 = arrayList3;
                                    arrayList5.add((DrmInitData.SchemeData) obj2);
                                } else {
                                    arrayList5 = arrayList3;
                                }
                                jQ2 = j6;
                                arrayList6 = arrayList;
                                arrayList14 = arrayList2;
                                arrayList8 = arrayList16;
                                arrayList12 = arrayList4;
                                arrayList7 = arrayList8;
                            } else {
                                arrayList5 = arrayList3;
                                if (a0i.isStartTag(xmlPullParser, "InbandEventStream")) {
                                    arrayList12 = arrayList4;
                                    arrayList12.add(x(xmlPullParser, "InbandEventStream"));
                                    arrayList6 = arrayList;
                                } else {
                                    arrayList12 = arrayList4;
                                    if (a0i.isStartTag(xmlPullParser, "EssentialProperty")) {
                                        arrayList6 = arrayList;
                                        arrayList6.add(x(xmlPullParser, "EssentialProperty"));
                                    } else {
                                        arrayList6 = arrayList;
                                        if (a0i.isStartTag(xmlPullParser, "SupplementalProperty")) {
                                            arrayList14 = arrayList2;
                                            arrayList14.add(x(xmlPullParser, "SupplementalProperty"));
                                        } else {
                                            arrayList14 = arrayList2;
                                            maybeSkipTag(xmlPullParser);
                                        }
                                    }
                                    iP = iP;
                                    jQ2 = j6;
                                    arrayList7 = arrayList16;
                                }
                                arrayList14 = arrayList2;
                                iP = iP;
                                jQ2 = j6;
                                arrayList7 = arrayList16;
                            }
                        }
                        eVar = ubeVarB0;
                        arrayList10 = arrayList7;
                    }
                    j7 = jQ;
                    jQ2 = j6;
                    arrayList6 = arrayList;
                    arrayList14 = arrayList2;
                    arrayList5 = arrayList3;
                    arrayList8 = arrayList9;
                    arrayList12 = arrayList4;
                    arrayList7 = arrayList8;
                    eVar = ubeVarB0;
                    arrayList10 = arrayList7;
                }
                if (a0i.isEndTag(xmlPullParser, "Representation")) {
                    break;
                }
                arrayList13 = arrayList6;
                arrayList11 = arrayList5;
                ubeVarB0 = eVar;
                arrayList15 = arrayList10;
                strH1 = strH1;
                iP = iP;
            }
            iP = iP;
            eVar = ubeVarB0;
            arrayList5 = arrayList11;
            arrayList6 = arrayList13;
            arrayList10 = arrayList15;
            if (a0i.isEndTag(xmlPullParser, "Representation")) {
                break;
                break;
            }
            arrayList13 = arrayList6;
            arrayList11 = arrayList5;
            ubeVarB0 = eVar;
            arrayList15 = arrayList10;
            strH1 = strH1;
            iP = iP;
        }
        List<k04> list6 = arrayList14;
        List<k04> list7 = arrayList6;
        ArrayList arrayList17 = arrayList12;
        ArrayList arrayList18 = arrayList5;
        androidx.media3.common.a aVarD = d(attributeValue, strH0, iK2, iK3, fI, iP, iK4, iK, str5, list2, list3, strH1, strH2, strH3, list7, list6);
        if (eVar == null) {
            eVar = new ube.e();
        }
        boolean zIsEmpty = arrayList10.isEmpty();
        List list8 = arrayList10;
        if (zIsEmpty) {
            list8 = list;
        }
        return new a(aVarD, list8, eVar, str6, arrayList18, arrayList17, list7, list6, -1L);
    }

    public int V(List<k04> list) {
        int iK0;
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            k04 k04Var = list.get(i2);
            if (e80.equalsIgnoreCase("urn:mpeg:dash:role:2011", k04Var.a)) {
                iK0 = W(k04Var.b);
            } else {
                if (e80.equalsIgnoreCase("urn:tva:metadata:cs:AudioPurposeCS:2007", k04Var.a)) {
                    iK0 = k0(k04Var.b);
                }
            }
            i |= iK0;
        }
        return i;
    }

    public int W(@l1b String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
                return 128;
            case "description":
                return 512;
            case "enhanced-audio-intelligibility":
                return 2048;
            case "alternate":
                return 2;
            case "dub":
                return 16;
            case "main":
                return 1;
            case "sign":
                return 256;
            case "caption":
                return 64;
            case "commentary":
                return 8;
            case "emergency":
                return 32;
            case "supplementary":
                return 4;
            default:
                return 0;
        }
    }

    public int X(List<k04> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (e80.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", list.get(i2).a)) {
                i = 16384;
            }
        }
        return i;
    }

    public int Y(List<k04> list) {
        int iW = 0;
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if (e80.equalsIgnoreCase("urn:mpeg:dash:role:2011", k04Var.a)) {
                iW |= W(k04Var.b);
            }
        }
        return iW;
    }

    public ube.e Z(XmlPullParser xmlPullParser, @l1b ube.e eVar) throws XmlPullParserException, IOException {
        long j;
        long j2;
        long jN = N(xmlPullParser, "timescale", eVar != null ? eVar.b : 1L);
        long jN2 = N(xmlPullParser, "presentationTimeOffset", eVar != null ? eVar.c : 0L);
        long j3 = eVar != null ? eVar.d : 0L;
        long j4 = eVar != null ? eVar.e : 0L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue != null) {
            String[] strArrSplit = attributeValue.split("-");
            j2 = Long.parseLong(strArrSplit[0]);
            j = (Long.parseLong(strArrSplit[1]) - j2) + 1;
        } else {
            j = j4;
            j2 = j3;
        }
        v6d v6dVarJ = eVar != null ? eVar.a : null;
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Initialization")) {
                v6dVarJ = J(xmlPullParser);
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!a0i.isEndTag(xmlPullParser, "SegmentBase"));
        return l(v6dVarJ, jN, jN2, j2, j);
    }

    public hh a(long j, int i, List<gld> list, List<k04> list2, List<k04> list3, List<k04> list4) {
        return new hh(j, i, list, list2, list3, list4);
    }

    public ube.b a0(XmlPullParser xmlPullParser, @l1b ube.b bVar, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long jN = N(xmlPullParser, "timescale", bVar != null ? bVar.b : 1L);
        long jN2 = N(xmlPullParser, "presentationTimeOffset", bVar != null ? bVar.c : 0L);
        long jN3 = N(xmlPullParser, "duration", bVar != null ? bVar.e : ij1.b);
        long jN4 = N(xmlPullParser, "startNumber", bVar != null ? bVar.d : 1L);
        long finalAvailabilityTimeOffset = getFinalAvailabilityTimeOffset(j3, j4);
        List<ube.d> listC0 = null;
        List<v6d> arrayList = null;
        v6d v6dVarJ = null;
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Initialization")) {
                v6dVarJ = J(xmlPullParser);
            } else if (a0i.isStartTag(xmlPullParser, "SegmentTimeline")) {
                listC0 = c0(xmlPullParser, jN, j2);
            } else if (a0i.isStartTag(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(d0(xmlPullParser));
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!a0i.isEndTag(xmlPullParser, "SegmentList"));
        if (bVar != null) {
            if (v6dVarJ == null) {
                v6dVarJ = bVar.a;
            }
            if (listC0 == null) {
                listC0 = bVar.f;
            }
            if (arrayList == null) {
                arrayList = bVar.j;
            }
        }
        return i(v6dVarJ, jN, jN2, jN4, jN3, listC0, finalAvailabilityTimeOffset, arrayList, j5, j);
    }

    public dy4 b(String str, String str2, long j, long j2, byte[] bArr) {
        return new dy4(str, str2, j2, j, bArr);
    }

    public ube.c b0(XmlPullParser xmlPullParser, @l1b ube.c cVar, List<k04> list, long j, long j2, long j3, long j4, long j5) throws XmlPullParserException, IOException {
        long jN = N(xmlPullParser, "timescale", cVar != null ? cVar.b : 1L);
        long jN2 = N(xmlPullParser, "presentationTimeOffset", cVar != null ? cVar.c : 0L);
        long jN3 = N(xmlPullParser, "duration", cVar != null ? cVar.e : ij1.b);
        long jN4 = N(xmlPullParser, "startNumber", cVar != null ? cVar.d : 1L);
        long jM = M(list);
        long finalAvailabilityTimeOffset = getFinalAvailabilityTimeOffset(j3, j4);
        List<ube.d> listC0 = null;
        q6h q6hVarL0 = l0(xmlPullParser, "media", cVar != null ? cVar.k : null);
        q6h q6hVarL1 = l0(xmlPullParser, "initialization", cVar != null ? cVar.j : null);
        v6d v6dVarJ = null;
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Initialization")) {
                v6dVarJ = J(xmlPullParser);
            } else if (a0i.isStartTag(xmlPullParser, "SegmentTimeline")) {
                listC0 = c0(xmlPullParser, jN, j2);
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!a0i.isEndTag(xmlPullParser, "SegmentTemplate"));
        if (cVar != null) {
            if (v6dVarJ == null) {
                v6dVarJ = cVar.a;
            }
            if (listC0 == null) {
                listC0 = cVar.f;
            }
        }
        return j(v6dVarJ, jN, jN2, jN4, jM, jN3, listC0, finalAvailabilityTimeOffset, q6hVarL1, q6hVarL0, j5, j);
    }

    public ry4 c(String str, String str2, long j, long[] jArr, dy4[] dy4VarArr) {
        return new ry4(str, str2, j, jArr, dy4VarArr);
    }

    public List<ube.d> c0(XmlPullParser xmlPullParser, long j, long j2) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        long jAddSegmentTimelineElementsToList = 0;
        long jN = -9223372036854775807L;
        boolean z = false;
        int iK = 0;
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, b15.R4)) {
                long jN2 = N(xmlPullParser, "t", ij1.b);
                if (z) {
                    jAddSegmentTimelineElementsToList = addSegmentTimelineElementsToList(arrayList, jAddSegmentTimelineElementsToList, jN, iK, jN2);
                }
                if (jN2 == ij1.b) {
                    jN2 = jAddSegmentTimelineElementsToList;
                }
                jN = N(xmlPullParser, "d", ij1.b);
                iK = K(xmlPullParser, "r", 0);
                z = true;
                jAddSegmentTimelineElementsToList = jN2;
            } else {
                maybeSkipTag(xmlPullParser);
            }
        } while (!a0i.isEndTag(xmlPullParser, "SegmentTimeline"));
        if (z) {
            addSegmentTimelineElementsToList(arrayList, jAddSegmentTimelineElementsToList, jN, iK, x8h.scaleLargeTimestamp(j2, j, 1000L));
        }
        return arrayList;
    }

    public androidx.media3.common.a d(@l1b String str, @l1b String str2, int i, int i2, float f2, int i3, int i4, int i5, @l1b String str3, List<k04> list, List<k04> list2, @l1b String str4, @l1b String str5, @l1b String str6, List<k04> list3, List<k04> list4) {
        String str7 = str5;
        String str8 = str4;
        String sampleMimeType = getSampleMimeType(str2, str8);
        if (hfa.T.equals(sampleMimeType)) {
            sampleMimeType = D(list4);
            if (hfa.U.equals(sampleMimeType)) {
                str8 = hfa.e1;
            }
        }
        if (hfa.isDolbyVisionCodec(str8, str7)) {
            if (str7 == null) {
                str7 = str8;
            }
            sampleMimeType = hfa.x;
            str8 = str7;
        }
        int iF0 = f0(list);
        int iY = Y(list) | V(list2) | X(list3) | X(list4);
        Pair<Integer, Integer> pairJ0 = j0(list3);
        androidx.media3.common.a.b language = new androidx.media3.common.a.b().setId(str).setContainerMimeType(str2).setSampleMimeType(sampleMimeType).setCodecs(str8).setPeakBitrate(i5).setSelectionFlags(iF0).setRoleFlags(iY).setLanguage(str3);
        int iT = -1;
        androidx.media3.common.a.b tileCountVertical = language.setTileCountHorizontal(pairJ0 != null ? ((Integer) pairJ0.first).intValue() : -1).setTileCountVertical(pairJ0 != null ? ((Integer) pairJ0.second).intValue() : -1);
        if (hfa.isVideo(sampleMimeType)) {
            tileCountVertical.setWidth(i).setHeight(i2).setFrameRate(f2);
        } else if (hfa.isAudio(sampleMimeType)) {
            tileCountVertical.setChannelCount(i3).setSampleRate(i4);
        } else if (hfa.isText(sampleMimeType)) {
            if (hfa.z0.equals(sampleMimeType)) {
                iT = s(list2);
            } else if (hfa.A0.equals(sampleMimeType)) {
                iT = t(list2);
            }
            tileCountVertical.setAccessibilityChannel(iT);
        } else if (hfa.isImage(sampleMimeType)) {
            tileCountVertical.setWidth(i).setHeight(i2);
        }
        return tileCountVertical.build();
    }

    public v6d d0(XmlPullParser xmlPullParser) {
        return T(xmlPullParser, "media", "mediaRange");
    }

    public ke3 e(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, @l1b lwc lwcVar, @l1b t7h t7hVar, @l1b ile ileVar, @l1b Uri uri, List<w6c> list) {
        return new ke3(j, j2, j3, z, j4, j5, j6, j7, lwcVar, t7hVar, ileVar, uri, list);
    }

    public int e0(@l1b String str) {
        if (str == null) {
            return 0;
        }
        return (str.equals("forced_subtitle") || str.equals("forced-subtitle")) ? 2 : 0;
    }

    public w6c f(@l1b String str, long j, List<hh> list, List<ry4> list2, @l1b k04 k04Var) {
        return new w6c(str, j, list, list2, k04Var);
    }

    public int f0(List<k04> list) {
        int iE0 = 0;
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if (e80.equalsIgnoreCase("urn:mpeg:dash:role:2011", k04Var.a)) {
                iE0 |= e0(k04Var.b);
            }
        }
        return iE0;
    }

    public v6d g(String str, long j, long j2) {
        return new v6d(str, j, j2);
    }

    public ile g0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        long jN = -9223372036854775807L;
        long jN2 = -9223372036854775807L;
        long jN3 = -9223372036854775807L;
        float fH = -3.4028235E38f;
        float fH2 = -3.4028235E38f;
        while (true) {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, "Latency")) {
                jN = N(xmlPullParser, "target", ij1.b);
                jN2 = N(xmlPullParser, "min", ij1.b);
                jN3 = N(xmlPullParser, "max", ij1.b);
            } else if (a0i.isStartTag(xmlPullParser, "PlaybackRate")) {
                fH = H(xmlPullParser, "min", -3.4028235E38f);
                fH2 = H(xmlPullParser, "max", -3.4028235E38f);
            }
            long j = jN;
            long j2 = jN2;
            long j3 = jN3;
            float f2 = fH;
            float f3 = fH2;
            if (a0i.isEndTag(xmlPullParser, "ServiceDescription")) {
                return new ile(j, j2, j3, f2, f3);
            }
            jN = j;
            jN2 = j2;
            jN3 = j3;
            fH = f2;
            fH2 = f3;
        }
    }

    public gld h(a aVar, @l1b String str, List<ug8> list, @l1b String str2, ArrayList<DrmInitData.SchemeData> arrayList, ArrayList<k04> arrayList2) {
        androidx.media3.common.a.b bVarBuildUpon = aVar.a.buildUpon();
        if (str == null || !list.isEmpty()) {
            bVarBuildUpon.setLabels(list);
        } else {
            bVarBuildUpon.setLabel(str);
        }
        String str3 = aVar.d;
        if (str3 == null) {
            str3 = str2;
        }
        ArrayList<DrmInitData.SchemeData> arrayList3 = aVar.e;
        arrayList3.addAll(arrayList);
        if (!arrayList3.isEmpty()) {
            fillInClearKeyInformation(arrayList3);
            filterRedundantIncompleteSchemeDatas(arrayList3);
            bVarBuildUpon.setDrmInitData(new DrmInitData(str3, arrayList3));
        }
        ArrayList<k04> arrayList4 = aVar.f;
        arrayList4.addAll(arrayList2);
        return gld.newInstance(aVar.g, bVarBuildUpon.build(), aVar.b, aVar.c, arrayList4, aVar.h, aVar.i, null);
    }

    public ube.b i(v6d v6dVar, long j, long j2, long j3, long j4, @l1b List<ube.d> list, long j5, @l1b List<v6d> list2, long j6, long j7) {
        return new ube.b(v6dVar, j, j2, j3, j4, list, j5, list2, x8h.msToUs(j6), x8h.msToUs(j7));
    }

    public ube.c j(v6d v6dVar, long j, long j2, long j3, long j4, long j5, List<ube.d> list, long j6, @l1b q6h q6hVar, @l1b q6h q6hVar2, long j7, long j8) {
        return new ube.c(v6dVar, j, j2, j3, j4, j5, list, j6, q6hVar, q6hVar2, x8h.msToUs(j7), x8h.msToUs(j8));
    }

    @l1b
    public Pair<Integer, Integer> j0(List<k04> list) {
        String str;
        for (int i = 0; i < list.size(); i++) {
            k04 k04Var = list.get(i);
            if ((e80.equalsIgnoreCase("http://dashif.org/thumbnail_tile", k04Var.a) || e80.equalsIgnoreCase("http://dashif.org/guidelines/thumbnail_tile", k04Var.a)) && (str = k04Var.b) != null) {
                String[] strArrSplit = x8h.split(str, "x");
                if (strArrSplit.length != 2) {
                    continue;
                } else {
                    try {
                        return Pair.create(Integer.valueOf(Integer.parseInt(strArrSplit[0])), Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                    } catch (NumberFormatException unused) {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public ube.d k(long j, long j2) {
        return new ube.d(j, j2);
    }

    public int k0(@l1b String str) {
        if (str == null) {
            return 0;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    b2 = 0;
                }
                break;
            case 50:
                if (str.equals(b15.Y4)) {
                    b2 = 1;
                }
                break;
            case 51:
                if (str.equals(b15.Z4)) {
                    b2 = 2;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    b2 = 3;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    b2 = 4;
                }
                break;
        }
        switch (b2) {
            case 0:
                return 512;
            case 1:
                return 2048;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 1;
            default:
                return 0;
        }
    }

    public ube.e l(v6d v6dVar, long j, long j2, long j3, long j4) {
        return new ube.e(v6dVar, j, j2, j3, j4);
    }

    @l1b
    public q6h l0(XmlPullParser xmlPullParser, String str, @l1b q6h q6hVar) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        return attributeValue != null ? q6h.compile(attributeValue) : q6hVar;
    }

    public t7h m(String str, String str2) {
        return new t7h(str, str2);
    }

    public t7h m0(XmlPullParser xmlPullParser) {
        return m(xmlPullParser.getAttributeValue(null, "schemeIdUri"), xmlPullParser.getAttributeValue(null, "value"));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0361 A[LOOP:0: B:3:0x008c->B:76:0x0361, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x031f A[EDGE_INSN: B:77:0x031f->B:70:0x031f BREAK  A[LOOP:0: B:3:0x008c->B:76:0x0361], SYNTHETIC] */
    public hh n(XmlPullParser xmlPullParser, List<ps0> list, @l1b ube ubeVar, long j, long j2, long j3, long j4, long j5, boolean z) throws XmlPullParserException, IOException {
        ArrayList arrayList;
        Object obj;
        String str;
        List<ug8> list2;
        ArrayList<k04> arrayList2;
        long j6;
        long j7;
        int i;
        ArrayList<k04> arrayList3;
        long jQ;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        long jN = N(xmlPullParser2, "id", -1L);
        int iV = v(xmlPullParser);
        String attributeValue = xmlPullParser2.getAttributeValue(null, "mimeType");
        String attributeValue2 = xmlPullParser2.getAttributeValue(null, "codecs");
        String attributeValue3 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalCodecs");
        String attributeValue4 = xmlPullParser2.getAttributeValue(null, "scte214:supplementalProfiles");
        int iK = K(xmlPullParser2, StreamInformation.KEY_WIDTH, -1);
        int iK2 = K(xmlPullParser2, StreamInformation.KEY_HEIGHT, -1);
        float fI = I(xmlPullParser2, -1.0f);
        int iK3 = K(xmlPullParser2, "audioSamplingRate", -1);
        String str2 = tqh.u;
        String attributeValue5 = xmlPullParser2.getAttributeValue(null, tqh.u);
        String attributeValue6 = xmlPullParser2.getAttributeValue(null, "label");
        List<ug8> arrayList4 = new ArrayList<>();
        ArrayList<DrmInitData.SchemeData> arrayList5 = new ArrayList<>();
        ArrayList<k04> arrayList6 = new ArrayList<>();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ube ubeVarB0 = ubeVar;
        int iP = -1;
        List<ug8> list3 = arrayList4;
        boolean z2 = false;
        String str3 = null;
        String str4 = attributeValue5;
        long jQ2 = j2;
        long j8 = j3;
        while (true) {
            xmlPullParser.next();
            arrayList = arrayList11;
            if (a0i.isStartTag(xmlPullParser2, "BaseURL")) {
                if (!z2) {
                    jQ2 = q(xmlPullParser2, jQ2);
                    z2 = true;
                }
                arrayList12.addAll(r(xmlPullParser2, list, z));
                jQ2 = jQ2;
                arrayList3 = arrayList6;
            } else {
                long j9 = jQ2;
                ArrayList<k04> arrayList13 = arrayList6;
                if (a0i.isStartTag(xmlPullParser2, "ContentProtection")) {
                    Pair<String, DrmInitData.SchemeData> pairU = u(xmlPullParser);
                    Object obj2 = pairU.first;
                    if (obj2 != null) {
                        str3 = (String) obj2;
                    }
                    Object obj3 = pairU.second;
                    if (obj3 != null) {
                        arrayList5.add((DrmInitData.SchemeData) obj3);
                    }
                    arrayList3 = arrayList13;
                    jQ2 = j9;
                } else {
                    if (a0i.isStartTag(xmlPullParser2, "ContentComponent")) {
                        obj = null;
                        String strCheckLanguageConsistency = checkLanguageConsistency(str4, xmlPullParser2.getAttributeValue(null, str2));
                        iV = checkContentTypeConsistency(iV, v(xmlPullParser));
                        str4 = strCheckLanguageConsistency;
                    } else {
                        obj = null;
                        if (a0i.isStartTag(xmlPullParser2, "Role")) {
                            arrayList8.add(x(xmlPullParser2, "Role"));
                        } else if (a0i.isStartTag(xmlPullParser2, "AudioChannelConfiguration")) {
                            iP = p(xmlPullParser2, attributeValue2);
                        } else if (a0i.isStartTag(xmlPullParser2, "Accessibility")) {
                            arrayList7.add(x(xmlPullParser2, "Accessibility"));
                        } else if (a0i.isStartTag(xmlPullParser2, "EssentialProperty")) {
                            arrayList9.add(x(xmlPullParser2, "EssentialProperty"));
                        } else if (a0i.isStartTag(xmlPullParser2, "SupplementalProperty")) {
                            arrayList10.add(x(xmlPullParser2, "SupplementalProperty"));
                        } else {
                            if (a0i.isStartTag(xmlPullParser2, "Representation")) {
                                int i2 = iV;
                                arrayList10 = arrayList10;
                                arrayList9 = arrayList9;
                                arrayList8 = arrayList8;
                                arrayList7 = arrayList7;
                                arrayList2 = arrayList13;
                                arrayList5 = arrayList5;
                                str = str4;
                                list2 = list3;
                                str2 = str2;
                                attributeValue2 = attributeValue2;
                                arrayList12 = arrayList12;
                                a aVarU = U(xmlPullParser, !arrayList12.isEmpty() ? arrayList12 : list, attributeValue, attributeValue2, attributeValue3, attributeValue4, iK, iK2, fI, iP, iK3, str, arrayList8, arrayList7, arrayList9, arrayList10, ubeVarB0, j4, j, j9, j8, j5, z);
                                int iCheckContentTypeConsistency = checkContentTypeConsistency(i2, hfa.getTrackType(aVarU.a.o));
                                arrayList = arrayList;
                                arrayList.add(aVarU);
                                xmlPullParser2 = xmlPullParser;
                                jQ = j8;
                                iV = iCheckContentTypeConsistency;
                                jQ2 = j9;
                            } else {
                                int i3 = iV;
                                arrayList10 = arrayList10;
                                arrayList9 = arrayList9;
                                arrayList8 = arrayList8;
                                arrayList7 = arrayList7;
                                arrayList5 = arrayList5;
                                str = str4;
                                str2 = str2;
                                attributeValue2 = attributeValue2;
                                arrayList12 = arrayList12;
                                list2 = list3;
                                arrayList = arrayList;
                                arrayList2 = arrayList13;
                                j6 = j9;
                                xmlPullParser2 = xmlPullParser;
                                if (a0i.isStartTag(xmlPullParser2, "SegmentBase")) {
                                    jQ = j8;
                                    ubeVarB0 = Z(xmlPullParser2, (ube.e) ubeVarB0);
                                    iV = i3;
                                    jQ2 = j6;
                                    arrayList3 = arrayList2;
                                    list3 = list2;
                                    str4 = str;
                                    xmlPullParser2 = xmlPullParser2;
                                } else {
                                    if (a0i.isStartTag(xmlPullParser2, "SegmentList")) {
                                        jQ = q(xmlPullParser2, j8);
                                        i = i3;
                                        ubeVarB0 = a0(xmlPullParser, (ube.b) ubeVarB0, j4, j, j6, jQ, j5);
                                    } else {
                                        j7 = j8;
                                        i = i3;
                                        if (a0i.isStartTag(xmlPullParser2, "SegmentTemplate")) {
                                            jQ = q(xmlPullParser2, j7);
                                            ubeVarB0 = b0(xmlPullParser, (ube.c) ubeVarB0, arrayList10, j4, j, j6, jQ, j5);
                                        } else {
                                            xmlPullParser2 = xmlPullParser2;
                                            if (a0i.isStartTag(xmlPullParser2, "InbandEventStream")) {
                                                arrayList3 = arrayList2;
                                                arrayList3.add(x(xmlPullParser2, "InbandEventStream"));
                                                list3 = list2;
                                            } else {
                                                arrayList3 = arrayList2;
                                                if (a0i.isStartTag(xmlPullParser2, "Label")) {
                                                    list3 = list2;
                                                    list3.add(L(xmlPullParser));
                                                } else {
                                                    list3 = list2;
                                                    if (a0i.isStartTag(xmlPullParser)) {
                                                        o(xmlPullParser);
                                                    }
                                                }
                                            }
                                            jQ = j7;
                                            jQ2 = j6;
                                            iV = i;
                                            str4 = str;
                                        }
                                    }
                                    jQ2 = j6;
                                    iV = i;
                                }
                            }
                            arrayList3 = arrayList2;
                            list3 = list2;
                            str4 = str;
                        }
                        i = iV;
                        arrayList10 = arrayList10;
                        arrayList9 = arrayList9;
                        arrayList8 = arrayList8;
                        arrayList7 = arrayList7;
                        arrayList5 = arrayList5;
                        str = str4;
                        str2 = str2;
                        attributeValue2 = attributeValue2;
                        arrayList12 = arrayList12;
                        list3 = list3;
                        arrayList = arrayList;
                        arrayList3 = arrayList13;
                        j6 = j9;
                        j7 = j8;
                        jQ = j7;
                        jQ2 = j6;
                        iV = i;
                        str4 = str;
                    }
                    arrayList10 = arrayList10;
                    arrayList9 = arrayList9;
                    arrayList8 = arrayList8;
                    arrayList7 = arrayList7;
                    arrayList5 = arrayList5;
                    str2 = str2;
                    attributeValue2 = attributeValue2;
                    arrayList12 = arrayList12;
                    list3 = list3;
                    arrayList = arrayList;
                    arrayList3 = arrayList13;
                    jQ2 = j9;
                    jQ = j8;
                }
                if (a0i.isEndTag(xmlPullParser2, "AdaptationSet")) {
                    break;
                }
                arrayList6 = arrayList3;
                arrayList11 = arrayList;
                j8 = jQ;
                arrayList9 = arrayList9;
                arrayList8 = arrayList8;
                arrayList7 = arrayList7;
                arrayList5 = arrayList5;
                str2 = str2;
                attributeValue2 = attributeValue2;
                arrayList12 = arrayList12;
                list3 = list3;
                arrayList10 = arrayList10;
            }
            jQ = j8;
            if (a0i.isEndTag(xmlPullParser2, "AdaptationSet")) {
                break;
                break;
            }
            arrayList6 = arrayList3;
            arrayList11 = arrayList;
            j8 = jQ;
            arrayList9 = arrayList9;
            arrayList8 = arrayList8;
            arrayList7 = arrayList7;
            arrayList5 = arrayList5;
            str2 = str2;
            attributeValue2 = attributeValue2;
            arrayList12 = arrayList12;
            list3 = list3;
            arrayList10 = arrayList10;
        }
        List<gld> arrayList14 = new ArrayList<>(arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList14.add(h((a) arrayList.get(i4), attributeValue6, list3, str3, arrayList5, arrayList3));
        }
        return a(jN, iV, arrayList14, arrayList7, arrayList9, arrayList10);
    }

    public void o(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        maybeSkipTag(xmlPullParser);
    }

    public int p(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strH0 = h0(xmlPullParser, "schemeIdUri", null);
        strH0.hashCode();
        int iA = -1;
        switch (strH0) {
            case "urn:dts:dash:audio_channel_configuration:2012":
            case "tag:dts.com,2014:dash:audio_channel_configuration:2012":
                iA = A(xmlPullParser);
                break;
            case "tag:dolby.com,2015:dash:audio_channel_configuration:2015":
                iA = y(xmlPullParser, str);
                break;
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                iA = K(xmlPullParser, "value", -1);
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                iA = z(xmlPullParser);
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                iA = P(xmlPullParser);
                break;
            case "tag:dts.com,2018:uhd:audio_channel_configuration":
                iA = B(xmlPullParser);
                break;
        }
        do {
            xmlPullParser.next();
        } while (!a0i.isEndTag(xmlPullParser, "AudioChannelConfiguration"));
        return iA;
    }

    public long q(XmlPullParser xmlPullParser, long j) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public List<ps0> r(XmlPullParser xmlPullParser, List<ps0> list, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String strI0 = i0(xmlPullParser, "BaseURL");
        if (k6h.isAbsolute(strI0)) {
            if (attributeValue3 == null) {
                attributeValue3 = strI0;
            }
            return dy8.newArrayList(new ps0(strI0, attributeValue3, i, i2));
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            ps0 ps0Var = list.get(i3);
            String strResolve = k6h.resolve(ps0Var.a, strI0);
            String str = attributeValue3 == null ? strResolve : attributeValue3;
            if (z) {
                i = ps0Var.c;
                i2 = ps0Var.d;
                str = ps0Var.b;
            }
            arrayList.add(new ps0(strResolve, str, i, i2));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public Pair<String, DrmInitData.SchemeData> u(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        UUID uuid;
        String attributeValue;
        String str;
        String text;
        ?? BuildPsshAtom;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue2 != null) {
            String lowerCase = e80.toLowerCase(attributeValue2);
            lowerCase.hashCode();
            switch (lowerCase) {
                case "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e":
                    uuid = ij1.m2;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    BuildPsshAtom = str;
                    break;
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = ij1.o2;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    BuildPsshAtom = str;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = ij1.n2;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    BuildPsshAtom = str;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    String attributeValueIgnorePrefix = a0i.getAttributeValueIgnorePrefix(xmlPullParser, "default_KID");
                    if (!TextUtils.isEmpty(attributeValueIgnorePrefix) && !"00000000-0000-0000-0000-000000000000".equals(attributeValueIgnorePrefix)) {
                        String[] strArrSplit = attributeValueIgnorePrefix.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i = 0; i < strArrSplit.length; i++) {
                            uuidArr[i] = UUID.fromString(strArrSplit[i]);
                        }
                        uuid = ij1.l2;
                        byte[] bArrBuildPsshAtom = v0d.buildPsshAtom(uuid, uuidArr, null);
                        text = null;
                        BuildPsshAtom = bArrBuildPsshAtom;
                        break;
                    } else {
                        q49.w(b, "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        uuid = null;
                        str = null;
                        text = str;
                        BuildPsshAtom = str;
                        break;
                    }
                    break;
                default:
                    uuid = null;
                    attributeValue = null;
                    str = attributeValue;
                    text = str;
                    BuildPsshAtom = str;
                    break;
            }
        } else {
            uuid = null;
            attributeValue = null;
            str = attributeValue;
            text = str;
            BuildPsshAtom = str;
        }
        do {
            xmlPullParser.next();
            if ((a0i.isStartTag(xmlPullParser, "clearkey:Laurl") || a0i.isStartTag(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                BuildPsshAtom = BuildPsshAtom;
                text = xmlPullParser.getText();
            } else if (a0i.isStartTag(xmlPullParser, "ms:laurl")) {
                BuildPsshAtom = BuildPsshAtom;
                text = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (BuildPsshAtom == 0 && a0i.isStartTagIgnorePrefix(xmlPullParser, "pssh") && xmlPullParser.next() == 4) {
                byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                UUID uuid2 = v0d.parseUuid(bArrDecode);
                if (uuid2 == null) {
                    q49.w(b, "Skipping malformed cenc:pssh data");
                    uuid = uuid2;
                    BuildPsshAtom = 0;
                    text = text;
                } else {
                    BuildPsshAtom = bArrDecode;
                    uuid = uuid2;
                    text = text;
                }
            } else if (BuildPsshAtom == 0) {
                UUID uuid3 = ij1.o2;
                if (uuid3.equals(uuid) && a0i.isStartTag(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    BuildPsshAtom = v0d.buildPsshAtom(uuid3, Base64.decode(xmlPullParser.getText(), 0));
                    text = text;
                } else {
                    maybeSkipTag(xmlPullParser);
                    BuildPsshAtom = BuildPsshAtom;
                    text = text;
                }
            } else {
                maybeSkipTag(xmlPullParser);
                BuildPsshAtom = BuildPsshAtom;
                text = text;
            }
        } while (!a0i.isEndTag(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, text, hfa.f, BuildPsshAtom) : null);
    }

    public int v(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    @Override // f1c.a
    public ke3 parse(Uri uri, InputStream inputStream) throws IOException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.a.newPullParser();
            xmlPullParserNewPullParser.setInput(inputStream, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return O(xmlPullParserNewPullParser, uri);
            }
            throw b1c.createForMalformedManifest("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            throw b1c.createForMalformedManifest(null, e2);
        }
    }
}
