package defpackage;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public final class ot {
    public static final String a = "AndroidManifest.xml";
    public static final String b = "http://schemas.android.com/apk/res/android";
    public static final String c = "manifest";
    public static final String d = "uses-sdk";
    public static final String e = "uses-permission";
    public static final String f = "uses-permission-sdk-23";
    public static final String g = "uses-permission-sdk-m";
    public static final String h = "application";
    public static final String i = "activity";
    public static final String j = "activity-alias";
    public static final String k = "service";
    public static final String l = "package";
    public static final String m = "name";
    public static final String n = "maxSdkVersion";
    public static final String o = "minSdkVersion";
    public static final String p = "usesPermissionFlags";
    public static final String q = "requestLegacyExternalStorage";
    public static final String r = "supportsPictureInPicture";
    public static final String s = "permission";

    private ot() {
    }

    @kya
    public static nt a(@kya Context context, int i2) throws XmlPullParserException, IOException {
        nt ntVar = new nt();
        XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser(i2, a);
        do {
            try {
                if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2) {
                    String name = xmlResourceParserOpenXmlResourceParser.getName();
                    if (TextUtils.equals(c, name)) {
                        ntVar.a = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, l);
                    }
                    if (TextUtils.equals(d, name)) {
                        ntVar.b = parseUsesSdkFromXml(xmlResourceParserOpenXmlResourceParser);
                    }
                    if (TextUtils.equals(e, name) || TextUtils.equals(f, name) || TextUtils.equals(g, name)) {
                        ntVar.c.add(parsePermissionFromXml(xmlResourceParserOpenXmlResourceParser));
                    }
                    if (TextUtils.equals("application", name)) {
                        ntVar.d = parseApplicationFromXml(xmlResourceParserOpenXmlResourceParser);
                    }
                    if (TextUtils.equals("activity", name) || TextUtils.equals(j, name)) {
                        ntVar.e.add(parseActivityFromXml(xmlResourceParserOpenXmlResourceParser));
                    }
                    if (TextUtils.equals("service", name)) {
                        ntVar.f.add(parseServerFromXml(xmlResourceParserOpenXmlResourceParser));
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    if (xmlResourceParserOpenXmlResourceParser != null) {
                        try {
                            xmlResourceParserOpenXmlResourceParser.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
        } while (xmlResourceParserOpenXmlResourceParser.next() != 1);
        xmlResourceParserOpenXmlResourceParser.close();
        return ntVar;
    }

    @kya
    private static nt.a parseActivityFromXml(@kya XmlResourceParser xmlResourceParser) {
        nt.a aVar = new nt.a();
        aVar.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        aVar.b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", r, false);
        return aVar;
    }

    @kya
    private static nt.b parseApplicationFromXml(@kya XmlResourceParser xmlResourceParser) {
        nt.b bVar = new nt.b();
        bVar.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        bVar.b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", q, false);
        return bVar;
    }

    @kya
    private static nt.c parsePermissionFromXml(@kya XmlResourceParser xmlResourceParser) {
        nt.c cVar = new nt.c();
        cVar.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        cVar.b = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", n, Integer.MAX_VALUE);
        cVar.c = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", p, 0);
        return cVar;
    }

    @kya
    private static nt.d parseServerFromXml(@kya XmlResourceParser xmlResourceParser) {
        nt.d dVar = new nt.d();
        dVar.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        dVar.b = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", s);
        return dVar;
    }

    @kya
    private static nt.e parseUsesSdkFromXml(@kya XmlResourceParser xmlResourceParser) {
        nt.e eVar = new nt.e();
        eVar.a = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", o, 0);
        return eVar;
    }
}
