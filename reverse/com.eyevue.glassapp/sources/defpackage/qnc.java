package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class qnc extends kjb<qnc> implements m47 {
    public List<a> f = new ArrayList();

    public static class a {
        public String a;
        public String b;
        public File c;

        public a(String str, String str2, File file) {
            this.a = str;
            this.b = str2;
            this.c = file;
        }

        public String toString() {
            return "FileInput{key='" + this.a + "', filename='" + this.b + "', file=" + this.c + '}';
        }
    }

    public qnc addFile(String str, String str2, File file) {
        this.f.add(new a(str, str2, file));
        return this;
    }

    @Override // defpackage.kjb
    public nld build() {
        return new rnc(this.a, this.b, this.d, this.c, this.f, this.e).build();
    }

    public qnc files(String str, Map<String, File> map) {
        for (String str2 : map.keySet()) {
            this.f.add(new a(str, str2, map.get(str2)));
        }
        return this;
    }

    @Override // defpackage.m47
    public /* bridge */ /* synthetic */ kjb params(Map map) {
        return params((Map<String, String>) map);
    }

    @Override // defpackage.m47
    public qnc addParams(String str, String str2) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        this.d.put(str, str2);
        return this;
    }

    @Override // defpackage.m47
    public qnc params(Map<String, String> map) {
        this.d = map;
        return this;
    }
}
