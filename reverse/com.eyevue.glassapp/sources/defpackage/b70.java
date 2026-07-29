package defpackage;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class b70 implements r3b {
    public final Class<?> a;
    public final r3b b;

    public b70(Class<?> cls, r3b r3bVar) {
        this.a = cls;
        this.b = r3bVar;
    }

    @Override // defpackage.r3b
    public final void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        if (obj == null) {
            if ((kieVar.c & cje.WriteNullListAsEmpty.a) != 0) {
                kieVar.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        int i = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            kieVar.write(91);
            while (i < zArr.length) {
                if (i != 0) {
                    kieVar.write(44);
                }
                kieVar.write(zArr[i]);
                i++;
            }
            kieVar.write(93);
            return;
        }
        if (obj instanceof byte[]) {
            kieVar.writeByteArray((byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            kieVar.writeString(new String((char[]) obj));
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length - 1;
            if (length == -1) {
                kieVar.append((CharSequence) HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            }
            kieVar.write(91);
            while (i < length) {
                double d = dArr[i];
                if (Double.isNaN(d)) {
                    kieVar.writeNull();
                } else {
                    kieVar.append((CharSequence) Double.toString(d));
                }
                kieVar.write(44);
                i++;
            }
            double d2 = dArr[length];
            if (Double.isNaN(d2)) {
                kieVar.writeNull();
            } else {
                kieVar.append((CharSequence) Double.toString(d2));
            }
            kieVar.write(93);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length - 1;
            if (length2 == -1) {
                kieVar.append((CharSequence) HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            }
            kieVar.write(91);
            while (i < length2) {
                float f = fArr[i];
                if (Float.isNaN(f)) {
                    kieVar.writeNull();
                } else {
                    kieVar.append((CharSequence) Float.toString(f));
                }
                kieVar.write(44);
                i++;
            }
            float f2 = fArr[length2];
            if (Float.isNaN(f2)) {
                kieVar.writeNull();
            } else {
                kieVar.append((CharSequence) Float.toString(f2));
            }
            kieVar.write(93);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            kieVar.write(91);
            while (i < iArr.length) {
                if (i != 0) {
                    kieVar.write(44);
                }
                kieVar.writeInt(iArr[i]);
                i++;
            }
            kieVar.write(93);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            kieVar.write(91);
            while (i < jArr.length) {
                if (i != 0) {
                    kieVar.write(44);
                }
                kieVar.writeLong(jArr[i]);
                i++;
            }
            kieVar.write(93);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            kieVar.write(91);
            while (i < sArr.length) {
                if (i != 0) {
                    kieVar.write(44);
                }
                kieVar.writeInt(sArr[i]);
                i++;
            }
            kieVar.write(93);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int length3 = objArr.length;
        ghe gheVar = z48Var.m;
        z48Var.setContext(gheVar, obj, obj2, 0);
        try {
            kieVar.write(91);
            while (i < length3) {
                if (i != 0) {
                    kieVar.write(44);
                }
                Object obj3 = objArr[i];
                if (obj3 == null) {
                    kieVar.append((CharSequence) "null");
                } else if (obj3.getClass() == this.a) {
                    this.b.write(z48Var, obj3, Integer.valueOf(i), null);
                } else {
                    z48Var.a.get(obj3.getClass()).write(z48Var, obj3, Integer.valueOf(i), null);
                }
                i++;
            }
            kieVar.write(93);
        } finally {
            z48Var.m = gheVar;
        }
    }
}
