package defpackage;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.IdentityHashMap;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class q50 implements r3b, y2b {
    public static final q50 a = new q50();

    private q50() {
    }

    private <T> T toObjectArray(rq3 rq3Var, Class<?> cls, q48 q48Var) {
        if (q48Var == null) {
            return null;
        }
        int size = q48Var.size();
        T t = (T) Array.newInstance(cls, size);
        for (int i = 0; i < size; i++) {
            Object objCast = q48Var.get(i);
            if (objCast == q48Var) {
                Array.set(t, i, t);
            } else {
                if (!cls.isArray()) {
                    objCast = kvg.cast(objCast, (Class<Object>) cls, rq3Var.b);
                } else if (!cls.isInstance(objCast)) {
                    objCast = toObjectArray(rq3Var, cls, (q48) objCast);
                }
                Array.set(t, i, objCast);
            }
        }
        q48Var.setRelatedArray(t);
        q48Var.setComponentType(cls);
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y2b
    public <T> T deserialze(rq3 rq3Var, Type type, Object obj) {
        v48 v48Var = rq3Var.e;
        int i = v48Var.token();
        if (i == 8) {
            v48Var.nextToken(16);
            return null;
        }
        if (type != char[].class) {
            if (i == 4) {
                T t = (T) v48Var.bytesValue();
                v48Var.nextToken(16);
                return t;
            }
            Class<?> componentType = ((Class) type).getComponentType();
            q48 q48Var = new q48();
            rq3Var.parseArray(componentType, q48Var, obj);
            return (T) toObjectArray(rq3Var, componentType, q48Var);
        }
        if (i == 4) {
            String strStringVal = v48Var.stringVal();
            v48Var.nextToken(16);
            return (T) strStringVal.toCharArray();
        }
        if (i != 2) {
            return (T) p48.toJSONString(rq3Var.parse()).toCharArray();
        }
        Number numberIntegerValue = v48Var.integerValue();
        v48Var.nextToken(16);
        return (T) numberIntegerValue.toString().toCharArray();
    }

    @Override // defpackage.r3b
    public final void write(z48 z48Var, Object obj, Object obj2, Type type) throws IOException {
        kie kieVar = z48Var.b;
        Object[] objArr = (Object[]) obj;
        if (obj == null) {
            if ((kieVar.c & cje.WriteNullListAsEmpty.a) != 0) {
                kieVar.write(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                return;
            } else {
                kieVar.writeNull();
                return;
            }
        }
        int length = objArr.length;
        int i = length - 1;
        if (i == -1) {
            kieVar.append((CharSequence) HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
            return;
        }
        ghe gheVar = z48Var.m;
        int i2 = 0;
        z48Var.setContext(gheVar, obj, obj2, 0);
        try {
            kieVar.write(91);
            if ((kieVar.c & cje.PrettyFormat.a) != 0) {
                z48Var.incrementIndent();
                z48Var.println();
                while (i2 < length) {
                    if (i2 != 0) {
                        kieVar.write(44);
                        z48Var.println();
                    }
                    z48Var.write(objArr[i2]);
                    i2++;
                }
                z48Var.decrementIdent();
                z48Var.println();
                kieVar.write(93);
                return;
            }
            Class<?> cls = null;
            r3b r3bVar = null;
            while (i2 < i) {
                Object obj3 = objArr[i2];
                if (obj3 == null) {
                    kieVar.append((CharSequence) "null,");
                } else {
                    IdentityHashMap<Object, ghe> identityHashMap = z48Var.l;
                    if (identityHashMap == null || !identityHashMap.containsKey(obj3)) {
                        Class<?> cls2 = obj3.getClass();
                        if (cls2 == cls) {
                            r3bVar.write(z48Var, obj3, null, null);
                        } else {
                            r3bVar = z48Var.a.get(cls2);
                            r3bVar.write(z48Var, obj3, null, null);
                            cls = cls2;
                        }
                    } else {
                        z48Var.writeReference(obj3);
                    }
                    kieVar.write(44);
                }
                i2++;
            }
            Object obj4 = objArr[i];
            if (obj4 == null) {
                kieVar.append((CharSequence) "null]");
            } else {
                IdentityHashMap<Object, ghe> identityHashMap2 = z48Var.l;
                if (identityHashMap2 == null || !identityHashMap2.containsKey(obj4)) {
                    z48Var.writeWithFieldName(obj4, Integer.valueOf(i));
                } else {
                    z48Var.writeReference(obj4);
                }
                kieVar.write(93);
            }
        } finally {
            z48Var.m = gheVar;
        }
    }
}
