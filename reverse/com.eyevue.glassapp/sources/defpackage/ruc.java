package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ruc {

    @dza
    public static final a c = new a(null);

    @dza
    public static final String d = "package_name";

    @dza
    public static final String e = "signatures";

    @dza
    public static final String f = "cert_fingerprint_sha256";

    @dza
    public static final String g = "build";

    @dza
    public static final String h = "userdebug";

    @dza
    public static final String i = "type";

    @dza
    public static final String j = "info";

    @dza
    public static final String k = "android";

    @dza
    public static final String l = "userdebug";

    @dza
    public static final String m = "apps";

    @dza
    public final String a;

    @dza
    public final Set<String> b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final ruc createFromJSONObject(@dza JSONObject jSONObject, boolean z) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "appInfoJsonObject");
            JSONArray jSONArray = jSONObject.getJSONArray(ruc.e);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                if (!z || !t08.areEqual("userdebug", jSONArray.getJSONObject(i).optString(ruc.g)) || t08.areEqual("userdebug", Build.TYPE)) {
                    String string = jSONArray.getJSONObject(i).getString(ruc.f);
                    t08.checkNotNullExpressionValue(string, "signaturesJson.getJSONOb…etString(FINGERPRINT_KEY)");
                    linkedHashSet.add(string);
                }
            }
            String string2 = jSONObject.getString(ruc.d);
            t08.checkNotNullExpressionValue(string2, "appInfoJsonObject.getString(PACKAGE_NAME_KEY)");
            return new ruc(string2, linkedHashSet);
        }

        @lb8
        @dza
        public final List<ruc> extractPrivilegedApps$credentials_release(@dza JSONObject jSONObject) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "jsonObject");
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = jSONObject.getJSONArray(ruc.m);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (t08.areEqual(jSONObject2.getString("type"), "android")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(ruc.j);
                    t08.checkNotNullExpressionValue(jSONObject3, "appJsonObject.getJSONObject(APP_INFO_KEY)");
                    arrayList.add(createFromJSONObject(jSONObject3, true));
                }
            }
            return arrayList;
        }

        private a() {
        }
    }

    public ruc(@dza String str, @dza Set<String> set) {
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(set, "fingerprints");
        this.a = str;
        this.b = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ruc copy$default(ruc rucVar, String str, Set set, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rucVar.a;
        }
        if ((i2 & 2) != 0) {
            set = rucVar.b;
        }
        return rucVar.copy(str, set);
    }

    @lb8
    @dza
    public static final ruc createFromJSONObject(@dza JSONObject jSONObject, boolean z) {
        return c.createFromJSONObject(jSONObject, z);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final Set<String> component2() {
        return this.b;
    }

    @dza
    public final ruc copy(@dza String str, @dza Set<String> set) {
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(set, "fingerprints");
        return new ruc(str, set);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ruc)) {
            return false;
        }
        ruc rucVar = (ruc) obj;
        return t08.areEqual(this.a, rucVar.a) && t08.areEqual(this.b, rucVar.b);
    }

    @dza
    public final Set<String> getFingerprints() {
        return this.b;
    }

    @dza
    public final String getPackageName() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "PrivilegedApp(packageName=" + this.a + ", fingerprints=" + this.b + ')';
    }
}
