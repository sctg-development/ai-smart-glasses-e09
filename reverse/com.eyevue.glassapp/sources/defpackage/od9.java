package defpackage;

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class od9 {
    public static final String b = "mailto:";
    public static final String c = "mailto";
    public static final String d = "to";
    public static final String e = "body";
    public static final String f = "cc";
    public static final String g = "bcc";
    public static final String h = "subject";
    public HashMap<String, String> a = new HashMap<>();

    private od9() {
    }

    public static boolean isMailTo(@l1b String str) {
        return str != null && str.startsWith(b);
    }

    @kya
    public static od9 parse(@kya String str) throws t0c {
        String strDecode;
        String strSubstring;
        fqc.checkNotNull(str);
        if (!isMailTo(str)) {
            throw new t0c("Not a mailto scheme");
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 == -1) {
            strDecode = Uri.decode(str.substring(7));
            strSubstring = null;
        } else {
            strDecode = Uri.decode(str.substring(7, iIndexOf2));
            strSubstring = str.substring(iIndexOf2 + 1);
        }
        od9 od9Var = new od9();
        if (strSubstring != null) {
            for (String str2 : strSubstring.split("&")) {
                String[] strArrSplit = str2.split("=", 2);
                if (strArrSplit.length != 0) {
                    od9Var.a.put(Uri.decode(strArrSplit[0]).toLowerCase(Locale.ROOT), strArrSplit.length > 1 ? Uri.decode(strArrSplit[1]) : null);
                }
            }
        }
        String to = od9Var.getTo();
        if (to != null) {
            strDecode = strDecode + ", " + to;
        }
        od9Var.a.put("to", strDecode);
        return od9Var;
    }

    @l1b
    public String getBcc() {
        return this.a.get(g);
    }

    @l1b
    public String getBody() {
        return this.a.get("body");
    }

    @l1b
    public String getCc() {
        return this.a.get(f);
    }

    @l1b
    public Map<String, String> getHeaders() {
        return this.a;
    }

    @l1b
    public String getSubject() {
        return this.a.get(h);
    }

    @l1b
    public String getTo() {
        return this.a.get("to");
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder(b);
        sb.append('?');
        for (Map.Entry<String, String> entry : this.a.entrySet()) {
            sb.append(Uri.encode(entry.getKey()));
            sb.append('=');
            sb.append(Uri.encode(entry.getValue()));
            sb.append('&');
        }
        return sb.toString();
    }

    public static boolean isMailTo(@l1b Uri uri) {
        return uri != null && c.equals(uri.getScheme());
    }

    @kya
    public static od9 parse(@kya Uri uri) throws t0c {
        return parse(uri.toString());
    }
}
