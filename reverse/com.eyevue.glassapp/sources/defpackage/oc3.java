package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class oc3 {
    public final Map<String, String> a;

    public static class a {
        public Map<String, String> a = new HashMap();

        @kya
        public oc3 build() {
            return new oc3(this);
        }

        @kya
        public a putBoolean(@kya String str, boolean z) {
            this.a.put(str, Boolean.toString(z));
            return this;
        }

        @kya
        public a putDouble(@kya String str, double d) {
            this.a.put(str, Double.toString(d));
            return this;
        }

        @kya
        public a putFloat(@kya String str, float f) {
            this.a.put(str, Float.toString(f));
            return this;
        }

        @kya
        public a putInt(@kya String str, int i) {
            this.a.put(str, Integer.toString(i));
            return this;
        }

        @kya
        public a putLong(@kya String str, long j) {
            this.a.put(str, Long.toString(j));
            return this;
        }

        @kya
        public a putString(@kya String str, @kya String str2) {
            this.a.put(str, str2);
            return this;
        }
    }

    public oc3(@kya a aVar) {
        this.a = aVar.a;
    }
}
