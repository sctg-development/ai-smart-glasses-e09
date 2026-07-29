package defpackage;

import defpackage.kjb;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class kjb<T extends kjb> {
    public String a;
    public Object b;
    public Map<String, String> c;
    public Map<String, String> d;
    public int e;

    public T addHeader(String str, String str2) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        this.c.put(str, str2);
        return this;
    }

    public abstract nld build();

    public T headers(Map<String, String> map) {
        this.c = map;
        return this;
    }

    public T id(int i) {
        this.e = i;
        return this;
    }

    public T tag(Object obj) {
        this.b = obj;
        return this;
    }

    public T url(String str) {
        this.a = str;
        return this;
    }
}
