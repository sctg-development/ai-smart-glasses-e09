package defpackage;

import java.io.IOException;
import java.lang.reflect.Member;
import java.util.Collection;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class ah5 implements Comparable<ah5> {
    public final mg5 a;
    public final boolean b;
    public final int c;
    public final String d;
    public a e;

    public static class a {
        public r3b a;
        public Class<?> b;

        public a(r3b r3bVar, Class<?> cls) {
            this.a = r3bVar;
            this.b = cls;
        }
    }

    public ah5(mg5 mg5Var) {
        this.a = mg5Var;
        u48 annotation = mg5Var.getAnnotation();
        boolean z = false;
        String str = null;
        if (annotation != null) {
            boolean z2 = false;
            for (cje cjeVar : annotation.serialzeFeatures()) {
                if (cjeVar == cje.WriteMapNullValue) {
                    z2 = true;
                }
            }
            String strTrim = annotation.format().trim();
            str = strTrim.length() != 0 ? strTrim : null;
            this.c = cje.of(annotation.serialzeFeatures());
            z = z2;
        } else {
            this.c = 0;
        }
        this.b = z;
        this.d = str;
    }

    public Object getPropertyValue(Object obj) throws Exception {
        try {
            return this.a.get(obj);
        } catch (Exception e) {
            mg5 mg5Var = this.a;
            Member member = mg5Var.b;
            if (member == null) {
                member = mg5Var.c;
            }
            throw new t48("get property error。 " + (member.getDeclaringClass().getName() + "." + member.getName()), e);
        }
    }

    public void writePrefix(z48 z48Var) throws IOException {
        kie kieVar = z48Var.b;
        int i = kieVar.c;
        if ((cje.QuoteFieldNames.a & i) == 0) {
            kieVar.writeFieldName(this.a.a, true);
        } else if ((i & cje.UseSingleQuotes.a) != 0) {
            kieVar.writeFieldName(this.a.a, true);
        } else {
            char[] cArr = this.a.N;
            kieVar.write(cArr, 0, cArr.length);
        }
    }

    public void writeValue(z48 z48Var, Object obj) throws Exception {
        String str = this.d;
        if (str != null) {
            z48Var.writeWithFormat(obj, str);
            return;
        }
        if (this.e == null) {
            Class<?> cls = obj == null ? this.a.m : obj.getClass();
            this.e = new a(z48Var.a.get(cls), cls);
        }
        a aVar = this.e;
        if (obj != null) {
            Class<?> cls2 = obj.getClass();
            if (cls2 == aVar.b) {
                r3b r3bVar = aVar.a;
                mg5 mg5Var = this.a;
                r3bVar.write(z48Var, obj, mg5Var.a, mg5Var.C);
                return;
            } else {
                r3b r3bVar2 = z48Var.a.get(cls2);
                mg5 mg5Var2 = this.a;
                r3bVar2.write(z48Var, obj, mg5Var2.a, mg5Var2.C);
                return;
            }
        }
        if ((this.c & cje.WriteNullNumberAsZero.a) != 0 && Number.class.isAssignableFrom(aVar.b)) {
            z48Var.b.write(48);
            return;
        }
        int i = this.c;
        if ((cje.WriteNullBooleanAsFalse.a & i) != 0 && Boolean.class == aVar.b) {
            z48Var.b.write("false");
        } else if ((i & cje.WriteNullListAsEmpty.a) == 0 || !Collection.class.isAssignableFrom(aVar.b)) {
            aVar.a.write(z48Var, null, this.a.a, aVar.b);
        } else {
            z48Var.b.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(ah5 ah5Var) {
        return this.a.compareTo(ah5Var.a);
    }
}
