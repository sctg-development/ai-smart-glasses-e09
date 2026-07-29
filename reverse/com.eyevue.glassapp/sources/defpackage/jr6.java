package defpackage;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class jr6 extends kjb<jr6> implements m47 {
    public String a(String str, Map<String, String> map) {
        if (str == null || map == null || map.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str2, map.get(str2));
        }
        return builderBuildUpon.build().toString();
    }

    @Override // defpackage.kjb
    public nld build() {
        Map<String, String> map = this.d;
        if (map != null) {
            this.a = a(this.a, map);
        }
        return new ps6(this.a, this.b, this.d, this.c, this.e).build();
    }

    @Override // defpackage.m47
    public /* bridge */ /* synthetic */ kjb params(Map map) {
        return params((Map<String, String>) map);
    }

    @Override // defpackage.m47
    public jr6 addParams(String str, String str2) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        this.d.put(str, str2);
        return this;
    }

    @Override // defpackage.m47
    public jr6 params(Map<String, String> map) {
        this.d = map;
        return this;
    }
}
