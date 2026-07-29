package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class cg5 {
    public final String a;
    public final Map<Class<?>, Object> b;

    public static final class b {
        public final String a;
        public Map<Class<?>, Object> b = null;

        public b(String str) {
            this.a = str;
        }

        @kya
        public cg5 build() {
            return new cg5(this.a, this.b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.b)));
        }

        @kya
        public <T extends Annotation> b withProperty(@kya T t) {
            if (this.b == null) {
                this.b = new HashMap();
            }
            this.b.put(t.annotationType(), t);
            return this;
        }
    }

    @kya
    public static b builder(@kya String str) {
        return new b(str);
    }

    @kya
    public static cg5 of(@kya String str) {
        return new cg5(str, Collections.emptyMap());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg5)) {
            return false;
        }
        cg5 cg5Var = (cg5) obj;
        return this.a.equals(cg5Var.a) && this.b.equals(cg5Var.b);
    }

    @kya
    public String getName() {
        return this.a;
    }

    @l1b
    public <T extends Annotation> T getProperty(@kya Class<T> cls) {
        return (T) this.b.get(cls);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @kya
    public String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + qqh.e;
    }

    private cg5(String str, Map<Class<?>, Object> map) {
        this.a = str;
        this.b = map;
    }
}
