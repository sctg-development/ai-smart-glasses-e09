package defpackage;

import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class e0i {
    public static final String a = "MotionPhotoXmpParser";
    public static final String[] b = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] c = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] d = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    private e0i() {
    }

    @l1b
    public static rja parse(String str) throws IOException {
        try {
            return parseInternal(str);
        } catch (b1c | NumberFormatException | XmlPullParserException unused) {
            q49.w(a, "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    @l1b
    private static rja parseInternal(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!a0i.isStartTag(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw b1c.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        qk7<rja.a> qk7VarOf = qk7.of();
        long motionPhotoPresentationTimestampUsFromDescription = ij1.b;
        do {
            xmlPullParserNewPullParser.next();
            if (a0i.isStartTag(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!parseMotionPhotoFlagFromDescription(xmlPullParserNewPullParser)) {
                    return null;
                }
                motionPhotoPresentationTimestampUsFromDescription = parseMotionPhotoPresentationTimestampUsFromDescription(xmlPullParserNewPullParser);
                qk7VarOf = parseMicroVideoOffsetFromDescription(xmlPullParserNewPullParser);
            } else if (a0i.isStartTag(xmlPullParserNewPullParser, "Container:Directory")) {
                qk7VarOf = parseMotionPhotoV1Directory(xmlPullParserNewPullParser, "Container", "Item");
            } else if (a0i.isStartTag(xmlPullParserNewPullParser, "GContainer:Directory")) {
                qk7VarOf = parseMotionPhotoV1Directory(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!a0i.isEndTag(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (qk7VarOf.isEmpty()) {
            return null;
        }
        return new rja(motionPhotoPresentationTimestampUsFromDescription, qk7VarOf);
    }

    private static qk7<rja.a> parseMicroVideoOffsetFromDescription(XmlPullParser xmlPullParser) {
        for (String str : d) {
            String attributeValue = a0i.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return qk7.of(new rja.a(hfa.V0, "Primary", 0L, 0L), new rja.a(hfa.f, "MotionPhoto", Long.parseLong(attributeValue), 0L));
            }
        }
        return qk7.of();
    }

    private static boolean parseMotionPhotoFlagFromDescription(XmlPullParser xmlPullParser) {
        for (String str : b) {
            String attributeValue = a0i.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                return Integer.parseInt(attributeValue) == 1;
            }
        }
        return false;
    }

    private static long parseMotionPhotoPresentationTimestampUsFromDescription(XmlPullParser xmlPullParser) {
        for (String str : c) {
            String attributeValue = a0i.getAttributeValue(xmlPullParser, str);
            if (attributeValue != null) {
                long j = Long.parseLong(attributeValue);
                return j == -1 ? ij1.b : j;
            }
        }
        return ij1.b;
    }

    private static qk7<rja.a> parseMotionPhotoV1Directory(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        qk7.a aVarBuilder = qk7.builder();
        String str3 = str + ":Item";
        String str4 = str + ":Directory";
        do {
            xmlPullParser.next();
            if (a0i.isStartTag(xmlPullParser, str3)) {
                String attributeValue = a0i.getAttributeValue(xmlPullParser, str2 + ":Mime");
                String attributeValue2 = a0i.getAttributeValue(xmlPullParser, str2 + ":Semantic");
                String attributeValue3 = a0i.getAttributeValue(xmlPullParser, str2 + ":Length");
                String attributeValue4 = a0i.getAttributeValue(xmlPullParser, str2 + ":Padding");
                if (attributeValue == null || attributeValue2 == null) {
                    return qk7.of();
                }
                aVarBuilder.add(new rja.a(attributeValue, attributeValue2, attributeValue3 != null ? Long.parseLong(attributeValue3) : 0L, attributeValue4 != null ? Long.parseLong(attributeValue4) : 0L));
            }
        } while (!a0i.isEndTag(xmlPullParser, str4));
        return aVarBuilder.build();
    }
}
