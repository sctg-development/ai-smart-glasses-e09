package defpackage;

import java.util.Map;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes6.dex */
public abstract class jjb {
    public String a;
    public Object b;
    public Map<String, String> c;
    public Map<String, String> d;
    public int e;
    public Request.Builder f = new Request.Builder();

    public jjb(String str, Object obj, Map<String, String> map, Map<String, String> map2, int i) {
        this.a = str;
        this.b = obj;
        this.c = map;
        this.d = map2;
        this.e = i;
        if (str == null) {
            gz4.illegalArgument("url can not be null.", new Object[0]);
        }
        initBuilder();
    }

    private void initBuilder() {
        this.f.url(this.a).tag(this.b);
        a();
    }

    public void a() {
        Headers.Builder builder = new Headers.Builder();
        Map<String, String> map = this.d;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : this.d.keySet()) {
            builder.add(str, this.d.get(str));
        }
        this.f.headers(builder.build());
    }

    public abstract Request b(RequestBody requestBody);

    public nld build() {
        return new nld(this);
    }

    public abstract RequestBody c();

    public RequestBody d(RequestBody requestBody, nm1 nm1Var) {
        return requestBody;
    }

    public Request generateRequest(nm1 nm1Var) {
        return b(d(c(), nm1Var));
    }

    public int getId() {
        return this.e;
    }
}
