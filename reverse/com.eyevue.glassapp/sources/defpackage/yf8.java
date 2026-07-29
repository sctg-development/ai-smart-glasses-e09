package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class yf8 {
    public final Map<String, String> a = new HashMap();
    public final int b;
    public final int c;

    public yf8(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    private String sanitizeKey(String str) {
        if (str != null) {
            return sanitizeString(str, this.c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String sanitizeString(String str, int i) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i ? strTrim.substring(0, i) : strTrim;
    }

    @kya
    public synchronized Map<String, String> getKeys() {
        return Collections.unmodifiableMap(new HashMap(this.a));
    }

    public synchronized boolean setKey(String str, String str2) {
        String strSanitizeKey = sanitizeKey(str);
        if (this.a.size() >= this.b && !this.a.containsKey(strSanitizeKey)) {
            w59.getLogger().w("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.b);
            return false;
        }
        String strSanitizeString = sanitizeString(str2, this.c);
        if (pc2.nullSafeEquals(this.a.get(strSanitizeKey), strSanitizeString)) {
            return false;
        }
        Map<String, String> map = this.a;
        if (str2 == null) {
            strSanitizeString = "";
        }
        map.put(strSanitizeKey, strSanitizeString);
        return true;
    }

    public synchronized void setKeys(Map<String, String> map) {
        try {
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strSanitizeKey = sanitizeKey(entry.getKey());
                if (this.a.size() < this.b || this.a.containsKey(strSanitizeKey)) {
                    String value = entry.getValue();
                    this.a.put(strSanitizeKey, value == null ? "" : sanitizeString(value, this.c));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                w59.getLogger().w("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
