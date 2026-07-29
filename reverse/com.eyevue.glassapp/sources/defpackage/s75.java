package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class s75 {
    public static String c = "";
    public Map<String, String> a = new LinkedHashMap();
    public String b;

    private s75() {
    }

    public static s75 parseExtensionRequest(String str) {
        s75 s75Var = new s75();
        String[] strArrSplit = str.split(";");
        s75Var.b = strArrSplit[0].trim();
        for (int i = 1; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].split("=");
            String strTrim = c;
            if (strArrSplit2.length > 1) {
                strTrim = strArrSplit2[1].trim();
                if ((strTrim.startsWith("\"") && strTrim.endsWith("\"")) || (strTrim.startsWith("'") && strTrim.endsWith("'") && strTrim.length() > 2)) {
                    strTrim = strTrim.substring(1, strTrim.length() - 1);
                }
            }
            s75Var.a.put(strArrSplit2[0].trim(), strTrim);
        }
        return s75Var;
    }

    public String getExtensionName() {
        return this.b;
    }

    public Map<String, String> getExtensionParameters() {
        return this.a;
    }
}
