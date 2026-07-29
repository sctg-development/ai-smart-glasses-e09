package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b10 {
    public static final String a = "ApiData";
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static String g;
    public static String h;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    public static String m;
    public static String n;
    public static List<String> o = Collections.emptyList();

    private static String extractHost(String str) {
        String str2;
        if (isEmpty(str)) {
            return null;
        }
        String strTrim = str.trim();
        try {
            if (strTrim.contains("://")) {
                str2 = strTrim;
            } else {
                str2 = "https://" + strTrim;
            }
            String host = URI.create(str2).getHost();
            if (!isEmpty(host)) {
                return host;
            }
        } catch (IllegalArgumentException unused) {
        }
        String strReplace = strTrim.replace("https://", "").replace("http://", "");
        int iIndexOf = strReplace.indexOf(rc4.b);
        if (iIndexOf >= 0) {
            strReplace = strReplace.substring(0, iIndexOf);
        }
        int iIndexOf2 = strReplace.indexOf(j9h.c);
        if (iIndexOf2 >= 0) {
            strReplace = strReplace.substring(0, iIndexOf2);
        }
        if (isEmpty(strReplace)) {
            return null;
        }
        return strReplace;
    }

    public static void initApiData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        initApiData(str, null, null, str2, str3, str4, null, str5, str6, str7, str8, str9, str10, null);
    }

    private static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    private static void logHostMismatch(String str, String str2, String str3) {
        String strExtractHost = extractHost(str3);
        if (isEmpty(str2) || isEmpty(strExtractHost) || str2.equalsIgnoreCase(strExtractHost)) {
            return;
        }
        r59.w(a, "initApiData " + str + " host mismatch, inputHost: " + str2 + ", baseUrlHost: " + strExtractHost + ", baseUrl: " + str3);
    }

    private static String resolveHost(String str, String str2) {
        return !isEmpty(str) ? str : extractHost(str2);
    }

    public static void setFastSwitchApis(List<String> list) {
        if (list == null || list.isEmpty()) {
            o = Collections.emptyList();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str != null && str.length() > 0) {
                arrayList.add(str);
            }
        }
        o = Collections.unmodifiableList(arrayList);
    }

    public static void initApiData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        initApiData(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, null);
    }

    public static void initApiData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("initApiData input host: ");
        sb.append(str);
        sb.append(", hostApi: ");
        sb.append(str2);
        sb.append(", hostBackup: ");
        sb.append(str3);
        sb.append(", BaseApi: ");
        sb.append(str6);
        sb.append(", BaseApiBackup: ");
        sb.append(str7);
        sb.append(", fastSwitchApisSize: ");
        sb.append(list == null ? 0 : list.size());
        r59.d(a, sb.toString());
        b = str;
        c = resolveHost(str2, str6);
        d = resolveHost(str3, str7);
        e = str4;
        f = str5;
        g = str6;
        h = str7;
        j = str8;
        i = str9;
        k = str10;
        l = str11;
        m = str12;
        n = str13;
        setFastSwitchApis(list);
        r59.d(a, "initApiData resolved TargetHost: " + b + ", BASE_API_HOST: " + c + ", BASE_API_DOMAIN_HOST: " + d + ", BASE_API: " + g + ", BASE_API_BACKUP: " + h + ", FAST_SWITCH_APIS: " + o);
        logHostMismatch("primary", str2, str6);
        logHostMismatch("backup", str3, str7);
        wc4.refreshDomainsFromApiData();
    }
}
