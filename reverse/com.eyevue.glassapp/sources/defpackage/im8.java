package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class im8 implements a67 {
    public final Map<String, List<hm8>> c;
    public volatile Map<String, String> d;

    public static final class a {
        public static final String d = "User-Agent";
        public static final String e;
        public static final Map<String, List<hm8>> f;
        public boolean a = true;
        public Map<String, List<hm8>> b = f;
        public boolean c = true;

        static {
            String strA = a();
            e = strA;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strA)) {
                map.put("User-Agent", Collections.singletonList(new b(strA)));
            }
            f = Collections.unmodifiableMap(map);
        }

        @mkh
        public static String a() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        private Map<String, List<hm8>> copyHeaders() {
            HashMap map = new HashMap(this.b.size());
            for (Map.Entry<String, List<hm8>> entry : this.b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void copyIfNecessary() {
            if (this.a) {
                this.a = false;
                this.b = copyHeaders();
            }
        }

        private List<hm8> getFactories(String str) {
            List<hm8> list = this.b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.b.put(str, arrayList);
            return arrayList;
        }

        public a addHeader(@kya String str, @kya String str2) {
            return addHeader(str, new b(str2));
        }

        public im8 build() {
            this.a = true;
            return new im8(this.b);
        }

        public a setHeader(@kya String str, @l1b String str2) {
            return setHeader(str, str2 == null ? null : new b(str2));
        }

        public a addHeader(@kya String str, @kya hm8 hm8Var) {
            if (this.c && "User-Agent".equalsIgnoreCase(str)) {
                return setHeader(str, hm8Var);
            }
            copyIfNecessary();
            getFactories(str).add(hm8Var);
            return this;
        }

        public a setHeader(@kya String str, @l1b hm8 hm8Var) {
            copyIfNecessary();
            if (hm8Var == null) {
                this.b.remove(str);
            } else {
                List<hm8> factories = getFactories(str);
                factories.clear();
                factories.add(hm8Var);
            }
            if (this.c && "User-Agent".equalsIgnoreCase(str)) {
                this.c = false;
            }
            return this;
        }
    }

    public static final class b implements hm8 {

        @kya
        public final String a;

        public b(@kya String str) {
            this.a = str;
        }

        @Override // defpackage.hm8
        public String buildHeader() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.a + "'}";
        }
    }

    public im8(Map<String, List<hm8>> map) {
        this.c = Collections.unmodifiableMap(map);
    }

    @kya
    private String buildHeaderValue(@kya List<hm8> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strBuildHeader = list.get(i).buildHeader();
            if (!TextUtils.isEmpty(strBuildHeader)) {
                sb.append(strBuildHeader);
                if (i != list.size() - 1) {
                    sb.append(g2.g);
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> generateHeaders() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<hm8>> entry : this.c.entrySet()) {
            String strBuildHeaderValue = buildHeaderValue(entry.getValue());
            if (!TextUtils.isEmpty(strBuildHeaderValue)) {
                map.put(entry.getKey(), strBuildHeaderValue);
            }
        }
        return map;
    }

    public boolean equals(Object obj) {
        if (obj instanceof im8) {
            return this.c.equals(((im8) obj).c);
        }
        return false;
    }

    @Override // defpackage.a67
    public Map<String, String> getHeaders() {
        if (this.d == null) {
            synchronized (this) {
                try {
                    if (this.d == null) {
                        this.d = Collections.unmodifiableMap(generateHeaders());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.c + '}';
    }
}
