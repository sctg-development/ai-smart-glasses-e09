package defpackage;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ax4 {
    public static final String e = "code";
    public static final String f = "sub_code";
    public static final String g = "desc";
    public static final String h = "message";
    public final int a;
    public final String b;
    public final int c;
    public String d;

    public ax4(int i, String str, int i2, String str2) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
    }

    public static ax4 parseJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(e) && jSONObject.has(f)) {
                return new ax4(jSONObject.getInt(e), jSONObject.has(g) ? jSONObject.getString(g) : null, jSONObject.getInt(f), jSONObject.has(h) ? jSONObject.getString(h) : null);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return null;
    }

    private String toJsonString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append("\"");
        sb.append(e);
        sb.append("\":");
        sb.append(this.a);
        if (!TextUtils.isEmpty(this.b)) {
            sb.append(", \"");
            sb.append(g);
            sb.append("\":\"");
            sb.append(this.b);
            sb.append("\"");
        }
        sb.append(", \"");
        sb.append(f);
        sb.append("\":");
        sb.append(this.c);
        if (!TextUtils.isEmpty(this.d)) {
            sb.append(", \"");
            sb.append(h);
            sb.append("\":\"");
            sb.append(this.d);
            sb.append("\"");
        }
        sb.append(qqh.e);
        return sb.toString();
    }

    public Integer getCode() {
        return Integer.valueOf(this.a);
    }

    public String getCodeDesc() {
        return this.b;
    }

    public int getSubCode() {
        return this.c;
    }

    public String getSubMessage() {
        return this.d;
    }

    public void setSubMessage(String str) {
        this.d = str;
    }

    public String toString() {
        return toJsonString();
    }
}
